package com.example.mvc.model;

public class MovieModel {
    private String name;
    private String description;
    private String imageUrl;
    private String releaseDate;

    public MovieModel(String description, String imageUrl, String name, String releaseDate) {
        this.description = description;
        this.imageUrl = imageUrl;
        this.name = name;
        this.releaseDate = releaseDate;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
}
