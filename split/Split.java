import java.util.*;
public class Split
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    String s=sc.nextLine();
	    String s1[]=s.split(" ");
	    for (int i=s1.length-1;i>=0;i--){
	        System.out.print(s1[i]+" ");
	    } 
	}
}