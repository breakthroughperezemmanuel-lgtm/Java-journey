import java.util.Scanner;
public class Lottery {
  public  static void main(String[] args) {
      int lottery = (int)(Math.random() * 100);
      Scanner input = new Scanner(System.in);
      System.out.println("ENTER YOUR LOTTERY PICK (ENTER 2 DIGITS)");
      int geuse = input .nextInt();
      int geuseDigit1 = lottery/10;
      int geuseDigit2 = lottery%10;
      int lotteryDigit1 = lottery%10;
      int lotteryDigit2 = lottery%10;
      System.out.println("THE LOTTRY NUMBER IS " + lottery);
      if(geuse==lottery)
      System.out.println("EXECT WATCH:YOU WIN$100000");
      else if (geuseDigit2== lotteryDigit1
      &&geuseDigit1== lotteryDigit2)
          System.out.println("MATCH ALL YOUR DIGITS; YOU WIN 3000");
      else if (geuseDigit1==lotteryDigit1||
                geuseDigit1== lotteryDigit2||
                 geuseDigit2==lotteryDigit1||
      geuseDigit2==lotteryDigit2  )
          System.out.println("Match one digit you win 5100");


    }
}
