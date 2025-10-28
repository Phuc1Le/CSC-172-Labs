/******************************************************************************
 *  Compilation:  javac Sorting.java
 *  Execution:    java Sorting input.txt AlgorithmUsed
 *  Dependencies: StdOut.java In.java Stopwatch.java
 *  Data files:   http://algs4.cs.princeton.edu/14analysis/1Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/2Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/4Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/8Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/16Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/32Kints.txt
 *                http://algs4.cs.princeton.edu/14analysis/1Mints.txt
 *
 *  A program to play with various sorting algorithms. 
 *
 *
 *  Example run:
 *  % java Sorting 2Kints.txt  2
 *
 ******************************************************************************/
import java.text.SimpleDateFormat;
import java.util.*;


public class Sorting {


 /**
     * 
     * Sorts the numbers present in the file based on the algorithm provided.
     * 0 = Arrays.sort() (Java Default)
     * 1 = Bubble Sort
     * 2 = Selection Sort 
     * 3 = Insertion Sort 
     * 4 = Mergesort
     * 5 = Quicksort
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args)  { 
        In in = new In(args[0]);
        Sort srt = new Sort();
		  // Storing file input in an array
        int[] a = in.readAllInts();
        // int [] a = {8,5,9,6,10,4,3,7,1,2};
        // TODO: Generate 3 other arrays, b, c, d where
        // b contains sorted integers from a (You can use Java Arrays.sort() method)
        // c contains all integers stored in reverse order 
        // (you can have your own O(n) solution to get c from b
        // d contains almost sorted array 
        //(You can copy b to a and then perform (0.1 * d.length)  many swaps to acheive this.   
        int n = a.length;
        int[] b = Arrays.copyOf(a, a.length);
        Arrays.sort(b);
        int[] c = new int[n];
        for(int i=0;i<n;i++){
          c[n-i-1] = b[i];
        }
        int sw = n/10;
        int[] d = Arrays.copyOf(b, b.length);
        sw = Math.max(1, sw);
        Random rand = new Random();
        while(sw > 0){
          int i = rand.nextInt(d.length);
          int j=i;
          while (j == i){
              j = rand.nextInt(d.length);
          } 
          int tmp = d[i];
          d[i] = d[j];
          d[j] = tmp;
          sw--;
        }

        //TODO: 
        // Read the second argument and based on input select the sorting algorithm
        //  * 0 = Arrays.sort() (Java Default)
        //  * 1 = Bubble Sort
        //  * 2 = Selection Sort 
        //  * 3 = Insertion Sort 
        //  * 4 = Mergesort
        //  * 5 = Quicksort
        //  Perform sorting on a,b,c,d. Pring runtime for each case along with timestamp and record those. 
        // For runtime and priting, you can use the same code from Lab 4 as follows:
        String tp = args[1];
        
         // TODO: For each array, a, b, c, d:  
        
          //TODO: Replace with your own netid
        String netID = "ple6";
          //TODO: Replace with the algorithm used 
        if(tp.equals("0")){
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          Arrays.sort(a);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "default";
          //TODO: Replace with the  array used 
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
          
          timer = new Stopwatch();
          Arrays.sort(b);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          Arrays.sort(c);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          Arrays.sort(d);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
        else if(tp.equals("1")){
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          srt.bubbleSort(a, a.length);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "Bubble Sort";
          //TODO: Replace with the  array used 
          
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.1f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.bubbleSort(b, b.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.bubbleSort(c, c.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.bubbleSort(d, d.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
        else if(tp.equals("2")){
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          srt.selectionSort(a, a.length);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "Selection Sort";
          //TODO: Replace with the  array used 
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.1f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.selectionSort(b, b.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.selectionSort(c, c.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.selectionSort(d, d.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
        else if(tp.equals("3")){
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          srt.insertionSort(a, a.length);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "Insertion Sort";
          //TODO: Replace with the  array used 
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.1f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.insertionSort(b, b.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.insertionSort(c, c.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.insertionSort(d, d.length);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
        else if(tp.equals("4")){
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          srt.mergeSort(a, 0, a.length-1);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "Merge Sort";
          //TODO: Replace with the  array used 
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.1f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.mergeSort(b, 0, b.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.mergeSort(c, 0, c.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.mergeSort(d, 0, d.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
        else{
          Stopwatch timer = new Stopwatch();
          // TODO: Perform Sorting and store the result in an  array
          srt.quickSort(a, 0, a.length-1);
          double time = timer.elapsedTimeMillis();
          
          String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          String algorithmUsed = "Quick Sort";
          //TODO: Replace with the  array used 
          String arrayUsed = "a";
          StdOut.printf("%s %s %8.1f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.quickSort(b, 0, b.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "b";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.quickSort(c, 0, c.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "c";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);

          timer = new Stopwatch();
          srt.quickSort(d, 0, d.length-1);
          time = timer.elapsedTimeMillis();
          timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
          arrayUsed = "d";
          StdOut.printf("%s %s %8.4f   %s  %s  %s\n", algorithmUsed, arrayUsed, time, timeStamp, netID, args[0]);
        }
          // Write the resultant array to a file (Each time you run a program 4 output files should be generated. (one for each a,b,c, and d)
		
  } 
} 


