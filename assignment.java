public class assignment {
    public static void main(String[] args) {
        int x = 15;
        int y = 3;
      int assignment = x+= y;
        System.out.println("The value of x after assignment is: " + assignment);
        int assignment2 = x-= y;
        System.out.println("The value of x after assignment is: " + assignment2);
        int assignment3 = x*= y;
        System.out.println("The value of x after assignment is: " + assignment3);
        int assignment4 = x/= y;
        System.out.println("The value of x after assignment is: " + assignment4);
        int assignment5 = x%= y;
        System.out.println("The value of x after assignment is: " + assignment5);
        int assignment6 = x&= y;
        System.out.println("The value of x after assignment is: " + assignment6);
        int assignment7 = x|= y;
        System.out.println("The value of x after assignment is: " + assignment7);
        int assignment8 = x^= y;
        System.out.println("The value of x after assignment is: " + assignment8);
        int assignment9 = x<<= y;
        System.out.println("The value of x after assignment is: " + assignment9);
        int assignment10 = x>>= y;
        System.out.println("The value of x after assignment is: " + assignment10);
    }
}
