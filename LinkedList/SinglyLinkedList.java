class LL{
    Node head;//head na node antha declare 

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

//Insert at first

public void insertatfirst(int data){
    Node newnode = new Node(data);//object creation
    if(head == null){
        head = newnode;
        return;
    }
   newnode.next = head;
    head = newnode;
}

// public void insertatend(int data)
// {
//     Node newnode = new Node(data);
//     if(head == null)
//     {
//         head = newnode;
//         return;
//     }
//     Node currnode = head;
//     while (currnode.next != null)
//     {
//         currnode = currnode.next ;

//     }
//     currnode.next = newnode;


// }


//printlist
public void printlist(){
    if(head == null){
        System.out.println("List is empty");
        return;
    }
    Node currnode = head;
    while(currnode != null){
        System.out.print(currnode.data + "->");
        currnode = currnode.next;
    }
    
    System.out.println("Null");
}

public static void main(String[] args){
    LL list = new LL();
   // list.insertatfirst(25);
    //list.insertatfirst(54);
    list.printlist();

   
    //list.insertatend(400);
     //list.printlist();
    
    

    

    
}
}