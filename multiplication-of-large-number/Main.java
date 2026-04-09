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
	    System.out.print("Enter the first large number:");
	    String num1=sc.nextLine();
	    System.out.print("Enter the second large number:");
	    String num2=sc.nextLine();
	    int m=num1.length();
	    int n=num2.length();
	    
	    int result[]=new int[m+n];
	    for(int i=m-1;i>=0;i--){
	        for(int j=n-1;j>=0;j--){
	            int mul=(num1.charAt(i)-'0')*(num2.charAt(j)-'0');
	            int sum=mul+result[i+j+1];
	            
	            result[i+j+1]=sum%10;
	            result[i+j]+=sum/10;
	            
	        }
	        
	    }
	    System.out.print("Result: ");
	    for(int num:result){
	        if(!(num==0&&result[0]==num)){
	           System.out.print(num); 
	        }
	        
	    }
	}
}