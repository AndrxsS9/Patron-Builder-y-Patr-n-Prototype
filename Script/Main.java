public class Main {

    public static void main(String[] args) {

        // Base study plan (Prototype)
        StudyPlan basePlan =
                new StudyPlan(
                        "Software Engineering",
                        160,
                        8,
                        "General"
                );

        // Customized study plan using Builder
        StudyPlan customPlan =
                new StudyPlanBuilder(basePlan)
                        .withCredits(140)
                        .withElectiveFocus("Teacher Alex")
                        .build();

        System.out.println(customPlan);
    }
}