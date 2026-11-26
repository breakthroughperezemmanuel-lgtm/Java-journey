import java.util.Random;

public class RandomNumbers {
  public static void main(String[] args) {

      Random random = new Random();
      int numb1;
      int numb2;
      int numb3;
      int numb4;

      numb1= random.nextInt(1,10);
      numb2 = random.nextInt(1,10);
      numb3= random.nextInt(1,10);
      numb4=random.nextInt(1,10);
      System.out.println("YOUR OPT IS:");
      System.out.println(numb1);
      System.out.println(numb2);
      System.out.println(numb3);
      System.out.println(numb4);
      System.out.println("PLEASE DONT SHARE WITH ANY ONE!!!");
  }
}
