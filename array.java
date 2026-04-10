class lect{
    public static void main(String[] args){
//         int arr[][] = {
//             {1,2,3},
//             {4,5,6},
//             {7,8,9}
//         };
//         int n = arr.length;
//          for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr.length;j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//         int sum=0;
//         for(int i=0;i<arr.length;i++){
//             sum += arr[i][i];
//         }
//         System.out.println("the sum is:" + sum);
//      int key = 6;
//      for(int i=0; i<n ;i++){
//         for(int j=0; j<n ;j++){
//             if(arr[i][j] == key){
//                 System.out.println("element found at: i=" +i+ "and j=" +j);
//             }
//         }
//      }
//     }

// }

// SPIRAL MATRIX

// int arr[][]={
//     {1,2,3},
//     {4,5,6},
//     {7,8,9}
// };
// int top=0;
// int bottom=arr.length-1;
// int left=0;
// int right=arr[0].length-1;
// while(top<=bottom && left<=right){
//     for(int i=left;i<=right;i++){
//         System.out.println(arr[top][i] +" ");
//     }
//     top++;
//     for(int i=top;i<=bottom;i++){
//         System.out.println(arr[i][right]+ " ");
//     }right--;
//     if(top<=bottom){
//         for(int i=right;i>=left;i--){
//             System.out.println( arr[bottom][i]+ " ");
//         }
//         bottom--;
//      if(left<=right){
//         for(int i=bottom;i>=top;i--){
//             System.out.println( arr[i][left]+ " ");
//         }
//         left--;
//     }
// }}}}



        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        for (int j = 0; j < cols; j++) {
            if (j % 2 == 0) {
                // top to bottom
                for (int i = 0; i < rows; i++) {
                    System.out.print(arr[i][j] + " ");
                }
            } else {
                // bottom to top
                for (int i = rows - 1; i >= 0; i--) {
                    System.out.print(arr[i][j] + " ");
                }
            }
        }
    }
}
