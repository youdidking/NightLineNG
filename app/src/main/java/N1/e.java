package N1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f۴۶۳۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f۴۶۳۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f۴۶۳۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ e[] f۴۶۳۴k;

    static {
        e eVar = new e("PLAIN", 0);
        f۴۶۳۱h = eVar;
        e eVar2 = new e("GOLD", 1);
        f۴۶۳۲i = eVar2;
        e eVar3 = new e("RED", 2);
        f۴۶۳۳j = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f۴۶۳۴k = eVarArr;
        Y0.d.v(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f۴۶۳۴k.clone();
    }
}
