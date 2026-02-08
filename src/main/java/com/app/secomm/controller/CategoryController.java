package com.app.secomm.controller;


import com.app.secomm.models.Category;
import com.app.secomm.service.CateGoryService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController
{

   private CateGoryService cateGoryService;

   public CategoryController(CateGoryService cateGoryService)
   {
       this.cateGoryService = cateGoryService;
   }

    @GetMapping("/api/public/categories")
    public String getAllCategory()
    {
        return "<h1>"+cateGoryService.getAllCategories()+"</h1>";
    }

    @PostMapping("/api/admin/addcategory")
    public String addCategory(@RequestBody Category category)
    {
        cateGoryService.createCategory(category);
        return "Category : "+ category+" added";
    }

    @DeleteMapping("/api/admin/deleteCategory/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId)
    {
        Category category = cateGoryService.deleteCategory(categoryId);

        if(category == null)
            return "Category does not exist";

        return "Category deleted is : "+category;
    }

}
