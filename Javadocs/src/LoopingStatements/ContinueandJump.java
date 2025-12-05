package LoopingStatements;

public class ContinueandJump {
    public static void main(String[] args) {
        int n = 10;
        for(int i=0; i<=n; i++){

            if(i==5){
                break; /// jump
//                continue; /// continue
            }
            System.out.println(i);
        }
    }
}

