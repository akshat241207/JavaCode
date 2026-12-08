public class Ceiling_letter {
    public static char letter(char[] str ,char target){
        int start = 0;
        int end = str.length-1;

        if(target >= str[str.length-1]){
            return str[0];
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(str[mid] <= target){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return str[start];
    }
    public static void main(String[] args) {
        char[] str = {'x','x','y','y'};
        char target = 'z';
        char ans = letter(str,target);
        System.out.println("Ceiling of "+target+" is : "+ans);
    }
}
