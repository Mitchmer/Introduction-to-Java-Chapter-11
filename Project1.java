//Write a method that removes the duplicate elements from an array list of integers

import java.util.ArrayList;
import java.util.Scanner;

public class Project1 {
    
    public static void removeDuplicate(ArrayList<Integer> list) {
        ArrayList<Integer> templist = new ArrayList<>();
        for (Integer item: list) {
            if (!templist.contains(item)) {
                templist.add(item);
            } 
        }
        list.clear();
        list.addAll(templist);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10; i++)
            list.add(input.nextInt());

        removeDuplicate(list);
        for (Integer item: list) {
            System.out.print("" + item.toString() + " ");
        }
    }
}