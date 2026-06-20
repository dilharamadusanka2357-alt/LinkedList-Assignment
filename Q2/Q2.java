public class Q2{
	
	class Node{
		
		int data;
		Node next;
		Node prev;
		
		public Node(int data){
			this.data = data;
			this.next = null;
			this.prev = null;
		}
	}
	
	public Node head = null;
	public Node tail = null;
	
	//Q1: insert the 8 elements font method
	public void insertAtFont(int data){
		Node newNode = new Node(data);
		
		if(head == null){
			head = newNode;
			tail = newNode;
			return;
		}else{
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}
	}
	//Q3: insert the 5 elements Last method
		public void insertAtLast(int data){
		Node newNode = new Node(data);
		
		if(head == null){
			head = newNode;
			tail = newNode;
			return;
		}else{
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
		}
	}
	//Q5: Insert 35 at position 4 & Insert 55 at position 
	public void insertAtPosition(int data,int position){
		Node newNode = new Node(data);
		
		if(position < 1){
			System.out.println("Invalid Position!");
			return;
		}
		
		Node current = head;
		
		for(int i = 1; i < position -1  && current!= null; i++){
			current = current.next;
		}
		if(current == null){
			System.out.println("position out of bound!");
			return;
		}
		newNode.next = current.next;
        newNode.prev = current;
		
		if(current.next != null){
			current.next.prev = newNode;
		}
	    current.next = newNode;		
	}
	
	//Q7: Delete at font method
	public void deleteAtFont(){
				
		if(head == null){
			System.out.println("Invalid Position!");
		}
		
       head = head.next;
	   head.prev = null;
	}
	//Q9: Delete at last method
	public void deleteAtLast(){
		
		if(head == null){
			System.out.println("Invalid Position!");
		}
		
		Node current = head;
		
		while(current.next.next != null){
			current = current.next;
		}
		
		current.next = null;
		tail = current;
		
	}
	public void display(){
		Node current = head;
		
		while(current != null){
			System.out.print(current.data + "<->");
			current = current.next;
		}
		System.out.println("null");
	}
	public static void main(String[] args){
		
		Q2 list = new Q2();
		
		//Q1: insert the 8 elements font 
		list.insertAtFont(10);
		list.insertAtFont(20);
		list.insertAtFont(30);
		list.insertAtFont(40);
		list.insertAtFont(50);
		list.insertAtFont(60);
		list.insertAtFont(70);
		list.insertAtFont(80);

        //Q2: Insert 8 elements (10, 20, 30, 40, 50, 60, 70, 80) 
		System.out.println("Q2: Display the linked list after insert 8 elements at font");
		list.display();
		System.out.println();
		
		
		//Q3: insert the 5 elements Last method
		list.insertAtLast(90);
		list.insertAtLast(100);
		list.insertAtLast(110);
		list.insertAtLast(120);
		list.insertAtLast(130);
		
		//Q4:  Display the linked list 
		System.out.println("Q4: Display the linked list after insert 5 elements at last");
		list.display();
		System.out.println();
		
		//Q5: Insert 35 at position 4 & Insert 55 at position 8
		list.insertAtPosition(35,4);
		list.insertAtPosition(55,8);
		
		//Q6: Display the linked list
		System.out.println("Q6: Insert 35 at position 4 & Insert 55 at position 8 after display");
		list.display();
		System.out.println();
		
		//Q7: delete first two elements
		list.deleteAtFont();
		list.deleteAtFont();
		
		//Q8: Display the linked list
		System.out.println("Q8: Delete first two elements after print!");
		list.display();
		System.out.println();
		
		//Q9: delete last two elements
		list.deleteAtLast();
		list.deleteAtLast();
		
		//Q10: Delete last two elements after print
		System.out.println("Q10: Delete last two elements after print!");
		list.display();
	}
}