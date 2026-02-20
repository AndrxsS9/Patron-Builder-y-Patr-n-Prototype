public class StudyPlanBuilder {

    private StudyPlan plan;

    public StudyPlanBuilder(StudyPlan basePlan) {
        this.plan = basePlan.clone();
    }

    public StudyPlanBuilder withCredits(int credits) {
        plan.setTotalCredits(credits);
        return this;
    }

    public StudyPlanBuilder withElectiveFocus(String focus) {
        plan.setElectiveFocus(focus);
        return this;
    }

    public StudyPlan build() {
        return plan;
    }
}