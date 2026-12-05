package p۰۵۴p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final X f۹۷۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X f۹۷۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ X[] f۹۷۹۷j;

    static {
        X x3 = new X("Vertical", 0);
        f۹۷۹۵h = x3;
        X x4 = new X("Horizontal", 1);
        f۹۷۹۶i = x4;
        f۹۷۹۷j = new X[]{x3, x4};
    }

    public static X valueOf(String str) {
        return (X) Enum.valueOf(X.class, str);
    }

    public static X[] values() {
        return (X[]) f۹۷۹۷j.clone();
    }
}
