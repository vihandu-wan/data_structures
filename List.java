class List{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    private Node head;
    private int size;

    public List(){
        head=null;
        size=0;
    }


    public int getSize(){
        return size;
    }

    public void insert(int index,int value){
        Node newNode=new Node(value);

        if(index==0){
            newNode.next=head;
            head=newNode;
        }else{
            Node current=head;

            for(int i=0; i<index-1;i++){
                current=current.next;
            }
            newNode.next=current.next;
            current.next=newNode;
        }
        size++;
    }

    public void insertHead(int value){
        insert(0,value);
    }

    public void insertEnd(int value){
        insert(size,value);
    }

    public int getElement(int index){
        if(index>size || index<0){
            System.out.println("Invalid Index!");
            return -1;
        }
        
        Node current=head;

        for(int i=0; i<index;i++){
            current=current.next;
        }
        
        return current.data;
    }

    public void deleteValue(int value){
        Node current=head;

        for(int i=0; i<size;i++){
            if(current.data==value){
                current=current.next;
                System.out.println("Successfully Deleted!");
                size--;
                return;
            }
            current=current.next;
        }
        System.out.println("Value not found!");
    }


    public int searchValue(int index){
        Node current=head;
        if(index>size || index<0){
            System.out.println("Invalid Index!");
        }else{
            for(int i=0; i<size;i++){
                if(i==index){
                    return current.data;
                }
                current=current.next;
            }
        }
        return -1;  

    }


    public void print(){
        Node current=head;
        System.out.print("[");
        for(int i=0;i<size;i++){
            System.out.print(current.data+", ");
            current=current.next;
        }
        System.out.println("\b\b]");
    }


    public static void main(String args[]){
        List list=new List();

        list.insertHead(10);
        list.insert(1,20);
        list.insertEnd(100);
        list.print();

        list.getElement(1);
        list.deleteValue(20);
        list.print();

        list.searchValue(1);

        list.print();
    }
}