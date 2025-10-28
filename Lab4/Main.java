import java.util.*;
public class Main {
    public static void printArray(Object[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        URLinkedList<Integer> list = new URLinkedList<>();

        // 1. add(E e)
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.print("1 add(E): "); 
        printArray(list.toArray());

        // 2. add(int index, E element)
        list.add(1, 15);
        System.out.print("2 add(index,E): "); 
        printArray(list.toArray());

        // 3. addAll(Collection<? extends E> c)
        List<Integer> extra = new ArrayList<>();
        extra.add(40); 
        extra.add(50); 
        extra.add(60);
        list.addAll(extra);
        System.out.print("3 addAll(c): "); 
        printArray(list.toArray());

        // 4. addAll(int index, Collection<? extends E> c)
        List<Integer> more = new ArrayList<>();
        more.add(70); 
        more.add(80);
        list.addAll(2, more);
        // list.addAll(100, more); corner cases, uncomment to check
        System.out.print("4 addAll(index,c): "); 
        printArray(list.toArray());

        // 5. clear()
        URList<Integer> temp = new URLinkedList<>();
        temp.add(1); temp.add(2);
        temp.clear();
        System.out.println("5 clear(): isEmpty=" + temp.isEmpty());

        // 6. contains(Object o)
        System.out.println("6 contains(20): " + list.contains(20));
        // System.out.println("6 contains(null): " + list.contains(null)); corner cases: uncomment to check

        // 7. containsAll(Collection<?> c)
        List<Integer> subset = new ArrayList<>();
        subset.add(40); subset.add(50);
        System.out.println("7 containsAll([40,50]): " + list.containsAll(subset));

        // 8. equals(Object o)
        URList<Integer> list2 = new URLinkedList<>();
        list2.add(10); list2.add(15); list2.add(70); list2.add(80);
        list2.add(20); list2.add(30); list2.add(40); list2.add(50); list2.add(60);
        System.out.println("8 equals: " + list.equals(list2));

        // 9. get(int index)
        // System.out.println("9 get(100): " + list.get(100)); corner cases: uncomment to check
        System.out.println("9 get(2): " + list.get(2));

        // 10. indexOf(Object o)
        System.out.println("10 indexOf(30): " + list.indexOf(30));

        // 11. isEmpty()
        System.out.println("11 isEmpty (list): " + list.isEmpty());

        // 12. iterator()
        System.out.print("12 iterator(): ");
        for (Integer n : list) {
            System.out.print(n + " ");
        }
        System.out.println();

        // 13. remove(int index)
        list.remove(2);
        System.out.print("13 remove(index=2): "); printArray(list.toArray());

        // 14. remove(Object o)
        list.remove(Integer.valueOf(50));
        System.out.print("14 remove(Object=50): "); printArray(list.toArray());

        // 15. removeAll(Collection<?> c)
        List<Integer> toRemove = new ArrayList<>();
        toRemove.add(40); toRemove.add(60);
        list.removeAll(toRemove);
        System.out.print("15 removeAll([40,60]): "); printArray(list.toArray());

        // 16. set(int index, E element)
        list.set(0, 99);
        System.out.print("16 set(index=0,99): "); printArray(list.toArray());

        // 17. size()
        System.out.println("17 size(): " + list.size());

        // 18. subList(int fromIndex, int toIndex)
        URList<Integer> sub = list.subList(0, 2);
        System.out.print("18 subList(0,2): "); printArray(sub.toArray());

        // 19. toArray()
        Object[] arr = list.toArray();
        System.out.print("19 toArray(): "); printArray(arr);


        // 20. addFirst(E e)
        list.addFirst(1);
        System.out.print("20 addFirst(E e) "); printArray(list.toArray());

        // 21. addLast(E e)
        list.addLast(11);
        System.out.print("21 addLast(E e) "); printArray(list.toArray());

        // 22. peekFirst()
        System.out.print("22 peekFirst() "); System.out.println(list.peekFirst());

        // 23. peekLast()
        System.out.print("23 peekLast() "); System.out.println(list.peekLast());

        // 24. pollFirst()
        System.out.print("24 pollFirst() "); System.out.println(list.pollFirst()); printArray(list.toArray());

        // 25. pollLast()
        System.out.print("25 pollLast() "); System.out.println(list.pollLast()); printArray(list.toArray());

        URArrayList<Integer> l = new URArrayList<>();

        // 1. add(E e)
        l.add(10);
        l.add(20);
        l.add(30);
        System.out.print("1 add(E): "); 
        printArray(l.toArray());

        // 2. add(int index, E element)
        l.add(1, 15);
        System.out.print("2 add(index,E): "); 
        printArray(l.toArray());

        // 3. addAll(Collection<? extends E> c)
        List<Integer> ext = new ArrayList<>();
        ext.add(40); 
        ext.add(50); 
        ext.add(60);
        l.addAll(ext);
        System.out.print("3 addAll(c): "); 
        printArray(l.toArray());

        // 4. addAll(int index, Collection<? extends E> c)
        List<Integer> mor = new ArrayList<>();
        mor.add(70); 
        mor.add(80);
        l.addAll(2, mor);
        System.out.print("4 addAll(index,c): "); 
        printArray(l.toArray());

        // 5. clear()
        URList<Integer> tmp = new URArrayList<>();
        tmp.add(1); 
        tmp.add(2);
        tmp.clear();
        System.out.println("5 clear(): isEmpty=" + tmp.isEmpty());

        // 6. contains(Object o)
        System.out.println("6 contains(20): " + l.contains(20));

        // 7. containsAll(Collection<?> c)
        List<Integer> subs = new ArrayList<>();
        subs.add(40); 
        subs.add(50);
        System.out.println("7 containsAll([40,50]): " + l.containsAll(subs));

        // 8. equals(Object o)
        URArrayList<Integer> l2 = new URArrayList<>();
        l2.add(10); l2.add(15); l2.add(70); l2.add(80);
        l2.add(20); l2.add(30); l2.add(40); l2.add(50); l2.add(60);
        System.out.println("8 equals: " + l.equals(l2));

        // 9. get(int index)
        System.out.println("9 get(2): " + l.get(2));

        // 10. indexOf(Object o)
        System.out.println("10 indexOf(30): " + l.indexOf(30));

        // 11. isEmpty()
        System.out.println("11 isEmpty (l): " + l.isEmpty());

        // 12. iterator()
        System.out.print("12 iterator(): ");
        for (Integer n : l) {
            System.out.print(n + " ");
        }
        System.out.println();

        // 13. remove(int index)
        l.remove(2);
        System.out.print("13 remove(index=2): "); printArray(l.toArray());

        // 14. remove(Object o)
        l.remove(Integer.valueOf(50));
        System.out.print("14 remove(Object=50): "); printArray(l.toArray());

        // 15. removeAll(Collection<?> c)
        List<Integer> toRem = new ArrayList<>();
        toRem.add(40); toRem.add(60);
        l.removeAll(toRemove);
        System.out.print("15 removeAll([40,60]): "); printArray(l.toArray());

        // 16. set(int index, E element)
        l.set(0, 99);
        System.out.print("16 set(index=0,99): "); printArray(l.toArray());

        // 17. size()
        System.out.println("17 size(): " + l.size());

        // 18. subList(int fromIndex, int toIndex)
        URList<Integer> subb = l.subList(0, 2);
        System.out.print("18 subList(0,2): "); printArray(subb.toArray());

        // 19. toArray()
        Object[] ar = l.toArray();
        System.out.print("19 toArray(): "); printArray(ar);

        // 20. ensureCapacity(minCapacity) and getCapacity()
        l.ensureCapacity(30);
        System.out.print("20. ensureCapacity(minCapacity) and getCapacity(): " + l.getCapacity());
    }
}
