package L1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f۴۴۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f۴۴۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ f[] f۴۴۲۹j;

    static {
        f fVar = new f("WORKERS", 0);
        f۴۴۲۷h = fVar;
        f fVar2 = new f("PAGES", 1);
        f۴۴۲۸i = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f۴۴۲۹j = fVarArr;
        Y0.d.v(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f۴۴۲۹j.clone();
    }
}
