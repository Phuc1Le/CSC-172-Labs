/*
Author: Le Hong Phuc (Phillip)
Email: ple6@u.rochester.edu
Student ID: 3303 4935
*/
import java.util.function.Function;
public class lab1{
    // 1
    // public static void printArray(Object[] arr){
    //     for(Object i: arr){
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }

    // 2
    // public static void printArray(Integer[] arr){
    //     for(Integer i: arr){
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }
    // public static void printArray(Double[] arr){
    //     for(Double i: arr){
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }
    // public static void printArray(Character[] arr){
    //     for(Character i: arr){
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }
    // public static void printArray(String[] arr){
    //     for(String i: arr){
    //         System.out.print(i + " ");
    //     }
    //     System.out.println();
    // }

    // 3
    public static<T> void printArray(T[] arr){
        for(T i: arr){
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // 4
    // Note: lab1.java uses unchecked or unsafe operations.
    // Note: Recompile with -Xlint:unchecked for details.
    // public static Comparable getMax(Comparable[] arr){
    //     Comparable mx = arr[0];
    //     for(int i=1;i<arr.length;i++){
    //         if(mx.compareTo(arr[i]) < 0){
    //             mx = arr[i];
    //         }
    //     }
    //     return mx;
    // }

    // 5
    public static<T extends Comparable<T>> T getMax(T[] arr){
        T mx = arr[0];
        for(int i=1;i<arr.length;i++){
            if(mx.compareTo(arr[i]) < 0){
                mx = arr[i];
            }
        }
        return mx;
    }  
    public static void main(String[] args){
        Integer [] intArry = {1, 2, 3, 4, 5 };
        Double [] doubArry = {1.1, 2.2, 3.3, 4.4};
        Character [] charArray = {'H','E','L', 'L', 'O' };
        String [] strArray = {"once", "upon", "a", "time" };
        printArray(intArry);
        printArray(doubArry);
        printArray(charArray);
        printArray(strArray);
        System.out.println("max Integer is: " + getMax(intArry));
        System.out.println("max Double is: " + getMax(doubArry));
        System.out.println("max Character is: " + getMax(charArray));
        System.out.println("max String is: " + getMax(strArray));

        // 6
        Function<Character[], Character> findMax = (Character[] arr) -> {
            return getMax(arr);
        }; 
        
        Character ch = findMax.apply(charArray);
        System.out.println(ch);

    }
}