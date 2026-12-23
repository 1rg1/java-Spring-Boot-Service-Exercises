package com.example.newsarticlemanagementsystem.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotBlank
    private String id;
    @NotBlank
    @Size(max = 100 ,message = "Maximum length is 100 characters")
    private String title;
    @NotBlank
    @Size(min= 5 ,max = 20 ,message = "The length must be between 5 and 20 characters")
    private String author;
    @NotBlank
    @Size(min = 201 ,message = "The content must be more than 200 characters")
    private String content;
    @NotBlank
    @Pattern(regexp = "^(politics|sports|technology)$")
    private String category;
    @NotNull
    private String imageUrl;
    private boolean isPublished;
    private LocalDate publishDate;
}
