package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I1.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۲۶۹f1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC۰۲۶۹f1 f۳۷۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC۰۲۶۹f1 f۳۷۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC۰۲۶۹f1 f۳۷۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ EnumC۰۲۶۹f1[] f۳۷۱۴k;

    static {
        EnumC۰۲۶۹f1 r3 = new EnumC۰۲۶۹f1("RESTART", 0);
        f۳۷۱۱h = r3;
        EnumC۰۲۶۹f1 r4 = new EnumC۰۲۶۹f1("START_FROM_INTENT", 1);
        f۳۷۱۲i = r4;
        EnumC۰۲۶۹f1 r5 = new EnumC۰۲۶۹f1("NO_OP", 2);
        f۳۷۱۳j = r5;
        EnumC۰۲۶۹f1[] r6 = {r3, r4, r5};
        f۳۷۱۴k = r6;
        Y0.d.v(r6);
    }

    public static EnumC۰۲۶۹f1 valueOf(String str) {
        return (EnumC۰۲۶۹f1) Enum.valueOf(EnumC۰۲۶۹f1.class, str);
    }

    public static EnumC۰۲۶۹f1[] values() {
        return (EnumC۰۲۶۹f1[]) f۳۷۱۴k.clone();
    }
}
