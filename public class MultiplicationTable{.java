public class MultiplicationTable {
    public static void main(string[] args) {
        int num = 5;
        system.out.println("Multiplication Table of" + num + ":");
        // loop from 1 to 10
        for (int i = 1; i <= 10; ++i) {
            // calculate the product
            int product = num * i;
            // print the resulyt in a formatted way (e.g.,"5 x 1=5")
            system.out.println("%d x %d =%d %n,num,i,product");
        }
        scanner.close(); // close the scanner to prevent resource leak
    }
}