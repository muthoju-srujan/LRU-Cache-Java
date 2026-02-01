import java.util.Scanner;
//LRU Cache Implementation
class Main{
    public static void main(String[] args) {
        System.out.print("Enter capacity of LRU Cache followed by commands (put/get):");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LRUCache lru = new LRUCache(n); // Create LRU Cache of capacity n
        while(true){
            System.out.print("Enter command:");
            String command = sc.next();
            if(command.equals("exit")){
                break;
            }
            if(command.equals("put")){
                System.out.print("Enter key and value to put:");
                int key = sc.nextInt();  //key is used as address
                int value = sc.nextInt(); 
                lru.put(key, value); // Insert key-value pair into the cache
            } else if(command.equals("get")){
                System.out.print("Enter key to get value:");
                int key = sc.nextInt();
                System.out.println(lru.get(key));
            }
        }
        sc.close();
    }
}