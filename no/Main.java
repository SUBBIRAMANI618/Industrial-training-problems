/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner  sc=new Scanner(System.in);
		String A=sc.next();
		StringBuilder sb=new StringBuilder(A);
		sb=sb.reverse();
		if(A.equals(sb.toString())){
		    System.out.print("Yes");
		}
		else{
		    System.out.print("No");
		}
	}
}