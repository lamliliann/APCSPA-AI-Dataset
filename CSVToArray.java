import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVToArray {

    public static void main(String[] args) {

    String csvFile = "AI_Student_Life_Pakistan_2026.csv"; // Replace with your CSV file path
    String line;
    String csvSplitBy = ","; // Delimiter,  comma

    List<String[]> data = new ArrayList<>(); 

    try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) 
    {
        while ((line = br.readLine()) != null) 
        {
            String[] values = line.split(csvSplitBy);
            data.add(values);
        }
    } 
    catch (IOException e) 
    {
        e.printStackTrace();
    }

    // Convert to 2D array 
    String[][] dataArray = data.toArray(new String[0][]);

    // Printing array for check
     /* for (String[] row : dataArray) 
    {
        System.out.println(Arrays.toString(row));
    }
    */ 

    //First Question: AI Average Hours

    ArrayList<Double> hours = new ArrayList<>();
    double sum = 0;

    //Collecting Values
    for (int i = 1; i < dataArray.length; i++) 
    { 
        double value = Double.parseDouble(dataArray[i][6].trim());
        hours.add(value);
    }

    for (int i = 0; i < hours.size(); i++) 
    {
        sum += hours.get(i);
    }

    double average = sum / hours.size();
    System.out.println("What is the average amount of hours people use AI?");
    System.out.println("Average AI usage hours: " + average);
    System.out.println("");


    //Second Question: AI Purpose
    System.out.println("What do people use AI for? How many?");
    ArrayList<String> purposes = new ArrayList<>();

    for (int i = 0; i < dataArray.length; i++) 
    {
    purposes.add(dataArray[i][7].trim());
    }

   //Counters
    int writing = 0;
    int coding = 0;
    int research = 0;
    int learning = 0;
    int homework = 0;

    for (int i = 0; i < purposes.size(); i++) 
    {
    String p = purposes.get(i);

        if (p.equals("Writing")) 
        {
            writing++;
        } 
        else if (p.equals("Coding")) 
        {
            coding++;
        } 
        else if (p.equals("Research")) 
        {
            research++;
        } 
        else if (p.equals("Learning")) 
        {
            learning++;
        } 
        else if (p.equals("Homework")) 
        {
            homework++;
        }
    }

    System.out.println("Writing: " + writing);
    System.out.println("Coding: " + coding);
    System.out.println("Research: " + research);
    System.out.println("Learning: " + learning);
    System.out.println("Homework: " + homework);  
    System.out.println("");

    //Third Question: What AI yields the most satisfied results?
    System.out.println("What AI yields the most satisfied results?");

    int chatgpt = 0;
    int copilot = 0;
    int gemini = 0;
    int grammarly = 0;
    int notionAI = 0;

    for (int i = 0; i < dataArray.length; i++) 
    {
        String aiTool = dataArray[i][5].trim();       // AI column
        String result = dataArray[i][8].trim();       // Satisfaction column

    if (result.equals("Improved")) 
    {
        if (aiTool.equals("ChatGPT")) 
        {
            chatgpt++;
        } 
        else if (aiTool.equals("Copilot")) 
        {
            copilot++;
        } 
        else if (aiTool.equals("Gemini")) 
        {
            gemini++;
        } 
        else if (aiTool.equals("Grammarly")) 
        {
            grammarly++;
        } 
        else if (aiTool.equals("Notion AI")) 
        {
            notionAI++;
        }
    }
}

    System.out.println("ChatGPT Improved Results: " + chatgpt);
    System.out.println("Copilot Improved Results: " + copilot);
    System.out.println("Gemini Improved Results: " + gemini);
    System.out.println("Grammarly Improved Results: " + grammarly);
    System.out.println("Notion AI Improved Results: " + notionAI);

    // Find highest
    int max = chatgpt;
    String bestAI = "ChatGPT";

    if (copilot > max) 
    {
        max = copilot;
        bestAI = "Copilot";
    }

    if (gemini > max) 
    {
        max = gemini;
        bestAI = "Gemini";
    }

    if (grammarly > max) 
    {
        max = grammarly;
        bestAI = "Grammarly";
    }

    if (notionAI > max) 
    {
        max = notionAI;
        bestAI = "Notion AI";
    }

    System.out.println("Most satisfied AI tool: " + bestAI);
  }
}
