public enum LoanStatus {
    ONGOING, RETURNED, LATE;

    public boolean canTransitionTo(LoanStatus newStatus) {
        return switch (this) {
            case ONGOING -> newStatus == RETURNED || newStatus == LATE;
            case LATE -> newStatus == RETURNED;
            case RETURNED -> false;
        };
    }

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }
}

