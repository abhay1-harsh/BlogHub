package in.scalive.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import in.scalive.dto.CategoryRequestDTO;
import in.scalive.dto.CategoryResponseDTO;
import in.scalive.dto.CategoryUpdateDTO;
import in.scalive.entity.Category;
import in.scalive.exception.ResourceAlreadyExistExcepion;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.CategoryRepository;
import in.scalive.repository.PostRepository;
import jakarta.validation.Valid;

@Service
public class CategoryService {

	private final PostRepository postRepository;
	private CategoryRepository categoryRepository;

	@Autowired
	public CategoryService(CategoryRepository categoryRepository, PostRepository postRepository) {
		this.categoryRepository = categoryRepository;
		this.postRepository = postRepository;
	}

	public CategoryResponseDTO createCategory(@RequestBody @Valid CategoryRequestDTO catReq) {
		if (categoryRepository.existsByCatName(catReq.getCatName())) {
			throw new ResourceAlreadyExistExcepion(catReq.getCatName() + " Already Exist");
		}
		Category category = new Category();
		category.setCatName(catReq.getCatName());
		category.setDescription(catReq.getDesc());

		Category catSave = categoryRepository.save(category);

		CategoryResponseDTO catRespDTO = new CategoryResponseDTO();
		catRespDTO.setId(catSave.getId());
		catRespDTO.setCatName(catSave.getCatName());
		catRespDTO.setDesc(catSave.getDescription());
		return catRespDTO;
	}

	public List<CategoryResponseDTO> getAllCategories() {
		List<Category> allCat = categoryRepository.findAll();
		List<CategoryResponseDTO> cateResp = new ArrayList<>();

		for (Category cat : allCat) {
			CategoryResponseDTO catRespDTO = new CategoryResponseDTO();
			catRespDTO.setId(cat.getId());
			catRespDTO.setCatName(cat.getCatName());
			catRespDTO.setDesc(cat.getDescription());
			cateResp.add(catRespDTO);
		}
		return cateResp;
	}

	public CategoryResponseDTO getCategoryById(Long id) {
		Category cat = categoryRepository.findById(id).orElse(null);
		if (cat == null) {
			throw new ResourceNotFoundException("No Category Exist");
		}
		CategoryResponseDTO catRespDTO = new CategoryResponseDTO();
		catRespDTO.setId(cat.getId());
		catRespDTO.setCatName(cat.getCatName());
		catRespDTO.setDesc(cat.getDescription());
		return catRespDTO;
	}

	public CategoryResponseDTO updateCategory(Long catId, @RequestBody CategoryUpdateDTO updateDTO) {

		Category cat = categoryRepository.findById(catId).orElse(null);
		if (cat == null) {
			throw new ResourceNotFoundException("No Category Exist");
		}

		if (updateDTO == null || (updateDTO.getCatName() == null && updateDTO.getDesc() == null)) {
			throw new IllegalArgumentException("At least One Field Is Required For Update");
		}
		if (updateDTO.getCatName() != null)
			cat.setCatName(updateDTO.getCatName());

		if (updateDTO.getDesc() != null)
			cat.setDescription(updateDTO.getDesc());

		Category updatedCat = categoryRepository.save(cat);
		CategoryResponseDTO catRespDTO = new CategoryResponseDTO();
		catRespDTO.setId(updatedCat.getId());
		catRespDTO.setCatName(updatedCat.getCatName());
		catRespDTO.setDesc(updatedCat.getDescription());
		return catRespDTO;
	}

	public void deleteCategory(Long catId) {
		Category cat = categoryRepository.findById(catId).orElse(null);
		if (cat == null) {
			throw new ResourceNotFoundException("No Category Exist");
		}
		categoryRepository.delete(cat);
	}
}
