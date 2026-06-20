public class Q1{
	
	class Node{
		int data;
		Node next;
		
		public Node(int data){
			this.data = data;
			this.next = null;
		}
	}	
	public  Node head;
    public  Node tail;
	
    //Q1:Insert 8 method in Font
    public void insertAtFont(int data){
		
		Node newNode = new Node(data);
		
		if(head == null){
			head = newNode;
			tail = newNode;
		}else{
			newNode.next = head;
			head = newNode;
		}
	}	
	
	//Q3:Insert 5 elements (90, 100, 110, 120, 130) at the end (last) 
	public void insertAtLast(int data){
		
		Node newNode = new Node(data);
		
		if(head == null){
			head = newNode;
			tail = newNode;
		}else{
			tail.next = newNode;
			tail = newNode;
		}
		
	}
	 
    //Q5 insertat position at method Insert 35 at position 3 & Insert 55 at position 5
	public void insertAtPosition(int data,int position){
		
		Node newNode = new Node(data);
		
		if(head == null){
			System.out.println("List is Empty!");
			return;
		}
		
		Node current = head;
		
		for(int i = 1; i < position - 1 && current != null; i++){
			current = current.next;
		}
		
		if(current == null){
			System.out.println("Position is out of bound!");
		}
		
		newNode.next = current.next;
		current.next = newNode;
		
	}
	//Q7: Delete the two first elements method
	public void deleteAtFirst(){
		
		if(head == null){
			System.out.println("List is Empty!");
		}
		
		Node current = head;
		head = head.next;
		
		if(head.next == null){
			tail = null;
		}
	}
	//Q9: Delete the last two elements method
	public void deleteAtLast(){
		if(head == null){
			System.out.println("List is Empty!");
			return;
		}
		
		Node current = head;
		
		while(current.next.next != null){
			current = current.next;
		}
		
		current.next = null;
		current = tail;
		
	}
	//Display the linked list method
	public void display(){
		
		Node current = head;
		
		while(current != null){
			System.out.print(current.data + "->");
			current = current.next;
		}
		System.out.println("null");
	}
	public static void main(String[] args){
		Q1 list = new Q1();
		
		//Q1:Insert 8 elements (10, 20, 30, 40, 50, 60, 70, 80) at the beginning
		list.insertAtFont(10);
		list.insertAtFont(20);
		list.insertAtFont(30);
		list.insertAtFont(40);
		list.insertAtFont(50);
		list.insertAtFont(60);
		list.insertAtFont(70);
		list.insertAtFont(80);
		
		//Q2:Display the linked list
		System.out.println("Q2: Display Linked list !");
		list.display();
		System.out.println();
	    
		list.insertAtLast(90);
		list.insertAtLast(100);
		list.insertAtLast(110);
		list.insertAtLast(120);
		list.insertAtLast(130);
		
		//Q4:Display the linked list
		System.out.println("Q4: Display Linked list after insert new Nodes at Last !");
		list.display();
		System.out.println();
	
	    //Q5: Insert 35 at position 3 
	    list.insertAtPosition(35,3);;
		
		//Q5: Insert 55 at position 5
		list.insertAtPosition(55,5);
		
		//Q6: Display the linked list. 
		System.out.println("Q6: Display the Linked list after insert (Insert 35 at position 3 & Insert 55 at position 5) !");
		list.display();
		System.out.println();
		
		//Q7: Delete the two first elements
		list.deleteAtFirst();
		list.deleteAtFirst();
		
		//Q8: Display the linked list 
		System.out.println("Q8: Display the Linked list after delete first two elements !");
		list.display();
		System.out.println();
		
		//Q9: Delete the last two elements
		list.deleteAtLast();
		list.deleteAtLast();
		
		//Q10: Display the final linked list
		System.out.println("Q10: Display the Linked list after delete Last two elements !");
		list.display();
		
	}
}