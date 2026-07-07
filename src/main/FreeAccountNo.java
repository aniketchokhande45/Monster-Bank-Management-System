package main;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
public class FreeAccountNo {
	int free;
	int Edit() {
		try(BufferedReader br= new BufferedReader (new FileReader("accountno.txt"))){
			String line=br.readLine();
			free=Integer.parseInt(line.trim());
			free++;
		}
		catch (IOException|NumberFormatException e) {
			System.out.println("Error to open file Accountno.txt!!");
		}
		try (FileWriter fw = new FileWriter("accountno.txt", false)) {
            fw.write(Integer.toString(free));
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
		return free;
	}
}
