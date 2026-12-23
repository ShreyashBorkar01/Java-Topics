
//----------------------------- Array in Java --------------------->


//   Array is a data structure that is used to store a fixed-size sequential collection of elements of the same type.
//   It is a collection of similar data types that are stored in contiguous memory locations.

//   Types of Array in Java:
// 1. Single Dimensional Array: It is a linear array that stores elements in a single row or column. 
//                                It is also known as a one-dimensional array.
// 2. Multi Dimensional Array: It is an array of arrays that stores elements in multiple rows and columns. 
//                               It is also known as a two-dimensional(2D) array or a matrix.
// 3. Jagged Array: It is an array of arrays that stores elements in multiple rows and columns,
//                   but the number of columns in each row can be different. It is also known as a ragged array or an irregular array.

// import java.util.*;

// public class Arrayy {

// 	public static void main(String[] args) {
		

//               int Marks[] = new int[5];


//               System.out.println(Marks[0]);
//               System.out.println(Marks[1]); 

// //------------------------------ OR for larger array we can use for loop to print the values of array.

//              for(int i= 0; i<5; i++){
// 			System.out.println(Marks[i]);
// 		}

// ------------------------------ OR we can also initialize the array with values at the time of declaration.


//		int Marks [] = {55, 66, 88, 33, 99, 15};
//		
//		Marks [0] = 55;
//		Marks [1] = 99;
//		Marks [2] = 43;
//		Marks [3] = 77;
//		Marks [4] = 35;
//		
		
//		System.out.println(Marks [3]);
//		
//		for(int i=0; i<6; i++) {
//			System.out.println(Marks[i]);
//		}

// ------------------------------ OR we can also take input from user to initialize the array.

// 		System.out.println("Enter your marks: ");
// 		Scanner Sc = new Scanner (System.in);
// 		int size =  Sc.nextInt ();
		
		
// 		int Numbers[] = new int[size];
// //   input
		
// 		for(int i=0; i<size; i++) {
// 			Numbers[i] = Sc.nextInt();
// 		}
		
	
// //   output		
// 		for(int i= 0; i<size; i++){
// 			System.out.println(Numbers[i] + " ");
// 		}

// ----	Take an array as a input from the user. Search for a give number x and print the index at which it occurs.


// System.out.println("Enter your marks: ");
// Scanner Sc = new Scanner(System.in);
// int size  = Sc.nextInt();

// int Marks[] = new int[size];

// // Input
// for(int i = 0; i<size; i++){
//     Marks[i] = Sc.nextInt();
// }

// int x = Sc.nextInt();


// //   Output		

// for(int i = 0; i<Marks.length; i++){
//     if(Marks[i] == x){
//         System.out.println("The number is found at index: " + i);
//     }
// }
// 	}
// }


// --------------------2D Arrays-------------------------

// import java.util.*;

// class Arrayy{
//     public static void main(String args[]){


//         // int Marks [][] = {
//         //     {55, 20, 35, 98},
//         //     {74, 64, 28, 66}
//         // };

//         // System.out.println(Marks[1][3]);

//        System.out.println("Enter a Matrix :" );
//         Scanner Sc = new Scanner (System.in);
//         int row = Sc.nextInt();
//         int col = Sc.nextInt();

//         int [][] Number = new int [row][col];

// System.out.println("Input :" );
//         // input 
//            for(int i=0; i<row; i++){
//                for(int g=0; g<col; g++)
//             {
//            Number [i][g] = Sc.nextInt();
//            }
//         }

//         System.out.println("Output :" );

//            // Outpur
//            for(int i=0; i<row; i++){
//                 for(int g=0; g<col; g++){
//             System.out.print( Number[i][g] + " ");
//            }
//           System.out.println();
//         }

//     }
// }

// ---Take a matrix as a input form the user. Search for a given number x and print the indices at which it occers.


// import java.util.*;

// class Arrayy{
//     public static void main(String args[]){

//         System.out.println("Enter a Matrix :");

//         Scanner Sc = new Scanner(System.in);
//         int row = Sc.nextInt();
//         int col = Sc.nextInt();


//         int [][] matrix = new int [row][col];

//          System.out.println(" Input");
//         //Input

//         for (int i=0; i<row; i++)
//         {
//             for(int j=0; j<col; j++) {
//                 matrix [i][j] = Sc.nextInt();
//             }
//         }

//         System.out.println(" Input a x :");
//         int x  = Sc.nextInt();


//         for(int i=0; i<row; i++){
//             {for(int j=0; j<col; j++){
//                  if(x == matrix[i][j]){
//                 System.out.println(" The Indixes is :("+ i + " , " + j +")" );
//             }
           
//             }
//         }
//     }

// }}