class sum{
    int a ;
    int b;
    
    public int add(int a,int b){
        int r =a+b;
        return r;
    }
}

public class calculator {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 =9;
        sum sum_two = new sum();
        int result =sum_two.add(num1,num2);
        System.out.println("sum is "+result);
    }
}
