
// --------------------Collections Framework in Java--------------------->
//  The Collections Framework is a set of classes and interfaces that are used to store and manipulate a group of objects.
//  It is a part of the java.util package and is implemented using a dynamic array.
//  It is used to store a collection of objects that can be accessed using an index.

// Iterable<E>
//    └── Collection<E>
//           ├── List<E>   ──▶ ArrayList, LinkedList, Vector (Stack)
//           ├── Set<E>    ──▶ HashSet, LinkedHashSet, TreeSet (via SortedSet / NavigableSet)
//           └── Queue<E>  ──▶ PriorityQueue, ArrayDeque (via Deque), LinkedList

// Map<K, V> (Separate Hierarchy)
//    ├── HashMap ──▶ LinkedHashMap
//    ├── TreeMap (via SortedMap / NavigableMap)
//    ├── Hashtable (Legacy)
//    └── ConcurrentHashMap (java.util.concurrent)

// -------------------ArrayList in Java--------------------->

//  ArrayList is a resizable array that is used to store a collection of elements.
//  It is a part of the java.util package and is implemented using a dynamic array.
//  It is similar to an array, but it can grow and shrink in size as needed.
//  It is used to store a collection of elements that can be accessed using an index.


// import java.util.ArrayList;
// import java.util.Collections;

// public class Hello {

// 	public static void main(String[] args) {

// 				ArrayList <Integer> Ar = new ArrayList<>();
				
// 				// Add new list
// 				Ar.add(1);
// 				Ar.add(2);
// 				Ar.add(3);
				
// 				System.out.println(Ar);
				
// 				Ar.add(4);
				
// 				System.out.println(Ar);
				
// 				// Add in between 
// 				Ar.add(3,60);
// 				System.out.println(Ar);
				
// 				// get element
// 				int element = Ar.get(2);
// 				System.out.println(element);
				
// 				// Set a array (Update)
				
// 				Ar.set(1, 0);
// 				System.out.println(Ar);
				
// 				// Delete Element (remove)
				
// 				Ar.remove(Ar);
// 				System.out.println(Ar);
				
// 				// Know the size
// 				int size = Ar.size();
// 				System.out.println(size);
				
// 				// loops in Array
				
// 				for(int i =0; i<Ar.size(); i++) {
// 					System.out.print(Ar.get(i) + " ");
// 				}
// 				System.out.println(" ");
				

// 				Collections.sort(Ar);
				
// 				System.out.println(Ar);
			
// 	}

// }


// -------------------LinkedList in Java--------------------->

//  LinkedList is a linear data structure that is used to store a collection of elements.
//  It is a part of the java.util package and is implemented using a doubly linked list.
//  It is similar to an array, but it can grow and shrink in size as needed

// class Hello{
//     Node head;
//     private int size;

//     Hello(){
//         this.size = 0;
//     }

//     class Node{

//     String data;
//     Node next;

//     Node(String data){
//         this.data = data;
//         this.next = null;
//         size++;
//     }
// }

// // add(Insertion) Types -- addfirst and addlast 

// // addfirst--

//     public void addFirst(String data){
   
//     Node newNode = new Node(data);
//     if(head == null){
//         head = newNode;
//         return;
//     }

//     newNode.next = head;
//     head = newNode;
//     }

// // addlast --
   
//     public void addLast(String data){
//        Node newNode = new Node(data);
//         if(head == null){
//             head =newNode;
//             return;
//         }

//         Node currentNode = head;
//         while(currentNode.next != null){
//             currentNode = currentNode.next;
//         }

//         currentNode.next = newNode;
//     }

//     // print

//     public void printList(){
//         if(head ==null){
//             System.out.println("List is empty");
//             return;
//         }
//         Node currentNode = head;
//         while(currentNode != null){
//             System.out.print(currentNode.data + " -> ");
//             currentNode = currentNode.next;
//         }
//         System.out.println("NULL");
//     }

//     // Delete Types -->  DeleteFirst and DeleteLast

//     //  DeleteFirst -->

//     public void deleteFirst(){
//         if(head == null){
//             System.out.println("List is empty");
//             return;
//         }
//         size--;
//         head = head.next;
//     }

//     //DeleteLast -->

//     public void deleteLast(){
//         if(head ==null){
//             System.out.println("List is empty");
//             return;
//         }

//         size--;
//         if(head.next  == null){
//             head = null;
//             return;
//         }

//         Node secondLast = head;
//         Node lastNode = head.next;
//         while(lastNode.next != null){
//             lastNode = lastNode.next;
//             secondLast = secondLast.next;
//         }
//         secondLast.next = null;

//     }

//      public int  getSize(){
//         return size;
//         }
    

//     public static void main(String args[]){

//         Hello hi = new Hello();
//         hi.addFirst("Vijay");
//         hi.addFirst("Shreyash");
//         hi.printList();

//         hi.addLast("Borkar");
//         hi.printList();

//         hi.addFirst("Fullname is: ");
//         hi.printList();

//         hi.deleteFirst();
//         hi.printList();

//         hi.deleteLast();
//         hi.printList();

//         System.out.println(hi.getSize());
//     }
// }


//  By using Collection Framework---->

// import java.util.*;
// class Hello{
//     public static void main(String args[]){
//         LinkedList <String> she = new LinkedList <String>();

//         // addFirst and addLast--->
//         she.addFirst("Shreyash");
//         she.addLast("Borkar");

//         System.out.println(she);

//         // Print size-->
//         she.size();
//         System.out.println(she);

//         //RemoveFirst and removeLast ---->

//         she.removeFirst();
//         System.out.println(she);

//         she.removeLast();
//         System.out.println(she);

//     }
// }




// -------------------Vector in Java--------------------->

//  Vector is a resizable array that is used to store a collection of elements.
//  It is a part of the java.util package and is implemented using a dynamic array.
//  It is similar to an array, but it can grow and shrink in size as needed.
//  It is used to store a collection of elements that can be accessed using an index.


// import java.util.*;

// class Hello{
//     public static void main(String args[]){

//         Vector<String> vc = new Vector<>();

//         //Insertion (Add)
//         vc.add("Shreyash");
//         vc.add(0, "Fullname");
//         System.out.println(vc);

//         //  size and Capacity

//         System.out.println("Size is : " + vc.size() + "|  Capacity is : " + vc.capacity());
      

//         // Updation 

//         vc.set(0, "Full name is : ");
//         System.out.println("Updation: " + vc);

//         //Remove

//         vc.remove("Shreyash");
//         System.out.println("Remove : "  + vc);

//         //Iterator through the VEctor
//         Iterator<String> voo = vc.iterator();
//         while(voo.hasNext()){
//             System.out.println(" Iterator is : "+ voo.next() + " ");
//         }
//     }
// }


//-------------------Stack in Java--------------------->
//  Stack is a linear data structure that follows the Last In First Out (LIFO) principle.
//  It is a part of the java.util package and is implemented using a dynamic array.
//  It is used to store a collection of elements that can be accessed using an index.
//  The main operations on a stack are push (to add an element) and pop (to remove an element).
//  The stack can be implemented using an array or a linked list.

// import java.util.*;
// class Hello{
//     public static void main(String args[]){

//         Stack<String>  ss = new Stack<>();

//         // Add a  element  (Push)
//         ss.push("Shreyash");
//         ss.push("Vijay");
//         ss.push("Borkar");
//         System.out.println("Push is: "+ ss);

//         // Remove a element (Pop)
//         ss.pop( );
//         System.out.println(ss);

//         ss.peek();

//     }
// }


// Question -> Push at the bottom of a stack --[1 2 3]

// import java.util.Stack;

// public class Hello {

//     public static void pushAtBottom(Stack<Integer> stack, int data) {
//         // Base case: When stack is empty, push the new element (now at the bottom)
//         if (stack.isEmpty()) {
//             stack.push(data);
//             return;
//         }

//         // 1. Hold the current top element in the recursive call frame
//         int top = stack.pop();

//         // 2. Recursively reach the bottom of the stack
//         pushAtBottom(stack, data);

//         // 3. Push the held element back on top as recursion unwinds
//         stack.push(top);
//     }

//     public static void main(String[] args) {
//         Stack<Integer> stack = new Stack<>();
//         stack.push(1); // Bottom
//         stack.push(2);
//         stack.push(3); // Top

//         System.out.println("Before: " + stack); // [1, 2, 3]

//         pushAtBottom(stack, 4);

//         System.out.println("After pushing 4 at bottom: " + stack); // [4, 1, 2, 3]
//     }
// }


// Question -> Reverse a stack using recursion

// import java.util.Stack;

// public class Hello {

//     // Helper: Inserts an element at the bottom of the stack
//     public static void pushAtBottom(Stack<Integer> stack, int data) {
//         if (stack.isEmpty()) {
//             stack.push(data);
//             return;
//         }
//         int top = stack.pop();
//         pushAtBottom(stack, data);
//         stack.push(top);
//     }

//     // Main logic: Reverses the stack recursively
//     public static void reverseStack(Stack<Integer> stack) {
//         // Base case: An empty stack is already reversed
//         if (stack.isEmpty()) {
//             return;
//         }

//         // 1. Pop the top element
//         int top = stack.pop();

//         // 2. Recursively reverse the remaining stack
//         reverseStack(stack);

//         // 3. Push the popped element at the bottom of the reversed stack
//         pushAtBottom(stack, top);
//     }

//     public static void main(String[] args) {
//         Stack<Integer> stack = new Stack<>();
//         stack.push(1); // Bottom
//         stack.push(2);
//         stack.push(3); // Top

//         System.out.println("Original Stack: " + stack); // [1, 2, 3]

//         reverseStack(stack);

//         System.out.println("Reversed Stack: " + stack); // [3, 2, 1]
//     }
// }
