class Node{
    int key;
    int val;
    Node prev;
    Node next;
    Node(int key, int val){
        this.val=val;
        this.key=key;
        prev=null;
        next=null;
    }   
    Node(){
        prev=null;
        next=null;
    }
}