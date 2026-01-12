public class main {
    public static void main(String[] args) {
        BonusService service = new BonusService();

        long expected = 150;
        long actual = service.calculate(5000, true);
        System.out.println(expected + " == ? == " + actual);

        expected = 50;
        actual = service.calculate(5000, false);
        System.out.println(expected + " == ? == " + actual);

        expected = -50;
        actual = service.calculate(-5000,false);
        System.out.println("error"+" == ? == "+ actual);

        expected = 0;
        actual = service.calculate(0, false);
        System.out.println(expected + " == ? == " + actual);
    }
}
