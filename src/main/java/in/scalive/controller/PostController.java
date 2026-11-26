package in.scalive.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.PostRequestDTO;
import in.scalive.dto.PostResponseDTO;
import in.scalive.dto.PostUpdateDTO;
import in.scalive.entity.Post;
import in.scalive.repository.PostRepository;
import in.scalive.service.PostService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/posts")
public class PostController {

	private final PostRepository postRepository;
	private PostService postService;

	@Autowired
	public PostController(PostService postService, PostRepository postRepository) {
		this.postService = postService;
		this.postRepository = postRepository;
	}

	@PostMapping
	public ResponseEntity<PostResponseDTO> createPost(@RequestBody @Valid PostRequestDTO request, HttpSession session) {
		Long currentUserId = (Long) session.getAttribute("userId");
		request.setAuthorId(currentUserId);
		Post post = postService.createPost(request);
		PostResponseDTO respDTO = new PostResponseDTO();
		respDTO.setAuthorId(post.getAuthor().getId());
		respDTO.setAuthorName(post.getAuthor().getName());
		respDTO.setCategoryId(post.getCategory().getId());
		respDTO.setCategoryName(post.getCategory().getCatName());
		respDTO.setContent(post.getContent());
		respDTO.setCreatedAt(post.getCreatedAt());
		respDTO.setTitle(post.getTitle());
		respDTO.setId(post.getId());
		return new ResponseEntity<PostResponseDTO>(respDTO, HttpStatus.CREATED);
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<PostResponseDTO>> getAllPosts(@RequestParam(required = false) String search) {
		List<Post> postList;
		if (search != null && !search.isBlank()) {
			postList = postService.searchPosts(search);
		} else {
			postList = postService.getAllPost();
		}
		List<PostResponseDTO> respList = new ArrayList<>();
		for (Post post : postList) {
			PostResponseDTO respDTO = new PostResponseDTO();
			respDTO.setAuthorId(post.getAuthor().getId());
			respDTO.setAuthorName(post.getAuthor().getName());
			respDTO.setCategoryId(post.getCategory().getId());
			respDTO.setCategoryName(post.getCategory().getCatName());
			respDTO.setContent(post.getContent());
			respDTO.setCreatedAt(post.getCreatedAt());
			respDTO.setTitle(post.getTitle());
			respDTO.setId(post.getId());
			respList.add(respDTO);
		}
		return ResponseEntity.ok(respList);
	}

	@GetMapping
	public ResponseEntity<Page<PostResponseDTO>> getAllPosts(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "3") int size, @RequestParam(defaultValue = "createdAt") String sortBy,
			@RequestParam(defaultValue = "DESC") String order) {
		return ResponseEntity.ok(postService.getAllPost(page, size, sortBy, order));

	}

	@GetMapping("/{id}")
	public ResponseEntity<PostResponseDTO> getPostById(@PathVariable Long id) {
		Post post = postService.getPostById(id);
		PostResponseDTO respDTO = new PostResponseDTO();
		respDTO.setAuthorId(post.getAuthor().getId());
		respDTO.setAuthorName(post.getAuthor().getName());
		respDTO.setCategoryId(post.getCategory().getId());
		respDTO.setCategoryName(post.getCategory().getCatName());
		respDTO.setContent(post.getContent());
		respDTO.setCreatedAt(post.getCreatedAt());
		respDTO.setTitle(post.getTitle());
		respDTO.setId(post.getId());
		return ResponseEntity.ok(respDTO);
	}

	@GetMapping("/myposts")
	public ResponseEntity<List<PostResponseDTO>> getMyPosts(@RequestAttribute("currentUserId") Long currentUserId) {
		List<Post> postsByAuthor = postService.getPostsByAuthor(currentUserId);
		List<PostResponseDTO> respList = new ArrayList<>();
		for (Post post : postsByAuthor) {
			PostResponseDTO respDTO = new PostResponseDTO();
			respDTO.setAuthorId(post.getAuthor().getId());
			respDTO.setAuthorName(post.getAuthor().getName());
			respDTO.setCategoryId(post.getCategory().getId());
			respDTO.setCategoryName(post.getCategory().getCatName());
			respDTO.setContent(post.getContent());
			respDTO.setCreatedAt(post.getCreatedAt());
			respDTO.setTitle(post.getTitle());
			respDTO.setId(post.getId());
			respList.add(respDTO);
		}
		return ResponseEntity.ok(respList);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updatePost(@PathVariable Long id, @RequestBody PostUpdateDTO postUpd,
			@RequestAttribute("currentUserId") Long currentUserId,
			@RequestAttribute("currentUserRole") String currentUserRole) {

		Post postById = postService.getPostById(id);
		if (!postById.getAuthor().getId().equals(currentUserId) && !currentUserRole.equals("ADMIN")) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("{\"error\":\"You can only update your post\"}");
		}
		Post updatePost = postService.updatePost(id, postUpd);
		PostResponseDTO respDTO = new PostResponseDTO();
		respDTO.setAuthorId(updatePost.getAuthor().getId());
		respDTO.setAuthorName(updatePost.getAuthor().getName());
		respDTO.setCategoryId(updatePost.getCategory().getId());
		respDTO.setCategoryName(updatePost.getCategory().getCatName());
		respDTO.setContent(updatePost.getContent());
		respDTO.setCreatedAt(updatePost.getCreatedAt());
		respDTO.setTitle(updatePost.getTitle());
		respDTO.setId(updatePost.getId());
		return ResponseEntity.ok(respDTO);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePost(@PathVariable Long id,
			@RequestAttribute("currentUserId") Long currentUserId,
			@RequestAttribute("currentUserRole") String currentUserRole) {

		Post postById = postService.getPostById(id);
		if (!postById.getAuthor().getId().equals(currentUserId) && !currentUserRole.equals("ADMIN")) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("{\"error\":\"You can only Delete your own post\"}");
		}
		postService.deletePost(id);
		return ResponseEntity.ok("Post Deleted");
	}
}
