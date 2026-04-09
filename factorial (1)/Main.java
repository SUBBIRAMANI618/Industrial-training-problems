/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class Main
{
    public static int dept(int a){
        if(a==1){
            return 1;
        }
        return a*dept(a-1);
    }
	public static void main(String[] args) {
	    int a=dept(5);
		System.out.println(a);
	}
}