//Task1
import java.util.Scanner;
public class PractiseFirstSteps {
    public static void main(String[] args) {
       int sum=0;
        int[][] TwoD={
                {1,2,3},
                {4,5,6},
                {7,8,9}};
        for(int i=0;i< TwoD.length;i++){
            System.out.println();
            for(int j=0;j< TwoD.length;j++){
                System.out.print(TwoD[i][j]+" ");
            }
        }
        System.out.println(" ");
//Task3
        for (int i=0;i< TwoD.length;i++){
            for(int j=0;j<TwoD[i].length;j++){
                sum+=TwoD[i][j];

            }}
        System.out.println("Sum:"+sum);



//Task2
        int [][] TwoL={
                {5,10,15},
                {20,25,30}
        };
        TwoL[0][1]=99;
        System.out.println("val:"+TwoL[0][1]);
        System.out.println("val2:"+TwoL[1][2]);

//Task4
    int odd=0;
    int even=0;
    int[][] oddEven={
            {1,2,3},
            {86,6,90},
            {12,34,55}
    };
    for (int i=0;i<oddEven.length;i++){
        for(int j=0;j<oddEven[i].length;j++){
            if (oddEven[i][j]%2==0){
               even++;}
                else{
                    odd++;}}}
    System.out.println("Odd:"+odd);
    System.out.println("Even:"+even);
    //Task5
        int[][] larMin ={
                {1,2,4,5,},
                {-6,0,-3,2},
                {2,0,9,8,}
        };
        int largest=0;
        int smallest=0;
        for(int i=0;i< larMin.length;i++){
            for(int j=0;j< larMin[i].length;j++){
               if(larMin[i][j]>largest){
                   largest=larMin[i][j];}
               if(larMin[i][j]<smallest){
                   smallest=larMin[i][j];
               }
            }}
        System.out.println("Largest:"+largest);
        System.out.println("Smallest:"+smallest);


        //Task6
        Scanner scanner = new Scanner(System.in);
        int[][] emptyMatrix=new int[2][3];
        for(int i=0;i<emptyMatrix.length;i++){
            for(int j=0;j< emptyMatrix[i].length;j++){
                System.out.println("please enter matrix coefficient");
                emptyMatrix[i][j]= scanner.nextInt();
            }
        }
        System.out.println("Matrix:");
        for(int i=0;i<emptyMatrix.length;i++){
            System.out.println(" ");
            for(int j=0;j< emptyMatrix[i].length;j++){
                System.out.print(emptyMatrix[i][j]+" ");
            }
        }
        //Task7
        System.out.println(" ");
        int[][] eachSum={
                {1,3,5},
                {-5,0,86},
                {5,6,7}};
        for(int j=0;j< eachSum[0].length;j++){
            int colSum=0;
            for(int i=0;i<eachSum.length;i++){
                colSum+=eachSum[i][j];}
                System.out.println("Sum:"+colSum);}

        //Task8
        int[][] compare={
                {1,2,3},
                {-7,0,-3},
                {9,0,2}};
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Please enter your value");
        int userName= scanner1.nextInt();
        int count= 0;
        for(int i=0;i< compare.length;i++){
            for(int j=0;j< compare[i].length;j++){
                if(compare[i][j]>userName){
                    count++;
                }}}
        System.out.println(count+" "+"coefficients of matrix more than"+" "+userName);
//Task 9
        int[][] copy={
                {1,2,-7},
                {6,0,-1},
                {8,9,0}};
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Please enter your value");
        int yourVal= scanner2.nextInt();
        boolean cop=false;
        for(int i=0;i< copy.length;i++){
            for(int j=0;j< copy.length;j++){
                if(copy[i][j]==yourVal){
                    System.out.println("The number of the row:"+" "+i+" "+"the number of the column:"+" "+j);
                    cop=true;
                    break;
                }
                }
            if(cop==true){
                break;}
        }
        if(cop==false){
            System.out.println("Not found");
        }

        //Task10
        int diagSum=0;
        int[][] diagonal={
                {1,-7,5},
                {2,0,-2},
                {6,0,0}
        };
        System.out.println(" ");
        System.out.println(" Main Diagonal:");
        for(int i=0;i<diagonal.length;i++){
            diagSum+= diagonal[i][i];
            System.out.println(diagonal[i][i] + " ");
        }
        System.out.println(" ");
        System.out.println("Diagonal sum:"+diagSum);
        //Task11
        int[][] replacementZero={
                {1,4,-5},
                {0,-6,-3},
                {0,0,0}
        };
        System.out.println("Before: ");
        for(int i=0;i< replacementZero.length;i++){
            System.out.println(" ");
            for(int j=0;j< replacementZero.length;j++){
                System.out.print( replacementZero[i][j]+" ");
            }
        }
        System.out.println(" ");
        System.out.println("After: ");
        for(int i=0;i< replacementZero.length;i++){
            System.out.println(" ");
            for(int j=0;j< replacementZero.length;j++){
                if (replacementZero[i][j]<0){
                    replacementZero[i][j]=0;}
                    System.out.print(replacementZero[i][j]+" ");


            }}
        //Task12
        System.out.println(" ");
       double totalSum = 0;
        int[][] stInfo={
                {1,3,-4,5},
                {0,4,-6,20},
                {5,0,-9,100}
        };

        int classMax=stInfo[0][0];
        for(int i=0;i<stInfo.length;i++){
            double studentSum = 0;
            for(int j=0;j<stInfo[i].length;j++){
                studentSum+=stInfo[i][j];
                totalSum+=stInfo[i][j];
                if(stInfo[i][j]>classMax){
                    classMax=stInfo[i][j];}}
                    double average=studentSum/stInfo[i].length;
            System.out.println("Student Average:"+average);}
        System.out.println(" Max Score: "+classMax);
        double generalAverage=totalSum/(stInfo.length*stInfo[0].length);
        System.out.println("General Average Score:"+generalAverage);

//Optional task1
      int maxSum=Integer.MIN_VALUE;
        int maxRow = 0;
        int [][] largestRowSum={
                {1,3,4,4},
                {-7,0,3,60},
                {12,45,-66,7}};
        for(int i=0;i<largestRowSum.length;i++){
            int rowSum = 0;
            for(int j=0;j<largestRowSum[i].length;j++){
                rowSum+=largestRowSum[i][j];
            }
            if (rowSum>maxSum){
                maxSum=rowSum;
                maxRow=i;
            }
        }
        System.out.println("Max sum "+maxSum);
        System.out.println("The number of the Max Sum "+maxRow);
        //OptionalTask2
        int[][] transposeMatrix={
                {1,0,-5},
                {3,4,-9},
        };
        int[][] emtMatrix=new int[3][2];
        for(int i=0;i< transposeMatrix.length;i++){
            for(int j=0;j< transposeMatrix[i].length;j++){
                emtMatrix[j][i]=transposeMatrix[i][j];
            }
        }
        System.out.println("Transposed Matrix:");
        for(int i=0;i< emtMatrix.length;i++){
            System.out.println(" ");
            for(int j=0;j< emtMatrix[i].length;j++){
                System.out.print(emtMatrix[i][j]+" ");
            }}
        //OptionalTask3
        System.out.println(" ");
        System.out.println("Third Matrix: ");

        int[][] tMatrix={
                {1,0,-5},
                {3,4,-9},};
        int[][] rMatrix={
                {1,0,5},
                {-3,7,9}, };
        int[][] eMatrix=new int[2][3];
        for(int i=0;i<tMatrix.length;i++){
            System.out.println(" ");
            for(int j=0;j<tMatrix[i].length;j++){
                eMatrix[i][j]=tMatrix[i][j] + rMatrix[i][j];
                System.out.print(eMatrix[i][j] + " ");
            }
        }



        }}

