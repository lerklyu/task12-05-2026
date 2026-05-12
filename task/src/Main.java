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

        System.out.println(book1.isBig());
        System.out.println(book1.matches("ов"));
        System.out.println(book1.estimatePrice());

        System.out.println(book2.isBig());
        System.out.println(book2.matches("варва"));
        System.out.println(book2.estimatePrice());
    }
}
