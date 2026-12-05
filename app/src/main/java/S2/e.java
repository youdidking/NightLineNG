package S2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f۶۴۰۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f۶۴۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f۶۴۱۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f۶۴۱۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ e[] f۶۴۱۲l;

    static {
        e eVar = new e("scalar", 0);
        f۶۴۰۸h = eVar;
        e eVar2 = new e("sequence", 1);
        f۶۴۰۹i = eVar2;
        e eVar3 = new e("mapping", 2);
        f۶۴۱۰j = eVar3;
        e eVar4 = new e("anchor", 3);
        f۶۴۱۱k = eVar4;
        f۶۴۱۲l = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f۶۴۱۲l.clone();
    }
}
