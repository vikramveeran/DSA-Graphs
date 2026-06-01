package Graphs;
import java.util.*;
public class Practice {
    // adjacent matrix
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter a n values: ");
        int n = input.nextInt();
        System.out.print("Enter a m values: ");
         int m = input.nextInt();
         int[][] array = new int[n+1][n+1];

         for(int i=0; i<m; i++){
             System.out.print("enter the u index value: ");
                 int u = input.nextInt();
             System.out.print("enter the v index value: ");
             int v = input.nextInt();
             array[u][v] = 1; 
         }
         for(int i=0; i<m; i++){
             for(int j=0; j<m;j++){
                 System.out.print(array[i][j]+" ");
             }
             System.out.println();
         }
        
    }
}

// adjacent list

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         // number of nodes
//         int n = sc.nextInt(); 
//         // number of edges
//         int m = sc.nextInt(); 

//         // Adjacency List
//         ArrayList<Integer>[] adj = new ArrayList[n + 1];

//         for (int i = 0; i <= n; i++) {
//             adj[i] = new ArrayList<>();
//         }

//         for (int i = 0; i < m; i++) {
//             int u = sc.nextInt();
//             int v = sc.nextInt();
//             // For undirected graph
//             adj[u].add(v);
//             adj[v].add(u);
//         }

//         sc.close();
//     }
// }

/*if there is directed graps you just need adj[u].add(v) because of only one edge */