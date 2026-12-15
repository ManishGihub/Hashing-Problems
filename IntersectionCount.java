import java.util.*;

public class IntersectionCount{

    public static void Intersection(int arr1[], int arr2[]){
        
        HashSet<Integer> set = new HashSet<>();
        int count = 0;

        for(int i=0;i<arr1.length;i++){
            
            set.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            
            if(set.contains(arr2[i])){
                count++;
                set.remove(arr2[i]);
            }
        }

        System.out.println(count);
    }
    public static void main(String[] args){
        
        int arr1[] = {3,5,7};
        int arr2[] = {1,3,5,7,2,9};

        Intersection(arr1,arr2);
    }
}

// 3
