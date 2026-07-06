public class labAllocation {
    public static void main(String[] args) {

        int lastDigit = 7; // Manually declared

        switch (lastDigit) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                System.out.println("Lab 4");
                break;

            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
                System.out.println("Lab 3");
                break;

            default:
                System.out.println("Invalid digit.");
        }
    }
}
