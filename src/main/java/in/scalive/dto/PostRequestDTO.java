package in.scalive.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostRequestDTO {

	@NotBlank(message = "Title is required!")
	private String title;

	@NotBlank(message = "content is required !")
	private String content;

	@NotNull(message = "category is required!")
	private Long categoryId;

	private Long authorId;
}
