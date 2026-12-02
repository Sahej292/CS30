package Mastery;
import java.io.*;
import java.util.Scanner;

public class CountVowels 
{

   public static void main(String[] args) 
   {
       File textFile;
       FileReader in;
       BufferedReader readFile;
       String fileName;
       String lineInFile, lowercaseText;
       char letter;
       int vowelSum = 0;
       
       Scanner keyboard = new Scanner(System.in);

       /* prompt the user for the name of the file */
       System.out.print("Enter the name of the file: ");
       fileName = keyboard.nextLine();

       /* count the vowels in the file */
       try {
                //new File object required
                textFile = new File(fileName);

                //new File reader object required
                in = new FileReader(textFile);

                //new BufferedReader object required
                readFile = new BufferedReader(in);

                //read the lines from the file
                while ((lineInFile = readFile.readLine()) != null)
                {
                    //as lines are read convert them to lower case
                    lowercaseText = lineInFile.toLowerCase();

                    //iterate through the lower case text
                    for (int i = 0; i < lowercaseText.length(); i++)
                    {
                            //check each character to see if it is a vowel
                            letter = lowercaseText.charAt(i);

                            if (letter == 'a' || letter == 'e' ||
                                letter == 'i' || letter == 'o' ||
                                letter == 'u')
                            {
                                //update total vowels
                                vowelSum++;
                            }
                    }
                }

                //display the number of vowels inside the file
                System.out.println("The number of vowels in the file is: " + vowelSum);

                //close BufferedReader object
                readFile.close();

                //close FileReader object
                in.close();
           
       } 
       catch (FileNotFoundException e) 
       {
           System.out.println("File not found.");
       } 
       catch (IOException e) 
       {
           System.out.println("Error reading the file.");
       }

       keyboard.close();
   }
}
