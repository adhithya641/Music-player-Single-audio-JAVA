//MUSIC PLAYER WAV
import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String filepath = "C:\\Users\\LENOVO\\OneDrive\\Desktop\\Varaha Roopam Daiva Va Rishtam.wav";
        File file = new File(filepath);

        try(Scanner scan = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            String response="P";

            while(!response.equals("Q")){
                System.out.println("P -> Play");
                System.out.println("Q -> Quit");
                System.out.println("R -> Reset");
                System.out.println("S -> Stop");
                System.out.print("Enter your choice :");
                response = scan.nextLine().toUpperCase();

                switch(response){
                    case "P" -> clip.start();
                    case "Q" -> clip.close();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    default -> System.out.println("Invalid choice");
                }
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File location not found");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }

        catch (UnsupportedAudioFileException e){
            System.out.println("File not supported");
        }
        catch(IOException  e){
            System.out.println("Unknown error!");
        }
        finally {
            System.out.println("THE END");
        }
    }
}