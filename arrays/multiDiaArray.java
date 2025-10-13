package arrays;

public class multiDiaArray {
    int num[][] = new int[3][3];
    public static void main(String[]args){
        multiDiaArray md = new multiDiaArray();
        int count =0;
        for(int i =0; i<3; i++){
            for(int j=0; j<3; j++){
                count++;
                md.num[i][j] = count;
            }
        }
        for (int i=0; i<3; i++){
            for(int j=0;j<3;j++){
                System.out.print(md.num[i][j]+ " ");
            }
            System.out.println();
        }
    }
} 

