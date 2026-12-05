package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f۳۴۵۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F f۳۴۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final F f۳۴۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final F f۳۴۵۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ F[] f۳۴۶۰l;

    static {
        F f3 = new F("IDLE", 0);
        f۳۴۵۶h = f3;
        F f4 = new F("STARTING", 1);
        f۳۴۵۷i = f4;
        F f5 = new F("RUNNING", 2);
        f۳۴۵۸j = f5;
        F f6 = new F("STOPPING", 3);
        f۳۴۵۹k = f6;
        F[] fArr = {f3, f4, f5, f6};
        f۳۴۶۰l = fArr;
        Y0.d.v(fArr);
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) f۳۴۶۰l.clone();
    }
}
