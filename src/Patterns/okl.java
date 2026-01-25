package Patterns;

public class okl {
    public static void main(String[] args) {
        int n =3;
        int sum=0;
      sum(sum,1,n);


    }
    public static void sum(int sum,int i ,int n ){
        if(i>n) return;
        sum+=i;

       sum(sum,i+1,n);
       if(i==n) System.out.println(sum);
    }
}
