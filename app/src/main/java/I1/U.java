package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final U f۳۵۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final U f۳۵۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final U f۳۵۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final U f۳۵۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final U f۳۶۰۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ U[] f۳۶۰۱m;

    static {
        U u3 = new U("OFFICIAL_V4", 0);
        f۳۵۹۶h = u3;
        U u4 = new U("OFFICIAL_V4_BACKUP", 1);
        f۳۵۹۷i = u4;
        U u5 = new U("OFFICIAL_V6", 2);
        f۳۵۹۸j = u5;
        U u6 = new U("ZEROTRUST", 3);
        f۳۵۹۹k = u6;
        U u7 = new U("RANDOM_OFFICIAL", 4);
        f۳۶۰۰l = u7;
        U[] uArr = {u3, u4, u5, u6, u7};
        f۳۶۰۱m = uArr;
        Y0.d.v(uArr);
    }

    public static U valueOf(String str) {
        return (U) Enum.valueOf(U.class, str);
    }

    public static U[] values() {
        return (U[]) f۳۶۰۱m.clone();
    }
}
