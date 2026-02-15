package com.app.secomm.service;

import com.app.secomm.models.Category;
import com.app.secomm.repositories.CatetoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImp implements CateGoryService{

    CatetoryRepository catetoryRepository;

    public CategoryServiceImp(CatetoryRepository catetoryRepository)
    {
        this.catetoryRepository = catetoryRepository;
    }

    @Override
    public List<Category> getAllCategories(){
        return catetoryRepository.findAll();
    }

    @Override

    public void createCategory(Category category)
    {

        catetoryRepository.save(category);

        return;
    }

    @Override
    public Category deleteCategory(long categoryId)
    {
        List<Category> categories = new ArrayList<>();

        Category category = categories.stream().
                filter(c -> c.getId() == categoryId).
                findFirst().
                orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found!"));

        catetoryRepository.delete(category);

        return category;

    }

    @Override
    public Optional<Category> updateCategory(long categoryId, Category category)
    {
        List<Category> categories = new ArrayList<>();

        Optional<Category> existingCategory =categories.stream().
                filter(c -> c.getId() == categoryId).findFirst();

        if(existingCategory.isPresent())
        {
            existingCategory.get().setName(category.getName()); //set the new category name
            catetoryRepository.save(existingCategory.get()); //update the category
            return existingCategory;
        }
        else
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found with this ID");
    }

}
