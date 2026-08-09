package teamwedding.Weddingp1.DTO;

public class DashboardSummaryResponse {

    private long totalUsers;
    private long totalWeddings;
    private long totalGuests;
    private long totalBookings;
    private long totalVendors;
    private long totalFood;
    private long totalBudgets;
    private long totalExpenses;
    private long totalThemes;
    private long totalFeedback;

    public DashboardSummaryResponse() {
    }

    public DashboardSummaryResponse(
            long totalUsers,
            long totalWeddings,
            long totalGuests,
            long totalBookings,
            long totalVendors,
            long totalFood,
            long totalBudgets,
            long totalExpenses,
            long totalThemes,
            long totalFeedback) {

        this.totalUsers = totalUsers;
        this.totalWeddings = totalWeddings;
        this.totalGuests = totalGuests;
        this.totalBookings = totalBookings;
        this.totalVendors = totalVendors;
        this.totalFood = totalFood;
        this.totalBudgets = totalBudgets;
        this.totalExpenses = totalExpenses;
        this.totalThemes = totalThemes;
        this.totalFeedback = totalFeedback;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalWeddings() {
        return totalWeddings;
    }

    public void setTotalWeddings(long totalWeddings) {
        this.totalWeddings = totalWeddings;
    }

    public long getTotalGuests() {
        return totalGuests;
    }

    public void setTotalGuests(long totalGuests) {
        this.totalGuests = totalGuests;
    }

    public long getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(long totalBookings) {
        this.totalBookings = totalBookings;
    }

    public long getTotalVendors() {
        return totalVendors;
    }

    public void setTotalVendors(long totalVendors) {
        this.totalVendors = totalVendors;
    }

    public long getTotalFood() {
        return totalFood;
    }

    public void setTotalFood(long totalFood) {
        this.totalFood = totalFood;
    }

    public long getTotalBudgets() {
        return totalBudgets;
    }

    public void setTotalBudgets(long totalBudgets) {
        this.totalBudgets = totalBudgets;
    }

    public long getTotalExpenses() {
        return totalExpenses;
    }

    public void setTotalExpenses(long totalExpenses) {
        this.totalExpenses = totalExpenses;
    }

    public long getTotalThemes() {
        return totalThemes;
    }

    public void setTotalThemes(long totalThemes) {
        this.totalThemes = totalThemes;
    }

    public long getTotalFeedback() {
        return totalFeedback;
    }

    public void setTotalFeedback(long totalFeedback) {
        this.totalFeedback = totalFeedback;
    }
}