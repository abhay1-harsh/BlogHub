package in.scalive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.entity.Author;
import in.scalive.entity.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

	List<Post> findByAuthor(Author author);

	List<Post> findByTitleContainingOrContentContaining(String title, String content);
	// List<Post> findByTitleContainingOrContentContainingList(String search);
}
