package in.scalive.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDTO {
	@NotBlank(message = "Name is required !")
	private String name;
	
	@NotBlank(message = "Email is required !")
	@Email(message = "Email format isn,t Valid")
	private String email;
	
	@NotBlank(message = "Password is required !")
	@Size(min = 6, message = "Password Must be at least 6 character")
	private String password;
	
	@NotBlank(message = "About is required !")
	private String about;
}
