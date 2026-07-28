package com.example.Billing.Service;

import com.example.Billing.Model.Category;

import java.util.List;

public interface CategoryService {

    Category addcategory(Category category);

    List<Category> getAllCategories();

    Void deletecategory(Long categoryid);

    Category updateCategory(Long id, Category category);
}
