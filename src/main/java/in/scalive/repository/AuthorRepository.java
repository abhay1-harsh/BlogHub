package in.scalive.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.scalive.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long>{

	Optional<Author> findByEmail(String email);
	
	boolean existsByEmail(String email);

	Optional<Author> findById(Long id);
}
