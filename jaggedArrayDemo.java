import java.util.Scanner;
class jaggedArrayDemo{
public static void main(String args[])
{
    int[][] jaggedArray;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Number Of Rows for jaggedArray:");
    int numRows = sc.nextInt();
    jaggedArray = new int[numRows][];
    for(int i=0; i<jaggedArray.length; i++)
    {
        System.out.println("Enterthe Number Of Columns for Rows"+i+":");
        int numCol = sc.nextInt();
        jaggedArray[i] = new int[numCol];
    }
    for(int i=0; i<jaggedArray.length; i++)
    {
        for(int j=0; j<jaggedArray[i].length; j++)
        {
            System.out.println("Enter the Elements at["+i+"]["+j+"]:");
            jaggedArray[i][j] = sc.nextInt();
        }
    }
    System.out.println("jaggedArray");
    for(int i=0; i<jaggedArray.length; i++)
    {
        for(int j=0; j<jaggedArray[i].length; j++)
        {
            System.out.println(jaggedArray[i][j] + " ");
        }
            System.out.println();
    }
}
}