package in.scalive.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.AuthorResponseDTO;
import in.scalive.dto.AuthorUpdateDTO;
import in.scalive.entity.Author;
import in.scalive.service.AuthorService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class AuthorController {

	private AuthorService authorService;

	@Autowired
	public AuthorController(AuthorService authorService) {
		this.authorService = authorService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<AuthorResponseDTO> getUserById(@PathVariable Long id) {
		Author author = authorService.getUserById(id);
		AuthorResponseDTO authorResponseDTO = new AuthorResponseDTO();
		authorResponseDTO.setName(author.getName());
		authorResponseDTO.setId(author.getId());
		authorResponseDTO.setEmail(author.getEmail());
		authorResponseDTO.setAbout(author.getAbout());
		authorResponseDTO.setRole(author.getRole());
		return ResponseEntity.ok(authorResponseDTO);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody @Valid AuthorUpdateDTO authorUpdateDTO,
			@RequestAttribute("currentUserId") Long currentUserId,
			@RequestAttribute("currentUserRole") String currentUserRole) {
		if (!id.equals(currentUserId) && !currentUserRole.equals("ADMIN")) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("{\"error\":\"You can update only your profile\"}");
		}
		Author updateAuthor = authorService.updateAuthor(id, authorUpdateDTO);
		AuthorResponseDTO authorResponseDTO = new AuthorResponseDTO();
		authorResponseDTO.setName(updateAuthor.getName());
		authorResponseDTO.setEmail(updateAuthor.getEmail());
		authorResponseDTO.setAbout(updateAuthor.getAbout());
		authorResponseDTO.setId(updateAuthor.getId());
		authorResponseDTO.setRole(updateAuthor.getRole());
		return ResponseEntity.ok(authorResponseDTO);
	}

	@GetMapping
	public ResponseEntity<List<AuthorResponseDTO>> getAllUsers() {
		List<Author> authorList = authorService.getAllUsers();
		List<AuthorResponseDTO> respList = new ArrayList<>();
		for (Author author : authorList) {
			AuthorResponseDTO authorResponseDTO = new AuthorResponseDTO();
			authorResponseDTO.setName(author.getName());
			authorResponseDTO.setEmail(author.getEmail());
			authorResponseDTO.setAbout(author.getAbout());
			authorResponseDTO.setId(author.getId());
			authorResponseDTO.setRole(author.getRole());
			respList.add(authorResponseDTO);
		}
		return ResponseEntity.ok(respList);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id,
			@RequestAttribute("currentUserId") Long currentUserId,
			@RequestAttribute("currentUserRole") String currentUserRole) {
		if (!id.equals(currentUserId) && !currentUserRole.equals("ADMIN")) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("{\"error\":\"You can Delete only your profile\"}");
		}
		authorService.deleteUser(id);
		return ResponseEntity.ok("User Deleted Successfully");
	}
}
