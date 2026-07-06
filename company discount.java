public class company discount {
    public static void main(String[] args) {

        int option = 2;      // 1 = Individual, 2 = Retailer, 3 = Exit
        int quantity = 50;   // Manually declared
        int discount = 0;

        do {

            if (option == 1) {

                if (quantity >= 12)
                    discount = 30;
                else
                    discount = 0;

                System.out.println("Discount = " + discount + "%");

            } else if (option == 2) {

                if (quantity < 12)
                    discount = 15;
                else if (quantity >= 13 && quantity <= 48)
                    discount = 30;
                else if (quantity >= 49 && quantity <= 84)
                    discount = 40;
                else if (quantity >= 85)
                    discount = 50;

                System.out.println("Discount = " + discount + "%");

            } else if (option == 3) {

                System.out.println("Program Ended.");

            } else {

                System.out.println("Invalid Option.");

            }

            option = 3; // Exit after one run

        } while (option != 3);
    }
}
