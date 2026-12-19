//class definition: in java,
//class is a blueprint from which individual objects are created.
//A class can contain fields (variables) -states and methods to define the behavior of the objects.
//
//Object definition:
//An object is an instance of a class.
//When a class is defined, no memory is allocated until an object of that class is created.

public class ClassStatesObjectBehaviors{

        // State
        private final int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Behavior
        public void printMatrix() {
            for (int[] row : matrix) {
                for (int value : row) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }
        }

        // Behavior
        public int sum() {
            int total = 0;
            for (int[] row : matrix) {
                for (int value : row) {
                    total += value;
                }
            }
            return total;
        }

        public static void main(String[] args) {
            ClassStatesObjectBehaviors example = new ClassStatesObjectBehaviors();
            example.printMatrix();
            System.out.println("Sum: " + example.sum());
    }
}

//// o-p:
//1 2 3
//4 5 6
//7 8 9
//Sum: 45