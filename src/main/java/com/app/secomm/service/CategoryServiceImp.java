package com.app.secomm.service;

import com.app.secomm.models.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImp implements CateGoryService{

    private List<Category> categories = new ArrayList<>();
    long totalCategories = 0;

    @Override
    public List<Category> getAllCategories(){
        return categories;
    }

    @Override

    public void createCategory(Category category)
    {
        totalCategories++;
        category.setId(totalCategories);
        categories.add(category);
        return;
    }

    @Override
    public Category deleteCategory(long categoryId)
    {
        Category category = categories.stream().
                filter(c -> c.getId() == categoryId).findFirst().orElse(null);

        categories.remove(category);

        return category;

    }

}
