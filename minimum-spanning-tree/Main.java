import java.util.*;
public class Main
{
		static final int V=3;
		int minkey(int key[],boolean mstset[]){
		    int min=Integer.MAX_VALUE;
		    int minindex=-1;
		    
		    for(int v=0;v<V;v++){
		        if(!mstset[v]&&key[v]<min){
		            min=key[v];
		            minindex=v;
		        }
		    }
		    return minindex;
		}
		void printmst(int parent[],int graph[][]){
		    System.out.println("Edge \tweight");
		    for(int i=1;i<V;i++){
		        System.out.println(parent[i]+"-"+i+"\t"+graph[i][parent[i]]);
		    }
		}
		void primmst(int graph[][]){
		    int parent[]=new int[V];
		    int key[]=new int[V];
		    boolean mstset[]=new boolean[V];
		    
		    for(int i=0;i<V;i++){
		        key[i]=Integer.MAX_VALUE;
		        mstset[i]=false;
		    }
		    key[0]=0;
		    parent[0]=-1;
		    
		    for(int count=0;count<V-1;count++){
		        int u=minkey(key,mstset);
		        mstset[u]=true;
		        for(int v=0;v<V;v++){
		            if(graph[u][v]!=0&&!mstset[v]&&graph[u][v]<key[v]){
		                parent[v]=u;
		                key[v]=graph[u][v];
		            }
		        }
		    }
		    printmst(parent,graph);
		}
	
	public static void main(String[]args){
	    Main t=new Main();
	    int graph[][]={{0,4,3},{4,0,2},{3,2,0}};
	    t.primmst(graph);
	}
}
