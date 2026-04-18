public class MiniBookCorner {
    public static void main(String[] args) {
        
        String[] categories = {"Fiction", "Nepali"};
        
        
        String[][] titles = new String[2][1];
        double[][] prices = new double[2][1];


        titles[0][0] = "The Alchemist";
        prices[0][0] = 550.00;

        titles[1][0] = "Asahamati-5";
;

        System.out.println("--- Mini Book Corner ---");

        
        for (int i = 0; i < categories.length; i++) {
            System.out.println("\nCategory: " + categories[i]);

            
            for (int j = 0; j < titles[i].length; j++) {
                String bookTitle = titles[i][j];
                double bookPrice = prices[i][j];

                
                if (bookTitle != null) {
                    
                    System.out.printf(" - Title: %s | Price: Rs. %.2f\n", bookTitle, bookPrice);
                } else {
                    System.out.println(" - No book available in this slot.");
                }
            }
        }
    }
}