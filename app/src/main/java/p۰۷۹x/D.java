package p۰۷۹x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final D f۱۱۷۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final D f۱۱۷۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final D f۱۱۷۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ D[] f۱۱۷۸۶k;

    static {
        D d3 = new D("Cursor", 0);
        f۱۱۷۸۳h = d3;
        D d4 = new D("SelectionStart", 1);
        f۱۱۷۸۴i = d4;
        D d5 = new D("SelectionEnd", 2);
        f۱۱۷۸۵j = d5;
        f۱۱۷۸۶k = new D[]{d3, d4, d5};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f۱۱۷۸۶k.clone();
    }
}
