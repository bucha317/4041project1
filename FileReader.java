import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileReader {

  //TODO make this read assignments from a file.
  private int goal;
  private List<Assignment> assignments = new ArrayList<>();

  FileReader(String fileName) throws FileNotFoundException {
    Scanner scanner = new Scanner(new File(fileName));
    String line;
    if (scanner.hasNextLine()) {
      line = scanner.nextLine();
      String[] chunks = line.split(",");
      if (chunks[0].equals("GOAL")) {
        goal = Integer.parseInt(chunks[1].trim());
      }
    }
    while (scanner.hasNextLine()) {
      line = scanner.nextLine();
      String[] chunks = line.split(",");
      try {
        assignments.add(new Assignment(chunks[0],
            Integer.parseInt(chunks[1].trim()), Integer.parseInt(chunks[2].trim())));
      } catch (NumberFormatException _) {
        ;
      }
    }
  }

  public int getGoal() {
    return goal;
  }

  public List<Assignment> getAssignments() {
    return assignments;
  }
}
