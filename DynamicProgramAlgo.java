import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DynamicProgramAlgo {
    private int goal;
    private List<Assignment> assignments = new ArrayList<>();
    private int[][] subProblemMatrix;
    
    public static void main(String[] args) {
        List<Assignment> assignments = new ArrayList<>();
        int goal = 5;
        //TODO add read from file to add to assignment list in new class
        Assignment a = new Assignment("a", 1, 1);
        Assignment b = new Assignment("b", 2, 1);
        Assignment c = new Assignment("c", 3, 3);
        Assignment d = new Assignment("d", 6, 4);
        Assignment e = new Assignment("e", 30, 2);
        assignments.add(a);
        assignments.add(b);
        assignments.add(c);
        assignments.add(d);
        assignments.add(e);
        DynamicProgramAlgo algo = new DynamicProgramAlgo(goal, assignments);
        System.out.println(algo.solve());
        algo.decode();
    }

 
    public DynamicProgramAlgo(int goal, List<Assignment> assignments) {
        this.goal = goal;
        this.assignments = assignments;
      subProblemMatrix = new int[assignments.size()][goal];
      for (int i = 0; i < assignments.size(); i++) {
        Arrays.fill(subProblemMatrix[i], -1);
      }
    }

    public int solve() {
      return solve(goal, assignments);
    }

    private int solve(int goal, List<Assignment> assignments) {
      int curAssignment = assignments.size()-1;
      if(goal <= 0) { //reached goal or finished assignments
        return 0;
      }
      if(curAssignment < 0) {
        return -2; //did not reach goal
      }
      if(subProblemMatrix[curAssignment][goal-1] != -1) { //if previously solved
        return subProblemMatrix[curAssignment][goal-1];
      }
      Assignment curChoice = assignments.getFirst();
      int use = solve(goal - curChoice.getPoints(), assignments.subList(1,assignments.size()));
      int doNotUse = solve(goal, assignments.subList(1,assignments.size()));
      int chosen = choose(use,curChoice.getTime(), doNotUse);
      subProblemMatrix[curAssignment][goal-1] = chosen;
      return chosen;
    }

    private int choose(int use, int points, int doNotUse) {
      if(use == -2) {
        return doNotUse; //-2 represents not finishing
      } else if (doNotUse == -2) {
        return use + points;
      } else {
        return Math.min(use + points, doNotUse);
      }
    }

  public String decode() {
      int endPoints = goal;
      int endTime = solve();
      for (int i = 0; i < assignments.size(); i++) {
        for (int j = 0; j < goal; j++) {
          if(subProblemMatrix[i][j] == -1 || subProblemMatrix[i][j] == -2) {
            subProblemMatrix[i][j] = 0;
          }
        }
      }
      List<Assignment> reversed = assignments.reversed();
      for (int i = 0; i < reversed.size(); i++) {
        Assignment curAssignment = reversed.get(i);
        System.out.println(Arrays.toString(subProblemMatrix[i]) + "\t"+ curAssignment);
        int temp = endTime - curAssignment.getTime();
        int tempPoints = endPoints - curAssignment.getPoints();
        if( tempPoints >= 0 && subProblemMatrix[i][tempPoints] == temp) {
          System.out.println("this one" + subProblemMatrix[i][tempPoints]);
        }
      }
      return "";
  }

  private String decode(int goal, int time) {
      return "";
  }

}
