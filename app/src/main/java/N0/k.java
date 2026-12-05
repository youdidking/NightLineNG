package N0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f۴۶۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f۴۶۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ k[] f۴۶۰۹j;

    static {
        k kVar = new k("Ltr", 0);
        f۴۶۰۷h = kVar;
        k kVar2 = new k("Rtl", 1);
        f۴۶۰۸i = kVar2;
        f۴۶۰۹j = new k[]{kVar, kVar2};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f۴۶۰۹j.clone();
    }
}
