package Y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f۶۷۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f۶۷۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f۶۷۴۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ r[] f۶۷۵۰k;

    static {
        r rVar = new r("Active", 0);
        f۶۷۴۷h = rVar;
        r rVar2 = new r("ActiveParent", 1);
        f۶۷۴۸i = rVar2;
        r rVar3 = new r("Captured", 2);
        r rVar4 = new r("Inactive", 3);
        f۶۷۴۹j = rVar4;
        f۶۷۵۰k = new r[]{rVar, rVar2, rVar3, rVar4};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f۶۷۵۰k.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new B1.c();
            }
        }
        return false;
    }
}
