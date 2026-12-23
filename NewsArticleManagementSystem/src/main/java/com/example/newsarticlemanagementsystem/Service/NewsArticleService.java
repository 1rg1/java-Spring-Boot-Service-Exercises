package com.example.newsarticlemanagementsystem.Service;


import com.example.newsarticlemanagementsystem.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {
    private ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles() {
        return newsArticles;
    }

    public boolean addNewsArticle(NewsArticle newsArticle) {
        for (NewsArticle n : newsArticles)
            if (n.getId().equals(newsArticle.getId()))
                return false;
        newsArticle.setPublished(false);
        newsArticle.setPublishDate(null);
        newsArticles.add(newsArticle);
        return true;
    }

    public boolean updateNewsArticle(int index, NewsArticle newsArticle) {
        if (index < 0 || index >= newsArticles.size())
            return false;
        newsArticle.setId(newsArticles.get(index).getId());
        newsArticle.setPublished(newsArticles.get(index).isPublished());
        newsArticle.setPublishDate(newsArticles.get(index).getPublishDate());
        newsArticles.set(index, newsArticle);
        return true;
    }
    public boolean deleteNewsArticle(int index) {
        if (index < 0 || index >= newsArticles.size())
            return false;
        newsArticles.remove(index);
        return true;
    }
    public boolean publishNewsArticle(int index){
        if (index < 0 || index >= newsArticles.size())
               return false;
        newsArticles.get(index).setPublished(true);
        newsArticles.get(index).setPublishDate(LocalDate.now());
        return true;
    }
    public ArrayList<NewsArticle> getPublishNewsArticles(){
        ArrayList<NewsArticle> publishedArticles = new ArrayList<>();
        for(NewsArticle n: newsArticles)
            if(n.isPublished())
                publishedArticles.add(n);
        return publishedArticles;
    }
     public ArrayList<NewsArticle> getNewsArticlesByCategory(String category){
         ArrayList<NewsArticle> articles = new ArrayList<>();
         for(NewsArticle n: newsArticles)
             if(n.getCategory().equalsIgnoreCase(category))
                 articles.add(n);
         return articles;
     }


}