import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DynamicProgramAlgo {
    private int goal;
    private List<Assignment> assignments = new ArrayList<>();
    private int[][] subProblemMatrix;
    private int assignmentSize;

    public static void main(String[] args) {
      List<Assignment> assignments = new ArrayList<>();
      int goal = 6;
      //TODO add read from file to add to assignment list in new class
      Assignment a = new Assignment("a", 1, 1);
      Assignment b = new Assignment("b", 2, 1);
      Assignment c = new Assignment("c", 3, 1);
      Assignment d = new Assignment("d", 6, 1);
      Assignment e = new Assignment("e", 30, 1);
      assignments.add(a);
      assignments.add(b);
      assignments.add(c);
      assignments.add(d);
      assignments.add(e);
      DynamicProgramAlgo algo = new DynamicProgramAlgo(goal, assignments);
      System.out.println(algo.decode());
    }


    public DynamicProgramAlgo(int goal, List<Assignment> assignments) {
      this.goal = goal;
      this.assignments = assignments;
      assignmentSize = assignments.size();
      subProblemMatrix = new int[assignmentSize][goal];
      for (int i = 0; i < assignmentSize; i++) {
        Arrays.fill(subProblemMatrix[i], -1);
      }
    }

    public int solve() {
      return solve(goal, assignments);
    }

    private int solve(int goal, List<Assignment> assignments) {
      int curAssignmentNum = assignments.size()-1;
      if(curAssignmentNum < 0) {
        return -2; //did not reach goal
      }
      Assignment curChoice = assignments.getFirst();
      if(goal <= 0) { //reached goal or finished assignments
        return 0;
      }
      if(subProblemMatrix[curAssignmentNum][goal-1] != -1) { //if previously solved
        return subProblemMatrix[curAssignmentNum][goal-1];
      }
      int use = solve(goal - curChoice.getPoints(), assignments.subList(1,assignments.size()));
      int doNotUse = solve(goal, assignments.subList(1,assignments.size()));
      int time;
      if (chooseUse(use, doNotUse)) {
        time = use + curChoice.getTime();
      } else {
        time = doNotUse;
      }
      subProblemMatrix[curAssignmentNum][goal-1] = time;
      return time;
    }

    private boolean chooseUse(int use, int doNotUse) {
      if (use == -2) { //-2 represents not finishing
        return false;
      } else if (doNotUse == -2) {
        return true;
      } else {
        return use < doNotUse;
      }
      }

    public String decode() {
      int solved = solve();
      printExtraInfo(true);
      if(solved == -2) {
        return "Cannot reach the wanted number of points.";
      }
      return "Choose these assignments: " +
          decodeHelper(goal, solved, assignmentSize-1) +
          ".";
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

    private String decodeHelper(int points, int time, int assignmentNum) {
      if(assignmentNum >= 0) {
        Assignment curAssignment = assignments.get(assignmentSize - assignmentNum -1);
        int curPoints = curAssignment.getPoints();
        int curTime = curAssignment.getTime();
        if (curTime == time && curPoints >= points) {
          return curAssignment.getName(); //Avoids check out of bounds
        }
        if(assignmentNum == 0) {
          return "";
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

}
