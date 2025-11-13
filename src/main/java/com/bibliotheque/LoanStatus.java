public enum LoanStatus {
    ONGOING,
    RETURNED,
    LATE;

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }

    public boolean canTransitionTo(LoanStatus next) {
        switch (this) {
            case ONGOING: return next == RETURNED || next == LATE;
            case LATE: return next == RETURNED;
            case RETURNED: return false;
            default: return false;
        }
    }
}
