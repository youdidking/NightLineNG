package p۰۴۶n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z f۹۳۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Z f۹۳۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ Z[] f۹۳۸۷j;

    static {
        Z z3 = new Z("Default", 0);
        f۹۳۸۵h = z3;
        Z z4 = new Z("UserInput", 1);
        f۹۳۸۶i = z4;
        f۹۳۸۷j = new Z[]{z3, z4, new Z("PreventUserInput", 2)};
    }

    public static Z valueOf(String str) {
        return (Z) Enum.valueOf(Z.class, str);
    }

    public static Z[] values() {
        return (Z[]) f۹۳۸۷j.clone();
    }
}
