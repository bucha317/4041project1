public class Assignment {

    private int time;
    private int points;
    private String name;

  /**
   * Assignment constructor.
   *
   * @param name name of assignment.
   * @param time time used to complete assignment.
   * @param points number of points assignment is worth.
   */
    public Assignment(String name, int time, int points) {
        if (time <= 0) {
            time = 1;
        }
        if(points <= 0) {
            points = 1;
        }
        this.time = time;
        this.points = points;
        this.name = name;
    }

    public int getPoints() {
        return points;
    }

    public int getTime() {
        return time;
    }
    
    public String getName() {
        return name;
    }

  @Override
  public String toString() {
    return name + ": " + points + " points, " + time + " minutes";
  }
}
