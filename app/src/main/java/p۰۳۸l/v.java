package p۰۳۸l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f۸۸۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f۸۸۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f۸۸۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ v[] f۸۸۳۳k;

    static {
        v vVar = new v("PreEnter", 0);
        f۸۸۳۰h = vVar;
        v vVar2 = new v("Visible", 1);
        f۸۸۳۱i = vVar2;
        v vVar3 = new v("PostExit", 2);
        f۸۸۳۲j = vVar3;
        f۸۸۳۳k = new v[]{vVar, vVar2, vVar3};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f۸۸۳۳k.clone();
    }
}
