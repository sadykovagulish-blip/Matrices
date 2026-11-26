import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //Task1
        System.out.println("Coefficients: ");
        int[] eightInt = {1, 2, 3, 4, 5, 6, 7, 8};
        for (int i = 0; i < eightInt.length; i += 2) {
            System.out.print(eightInt[i]+" ");

        }

        //Task2
        System.out.println(" ");
        int sum=0;
        int[] tenInt={1,-2,3,0,-5,6,7,8,-9,0};
        for(int i=0;i<tenInt.length;i++){
            if(tenInt[i]>0){
                sum+=tenInt[i];
            }
        }
        System.out.println(" ");
        System.out.println("Sum:"+sum);


        //Task3
        System.out.println(" ");
        Scanner scanner = new Scanner(System.in);
        int[] emptyArray=new int[8];
        for(int i=0;i< emptyArray.length;i++) {
            System.out.println("Please enter matrix coefficient:");
            emptyArray[i]= scanner.nextInt();
        }
        int appropriateNUM=0;
        for(int i=0;i< emptyArray.length;i++){
            if(emptyArray[i]>=10&&emptyArray[i]<=20){
                appropriateNUM++;
            }}
        System.out.println("Count:"+appropriateNUM);

        //Task4
        System.out.println(" ");
        int mindIndex=0;
        int[] maxMin={1,2,3,4,1,6,7};
        int min=maxMin[0];
        for(int i=0;i<maxMin.length;i++){
            if(maxMin[i]<min){
                min=maxMin[i];
                mindIndex=i;
            }}
        System.out.println("Min:"+min+"  Index:"+mindIndex);

        //Task5
        System.out.println(" ");
        System.out.println("Updated Matrix: ");
        int[] sixInt={1,2,3,4,5,6};
        for(int i=0;i< sixInt.length;i++){
            sixInt[i]+=5;
            System.out.print(sixInt[i]+" ");
        }

        //Task6
        System.out.println(" ");
        System.out.println(" ");
        int counter=0;
        int[] compare={1,2,3,4,5,6,7,8};
        for(int i=0;i< compare.length;i++){
            if(compare[i]>compare[0]){
                counter++;
            }
        }
        System.out.println("Count:"+counter);

        //Task7
        System.out.println(" ");
        System.out.println("Even Values: ");

        int count=0;
        int[] eggArray={1,2,3,4,5,6,7,8};
        int[] oneEmpty=new int[8];
        for(int i=0;i< eggArray.length;i++){
            if((eggArray[i])%2==0){
                oneEmpty[count]=eggArray[i];
                count++;
            }}
        for(int j=0;j<count;j++){
            System.out.print(oneEmpty[j] + " ");
        }

        //Task8
        System.out.println(" ");
        System.out.println(" ");
        double sum1=0;
        double average=0;
        int counter2=0;
        int[] tempMatrix={12,14,18,40,20,25,-5};
        for(int i=0;i<tempMatrix.length;i++) {
            sum1 += tempMatrix[i];}
        average = sum1 / tempMatrix.length;
        for(int i=0;i<tempMatrix.length;i++) {
            if (tempMatrix[i] > average) {
                counter2++;}

        }
        System.out.println("Average: "+average);
        System.out.println("Above:"+counter2);
        System.out.println(" ");

        //Task9
        System.out.println("2D Array: ");
        int[][] twoArray={
                {1,2,3},
                {4,5,6}
        };
        for(int i=0;i< twoArray.length;i++){
            System.out.println(" ");
            for(int j=0;j< twoArray[i].length;j++){
                System.out.print(twoArray[i][j]+" ");
            }
        }

        //Task10
        System.out.println(" ");
        int zeroCount=0;
        System.out.println(" ");
        int[][] threeMatrix={
                {0,2,3},
                {4,0,6},
                {7,8,0}};
        for(int i=0;i< threeMatrix.length;i++){
            for(int j=0;j<threeMatrix.length;j++){
                if(threeMatrix[i][j]==0){
                    zeroCount++;
                }
            }}
        System.out.println("Zeros: "+zeroCount);










    }
}
