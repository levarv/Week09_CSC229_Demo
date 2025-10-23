import java.util.Iterator;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        //m = 100, n = sensible start value = 100
        HW9process(100,100);

        //73,920 is the first with 112 divisors
    }

    /**
     * homework09ProblemMethod</p>
     * recursively finds the next triangle number and</br>
     * checks if its number of divisors supersedes 'm'
     * @param m the target divisor count
     * @param n the starting natural number from which the triangle number is derived
     */
    public static void HW9process(int m, int n) {
        int sum = Homework09.recursiveSum(n);
        int divisorCount = Homework09.divisorCount(sum);

        if (divisorCount >= m) {
            System.out.println("number: " + n + ", the sigma summation of natural numbers up" +
                    " to n :" + sum + ", divisor count: " + divisorCount +
                    "  \n\nLucky Numbers!: " + "\n");
            LinkedList<Integer> list = Homework09.divisorList(sum);
            Iterator<Integer> iterator = list.iterator();
            while (iterator.hasNext())
                System.out.print(iterator.next() + "  ");
        }
        else {
            HW9process(m,n + 1);
        }
    }
}
