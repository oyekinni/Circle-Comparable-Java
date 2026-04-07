public class TestCircleComparable {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(3);

        if (c1.compareTo(c2) > 0) {
            System.out.println("c1 is larger than c2");
        } else if (c1.compareTo(c2) < 0) {
            System.out.println("c1 is smaller than c2");
        } else {
            System.out.println("c1 and c2 are equal");
        }
    }
}
