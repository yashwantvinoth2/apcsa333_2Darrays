/*
 * Activity 3.3.3
*/
public class Numbers2D
{
  public static void main(String[] args)
  {
    int[][] numbers = { {1,5,3,8,-3,0,3},
                      {4,4,8,0,3,-1,1}, 
                      {0,3,8,4,-2,7, 6} };

    int sum = 0;
    int min = 0;
    int max = 0;
    for (int row = 0; row < numbers.length; row++)
    {
      for (int col = 0; col < numbers[row].length; col++)
      {
        sum += numbers[row][col];
        if (numbers[row][col] < min)
        {
          min = numbers[row][col];
        }
        if (numbers[row][col] > max)
        {
          max = numbers[row][col];
        }
      }
    }
    double average = (double) sum / (numbers.length * numbers[0].length);

    System.out.println("Sum: " + sum);
    System.out.println("Average: " + average);
    System.out.println("Min: " + min);
    System.out.println("Max: " + max);
  }
}
