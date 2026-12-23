// Wrapper Class-----------------------------

// It is a class that is used to convert primitive data types into objects.
// It is a part of the java.lang package.
// It is used to convert primitive data types into objects and vice versa.



// 2. Definition of Wrapper Class
// A Wrapper Class in Java is a predefined class that encapsulates or represents a primitive data type as an object.
// Java provides eight Wrapper Classes, one for each primitive data type.
// Wrapper Classes belong to the java.lang package.

// 3. Why Do We Use Wrapper Classes?
// Wrapper Classes are used for the following purposes:
// 1.	To represent primitive values as objects.
// 2.	To work with Java Collections Framework classes such as ArrayList.
// 3.	To convert Strings into primitive values.
// 4.	To convert primitive values into Strings.
// 5.	To use utility methods provided by Wrapper Classes.
// 6.	To support object-based programming.
// 7.	To represent the absence of a value using null for non-primitive references.


// 4. Types of Wrapper Classes in Java
// Java provides eight Wrapper Classes.
// Primitive Data Type	Wrapper Class

// byte	        -->    Byte
// short	    -->    Short
// int      	-->    Integer
// long	        -->    Long
// float	    -->    Float
// double    	-->    Double
// char	        -->    Character
// boolean	    -->    Boolean


// Method	Description
// valueOf()                    --->	Converts a value or String into a Wrapper object.
// parseInt()                   --->   	Converts String into primitive int.
// parseDouble()	            --->   	Converts String into primitive double.
// parseFloat()	                --->   	Converts String into primitive float.
// parseLong()	                --->   	Converts String into primitive long.
// parseShort()	                --->   	Converts String into primitive short.
// parseByte()	                --->   	Converts String into primitive byte.
// parseBoolean()               --->   	Converts String into primitive boolean.
// intValue()	                --->   Converts Integer object into primitive int.
// doubleValue()              	--->   	Converts Number object into primitive double.
// floatValue()	                --->   	Converts Number object into primitive float.
// longValue()	                --->   	Converts Number object into primitive long.
// shortValue()	                --->   	Converts Number object into primitive short.
// byteValue()	                --->   	Converts Number object into primitive byte.
// toString()	                --->   	Converts a value into its String representation.
// compare()	                --->   	Compares two primitive values.
// compareTo()	                --->   	Compares two Wrapper objects.
// max()	                    --->   	Returns the greater value.
// min()	                    --->   	Returns the smaller value.
// sum()	                    --->   	Returns the sum of two values.
// hashCode()               	--->   	Returns the hash code of the value.
// equals()	                    --->   	Checks whether two Wrapper objects have equal values.




// Example of Wrapper Class in Java


// class Hello{
//     public static void main (String args[]){
//         int i = 10;
//         int ii = 20;

//         System.out.println(i);
//          System.out.println(ii);

//         Integer h = ii;
//          System.out.println(h);
//         Integer ib = Integer.valueOf(i);
//          System.out.println(ib);

//           System.out.println("---------------");

//           int g = h;
//            System.out.println(g);

//            int jj = ib.intValue();

//             System.out.println(jj);

//     }
// }
