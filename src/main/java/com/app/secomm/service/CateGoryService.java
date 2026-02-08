package com.app.secomm.service;

import com.app.secomm.models.Category;

import java.util.List;

public interface CateGoryService {


    List<Category> getAllCategories();

    void createCategory(Category category);

    Category deleteCategory(long categoryId);

}
