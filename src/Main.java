import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        List<String>  listString = Arrays.asList("john","ben","chad","domnic","ethen");
        int choice;
        do {
            System.out.println("Enter Your Choice ");
            System.out.println("1. Find even numbers from a list");
            System.out.println("2. Find odd numbers from a list");
            System.out.println("3. Convert list of Strings to Upper case");
            System.out.println("4. Count Elements in List");
            System.out.println("5. find Max Min");
            System.out.println("0. Exit");

            Scanner sc = new Scanner(   System.in);

            choice = sc.nextInt();
            switch (choice) {
                case 1: evenNumbers(list);
                break;
                case 2: oddNumbers(list);
                break;
                case 3: upperCaseList(listString);
                break;
                case 4: countList(list);
                break;
                case 5: findMaxMin(list);
                break;
                case 0: System.exit(0);
                break;
                default:
                    System.out.println("Wrong choice");
            }
        }
        while ( choice != 0 );
    }


    public static void oddNumbers(List<Integer> list) {
        List<Integer> evenList = list.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());
        System.out.println(evenList);
    }

    public static void evenNumbers(List<Integer> list) {
        List<Integer> evenList = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(evenList);
    }

    public static void upperCaseList(List<String> listSting) {
            listSting.stream().map(String::toUpperCase).collect(Collectors.toList()).forEach(System.out::println);
    }

    public static void countList(List<Integer> list) {System.out.println(list.stream().count());}



    public static void findFirst(List<Integer> list) {
        list.stream().findFirst().ifPresent(System.out::println);
    }


    public static void removeDuplicates(List<Integer> list) {
        list.stream().distinct().collect(Collectors.toList());
    }


    public static void sortList(List<Integer> list){
        list.stream().sorted().collect(Collectors.toList());
    }

    public static void findMaxMin(List<Integer> list){
        System.out.println(list.stream().max(Integer::compare).get());
        System.out.println(list.stream().min(Integer::compare).get());

        System.out.println(list.stream().mapToInt(Integer::intValue).sum());

        boolean allEven = list.stream().allMatch(n -> n % 2 ==0);
        boolean anyEven = list.stream().anyMatch(n -> n%2 == 0);
    }



}