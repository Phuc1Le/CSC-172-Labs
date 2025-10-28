// Le Hong Phuc
// Favourite football team: Barca
public class Main1{
    public static void main(String[] args) {
        LinearProbing<String, Integer> mp = new LinearProbing<>(5);
        // Put
        mp.put("ab",2);
        mp.put("ba",3);
        mp.put("abc",4);
        mp.put("cba",5);
        // Get
        System.out.println("key ab: " + mp.get("ab"));
        System.out.println("key ba: " + mp.get("ba"));
        System.out.println("key abc: " + mp.get("abc"));
        System.out.println("key cba: " + mp.get("cba"));
        //Delete
        mp.delete("ab");
        mp.delete("cba");
        mp.put("c",3);
        mp.delete("ca");
        //Size
        System.out.println("size of mp: "+mp.size());
        //isEmpty
        System.out.println("mp is empty? " + mp.isEmpty());
        //contains
        System.out.println("mp contains ab? " + mp.contains("ab"));
        System.out.println("mp contains ba? " + mp.contains("ba"));
        System.out.println("mp contains c? " + mp.contains("c"));
        System.out.println("mp contains d? " + mp.contains("d"));
        System.out.println("mp contains abc? " + mp.contains("abc"));
        //Iterable
        for(String x:mp.keys()){
            System.out.print(x + " ");
        }
        System.out.println();
        // collision
        System.out.println(mp.collisions);
        // inserts
        System.out.println(mp.inserts);
    }
}