package LoopingStatements;

public class NestedLoops {
    public static void main(String[] args) {
        for(int i=0; i<3; i++){ //0 1 2
            for(int j=0; j<3; j++){ //0 1 2
                System.out.println(i+" "+j);
            }
        }
    }
}
