//------------------------------------------------------------------------------------------

//------------------------------Strings in Java--------------------->

// Strings are a sequence of characters that are used to represent text in Java.
// Strings are objects that are created from the String class in Java.
// Strings are immutable, which means that once a string is created, it cannot be changed.
// Strings are stored in the string pool, which is a special memory area that is used to store strings in Java.
// Strings are used to store and manipulate text in Java. They are used in various applications, such as web development, mobile app development, and game development.

// Types of Strings in Java:
// 1. String literal: Created using double quotes.
// 2. String object: Created using the new keyword.
// 3. StringBuilder: Used to create mutable strings.

// 4. StringBuffer: Used to create mutable strings that are thread-safe.



//   initialization of stringin java:


// class Stringss{
//     public static void main(String args[]){

//       String name = "Shreyash";  // String literal
//       String fullname = "Shreyash Vijay Borkar";

//     }
// }
// class Stringss{
//     public static void main(String args[]){

        // System.out.println("Enter your name : ");
        // Scanner Sc = new Scanner(System.in);
        // String name = Sc.nextLine();

        // System.out.println("Your Name is : " + name);

        // Concatinetion of String

        // String name = "Shreyash Vijay";
        // String surname = "Borkar";
        // String fullname = "Shreyash" + " " + "Borkar";

        // System.out.println("fullname is :" +  fullname);

        // //  length of string

        // System.out.println("fullname is :" +  fullname.length());


    // CharAt() method is used to get the character at a specific index in a string. The index starts from 0.

//     for(int i=0; i<fullname.length(); i++){
// System.out.println("fullname is :" +  fullname.charAt(i));
//     }    


//  Compare 2 string
// To compare the string 

// if(name.compareTo(surname)==0){
//     System.out.println("Both are same");
// } else {
//     System.out.println("Both are not same");
// }

// Substering
// The substring() method is used to get a part of the string. It takes two parameters, the starting index and the ending index. The starting index is inclusive and the ending index is exclusive.

// String name1 = "Shreyash Vijay Borkar";
// String nam = name1.substring(4, name1.length());
// String na = name1.substring(4, 10);
//     System.out.println(nam);
//     System.out.println(na);
      
//     }
// }


//  Take an array of Strings input from the user & find the cumulative (combined) length of all those strings.


// import java.util.*;

// class Stringss{
//     public static void main(String args[]){

//         System.out.println("Enter a string :");
//         Scanner Sc = new Scanner(System.in);
//         String arra = Sc.nextLine();


//         String arr[] = new String [arra.length()];

//         // Input

//         for(int i=0; i<arra.length(); i++){
//             System.out.println("Length of string is : " + arra.charAt(i));
//         }
//  System.out.println("Length of string is : " + arra.length());

//     }
// }





// String Builder: The StringBuilder class is used to create mutable strings. 
//                     It is similar to the String class, but it is more efficient for concatenating strings. 
//                     The StringBuilder class has methods for appending, inserting, deleting, and reversing strings.
// The StringBuilder class is not thread-safe, which means that it is not safe to use in a multi-threaded environment.

// class Stringss{
//     public static void main(String args[]){

//         StringBuilder sb = new StringBuilder("Shreyash");
//         System.out.println(sb);

        // // charat ()

        // System.out.println(sb.charAt(5));

        // // setCharAt index 0

        // sb.setCharAt(0, 'B');
        // System.out.println(sb);

        //  Insert:-  It inset an string in front of the string.

        // sb.insert(0, 'v');

        // sb.insert(4, 'B');
        // System.out.println(sb);

        // Delete:- It delete the string

        // sb.delete(4, 5);

        // sb.delete(4, 4);

        // sb.delete(4, 6);
        // System.out.println(sb);


        // append():- it add at the end of a strig.

        // sb.append(" ");
        // sb.append("V");
        // sb.append("i");
        // sb.append("j");
        // sb.append("a");
        // sb.append("y");
        // sb.append(" ");
        // sb.append("B");

        // System.out.println(sb);


//  Reverse a String 

//        for(int i=0; i<sb.length()/2; i++){
             
//         int front = i;
//         int back = sb.length() -1 - i;  // 8-1-0=>7

//         char frontback = sb.charAt(front);
//         char backfront = sb.charAt(back);

//         sb.setCharAt(front, backfront);
//         sb.setCharAt(back, frontback);

//        }
//        System.out.println(sb);

//     }
// }