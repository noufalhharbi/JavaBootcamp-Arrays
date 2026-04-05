import java.util.ArrayList;
import java.util.Arrays;

public class ExerciseArray {
    public static void main(String[] args)
    {

        // Q1
        int [] arr = {50,20,30,50};
        if (arr.length < 2) {
            System.out.println("Not enough elements");
        } else if (arr[0] == arr[arr.length - 1]) {
            System.out.println("The array is: " + Arrays.toString(arr) + " and the first element and last element are equal.");
        }
        else {
            System.out.println("The array is: " + Arrays.toString(arr) + " and the first element and last element are not equal.");
        }

        // Q2
        int[] arr2 = {1,4,17,7,25,3,100};
        int total = arr2.length;
        int sum = 0;
        for (int i = 0; i < arr2.length ; i++)
        {
            sum += arr2[i];
        }
        int average = sum/total;
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr2.length ; i++)
        {
            if  (arr2[i] > average)
            {
                list.add(arr2[i]);
            }
        }
        System.out.println("The average of this array: " + Arrays.toString(arr2) + " is: " + average + " The numbers of this array grater then average are: " + list);

        // Q3
        int[] arr3 = {20,30,40};
        int largestNum = arr3[0];
        for (int i = 1; i < arr3.length ; i++)
        {
            if(arr3[i] > largestNum)
                {
                largestNum = arr3[i];
                }
        }
        System.out.println("The array is: " + Arrays.toString(arr3) + " and the largest number between he first and last element is: " + largestNum);

        // Q4
        // one logic
        int [] arr4 = {20,30,40};
        int [] arr6 = { arr4[arr4.length-1],arr4[1],arr4[0]};
        System.out.println("The array before swapping first and last element: " + Arrays.toString(arr4) + " The array after the swap: " + Arrays.toString(arr6));
        // second logic
        ArrayList<Integer> arr7 = new ArrayList<>();
        for  (int i = 0; i < arr4.length; i++)
        {
            if (i == 0) {
                arr7.add(arr4[arr4.length-1]);
            }
            else if (i == arr4.length-1) {
                arr7.add(arr4[0]);
            }
            else {
                arr7.add(arr4[i]);
            }
        }
        System.out.println("The array before swapping first and last element: " + Arrays.toString(arr4) + " The array after the swap: " + arr7);

        // Q5
        int [] arr8 = {2,3,40,1,5,9,4,10,7};
        ArrayList<Integer> arrOfOdds = new ArrayList<>();
        ArrayList<Integer> arrOfEvens = new ArrayList<>();
        for  (int i = 0; i < arr8.length; i++)
        {
            if  (arr8[i] % 2 == 0)
            {
                arrOfEvens.add(arr8[i]);
            }
            else
            {
                arrOfOdds.add(arr8[i]);
            }
        }
        // System.out.println(arrOfOdds);
        // System.out.println(arrOfEvens);
        ArrayList<Integer> newArr = new ArrayList<>();
        for  (int i = 0; i < arrOfOdds.size(); i++)
        {
            newArr.add(arrOfOdds.get(i));
        }
        for (int i = 0; i < arrOfEvens.size(); i++)
        {
            newArr.add(arrOfEvens.get(i));
        }
        System.out.println("The original array: " + Arrays.toString(arr8) + " and the new array after placing odd numbers at first then evens: " + newArr);

        // Q6
        // first logic
        int [] arr9 = {2,3,6,6,4};
        int [] arr10 = {2,3,6,6,4};
        String string9 = Arrays.toString(arr9);
        String string10 = Arrays.toString(arr10);
        if (string9.equals(string10))
        {
            System.out.println("The first array: "+ Arrays.toString(arr9 ) + " The second array: " + Arrays.toString(arr10) + " and they are equal.");
        }
        else
        {
            System.out.println("The first array: "+ Arrays.toString(arr9 ) + " The second array: " + Arrays.toString(arr10) + " and they are not equal.");
        }
        // second logic
        ArrayList<Integer> arr11 = new ArrayList<>();
        arr11.add(2);
        arr11.add(3);
        arr11.add(6);
        arr11.add(6);
        arr11.add(4);
        ArrayList<Integer> arr12 = new ArrayList<>();
        arr12.add(2);
        arr12.add(3);
        arr12.add(6);
        arr12.add(6);
        arr12.add(4);
        if (arr11.equals(arr12))
        {
            System.out.println("The first array is: "+ arr11 +" The second array is: "  + arr12 + " and the two arrays are equal.");
        }
        else
        {
            System.out.println("The first array is: "+ arr11 +" The second array is: "  + arr12 + " and the two arrays are not equal.");
        }
    }

}

