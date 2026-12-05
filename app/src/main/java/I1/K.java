package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K f۳۵۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K f۳۵۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final K f۳۵۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ K[] f۳۵۱۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۳۵۱۷l;

    static {
        K k2 = new K("XRAY", 0);
        f۳۵۱۳h = k2;
        K k3 = new K("SINGBOX", 1);
        f۳۵۱۴i = k3;
        K k4 = new K("MIHOMO", 2);
        f۳۵۱۵j = k4;
        K[] kArr = {k2, k3, k4};
        f۳۵۱۶k = kArr;
        f۳۵۱۷l = Y0.d.v(kArr);
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) f۳۵۱۶k.clone();
    }
}
