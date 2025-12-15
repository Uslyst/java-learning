package org.learningjava.oop;

import java.util.ArrayList;
import java.util.List;

public class BinarySearch {

    public static int Search(int num, int nums[]) {
        // 5, 7, 9, 12, 32, 56, 80
        int len = nums.length;
        int lastIndex = len - 1;

        if(lastIndex == 0)
            return num;
        
        List<Integer> searchValues = new ArrayList<Integer>();
        List<Integer> backupValues = new ArrayList<Integer>();

        for(int i = 0; i < len; i++) {
            searchValues.add(nums[i]);
        }

        int centerIndex = lastIndex / 2;         
        int centerValue = nums[centerIndex]; 
    
        while (true) {
            boolean isLastIndexEven = lastIndex % 2 == 0;

            System.out.print(centerValue + "\n");

            if(centerValue == num) {        
                return centerValue;
            }

            if(searchValues.size() == 2) {
                int firstIndexValue = searchValues.get(0);
                int lastIndexValue = searchValues.get(1);

                int index1Sub = Math.abs(firstIndexValue - num);
                int index2Sub = Math.abs(lastIndexValue - num);

                int closestNumber;

                if(index1Sub <= index2Sub) {
                    closestNumber = firstIndexValue;
                } else {
                    closestNumber = lastIndexValue;
                }
                System.out.print(closestNumber + "\n");
                return closestNumber;
            }

            // 1, 4, 6, 7, 8, 9, 10, 16, 20, 23
            // 1, 4, 6, 7
            // 1, 4
            backupValues.clear();

            if(centerValue < num) {
                
                for (int i = centerIndex + 1; i <= lastIndex; i++) {    
                    backupValues.add(searchValues.get(i));
                }

                lastIndex = backupValues.size() - 1;
                
                //System.out.print("\n" + "[" + lastIndex + "]");

               
                
            } else {
                lastIndex = centerIndex - 1;

                for (int i = 0; i <= lastIndex; i++) {    
                    backupValues.add(searchValues.get(i));
                }
            }

            searchValues = new ArrayList<>(backupValues);

            centerIndex = lastIndex / 2;    
            centerValue = searchValues.get(centerIndex); 

            lastIndex = backupValues.size() - 1;
            System.out.print("\n" + "[" + lastIndex + "]");
            

          
        }
    }
}