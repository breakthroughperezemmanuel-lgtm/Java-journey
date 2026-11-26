import java.util.Scanner;
public class Margic {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("ENTER YOUR LUCKY NUMBER TO WIN");
        int a = 3;
        int b = input.nextInt();
        if(a==b){
            System.out.println("KUDOS YOU ARE THE LUCKY WINNER🎉🎉🎊🎊🎊");
        }
        else if(b>a && b<7){
            System.out.println("ALMOST THERE BUDDY BUT TRY AGAIN");
        }
        else if (b<a && b>0){
            System.out.println("ALMOST THERE BUT SLIGHTLY BELOW THE MARGIC NUMBER.");

        }
        else{
            System.out.println("OOPS! TRY NEXT TIME 😟😟");
        }



    }
}
