package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: I1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۲۵۸c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC۰۲۵۸c f۳۶۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC۰۲۵۸c f۳۶۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC۰۲۵۸c f۳۶۷۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ EnumC۰۲۵۸c[] f۳۶۷۸k;

    static {
        EnumC۰۲۵۸c r3 = new EnumC۰۲۵۸c("UP_TO_DATE", 0);
        f۳۶۷۵h = r3;
        EnumC۰۲۵۸c r4 = new EnumC۰۲۵۸c("UPDATE_AVAILABLE", 1);
        f۳۶۷۶i = r4;
        EnumC۰۲۵۸c r5 = new EnumC۰۲۵۸c("UNKNOWN", 2);
        f۳۶۷۷j = r5;
        EnumC۰۲۵۸c[] r6 = {r3, r4, r5};
        f۳۶۷۸k = r6;
        Y0.d.v(r6);
    }

    public static EnumC۰۲۵۸c valueOf(String str) {
        return (EnumC۰۲۵۸c) Enum.valueOf(EnumC۰۲۵۸c.class, str);
    }

    public static EnumC۰۲۵۸c[] values() {
        return (EnumC۰۲۵۸c[]) f۳۶۷۸k.clone();
    }
}
