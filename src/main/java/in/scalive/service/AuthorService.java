package in.scalive.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import in.scalive.dto.AuthorUpdateDTO;
import in.scalive.entity.Author;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;

@Service
public class AuthorService {
	private AuthorRepository authorRepository;

	@Autowired
	public AuthorService(AuthorRepository authorRepository) {
		this.authorRepository = authorRepository;
	}

	public List<Author> getAllUsers() {
		return authorRepository.findAll();
	}

	public Author getUserById(Long id) {
		Author author = authorRepository.findById(id).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("No Author found with id " + id + " found");
		}
		return author;
	}

	public Author updateAuthor(Long id, AuthorUpdateDTO authorUpdateDTO) {
		Author author = getUserById(id);
		if (authorUpdateDTO.getName() == null && authorUpdateDTO.getEmail() == null && author.getAbout() == null) {
			throw new RuntimeException("Empty object not allowed!");
		}
		if (authorUpdateDTO.getName() != null && authorUpdateDTO.getName().isBlank()) {
			throw new RuntimeException("Name can't be blank");
		}
		if (authorUpdateDTO.getAbout() != null && authorUpdateDTO.getAbout().isBlank()) {
			throw new RuntimeException("About can't be blank");
		}
		if (authorUpdateDTO.getName() != null)
			author.setName(authorUpdateDTO.getName());

		if (authorUpdateDTO.getEmail() != null)
			author.setEmail(authorUpdateDTO.getEmail());

		if (authorUpdateDTO.getAbout() != null)
			author.setAbout(authorUpdateDTO.getAbout());
		return authorRepository.save(author);
	}
	public void deleteUser(Long id) {
		Author author = getUserById(id);
		authorRepository.delete(author);
	}
	
}
