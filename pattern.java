class class{
    int N=4;
    static void draw(){
        char arr[][]=new char[N][N];
        for(int i=0;i<N;i++){
            for(int i=0;j<N;j++){
                arr[i][j]='.';
            }
        }
        solve(arr,0);
    }
    static void solve(){
        static void solve(char arr[][],int row){
            for(int col=0;col<N;col++){
                if(isSafe(arr,row,col))
            }
        }
    }
    static boolean isSafe(char arr[][],int row,int col){
        for(int i=0;i<row;i++){
            if(arr[i][col]='Q'){
                return false;
            }
        }
        for(int i=row-1,j=col-1;i>=0 && j>0)
    }
}