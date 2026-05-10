// node class - remove node from linked list example from lecture
public class node {
	int value;
	node next;

	node (int v) {
		value = v;
		next = null;
	}
}

//list class
public class list {
	node head;
	
	public list() {
		head = null;
	}

	public void insert (node n) {
		n.next = head;
		head = n;
	}

	public void display () {
		node temp = head;
	
		while (temp != null) {
			System.out.println(temp.value);
			temp = temp.next;
		}
	}

	public void remove (int v) {
		if (head == null) return;
		else {
			node t1 = head;
			node t2 = t1.next;
			
			while (t2 != null) {
				if (t2.value == v) { 	//remove node
					t2 = t2.next;
					t1.next = t2;
				}
				else { 			//keep node
					t1 = t2;
					t2 = t1.next;
				{
			}
			//examines first node
			if (head.value == v) {		//remove node
				head = head.next;
			}
			//else do nothing
		}
	}
}
