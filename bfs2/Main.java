import java.util.Scanner;
public class Main{
    static final int MAX=10;
    static int[][] adjmatrix=new int[MAX][MAX];
    static int[] visited= new int[MAX];
    static int n;
    static void BFS(int start){
        int[] queue = new int[MAX];
        int front=0,rear=0;  
        System.out.print(start+" ");
        visited[start]=1;
        queue[rear++]=start;
        while(front<rear){
            int current=queue[front++];
            for(int i=0;i<n;i++){
                if(adjmatrix[current][i]==1 && visited[i]==0){
                    System.out.print(i+" ");
                    visited[i]=1;
                    queue[rear++]=i;
                    
                }
            }
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of vertices:");
        n=sc.nextInt();
        System.out.print("Enter the number of edges:");
        int edges = sc.nextInt();
        for(int i=0;i<n;i++){
            visited[i]=0;
            for(int j=0;j<n;j++){
                adjmatrix[i][j]=0;
            }
        }
        for(int i=0;i<edges;i++){
            System.out.print("Enter edges(u,v):");
            int u=sc.nextInt();
            int v=sc.nextInt();
            adjmatrix[v][u]=1;
            adjmatrix[u][v]=1;
        }
        System.out.print("BFS traversal starting from vertex 0: ");
        BFS(0);
        
        sc.close();
    }
}