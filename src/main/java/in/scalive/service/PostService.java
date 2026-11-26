package in.scalive.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import in.scalive.dto.PostRequestDTO;
import in.scalive.dto.PostResponseDTO;
import in.scalive.dto.PostUpdateDTO;
import in.scalive.entity.Author;
import in.scalive.entity.Category;
import in.scalive.entity.Post;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;
import in.scalive.repository.CategoryRepository;
import in.scalive.repository.PostRepository;

@Service
public class PostService {

	private PostRepository postRepository;
	private AuthorRepository authorRepository;
	private CategoryRepository categoryRepository;

	@Autowired
	public PostService(PostRepository postRepository, AuthorRepository authorRepository,
			CategoryRepository categoryRepository) {
		this.postRepository = postRepository;
		this.authorRepository = authorRepository;
		this.categoryRepository = categoryRepository;
	}

	public Post createPost(PostRequestDTO postReqDTO) {
		if (postReqDTO.getAuthorId() == null) {
			throw new RuntimeException("Author id is compulsory");
		}
		Author author = authorRepository.findById(postReqDTO.getAuthorId()).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("Author id not Found with id " + postReqDTO.getAuthorId());
		}
		Category category = categoryRepository.findById(postReqDTO.getCategoryId()).orElse(null);
		if (category == null) {
			throw new ResourceNotFoundException("Category id not Found with id " + postReqDTO.getCategoryId());
		}
		Post post = new Post();
		post.setAuthor(author);
		post.setCategory(category);
		post.setContent(postReqDTO.getContent());
		post.setCreatedAt(LocalDateTime.now());
		post.setTitle(postReqDTO.getTitle());
		return postRepository.save(post);
	}

	public List<Post> getAllPost() {
		return postRepository.findAll();
	}

	public Page<PostResponseDTO> getAllPost(int page, int size, String sortBy, String sortOrder) {
		// create Sort Obj
		Sort sort = sortOrder.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		// create pagable Obj
		Pageable pageable = PageRequest.of(page, size, sort);
		// get All Post containg Post Entites
		Page<Post> postPage = postRepository.findAll(pageable);
		// create PostRespDTO List
		List<PostResponseDTO> dtoList = new ArrayList<PostResponseDTO>();
		// Map Post From postPage to PostRespDTO
		for (Post post : postPage.getContent()) {
			PostResponseDTO postRespDTO = new PostResponseDTO();
			postRespDTO.setId(post.getId());
			postRespDTO.setAuthorName(post.getAuthor().getName());
			postRespDTO.setAuthorId(post.getAuthor().getId());
			postRespDTO.setCategoryId(post.getCategory().getId());
			postRespDTO.setContent(post.getContent());
			postRespDTO.setCreatedAt(post.getCreatedAt());
			postRespDTO.setTitle(post.getTitle());
			postRespDTO.setCategoryName(post.getCategory().getCatName());
			dtoList.add(postRespDTO);
		}
		// Map List<PostRespDTO> into Page<PostRespDTO>
		Page<PostResponseDTO> pageList = new PageImpl<>(dtoList, pageable, postPage.getTotalElements());
		return pageList;
	}

	public Post getPostById(Long postId) {
		Post post = postRepository.findById(postId).orElse(null);
		if (post == null) {
			throw new ResourceNotFoundException("No post with id " + postId);
		}
		return post;
	}

	public List<Post> searchPosts(String term) {
		List<Post> postList = postRepository.findByTitleContainingOrContentContaining(term.toLowerCase(),
				term.toLowerCase());
		return postList;
	}

	public List<Post> getPostsByAuthor(Long authorId) {
		Author author = authorRepository.findById(authorId).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("Author id not Found with id " + authorId);
		}
		return postRepository.findByAuthor(author);
	}

	public Post updatePost(Long postId, PostUpdateDTO postUpdDTO) {
		Post post = getPostById(postId);
		if (postUpdDTO == null || (postUpdDTO.getTitle() == null && postUpdDTO.getContent() == null
				&& postUpdDTO.getCategoryId() == null && postUpdDTO.getAuthorId() == null)) {
			throw new RuntimeException("Atleast One Field is Required For Updation");
		}
		if (postUpdDTO.getContent() != null) {
			post.setContent(postUpdDTO.getContent());
		}
		if (postUpdDTO.getTitle() != null) {
			post.setTitle(postUpdDTO.getTitle());
		}
		if (postUpdDTO.getAuthorId() != null) {
			Author author = authorRepository.findById(postUpdDTO.getAuthorId()).orElse(null);
			if (author == null) {
				throw new ResourceNotFoundException("Author id " + postUpdDTO.getAuthorId() + "does't exist");
			}
			post.setAuthor(author);
		}

		if (postUpdDTO.getCategoryId() != null) {
			Category category = categoryRepository.findById(postUpdDTO.getCategoryId()).orElse(null);
			if (category == null) {
				throw new ResourceNotFoundException("Category Id " + postUpdDTO.getCategoryId() + " does not exists");
			}
			post.setCategory(category);
		}
		return postRepository.save(post);
	}
	
	public void deletePost(Long postId) {
		Post post=getPostById(postId);
		postRepository.delete(post);
	}
	
	
	
	
	
	
	
}
