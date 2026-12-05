package E;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class E1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final E1 f۹۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final E1 f۹۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final E1 f۹۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ E1[] f۹۳۰k;

    static {
        E1 e3 = new E1("Hidden", 0);
        f۹۲۷h = e3;
        E1 e4 = new E1("Expanded", 1);
        f۹۲۸i = e4;
        E1 e5 = new E1("PartiallyExpanded", 2);
        f۹۲۹j = e5;
        f۹۳۰k = new E1[]{e3, e4, e5};
    }

    public static E1 valueOf(String str) {
        return (E1) Enum.valueOf(E1.class, str);
    }

    public static E1[] values() {
        return (E1[]) f۹۳۰k.clone();
    }
}
