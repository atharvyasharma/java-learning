import java.util.*;
public class intersect_2arrys {
    public static int intersection(int arr1[],int arr2[]){
        HashSet<Integer> set =new HashSet <>();
    int cnt=0;
    int n1=arr1.length;
    for(int i=0; i<n1; i++){
        set.add(arr1[i]);
    }
    for(int j=0; j<arr2.length; j++)
    {
        if(set.contains(arr2[j]))
        {
        cnt++;
        set.remove(arr2[j]);
        }
    }
    return cnt;
  }
public static void main(String[] args) {
    int arr1[]={7,3,9};
    int arr2[]={6,3,9,2,9,4};
    System.out.println(intersection(arr1,arr2));
}
}
