
public class Main {

    public static void main(String[] args) {
        System.out.println("Задаине N 1-7");
        Author warAndPeaceI= new Author("Николай", "Толстой");
        Author quietDonI = new Author("Михаил", "Шолохов");
        Author igonKingI = new Author("Морис", "Дрюон");
        Book warAndPeace = new Book("Война и мир I",warAndPeaceI, 1465);
        Book quietDon = new Book("Тихий Дон I", quietDonI, 1925);
        Book ironKing = new Book("Железный  I", igonKingI, 1995);
        System.out.println("warAndPeace.getYearOfPublication() = " + warAndPeace.getYearOfPublication());
        warAndPeace.setYearOfPublication(1865);
        System.out.println("warAndPeace.getYearOfPublication() = " + warAndPeace.getYearOfPublication());
    }
}