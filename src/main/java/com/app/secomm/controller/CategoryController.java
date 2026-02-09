package com.app.secomm.controller;


import com.app.secomm.models.Category;
import com.app.secomm.service.CateGoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/") //no need to put /api/ in front of every mapping for url. it will automatically add that in front of every url for all mapping under that class
public class CategoryController
{

   private CateGoryService cateGoryService;

   public CategoryController(CateGoryService cateGoryService)
   {
       this.cateGoryService = cateGoryService;
   }

    @GetMapping("/public/categories")
    public ResponseEntity<String> getAllCategory()
    {
        return new ResponseEntity<>("<h1>"+cateGoryService.getAllCategories()+"</h1>",HttpStatus.OK);
    }

    @PostMapping("/admin/addcategory")
    //@RequestMapping("/admin/addcategory/")
    public ResponseEntity<String> addCategory(@RequestBody Category category)
    {
        cateGoryService.createCategory(category);
        return new ResponseEntity<>("Category : "+ category+" added",HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/deleteCategory/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId)
    {
        try
        {
            Category category = cateGoryService.deleteCategory(categoryId);

            return new ResponseEntity<>("Delete Category "+category.getName(),HttpStatus.OK);
        }
        catch (ResponseStatusException e)
        {
            return new ResponseEntity<>("Category not found!",HttpStatus.NOT_FOUND);
        }


    }

    @PutMapping("/admin/updatecategory/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category,@PathVariable long categoryId)
    {
        try
        {
            cateGoryService.updateCategory(categoryId,category);
            return new ResponseEntity<>("Category updated",HttpStatus.OK);
        }
        catch (ResponseStatusException e)
        {
            return new ResponseEntity<>(e.getReason(),HttpStatus.NOT_FOUND);
        }
    }
}
