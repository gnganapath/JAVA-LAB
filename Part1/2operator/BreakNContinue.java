public class BreakNContinue{

    public static void main(String[] args){

        for(int i=1; i<=10; i++){
            if(i==5) break;        // break will terminate the loop when i=5 and exit the loop
            System.out.println(i);
        }

        System.out.println("**********");

        for(int i=1; i<=10; i++){
            if(i==5) continue;        // continue will skip the current iteration and move to next iteration
            System.out.println(i);
        }

    }

}


//o-p:
//        1
//        2
//        3
//        4
//        **********
//        1
//        2
//        3
//        4
//        6
//        7
//        8
//        9
//        10