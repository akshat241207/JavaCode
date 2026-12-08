interface A{
    int x = 10;
}
interface B{
    int x = 100;
}



class diff_interface implements A, B {
    public static void main(String[] args) {
//        System.out.println(x);
        System.out.println(A.x); // Prints 10
        System.out.println(B.x); // Prints 100
    }
}

