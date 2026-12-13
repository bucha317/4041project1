import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DynamicProgramAlgo {
    private int goal;
    private List<Assignment> assignments = new ArrayList<>();
    private int[][] subProblemMatrix;
    private int assignmentSize;

  public static void main(String[] args) {
    try { //TODO move this to FileReader
      FileReader fileReader = new FileReader("InputFile");
//      List<Assignment> assignments = fileReader.getAssignments();
//      int goal = fileReader.getGoal();
      int goal = 5;
      List<Assignment> assignments = makeAssignments();
      DynamicProgramAlgo algo = new DynamicProgramAlgo(goal, assignments);
      System.out.println(algo.decode());
    } catch (FileNotFoundException e) {
      System.out.println("File containing assignments not found.");
    }
  }


  /**
   * Constructor for algorithm.
   *
   * @param goal amount of points wanted.
   * @param assignments list of possible assignments.
   */
  public DynamicProgramAlgo(int goal, List<Assignment> assignments) {
      this.goal = goal;
      this.assignments = assignments;
      assignmentSize = assignments.size();
      subProblemMatrix = new int[assignmentSize][goal];
      for (int i = 0; i < assignmentSize; i++) {
        Arrays.fill(subProblemMatrix[i], -1);
      }
    }

  /**
   * Solves then decodes the subproblem matrix to figure out the best assignments.
   *
   * @return a string with the chosen assignments,
   * or one stating that reaching the wanted number of points cannot be done.
   */
  public String decode() {
    int solved = solve();
    System.out.println(solved);
    printExtraInfo(false);
    if(solved == -2) {
      return "Cannot reach the wanted number of points.";
    }
    return "Choose these assignments: " +
        decodeHelper(goal, solved, assignmentSize-1) +
        ".";
  }

  /**
   * Recursively does the bulk of the work of the decode method.
   *
   * @param points the amount of points the best path has at this point.
   * @param time the amount of time the best path has at this point.
   * @param assignmentNum which assignment to check, starting at the back.
   * @return a string with the name of the used assignments separated by commas.
   */
  private String decodeHelper(int points, int time, int assignmentNum) {
    if(assignmentNum >= 0) {
      Assignment curAssignment = assignments.get(assignmentSize - assignmentNum -1);
      int curPoints = curAssignment.getPoints();
      int curTime = curAssignment.getTime();
      if (curTime == time && curPoints >= points) {
        return curAssignment.getName(); //Found best path
      }
      if(assignmentNum == 0) {
        return "";
      }
      if(curPoints >= points) {
        //Already checked that this isn't the last one to pick, and if worth more than needed it would be,
        //so we don't pick it. Also avoids out of bounds error.
        return decodeHelper(points, time, assignmentNum-1);
      }
      int subProb = subProblemMatrix[assignmentNum-1][points-curPoints-1];
      if (subProb == time - curTime) {
        return curAssignment.getName() + ", " +
            decodeHelper(points - curPoints, time - curTime, assignmentNum-1);
      }
      else {
        return decodeHelper(points, time, assignmentNum-1);
      }
    }
    return "";
  }


  /**
   * Returns the minimum amount of time needed to reach the wanted number of points, also fills out
   * the subprobelm matrix.
   *
   * @return amount of time needed.
   */
  public int solve() {
    for (int i = 0; i < assignmentSize; i++) {
      for (int j = 1; j <= goal; j++) {
        solve(j, i);
      }
    }
    return subProblemMatrix[assignmentSize-1][goal-1];
  }

  private int solve(int goal, int curAssignmentNum) {
    if(goal <= 0) { //reached goal or finished assignments
      return 0;
    }
    if(curAssignmentNum < 0) {
      return -2; //did not reach goal, but in a check
    }
    Assignment curChoice = assignments.get(curAssignmentNum);
    if(curAssignmentNum == 0 && goal > curChoice.getPoints()) {
      subProblemMatrix[curAssignmentNum][goal-1] = -2;
      return -2; //Cannot reach goal
    }

    if(subProblemMatrix[curAssignmentNum][goal-1] != -1) { //if previously solved
      return subProblemMatrix[curAssignmentNum][goal-1];
    }
    int use = solve(goal - curChoice.getPoints(), curAssignmentNum-1);
    int doNotUse = solve(goal, curAssignmentNum-1);
    int time;
    if (chooseUse(use, doNotUse, curChoice.getTime())) {
      time = use + curChoice.getTime();
    } else {
      time = doNotUse;
    }
    subProblemMatrix[curAssignmentNum][goal-1] = time;
    return time;
  }

  /**
   * Chooses which path to use.
   *
   * @param use the path using the current assignment
   * @param doNotUse the path not using the current assignment
   * @return true if using the current assignment is better than skipping, false otherwise.
   */
  private boolean chooseUse(int use, int doNotUse, int pointsIfUse) {
    if (use == -2) { //-2 represents not finishing
      return false;
    } else if (doNotUse == -2) {
      return true;
    } else {
      return use + pointsIfUse < doNotUse;
    }
  }

  private static List<Assignment> makeAssignments() {
    List<Assignment> assignments = new ArrayList<>();
    Assignment a = new Assignment("a", 2, 2);
    Assignment b = new Assignment("b", 1, 2);
    Assignment c = new Assignment("c", 3, 2);
    assignments.add(a);
    assignments.add(b);
    assignments.add(c);
    return assignments;
  }

  private void printExtraInfo(boolean replacePlaceholdersWithZero) {
    //TODO delete this later
    if(replacePlaceholdersWithZero) {
      for (int i = 0; i < assignmentSize; i++) {
        for (int j = 0; j < goal; j++) {
          if(subProblemMatrix[i][j] == -1 || subProblemMatrix[i][j] == -2) {
            subProblemMatrix[i][j] = 0;
          }
        }
      }
    }
    List<Assignment> reversed = assignments.reversed();
    for (int i = 0; i < reversed.size(); i++) {
      Assignment curAssignment = reversed.get(i);
      System.out.println(Arrays.toString(subProblemMatrix[i]) + "\t"+ curAssignment);
    }
  }

}
