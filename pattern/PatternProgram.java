import java.util.Scanner;

public class PatternProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // n >= 3 and preferably odd
        char ch='A';
       for (int i = 1; i <= n; i++) {
    for (int s = i; s < n; s++) {
        System.out.print(" ");
    }
   
    for (int j = 1; j <= i; j++) {
        if(i%2!=0){
           char result = Character.toLowerCase(ch);
           System.out.print(result+" ");
           continue;
        }
        System.out.print(ch+" ");
        
    }
    System.out.println();
    ch++;
}
for (int i = n-1; i > 0; i--) {
    for (int s = i; s < n; s++) {
        System.out.print(" ");
    }
   
    for (int j = i; j > 0; j--) {
        if(i%2!=0){
           char result = Character.toLowerCase(ch);
           System.out.print(result+" ");
           continue;
        }
        System.out.print(ch+" ");
        
    }
    System.out.println();
    ch++;
}


        sc.close();
    }
}
