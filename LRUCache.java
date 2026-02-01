import java.util.*;
class LRUCache {
    Node head,tail;
    int capacity,size;
    Map<Integer,Node> map;
    LRUCache(int capacity) {
        this.capacity=capacity;
        size=0;
        map=new HashMap<>();
        head=new Node();
        tail=new Node();
        head.next=tail;
        tail.prev=head;
    }
    int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node node=map.get(key);
        //remove and move front
        remove(node);
        moveFront(node);
        return node.val;
    }
    void put(int key,int val){
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=val; //update value
            //remove and move to front
            remove(node);
            moveFront(node);
            return;
        }
        if(size==capacity){
            //remove last node
            Node last=tail.prev;
            Node temp=last.prev;
            temp.next=tail;
            tail.prev=temp;
            map.remove(last.key);   //we keep key,value in node to remove it from the map based on the key when capacity is full
            size--;
        }
        //insert new node at front
        Node newNode=new Node(key,val);
        moveFront(newNode);
        map.put(key,newNode);
        size++;
    }
    void remove(Node node){
        Node temp=node.prev;
        temp.next=node.next;
        node.next.prev=temp;
    }
    void moveFront(Node node){
        Node first=head.next;
        head.next=node;
        node.prev=head;
        node.next=first;
        first.prev=node;
    }
}