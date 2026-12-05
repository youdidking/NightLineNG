package Y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f۶۷۶۰h;

    /* JADX INFO: Fake field, exist only in values array */
    e EF5;

    static {
        e[] eVarArr = {new e("SYNCHRONIZED", 0), new e("PUBLICATION", 1), new e("NONE", 2)};
        f۶۷۶۰h = eVarArr;
        Y0.d.v(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f۶۷۶۰h.clone();
    }
}
