package com.example.Billing.Service;

import com.example.Billing.Model.Category;
import com.example.Billing.Repository.CategoryRepo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepo repo;

    @Override
    public Category addcategory(Category category) {
        if (repo.existsByName(category.getName())) {
            throw new RuntimeException("Category already exists");
        }

        return repo.save(category);

    }

    @Override
    public List<Category> getAllCategories() {
        return repo.findAll();
    }

    @Override
    public Void deletecategory(Long categoryid) {
        repo.deleteById(categoryid);

        return null;
    }

    @Override
    public Category updateCategory(Long id, Category category) {

        Category existingCategory = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category Not Found"));

        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        existingCategory.setActive(category.getActive());

        return repo.save(existingCategory);
    }
}
