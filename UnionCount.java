import java.util.*;

public class UnionCount{

    public static void Union(int arr1[], int arr2[]){
        
        HashSet<Integer> set = new HashSet<>();


        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            set.add(arr2[i]);
        }

        System.out.println(set.size());
    }
    public static void main(String[] args){
        int arr1[] = {3,5,7};
        int arr2[] = {1,3,5,7,2,9};

        Union(arr1,arr2);
    }
}

// 6