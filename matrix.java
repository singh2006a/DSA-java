public class rat{
    int n=4;
    static boolean inSafe(int maze[][],int x,int y,boolean visited[][]){
       return x<=0 && x<n && y<=0 && y<n && maze[x][y]==1 && visited[x][y];
    }
    static void solve(int maze[][],int x,int y,boolean visited[][],String path) {
        if(x==n-1 && y=n-1){
            return;
        }
        if(inSafe(maze,x+1,y,visited)){
            solve(maze,x+1,y,visited,path+"D");
        }
        if(inSafe(maze,x,y+1,visited)){
            solve(maze,x,y+1,visited,path+"A");
    }if(inSafe(maze,x,y-1,visited)){
            solve(maze,x,y-1,visited,path+"L");}
            
    public static void main(String[] args){
        int[][] maze={
            {1,0,0,0,0},
         {1,1,0,0,1},
         {0,1,0,0,0},  
         {1,1,1,1,1}, 
        };
        boolean visited[][]=new boolean[n][n];
        if(maze[0][0]==1){

        }}
    }
    
}