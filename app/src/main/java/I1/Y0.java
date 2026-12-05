package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y0 f۳۶۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y0 f۳۶۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ Y0[] f۳۶۴۲j;

    static {
        Y0 y3 = new Y0("BASELINE", 0);
        f۳۶۴۰h = y3;
        Y0 y4 = new Y0("FRAGMENT", 1);
        f۳۶۴۱i = y4;
        Y0[] y0Arr = {y3, y4};
        f۳۶۴۲j = y0Arr;
        Y0.d.v(y0Arr);
    }

    public static Y0 valueOf(String str) {
        return (Y0) Enum.valueOf(Y0.class, str);
    }

    public static Y0[] values() {
        return (Y0[]) f۳۶۴۲j.clone();
    }
}
