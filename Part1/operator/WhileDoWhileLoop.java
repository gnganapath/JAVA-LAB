public class WhileDoWhileLoop{

    public static void main(String[] args){

        int i = 1;

        while(i <= 10){
            System.out.println("i = " + i);
            i++;
        }

        System.out.println("**********");

        int j = 1;

        do{
            System.out.println("j = " + j);
            j++;
        }while(j <= 10);

    }

}

o-p:
i = 1
i = 2
i = 3
i = 4
i = 5
i = 6
i = 7
i = 8
i = 9
i = 10
        **********
j = 1
j = 2
j = 3
j = 4
j = 5
j = 6
j = 7
j = 8
j = 9
j = 10
