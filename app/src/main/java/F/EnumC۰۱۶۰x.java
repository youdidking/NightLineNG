package F;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: F.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۱۶۰x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC۰۱۶۰x f۲۰۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC۰۱۶۰x f۲۰۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC۰۱۶۰x f۲۰۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ EnumC۰۱۶۰x[] f۲۰۷۳k;

    static {
        EnumC۰۱۶۰x r3 = new EnumC۰۱۶۰x("Focused", 0);
        f۲۰۷۰h = r3;
        EnumC۰۱۶۰x r4 = new EnumC۰۱۶۰x("UnfocusedEmpty", 1);
        f۲۰۷۱i = r4;
        EnumC۰۱۶۰x r5 = new EnumC۰۱۶۰x("UnfocusedNotEmpty", 2);
        f۲۰۷۲j = r5;
        f۲۰۷۳k = new EnumC۰۱۶۰x[]{r3, r4, r5};
    }

    public static EnumC۰۱۶۰x valueOf(String str) {
        return (EnumC۰۱۶۰x) Enum.valueOf(EnumC۰۱۶۰x.class, str);
    }

    public static EnumC۰۱۶۰x[] values() {
        return (EnumC۰۱۶۰x[]) f۲۰۷۳k.clone();
    }
}
