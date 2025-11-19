/*
 * Activity 3.3.3
*/
public class Names2D
{
  public static void main(String[] args)
  {
    String[][] names = {{"Ari", "Avery", "Ash", "Aman"},
                        {"Brynn", "Bodie", "Bo", "Barrie"},
                        {"Cris", "Carter", "Cali", "Ari"}};
    
    System.out.print("Determine if there are duplicate names, return true is there are duplicates:");
    String[] allNonDuplicateNames = new String[names.length * names[0].length];
    int index = 0; 
    boolean isDuplicate = false;
    for (int row = 0; row < names.length; row++)
    {
      for (int col = 0; col < names[row].length; col++)
      {
        String currentName = names[row][col];
        for (int i = 0; i < index; i++)
        {
          if (allNonDuplicateNames[i].equals(currentName))
          {
            isDuplicate = true;
            break;
          }
        }
        if (!isDuplicate)
        {
          allNonDuplicateNames[index] = currentName;
          index++;
        }
      }
    }
    System.out.println(isDuplicate);

    System.out.println("\nAccess consecutive pairs of elements in each row:");
    for (int row = 0; row < names.length; row++)
    {
      for (int col = 0; col < names[row].length - 1; col++)
      {
        System.out.println(names[row][col] + " " + names[row][col + 1]);
      }
    }
    
    System.out.println("\nReverse the order of the elements in second column:");
    String temp = names[0][1];
    names[0][1] = names[2][1];
    names[2][1] = temp;

    for (String[] row : names)
    {
      for (String name : row)
      {
        System.out.print(name + " ");
      }
      System.out.println();
    }
    
    

    System.out.println("\nShift an element in a row: Shift the first name in the first row left to the last name in the row:");
    temp = names[0][0];
    for (int col = 0; col < names[0].length - 1 ; col++)
    {
      names[0][col] = names[0][col + 1];
    }
    names[0][names[0].length - 1] = temp;
   
    names[0][3] = temp;

    for (String[] row : names)
    {
      for (String name : row)
      {
        System.out.print(name + " ");
      }
      System.out.println();
    }

    System.out.println("\nShift an element in a column: Shift the last name in the first row down to the last row:");
    temp = names[0][3];
    names[0][3] = names[1][3];
    names[1][3] = names[2][3];
    names[2][3] = temp;

    for (String[] row : names)
    {
      for (String name : row)
      {
        System.out.print(name + " ");
      }
      System.out.println();
    }

  }
}
