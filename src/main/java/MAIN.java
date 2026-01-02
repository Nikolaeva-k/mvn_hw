public class MAIN {

    public static void Main(String[] args) {
        BonusService service = new BonusService();
        long bonus = service.calculate(100000000, true);
        System.out.println();

    }
}
