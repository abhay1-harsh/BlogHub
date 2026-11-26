package in.scalive.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.dto.AuthResponseDTO;
import in.scalive.dto.LoginRequestDTO;
import in.scalive.dto.RegisterRequestDTO;
import in.scalive.entity.Author;
import in.scalive.exception.ResourceAlreadyExistExcepion;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;
import jakarta.servlet.http.HttpSession;

@Service
public class AuthService {
	private AuthorRepository authorRepo;

	@Autowired
	public AuthService(AuthorRepository authorRepository) {
		this.authorRepo = authorRepository;
	}

	public AuthResponseDTO register(RegisterRequestDTO req) {
		if (authorRepo.existsByEmail(req.getEmail())) {
			throw new ResourceAlreadyExistExcepion("Email already Registered");
		}
		Author author = new Author();
		author.setName(req.getName());
		author.setEmail(req.getEmail());
		author.setPassword(req.getPassword());
		author.setAbout(req.getAbout());
		author.setRole("USER");
		Author saveAuthor = authorRepo.save(author);
		AuthResponseDTO authDTO = new AuthResponseDTO();
		authDTO.setEmail(saveAuthor.getEmail());
		authDTO.setId(saveAuthor.getId());
		authDTO.setName(saveAuthor.getName());
		authDTO.setRole(saveAuthor.getRole());
		authDTO.setMesssage("User Register Successfully");
		return authDTO;
	}

	public AuthResponseDTO Login(LoginRequestDTO req, HttpSession session) {
		Author author = authorRepo.findByEmail(req.getEmail()).orElse(null);
		if (author == null) {
			throw new ResourceNotFoundException("Invaild UserId/Password");
		}
		if (!author.getPassword().equals(req.getPassword())) {
			throw new ResourceNotFoundException("Invaild UserId/Password");
		}
		session.setAttribute("userId", author.getId());
		session.setAttribute("userName", author.getName());
		session.setAttribute("userEmail", author.getEmail());
		session.setAttribute("userRole", author.getRole());
		AuthResponseDTO authDTO = new AuthResponseDTO();
		authDTO.setEmail(author.getEmail());
		authDTO.setId(author.getId());
		authDTO.setName(author.getName());
		authDTO.setRole(author.getRole());
		authDTO.setMesssage("Login Successful");
		return authDTO;
	}

	public void Logout(HttpSession session) {
		session.invalidate();
	}

	public AuthResponseDTO getCurrentUser(HttpSession session) {
		Long userId = (Long) session.getAttribute("userId");
		if (userId == null) {
			throw new ResourceNotFoundException("Login to see Details");
		}
		AuthResponseDTO authDto = new AuthResponseDTO();
		authDto.setEmail((String) session.getAttribute("userEmail"));
		authDto.setId(userId);
		authDto.setRole((String) session.getAttribute("userRole"));
		authDto.setName((String) session.getAttribute("userName"));
		authDto.setMesssage(" Current User Details");
		return authDto;
	}

}