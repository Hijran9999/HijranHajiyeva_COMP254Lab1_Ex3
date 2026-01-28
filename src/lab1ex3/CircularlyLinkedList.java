package lab1ex3;// Hiji Hajiyeva
//COMP254 Lab1 Exercise 3
//Circularly linked list with clone method
public class CircularlyLinkedList<E> {

 // Node class for circularly linked list
 static class Node<E> {
     E data;
     Node<E> next;

     Node(E data) { this.data = data; }
 }

 private Node<E> tail; // points to the last node
 private int size = 0; // number of elements

 // Add element at the end
 public Node<E> addLast(E data) {
     Node<E> newNode = new Node<>(data);
     if (tail == null) { // empty list
         tail = newNode;
         tail.next = tail; // circular link
     } else {
         newNode.next = tail.next; // head
         tail.next = newNode;
         tail = newNode; // update tail
     }
     size++;
     return newNode; // return reference (optional)
 }

 // Clone the list (deep copy) maintaining circular structure
 public CircularlyLinkedList<E> clone() {
     CircularlyLinkedList<E> copy = new CircularlyLinkedList<>();
     if (tail == null) return copy; // empty list

     Node<E> current = tail.next; // start at head
     do {
         copy.addLast(current.data); // copy data
         current = current.next;
     } while (current != tail.next);

     return copy;
 }

 // Print all elements (once around the circle)
 public void print() {
     if (tail == null) return;
     Node<E> curr = tail.next; // head
     do {
         System.out.print(curr.data + " ");
         curr = curr.next;
     } while (curr != tail.next);
     System.out.println();
 }

 // Main method to test clone
 public static void main(String[] args) {
     CircularlyLinkedList<Integer> c = new CircularlyLinkedList<>();
     c.addLast(1);
     c.addLast(2);
     c.addLast(3);

     System.out.print("Original list: ");
     c.print(); // 1 2 3

     CircularlyLinkedList<Integer> copy = c.clone();
     System.out.print("Cloned list: ");
     copy.print(); // 1 2 3
 }
}