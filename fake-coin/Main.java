/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int minindex=0;
		int coins[]=new int[n];
		for(int i=0;i<n;i++){
		    coins[i]=sc.nextInt();
		}
		for(int i=1;i<n;i++){
		    if(coins[i]<coins[minindex]){
		        minindex=i;
		    }
		}
		System.out.print(minindex);
		
	}
}