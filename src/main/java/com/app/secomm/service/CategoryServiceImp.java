package com.app.secomm.service;

import com.app.secomm.models.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
                filter(c -> c.getId() == categoryId).
                findFirst().
                orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found!"));

        categories.remove(category);

        return category;

    }

    @Override
    public Optional<Category> updateCategory(long categoryId, Category category)
    {
        Optional<Category> existingCategory =categories.stream().filter(c -> c.getId() == categoryId).findFirst();

        if(existingCategory.isPresent())
        {
            existingCategory.get().setName(category.getName()); //set the new category name
            return existingCategory;
        }
        else
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found with this ID");
    }

}
