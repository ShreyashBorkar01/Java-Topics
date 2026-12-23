
// --------------------- HashSet in Java --------------------->
//  HashSet is a collection that implements the Set interface and is backed by a hash table
//  It is used to store a collection of unique elements that can be accessed using an index.
//  It is a part of the java.util package and is implemented using a hash table.
//  It does not allow duplicate elements and does not maintain any order of elements.

// import java.util.*;
// class Hello{
//     public static void main(String args[]){
//         HashSet<Integer> hs = new HashSet<Integer>();

//         hs.add(1);
//         hs.add(2);
//         hs.add(3);
//         hs.add(4);
//         hs.add(1);
//         System.out.println(hs);

//         // Contains- Search
//         if(hs.contains(1)){
//             System.out.println("Contains 1");
//         }
//         if(!hs.contains(5)){
//             System.out.println("Does not contains 5");
//         }

//         //remove
//         hs.remove(1);
//         System.out.println(hs);
//           hs.remove(3);
//         System.out.println(hs);

//         //Size
//         System.out.println("Size of the set is : " + hs.size());

//         // Iterator
//         //  Iterator has two main property--> It used in loops.
//         // 1)--->  .next();--->  It points to the next element and write each time to piunt the next element.  
//         // 2)---> .hasNext();--> It has the 2 value "True or "False". It counts all the elements and when have the last element it prints "False".
        
//         hs.add(10);
//         hs.add(0);
//         hs.add(50);
//         Iterator it = hs.iterator();
//         while(it.hasNext()){
//             System.out.println(it.next());
//         }
//     }
// }


//----------LinkdHashSet------------
// ompltr same as HashSet. Insertion is in ordered way this fproperty is added in it.

// import java.util.*;
// class Hello{
//     public static void main(String args[]){
//         LinkedHashSet<Integer> hs = new LinkedHashSet<Integer>();

//         hs.add(1);
//         hs.add(2);
//         hs.add(3);
//         hs.add(4);
//         hs.add(1);
//         System.out.println(hs);

//         // Contains- Search
//         if(hs.contains(1)){
//             System.out.println("Contains 1");
//         }
//         if(!hs.contains(5)){
//             System.out.println("Does not contains 5");
//         }

//         //remove
//         hs.remove(1);
//         System.out.println(hs);
//           hs.remove(3);
//         System.out.println(hs);

//         //Size
//         System.out.println("Size of the set is : " + hs.size());

//         // Iterator
//         //  Iterator has two main property--> It used in loops.
//         // 1)--->  .next();--->  It points to the next element and write each time to piunt the next element.  
//         // 2)---> .hasNext();--> It has the 2 value "True or "False". It counts all the elements and when have the last element it prints "False".
        
//         hs.add(10);
//         hs.add(0);
//         hs.add(50);
//         Iterator it = hs.iterator();
//         while(it.hasNext()){
//             System.out.println(it.next());
//         }
//     }
// }



// ------------TreeSet ---------------
// In this we can Sort the element.
// 
// import java.util.*;
// class Hello{
//     public static void main(String args[]){
//         TreeSet<Integer> hs = new TreeSet<Integer>();

//         hs.add(1);
//         hs.add(2);
//         hs.add(3);
//         hs.add(4);
//         hs.add(1);
//         System.out.println(hs);

//         // Contains- Search
//         if(hs.contains(1)){
//             System.out.println("Contains 1");
//         }
//         if(!hs.contains(5)){
//             System.out.println("Does not contains 5");
//         }

//         //remove
//         hs.remove(1);
//         System.out.println(hs);
//           hs.remove(3);
//         System.out.println(hs);

//         //Size
//         System.out.println("Size of the set is : " + hs.size());

//         // Iterator
//         //  Iterator has two main property--> It used in loops.
//         // 1)--->  .next();--->  It points to the next element and write each time to piunt the next element.  
//         // 2)---> .hasNext();--> It has the 2 value "True or "False". It counts all the elements and when have the last element it prints "False".
        
//         hs.add(10);
//         hs.add(0);
//         hs.add(50);
//         Iterator it = hs.iterator();
//         while(it.hasNext()){
//             System.out.println(it.next());
//         }
//     }
// }