package dev.vladi;
import dev.vladi.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

// Bean
public interface TodoRepository extends JpaRepository<Todo,Long> {




}
