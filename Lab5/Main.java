// Le Hong Phuc
// Favourite football team: Barca
public class Main{
    public static void main(String[] args) {
        LinearProbing<Integer, Integer> mp = new LinearProbing<>(11);
        // Put
        mp.put(1,1);
        mp.put(2,2);
        mp.put(3,3);
        mp.put(5,5);
        mp.put(6,6);
        mp.put(7,7);
        mp.put(9,9);
        mp.put(10,10);
        mp.put(12,12);
        mp.put(14,14);
        // Get
        System.out.println("key 1: " + mp.get(1));
        System.out.println("key 2: " + mp.get(2));
        System.out.println("key 3: " + mp.get(3));
        System.out.println("key 5: " + mp.get(5));
        System.out.println("key 6: " + mp.get(6));
        System.out.println("key 7: " + mp.get(7));
        System.out.println("key 9: " + mp.get(9));
        System.out.println("key 10: " + mp.get(10));
        System.out.println("key 12: " + mp.get(12));
        System.out.println("key 14: " + mp.get(14));
        System.out.println("key 51: " + mp.get(51));
        //Delete
        mp.delete(7);
        mp.delete(5);
        mp.put(13,13);
        mp.put(2,20);
        mp.delete(4);
        //Size
        System.out.println("size of mp: "+mp.size());
        //isEmpty
        System.out.println("mp is empty? " + mp.isEmpty());
        //contains
        System.out.println("mp contains 23? " + mp.contains(23));
        System.out.println("mp contains 11? " + mp.contains(11));
        System.out.println("mp contains 14? " + mp.contains(14));
        System.out.println("mp contains 5? " + mp.contains(5));
        System.out.println("mp contains 13? " + mp.contains(13));
        //Iterable
        for(Integer x:mp.keys()){
            System.out.print(x + " ");
        }
        System.out.println();
        // collision
        System.out.println(mp.collisions);
        // inserts
        System.out.println(mp.inserts);
    }
}