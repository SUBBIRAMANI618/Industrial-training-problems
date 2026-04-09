import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyList {
    Node head, tail;

    SinglyList() {
        head = null;
        tail = null;
    }

    void insertAtEnd(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }

    void insertAtBegin(int val) {
        Node n = new Node(val); 
        n.next = head;
        head = n;
    }
    void insertAtMiddle(int num,int val){
        int mid=(num/2)+1;
        Node n=new Node(val);
        if(mid==1)
        {
            insertAtEnd(val);
            return;
        }
        Node temp=head;
        Node prev=head;
        int count=1;
        while(temp!=null&&mid!=count){
            prev=temp;
            temp=temp.next;
            count++;
        }
        prev.next=n;
        n.next=temp;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyList s = new SinglyList();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int data = sc.nextInt();
            s.insertAtEnd(data);
        }
        s.display();
        System.out.println();
        int x = sc.nextInt();
        
        s.insertAtBegin(x);
        s.display();
        System.out.println();
        int z=sc.nextInt();
        int y = sc.nextInt();
        s.insertAtMiddle(z,y);
        s.display();
    }
}
import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}

public class Main
{
    static Node head=null;
    static void append(int data){
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
        }
        else{
        Node temp = head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;
        }
	}
	static void removeAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        // Only one node
        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.prev.next = null;
    }

    // 🔴 Remove node at middle (by position)
    static void removeAtMiddle(int position) {
        if (head == null || position <= 1) {
            System.out.println("Invalid position");
            return;
        }

        Node temp = head;
        int count = 1;

        while (temp != null && count < position) {
            temp = temp.next;
            count++;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Invalid position");
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

	static void forwardDisplay()
	{
	    Node temp=head;
	    while(temp!=null){
	        System.out.println(temp.data+" ");
	        temp=temp.next;
	    }
	}
	static void backwardDisplay()
	{
	    Node temp=head;
	    while(temp.next!=null){
	        temp=temp.next;
	    }
	    while(temp!=null){
	        System.out.println(temp.data+" ");
	        temp=temp.prev;
	    }
	}
	
    public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of Nodes:");
		int n=sc.nextInt();
		for(int i=0;i<n;i++){
		    int data=sc.nextInt();
		    if(data>0);
		    {
		        append(data);
		    }
		}
		System.out.println("Forward display:");
		forwardDisplay();
		System.out.println("Backward display:");
		backwardDisplay();
	}
	
    }
    import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyList {
    Node head, tail;

    SinglyList() {
        head = null;
        tail = null;
    }

    void insertAtEnd(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }
    void removeAtBegin(){
        if(head!=null){
        if(head.next==null){
            head=null;
            
        }
        else
        {
            head=head.next;
        }
        }
    }
    void removeAtEnd()
    {
        Node temp=head;
        if(head!=null)
        {
            if(head.next==null)
            {
                head=null;
            }
            else{
                while(temp.next.next!=null)
                {
                    temp=temp.next;
                }
                temp.next=null;
            }
        }
    }
  
    
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyList s = new SinglyList();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int data = sc.nextInt();
            s.insertAtEnd(data);
        }
        s.display();
        System.out.println();
        s.removeAtBegin();
        s.display();
        System.out.println();
        s.removeAtEnd();
        s.display();
        
    }
}
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Queue q = new Queue();

        for (int i = 0; i < num; i++) {
            int data = sc.nextInt();
            q.enqueue(data);
        }

        q.display();
        System.out.println();
        
        System.out.println(q.dequeue());
        
        q.display();
        System.out.println();
        
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
    }
}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {
    Node front, rear;

    Queue() {
        this.front = this.rear = null;
    }

    void enqueue(int val) {
        Node n = new Node(val);
        if (rear == null) {
            front = rear = n;
        } else {
            rear.next = n;
            rear = n;
        }
    }

    int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1; 
        }

        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }

    int peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1; 
        }
        return front.data;
    }

    boolean isEmpty() {
        return front == null;
    }

    void display() {
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    Stack s=new Stack();
	    int num=sc.nextInt();
	    for(int i=0;i<num;i++)
	    {
	        int data=sc.nextInt();
	        s.push(data);
	        
	    }
	    s.display();
	    System.out.println();
	     s.peek();
	    s.display();
	    System.out.println();
	    s.pop();
	    s.display();
	    System.out.println();
	   
	}
}class Node{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class Stack{
    Node top;
    Stack(){
        this.top=null;
    }
    void push(int val){
        Node n=new Node(val);
        n.next=top;
        top=n;
    }
    int pop(){
        if(top!=null) {
            int t=top.data;
            top=top.next;
            return t;
        }
        return -1;
    }

int peek(){
    if(top!=null) {
            int t=top.data;
            return t;
        }
        return -1;
}
boolean isEmpty(){
    return top==null;
}
void display() { 
    Node temp=top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
}
}

