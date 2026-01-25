package Patterns;

public class Fib {
    public static void main(String[] args) {
        System.out.println(fibo(3));
    }
    public static int fibo(int n){
        if(n<=1) return n;

        return fibo(n-1)+fibo(n-2);
    }
}
