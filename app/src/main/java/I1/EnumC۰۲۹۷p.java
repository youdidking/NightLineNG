package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۲۹۷p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC۰۲۹۷p f۳۸۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC۰۲۹۷p f۳۸۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC۰۲۹۷p[] f۳۸۷۷j;

    static {
        EnumC۰۲۹۷p r3 = new EnumC۰۲۹۷p("DIRECT", 0);
        f۳۸۷۵h = r3;
        EnumC۰۲۹۷p r4 = new EnumC۰۲۹۷p("TUNNEL", 1);
        f۳۸۷۶i = r4;
        EnumC۰۲۹۷p[] r5 = {r3, r4};
        f۳۸۷۷j = r5;
        Y0.d.v(r5);
    }

    public static EnumC۰۲۹۷p valueOf(String str) {
        return (EnumC۰۲۹۷p) Enum.valueOf(EnumC۰۲۹۷p.class, str);
    }

    public static EnumC۰۲۹۷p[] values() {
        return (EnumC۰۲۹۷p[]) f۳۸۷۷j.clone();
    }
}
