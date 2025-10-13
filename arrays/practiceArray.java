package arrays;

public class practiceArray {
    public static void main(String[] args) {
        // Find the minimum and maximum age in the given array
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        int ages[] = {12, 45, 23, 67, 34, 89, 22, 8, 13};
        // for(int i=0;i<ages.length; i++){
        //     if(ages[i]<min){
        //         min = ages[i];
        //     }
        //     if(ages[i]>max){
        //         max=ages[i];
        //     }
        // }
        //using for-each loop
        for(int age: ages){
            if(age<min){
                min=age;
            }
            if(age>max){
                max= age;
            }
        }
        System.out.println("Minimum age is : "+min);
        System.out.println("Maximum age is : "+max);        
}
}
