import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int MAX=10;
        int[][] adjmatrix=new int[MAX][MAX];
        boolean[] visited= new boolean[MAX]; 
        int[] queue = new int[MAX];
        int front=0,rear=0;
        System.out.print("Enter the number of vertices:");
        int n=sc.nextInt();
        System.out.print("Enter the number of edges:");
        int edges = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                adjmatrix[i][j]=0;
            }
        }
        for(int i=0;i<edges;i++){
            System.out.print("Enter edges(u,v):");
            int u=sc.nextInt();
            int v=sc.nextInt();
            adjmatrix[u][v]=1;
            adjmatrix[u][v]=1;
        }
        System.out.print("BFS traversal starting from vertex 0: ");
        visited[0]=true;
        queue[rear++]=0;
        
        while(front<rear){
            int current=queue[front++];
            System.out.print(current+" ");
            
            for(int i=0;i<n;i++){
                if(adjmatrix[current][i]==1 && !visited[i]){
                    visited[i]=true;
                    queue[rear++]=i;
                    
                }
            }
        }
        
        sc.close();
    }
}