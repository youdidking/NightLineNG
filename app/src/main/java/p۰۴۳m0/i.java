package p۰۴۳m0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f۹۲۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f۹۲۳۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f۹۲۴۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ i[] f۹۲۴۱k;

    static {
        i iVar = new i("Initial", 0);
        f۹۲۳۸h = iVar;
        i iVar2 = new i("Main", 1);
        f۹۲۳۹i = iVar2;
        i iVar3 = new i("Final", 2);
        f۹۲۴۰j = iVar3;
        f۹۲۴۱k = new i[]{iVar, iVar2, iVar3};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f۹۲۴۱k.clone();
    }
}
