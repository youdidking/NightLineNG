package E;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class X1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final X1 f۱۱۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X1 f۱۱۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ X1[] f۱۱۹۲j;

    static {
        X1 x3 = new X1("Dismissed", 0);
        f۱۱۹۰h = x3;
        X1 x4 = new X1("ActionPerformed", 1);
        f۱۱۹۱i = x4;
        f۱۱۹۲j = new X1[]{x3, x4};
    }

    public static X1 valueOf(String str) {
        return (X1) Enum.valueOf(X1.class, str);
    }

    public static X1[] values() {
        return (X1[]) f۱۱۹۲j.clone();
    }
}
