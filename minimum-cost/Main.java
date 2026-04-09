/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    static int n=2;
    static int[][] graph={{0,10},{10,0}};
    static boolean[] visited= new boolean[n];
    static int mincost= Integer.MAX_VALUE;
    
	public static void main(String[] args) {
	    visited[0]=true;
	    tsp(0,1,0);
	    System.out.print("Minimun travelling cost="+mincost);
	}
	static void tsp(int city,int count,int cost){
	    if(count==n&&graph[city][0]>0){
	        mincost=Math.min(mincost,cost+graph[city][0]);
	        return;
	    }
	    for(int i=0;i<n;i++){
	        if(!visited[i]&&graph[city][i]>0){
	            visited[i]=true;
	            tsp(i,count+1,cost=graph[city][i]);
	            visited[i]=false;
	        }
	    }
	    
	}
}
