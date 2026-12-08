import java.util.Arrays;

public class rowcolmatrix {

    public static int[] search(int[][] arr, int target){
        int row = 0;
        int column = arr.length-1;
        while(row < arr.length && column >= 0){
            if(arr[row][column] > target){
                column--;
            }
            else if (arr[row][column] < target) {
                row++;
            }
            else{
                return new int[]{row,column};
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int [][] arr = {{10,20,30,40},
                {11,25,35,45},
                {28,29,37,49},
                {33,34,38,50}};

        int target = 49;
        System.out.println(Arrays.toString(search(arr, target)));

    }
}
