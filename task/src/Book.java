public class Book {

    public String title;
    public int releaseYear;
    public int pages;
    public Author author;

    public Book(String title, int releaseYear, int pages, Author author) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.pages = pages;
        this.author = author;
    }

    public void isBig() {
        System.out.println(pages > 500);
    }

    public void matches(String word) {
        System.out.println(title.contains(word) ||
                author.name.contains(word) ||
                author.surname.contains(word));
    }

    public void estimatePrice() {
        int cost = (int) Math.floor((pages * 3) * Math.sqrt(author.rating));
        System.out.println(Math.max(cost, 250));
    }

}
