import java.io.*;

public class FileRead {
    public static void main(String[] args) {
	 System.out.println("Developer: Avionne Douglaas.\n"
                            + "Program writes to and reads from same file.\n"
                            +"Write seperate lines of text to text file named \"myfile\".\n"
                            +"Include appropriate try/catch blocks");
                            System.out.println();

        String fileName = "filewrite.txt";
        String line = null;

        try {
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Unable to open file '" + fileName + "'");
        } catch (IOException ex) {
            System.out.println("Error reading file '" + fileName + "'");
        }
    } // end main
} // end class
