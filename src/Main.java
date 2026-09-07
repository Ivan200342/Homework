public class Main {

    public static void main(String[] args) {
        Product box = new Product(95674, " коробка ", 200," потребительская");
        Product table = new Product(95675,  " стол ", 6999, " мебель");
        Product maxBox = new Product(95674, " большая коробка ", 599, " потребительская");
        System.out.println(box.equals(table));
        System.out.println(box.equals(maxBox));
        Product[] basket1 = {box};
        Product[] basket2 = {table};
        Product[] basket3 = {maxBox};
        Order buyer1 = new Order("казина N1", basket1);
        Order buyer2 = new Order("казина N2", basket2);
        Order buyer3 = new Order("казина N3", basket3);
        System.out.println(buyer1.equals(buyer2));
        System.out.println(buyer2.equals(buyer3));
        System.out.println(buyer3.equals(buyer1));
    }
}