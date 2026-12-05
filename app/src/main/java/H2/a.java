package H2;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    FLOW(Boolean.TRUE),
    BLOCK(Boolean.FALSE),
    AUTO(null);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f۳۳۱۷h;

    a(Boolean bool) {
        this.f۳۳۱۷h = bool;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Flow style: '" + this.f۳۳۱۷h + "'";
    }
}
