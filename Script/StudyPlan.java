public class StudyPlan implements Cloneable {

    private String programName;
    private int totalCredits;
    private int semesters;
    private String electiveFocus;

    public StudyPlan(String programName,
                     int totalCredits,
                     int semesters,
                     String electiveFocus) {
        this.programName = programName;
        this.totalCredits = totalCredits;
        this.semesters = semesters;
        this.electiveFocus = electiveFocus;
    }

    public void setTotalCredits(int totalCredits) {
        this.totalCredits = totalCredits;
    }

    public void setElectiveFocus(String electiveFocus) {
        this.electiveFocus = electiveFocus;
    }

    @Override
    public StudyPlan clone() {
        try {
            return (StudyPlan) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("StudyPlan cloning failed");
        }
    }

    @Override
    public String toString() {
        return "Program: " + programName +
               ", Credits: " + totalCredits +
               ", Semesters: " + semesters +
               ", Focus: " + electiveFocus;
    }
}