package models;

public final class Estatistica {
    private int likes;
    private int reposts;
    private int comments;
    private int views;

    public Estatistica(final int likes,
                       final int reposts,
                       final int comments,
                       final int views) {
        this.likes = likes;
        this.reposts = reposts;
        this.comments = comments;
        this.views = views;
    }

    public int getLikes() {
        return likes;
    }

    public int getReposts() {
        return reposts;
    }

    public int getComments() {
        return comments;
    }

    public int getViews() {
        return views;
    }

    @Override
    public String toString() {
        return "Estatistica{" +
                "likes=" + likes +
                ", reposts=" + reposts +
                ", comments=" + comments +
                ", views=" + views +
                '}';
    }
}
