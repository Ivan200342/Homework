public class App {
    public static void main(String[] args) {
        System.out.println("Задаине N 1-7");
        Book warAndPeace = new Book("Война и мир I","Н. Толстой", 1465);
        Book quietDon = new Book("Тихий Дон I", "М. Шолохов", 1925);
        Book ironKing = new Book("Железный  I", "М. Дрюон", 1995);
        Author warAndPeaceI= new Author("Николай", "Толстой");
        Author quietDonI = new Author("Михаил", "Шолохов");
        Author igonKingI = new Author("Морис", "Дрюон");
        System.out.println("warAndPeace.getYearOfPublication() = " + warAndPeace.getYearOfPublication());
        warAndPeace.setYearOfPublication(1865);
        System.out.println("warAndPeace.getYearOfPublication() = " + warAndPeace.getYearOfPublication());


    }
}

