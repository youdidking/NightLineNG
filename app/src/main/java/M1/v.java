package M1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f۴۵۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f۴۵۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f۴۵۶۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ v[] f۴۵۶۱k;

    static {
        v vVar = new v("Neutral", 0);
        f۴۵۵۸h = vVar;
        v vVar2 = new v("Success", 1);
        f۴۵۵۹i = vVar2;
        v vVar3 = new v("Error", 2);
        f۴۵۶۰j = vVar3;
        v[] vVarArr = {vVar, vVar2, vVar3};
        f۴۵۶۱k = vVarArr;
        Y0.d.v(vVarArr);
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f۴۵۶۱k.clone();
    }
}
