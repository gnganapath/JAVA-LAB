public class ForLoop{

    public static void main(String[] args){

        ClassicForLoop cfl = new ClassicForLoop();  // Iterations
        ForEachloop fel = new ForEachloop();
        NestedForLoop nfl = new NestedForLoop();
    }
}

class ClassicForLoop{
    ClassicForLoop(){
        for(int i=0; i<5; i++){
            System.out.println("Classic For Loop - Iteration: " + i);
        }
    }
}

//o-p:
//Classic For Loop - Iteration: 0
//Classic For Loop - Iteration: 1
//Classic For Loop - Iteration: 2
//Classic For Loop - Iteration: 3
//Classic For Loop - Iteration: 4

class ForEachloop{
    ForEachloop(){
        int[] numbers = {1, 2, 3, 4, 5};
        for(var number : numbers){
            System.out.println("For Each Loop - Value: " + number);
        }
    }
}
// o-p:

//For Each Loop - Value: 1
//For Each Loop - Value: 2
//For Each Loop - Value: 3
//For Each Loop - Value: 4
//For Each Loop - Value: 5

class NestedForLoop{

    NestedForLoop(){
        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.println("Nested For Loop - Value: " + matrix[i][j]);
            }
        }

        // nested for loop with forEach loop
        for (int[] row : matrix) {       // outer for-each: each row
            for (int value : row) {      // inner for-each: each value in the row
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}

//o-p:
//Nested For Loop - Value: 1
//Nested For Loop - Value: 2
//Nested For Loop - Value: 3
//Nested For Loop - Value: 4
//Nested For Loop - Value: 5
//Nested For Loop - Value: 6
//Nested For Loop - Value: 7
//Nested For Loop - Value: 8
//Nested For Loop - Value: 9