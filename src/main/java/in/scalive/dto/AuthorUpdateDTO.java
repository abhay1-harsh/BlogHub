package in.scalive.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthorUpdateDTO {
	@Size(min = 1, message = "Name is Required!")
	private String name;
	@Email(message = "Email Required!")
	private String email;
	@Size(min = 1, message = "About Required!")
	private String about;
}
