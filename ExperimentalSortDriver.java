
import java.util.Random;
import java.util.Scanner;

public class ExperimentalSortDriver {
        public static void main(String[] args) {

        Scanner sc = null;

        try {
            sc = new Scanner(System.in);
            processIntegers(sc);
           
        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            if(sc != null) {
                sc.close();
            } 
        }
    }

    /**
     * processInteger input
     * @param sc
     * @param fileScanner
     */
    public static void processIntegers(Scanner sc) {
        
        Scanner inputScanner = sc;
        
        String menuItem = "";
        
        System.out.println("selection-sort (s)  merge-sort (m)  heap-sort (h)  quick-sort-fp (q)  quick-sort-rp (r) ");
        System.out.print("Enter a command: ");
        
        menuItem = inputScanner.next();

        System.out.print("Enter the size of input: ");
        int inputSize = sc.nextInt();

        Random random = new Random();
 
        int[] sequence = new int[inputSize];
        for (int i = 0; i < inputSize; i++)
            sequence[i] = Math.abs(random.nextInt(inputSize));

            switch(menuItem) {
                case "s":
                {
                    SelectionSort.sortAscending(sequence);
                    for(int i : sequence) {
                        System.out.print(i);
                        System.out.print(" ");
                    }
                    System.out.println();

                    System.out.print("#Selection-sort comparison: ");
                    System.out.println(SelectionSort.getSwapCount());
                }
                break;

                case "m":
                {
                    MergeSort.mergeSort(sequence, sequence.length);
                    for(int i : sequence) {
                        System.out.print(i);
                        System.out.print(" ");
                    }
                    System.out.println();

                    System.out.print("#Merge-sort comparison: ");
                    System.out.println(MergeSort.getSwapCount());
                }
                break;

                case "h":
                {
                    HeapSort ob = new HeapSort();
		            ob.sort(sequence);
                    for(int i : sequence) {
                        System.out.print(i);
                        System.out.print(" ");
                    }
                    System.out.println();

                   System.out.print("#Heap-sort comparison: ");
                    System.out.println(HeapSort.getSwapCount());
                }
                break;

                case "q":
                    {
                        QuickSort_WithFirstElementAsPivot ob = new QuickSort_WithFirstElementAsPivot();
                        ob.quickSort(sequence, 0, sequence.length - 1);
                        for(int i : sequence) {
                            System.out.print(i);
                            System.out.print(" ");
                        }
                        System.out.println();

                        System.out.print("#quick-sort-fp: ");
                        System.out.println(QuickSort_WithFirstElementAsPivot.getSwapCount());
                    }
                break;          

                 case "r":
                 {
                    Randomized_Quick_Sort.setSequence(sequence);
                    Randomized_Quick_Sort.QuickSort(0, sequence.length - 1);

                    for(int i : sequence) {
                        System.out.print(i);
                        System.out.print(" ");
                    }
                    System.out.println();

                    System.out.print("#quick-sort-rp: ");
                    System.out.println(Randomized_Quick_Sort.getSwapCount());
                 }
                break;
                
                default:
                    System.out.println("Invalid command, try again\n");
                break;
            }
       
        inputScanner.close();
    }
}
