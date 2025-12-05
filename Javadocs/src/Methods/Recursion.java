package Methods;

public class Recursion {

    public static void naturalNum(int n){ //9
        //Base case
        if(n==1){
            System.out.println(1);
        }
        //Recursive case
        else{
            System.out.println(n); //10
            naturalNum(n-1); //9
        }

    }

    public static void main(String[] args) {
        naturalNum(10);
    }
}
