package in.scalive.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.AuthResponseDTO;
import in.scalive.dto.LoginRequestDTO;
import in.scalive.dto.RegisterRequestDTO;
import in.scalive.repository.AuthorRepository;
import in.scalive.repository.PostRepository;
import in.scalive.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private AuthService authService;

	@Autowired
	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponseDTO> register(@RequestBody @Valid RegisterRequestDTO req) {
		AuthResponseDTO authDTO = authService.register(req);
		return new ResponseEntity<AuthResponseDTO>(authDTO, HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid LoginRequestDTO req, HttpSession session) {
		AuthResponseDTO authDTO = authService.Login(req, session);
		return ResponseEntity.ok(authDTO);
	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpSession session) {
		authService.Logout(session);
		return ResponseEntity.ok("Logout successfully");
	}

	@GetMapping("/me")
	public ResponseEntity<AuthResponseDTO> getCurrentuserDetails(HttpSession session) {
		AuthResponseDTO currentUserDTO = authService.getCurrentUser(session);
		return ResponseEntity.ok(currentUserDTO);
	}
}
