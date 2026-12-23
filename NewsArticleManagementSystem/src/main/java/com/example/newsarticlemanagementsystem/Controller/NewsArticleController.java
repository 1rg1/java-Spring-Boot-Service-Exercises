package com.example.newsarticlemanagementsystem.Controller;

import com.example.newsarticlemanagementsystem.Api.ApiResponse;
import com.example.newsarticlemanagementsystem.Model.NewsArticle;
import com.example.newsarticlemanagementsystem.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody@Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(!newsArticleService.addNewsArticle(newsArticle))
            return ResponseEntity.status(400).body(new ApiResponse("Article ID already exists."));
        return ResponseEntity.status(201).body(new ApiResponse("Article added successfully."));
    }
    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable int index, @RequestBody@Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(!newsArticleService.updateNewsArticle(index,newsArticle))
            return ResponseEntity.status(404).body(new ApiResponse("Article not found."));
        return ResponseEntity.status(200).body(new ApiResponse("Article updated successfully."));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable int index){
        if(!newsArticleService.deleteNewsArticle(index))
            return ResponseEntity.status(404).body(new ApiResponse("Article not found."));
        return ResponseEntity.status(200).body(new ApiResponse("Article deleted successfully."));
    }

    @PutMapping("/publish/{index}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable int index){
        if(!newsArticleService.publishNewsArticle(index))
            return ResponseEntity.status(404).body(new ApiResponse("Article not found."));
        return ResponseEntity.status(200).body(new ApiResponse("Article published successfully."));
    }
    @GetMapping("/get-publish")
    public ResponseEntity<?> getPublishNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getPublishNewsArticles());
    }
    @GetMapping("/get/{category}")
    public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category){
            return ResponseEntity.status(200).body(newsArticleService.getNewsArticlesByCategory(category));
    }

}
