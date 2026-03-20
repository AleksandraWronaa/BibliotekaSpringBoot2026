package vod.web.rest;

public class BookDTO {
    private String title;
    private float rating;
    private int authorId;

    public BookDTO() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
}