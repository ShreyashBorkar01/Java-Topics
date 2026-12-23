// --------------------- Queue in Java --------------------->
//  Queue is a collection that implements the Queue interface and is used to store a collection of elements in a first-in-first-out (FIFO) manner.
//  It is a part of the java.util package and is implemented using a linked list or array.
//  It allows you to add elements at the end of the queue and remove elements from the front of the queue.
//  The main operations on a queue are:
//  1. add() - Adds an element to the end of the queue.
//  2. remove() - Removes an element from the front of the queue.
//  3. element() - Returns the element at the front of the queue without removing it.
//  4. peek() - Returns the element at the front of the queue without removing it.
//  5. offer() - Adds an element to the end of the queue.
//  6. poll() - Removes an element from the front of the queue.
//  7. isEmpty() - Returns true if the queue is empty, false otherwise.
//  8. size() - Returns the number of elements in the queue.


//---------------------- Priority Queue in Java --------------------->
//  A priority queue is a special type of queue in which each element is associated with a priority and is served according to its priority.
// If elements have the same priority, they are served according to their order in the queue.

// import java.util.*;
// class Queuee{
//     public static void main(String args[]){

//         Queue<Integer> q = new PriorityQueue<>();

//         q.add(2);
//         q.add(1);
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         q.add(6);

//         System.out.println("Add: "+ q);

//         q.remove(5);
//         System.out.println("Remove: "+  q);

//         q.offer(10);
//         System.out.println("Offer: "+ q);

//         q.poll();
//         System.out.println("Poll: "+ q);
//     }
// }


//---------------------- Deque in Java --------------------->
//  A deque (double-ended queue) is a linear collection that supports element insertion and removal at both ends. 
//  It can be used as a stack (LIFO) or a queue (FIFO). 
// The Deque interface is a part of the java.util package and is implemented by classes such as ArrayDeque and LinkedList.

// import java.util.*;
// class Queuee{
//     public static void main(String args[]){

//         Deque<Integer> dq = new ArrayDeque<>();

//         dq.add(10);
//         dq.add(2);
//         dq.add(3);
//         dq.add(4);
//         dq.add(5);

//         System.out.println("Add: "+ dq);

//         dq.removeFirst();
//         System.out.println("Remove First: "+  dq);

//         dq.removeLast();
//         System.out.println("Remove Last: "+  dq);

//         dq.offerFirst(10);
//         System.out.println("Offer First: "+  dq);

//         dq.offerLast(20);
//         System.out.println("Offer Last: "+  dq);

//     }
// }


//---------------------- ArrayDeque in Java --------------------->
//  ArrayDeque is a resizable array implementation of the Deque interface.
//  It provides constant time performance for the basic operations (add, remove, and peek) 
//                            and is faster than LinkedList when used as a queue or stack.
//  It is not thread-safe and does not support concurrent access by multiple threads.
//  It is a part of the java.util package and is implemented using a dynamic array.
//  It can be used as a stack (LIFO) or a queue (FIFO).
// The size of the ArrayDeque is not fixed and can grow or shrink dynamically as elements are added or removed.

// import java.util.*;
// class Queuee{
//     public static void main(String args[]){

//         Deque<Integer> dq = new ArrayDeque<>();
//  System.out.println("ArrayDeque");

//         dq.add(10);
//         dq.add(2);
//         dq.add(3);
//         dq.add(4);
//         dq.add(5);

//         System.out.println("Add: "+ dq);

//         dq.removeFirst();
//         System.out.println("Remove First: "+  dq);

//         dq.removeLast();
//         System.out.println("Remove Last: "+  dq);

//         dq.offerFirst(10);
//         System.out.println("Offer First: "+  dq);

//         dq.offerLast(20);
//         System.out.println("Offer Last: "+  dq);

//     }
// }


// ---------------------- LinkedList in Java --------------------->
//  LinkedList is a doubly linked list implementation of the List and Deque interfaces.
//  It provides constant time performance for the basic operations (add, remove, and peek)
//  and is faster than ArrayList when used as a queue or stack.

// import java.util.*;
// class Queuee{
//     public static void main(String args[]){

//         Queue<Integer> ll = new LinkedList<>();

//         ll.add(10);
//         ll.add(2);
//         ll.add(3);
//         ll.add(4);
//         ll.add(5);
//         System.out.println("Add: "+ ll);
       
//         ll.remove();
//         System.out.println("Remove: "+ ll);
        
//         ll.poll();
//         System.out.println("Poll: "+ ll);
        
//         ll.offer(20);
//         System.out.println("Offer: "+ ll);
//         System.out.println("Peek: "+ ll.peek());
//         System.out.println("Element: "+ ll.element());
//         System.out.println("Size: "+ ll.size());
//         System.out.println("isEmpty: "+ ll.isEmpty());

//     }
// }