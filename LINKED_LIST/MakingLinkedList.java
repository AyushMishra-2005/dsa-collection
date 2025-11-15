
public class MakingLinkedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static class linkedlist{
        Node head = null;
        Node tail = null;

        void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }

        void insertAtHead(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
                tail = temp;
            }else{
                temp.next = head;
                head = temp;
            }
        }

        void setAtEnd(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp; 
                tail = temp;
                
            }
            else{
                tail.next = temp;
                tail = temp;
            }
        }

        void insert(int index , int val){

            Node temp = new Node(val);
            Node temp2 = head;
            int i = 0;
            if(index>size() | index<0){
                System.out.println("Wrong input given.");
            }
            while((temp2 != null) & index>=i){
                if(index == size()){
                    setAtEnd(val);
                    break;
                }
                else if(index == 0){
                    insertAtHead(val);
                } 
                else if(i == index-1){
                    temp.next = temp2.next;
                    temp2.next = temp;
                }
                i++;
                temp2 = temp2.next;
                    
            } 
            
        }

        int size(){
            Node temp = head;
            int count = 0;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        }

        void getElement(int index){
            if(index<=size() & index>=0){
                Node temp = head;
                for(int i = 0; i<index; i++){
                    temp = temp.next;
                }
                System.out.println(temp.data);
            }else{
                System.out.println("Wrong input given.");
            }
            
        }

        void deleteElement(int index){
            Node temp = head;
            if(head == tail){
                head = null;
                tail = null;
            }else if(index == 0){
                head = head.next;
                temp.next = null;
            }else if(index == size()-1){
                for(int i = 0; i<index-1; i++){
                    temp = temp.next;
                }
                tail = temp;
                temp.next = null;
                
            }
            else{
                for(int i = 0; i<index-1; i++){
                    temp = temp.next;
                }
                temp.next = temp.next.next;
                
            }
        }
    }

    public static void main(String[] args) {
        linkedlist l = new linkedlist();
        l.setAtEnd(10);
        l.setAtEnd(12);
        l.setAtEnd(13);
        l.display();
        
        System.out.println("Inserting a value at the head position: ");
        l.insertAtHead(8);
        l.display();


        System.out.println("\nInserting a value.");
        l.insert(2, 123);
        l.display();

        // DELETION OF THE ELEMENT...........
        System.out.println();
        l.getElement(0);
        l.deleteElement(0);
        System.out.println();
        l.display();


        System.out.println();
        System.out.println(l.head.data);
        System.out.println(l.size());
        l.deleteElement(l.size()-1);
        l.display();
        System.out.println();
       System.out.println(l.tail.data);

        
        
    }
}

























// public class MakingLinkedList{
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static class linkedList{
//         Node head = null;
//         Node tail = null;
//         int size = 0;
//         void setAtEnd(int val){
//             Node temp = new Node(val);
//             if(head == null){
//                 head = temp;
//                 tail = temp;
//             }else{
//                 tail.next = temp;
//                 tail = temp;
//             }
//             size++;
//         }

//         void display(){
//             Node temp = head;
//             for(int i = 0; i<size; i++){
//                 System.out.print(temp.data+" ");
//                 temp = temp.next;
//             }
//             System.out.println();
//         }

//         void setAtHead(int val){
//             Node temp = new Node(val);
//             if(head == null){
//                 setAtEnd(val);
//             }else{
//                 temp.next = head;
//                 head = temp;
//             }
//             size++;
//         }

//         void getElement(int index){
//             Node temp = head;
//             for(int i = 0; i<index; i++){
//                 temp = temp.next;
//             }
//             System.out.println(temp.data);
//         }

//         void insert(int index, int val){
//             Node temp = new Node(val);
//             Node tempp = head; 
//             if(index>= size | index<0){
//                 System.out.println("invalid input.");
//             }
//             else if(index == 0){
//                 setAtHead(val);
//             }
//             else if(index == size-1){
//                 setAtEnd(val);
//             }
//             else{
//                 for(int i = 0; i<index-1; i++){
//                     tempp = tempp.next;
//                 }
//                 temp.next = tempp.next;
//                 tempp.next = temp;
//                 size++;
//             }
//         }

//         void deleteElement(int index){
//             Node temp = head;
//             if(index>= size | index<0){
//                 System.out.println("invalid input.");
//                 size++;
//             }
//             else if(index == 0){
//                 head = temp.next;
//                 temp.next = null;
//             }
//             else if(index == size-1){
//                 for(int i = 0; i<index-1; i++){
//                     temp = temp.next;
//                 }
//                 temp.next = null;
//                 tail = temp;
//             }else{
//                 for(int i = 0; i<index-1; i++){
//                     temp = temp.next;
//                 }
//                 temp.next = temp.next.next;
//             }
//             size--;
//         }
//     }

//     public static void main(String[] args) {
//         linkedList l = new linkedList();
//         l.setAtEnd(10);
//         l.setAtEnd(12);
//         l.setAtHead(5);
//         l.setAtEnd(15);
//         l.display();
//         // l.getElement(l.size-1);
//         l.insert(0, 100);
//         l.insert(l.size, 200);
//         l.display();
//         // System.out.println(l.head.data);
//         l.deleteElement(l.size);
//         l.display();
//         System.out.println(l.tail.data);
        
//     }
// }
















