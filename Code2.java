package ConditionalStatement.GeometryBased;

import java.util.Scanner;

public class Code2 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    if(a*a == b*b + c*c || b*b == a*a + c*c || c*c == b*b + a*a){
        System.out.println("Right Angled Triangle");
    }
    else{
        System.out.println("Not a Right Angled Triangle");
    }
    }
}
