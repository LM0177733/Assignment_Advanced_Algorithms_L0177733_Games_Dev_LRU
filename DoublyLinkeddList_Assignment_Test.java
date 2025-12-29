import java.util.HashMap;
import java.util.Scanner;

public class DoublyLinkeddList_Assignment_Test {
 public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);  
      DoublyLinkeddList_Assignment Dll = new DoublyLinkeddList_Assignment();
      
        HashMap<node,Hash_Map_1> h = new HashMap<>();
      
        h.put(Dll.head, new Hash_Map_1());
        Hash_Map_1 h1 = h.get(Dll.head);
         if (h1.size>h1.capacity) {
            Dll.deleteAtEnd();
        }
     
        h1.insertNode(1, 1);
        h1.insertNode(2, 2);
        h1.insertNode(3, 3);
        h1.insertNode(4, 4);
        h1.insertNode(5, 5); 
        h1.insertNode(6, 6);
        h1.insertNode(7, 7);
        h1.insertNode(8, 8);
        h1.insertNode(9, 9);
        h1.insertNode(10, 10);
        h1.insertNode(11, 11);
        h1.insertNode(12, 12);
        h1.insertNode(13, 13);
        h1.insertNode(14, 14);
        h1.insertNode(15, 15);
        h1.insertNode(16, 16);
        h1.insertNode(17, 17);
        h1.insertNode(18, 18);
        h1.insertNode(19, 19);
        h1.insertNode(20, 20);
          
    h1.display();          
        System.out.println(h1.deleteNode(2));
        System.out.println(h1.Search(2));
        System.out.println("Search Key:");
        int findKey = scanner.nextInt();
          System.out.println(h1.Search(findKey));
           scanner.close();
         Dll.head=Dll.tail;
            System.out.println(Dll.tail.data);
        System.out.println("Do you want to delete Key:");
        boolean wantToDelete = scanner.nextBoolean();
        if (wantToDelete) {
        System.out.println("Enter Key to delete:");
             int findKeyDelete = scanner.nextInt();
                System.out.println(h1.deleteNode(findKeyDelete));
        }
        scanner.close();
    

              /*Dll.insertAtEnd(1);
     Dll.insertAtEnd(2);
      Dll.insertAtEnd(3);
       Dll.insertAtEnd(4);
        Dll.insertAtEnd(5);
     System.out.println("After insertion at tail: ");
     Dll.display(Dll.head);
     System.out.println("After insertion at head: ");
     Dll.insertAtBegining(0);
     Dll.display(Dll.head);

     Dll.insertAtPosition(6, 2);
     System.out.println("After insertion at 2nd position: ");
Dll.display(Dll.head);

     
     Dll.deleteAtBeginning();
     System.out.println("After deletion at the beginning: ");
Dll.display(Dll.head);

     Dll.deleteAtEnd();
     System.out.println("After deletion at the end: ");
Dll.display(Dll.head);

     Dll.DeletAtSpecificPosition(2);
     System.out.println("After deletion at 2nd position: ");
Dll.display(Dll.head);
    /* */}
}