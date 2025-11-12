package com.example.persotence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.example.persotence.entity.Category;
// import org.springframework.stereotype.Repository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
// import java.util.Optional;
@RespositoryRestResource
public interface CategoryReponsitory extends JpaRepository<Category, Long>, JpaSpecificationExecutor<Category> {
    // Optional<Category> findByName(String name);
    // boolean existsByName(String name);

}
