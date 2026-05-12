public class Main {
    public static void main(String[] args) {

        Book book1 = new Book(
                "Грозовой перевал",
                1847,
                516,
                new Author("Эмили", "Бронте", 4));

        Book book2 = new Book(
                "Маленький принц",
                1959,
                100,
                new Author("Антуан", "де Сент-Экзюпери", 4));

        book1.isBig();
        book1.matches("ов");
        book1.estimatePrice();

        System.out.println("________________________________________________________________________________");

        book2.isBig();
        book2.matches("варва");
        book2.estimatePrice();
    }
}
