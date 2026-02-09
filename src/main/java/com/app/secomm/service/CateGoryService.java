package com.app.secomm.service;

import com.app.secomm.models.Category;

import java.util.List;
import java.util.Optional;

public interface CateGoryService {


    List<Category> getAllCategories();

    void createCategory(Category category);

    Category deleteCategory(long categoryId);

    Optional<Category> updateCategory(long categoryId, Category category);

}
