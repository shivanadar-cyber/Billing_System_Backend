package com.example.Billing.Controller;

import com.example.Billing.Model.Category;
import com.example.Billing.Repository.CategoryRepo;
import com.example.Billing.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
public class CategoryController {

    @Autowired
    CategoryService service;
    @Autowired
    CategoryRepo repo;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @PostMapping
    public Category addcategory(@Validated @RequestBody Category category){
        return service.addcategory(category);
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return service.getAllCategories();
    }

    @DeleteMapping("/{id}")
    public String deletecategory(@PathVariable Long id){
        service.deletecategory(id);

        return "Category deleted successfully";
    }

    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id,
                                   @RequestBody Category category) {

        return service.updateCategory(id, category);
    }
}
