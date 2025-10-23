import java.util.Iterator;
import java.util.LinkedList;

public class main {
    public static void main(String[] args) {
        /*
        System.out.println(FibClass.fibRec(9));
        System.out.println(Homework09.recursiveSum(5));
        System.out.println(Homework09.divisorCount(6));
        inkedList<Integer> list = Homework09.divisorList(6);
        Iterator<Integer> iterator = list.iterator();
        iterator.forEachRemaining(System.out::println);
        */


        Homework09ProblemMethod(100,50);

    }
    public static void Homework09ProblemMethod(int m, int n) {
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
            Homework09ProblemMethod(m,n + 1);
        }
    }
}
