package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۵۰۱n {
    private static final /* synthetic */ EnumC۰۵۰۱n[] $VALUES;
    public static final C۰۴۹۹l Companion;
    public static final EnumC۰۵۰۱n ON_ANY;
    public static final EnumC۰۵۰۱n ON_CREATE;
    public static final EnumC۰۵۰۱n ON_DESTROY;
    public static final EnumC۰۵۰۱n ON_PAUSE;
    public static final EnumC۰۵۰۱n ON_RESUME;
    public static final EnumC۰۵۰۱n ON_START;
    public static final EnumC۰۵۰۱n ON_STOP;

    static {
        EnumC۰۵۰۱n r3 = new EnumC۰۵۰۱n("ON_CREATE", 0);
        ON_CREATE = r3;
        EnumC۰۵۰۱n r4 = new EnumC۰۵۰۱n("ON_START", 1);
        ON_START = r4;
        EnumC۰۵۰۱n r5 = new EnumC۰۵۰۱n("ON_RESUME", 2);
        ON_RESUME = r5;
        EnumC۰۵۰۱n r6 = new EnumC۰۵۰۱n("ON_PAUSE", 3);
        ON_PAUSE = r6;
        EnumC۰۵۰۱n r7 = new EnumC۰۵۰۱n("ON_STOP", 4);
        ON_STOP = r7;
        EnumC۰۵۰۱n r8 = new EnumC۰۵۰۱n("ON_DESTROY", 5);
        ON_DESTROY = r8;
        EnumC۰۵۰۱n r9 = new EnumC۰۵۰۱n("ON_ANY", 6);
        ON_ANY = r9;
        $VALUES = new EnumC۰۵۰۱n[]{r3, r4, r5, r6, r7, r8, r9};
        Companion = new C۰۴۹۹l();
    }

    public static EnumC۰۵۰۱n valueOf(String str) {
        return (EnumC۰۵۰۱n) Enum.valueOf(EnumC۰۵۰۱n.class, str);
    }

    public static EnumC۰۵۰۱n[] values() {
        return (EnumC۰۵۰۱n[]) $VALUES.clone();
    }

    public final EnumC۰۵۰۲o a() {
        switch (AbstractC۰۵۰۰m.f۷۵۰۵a[ordinal()]) {
            case 1:
            case 2:
                return EnumC۰۵۰۲o.f۷۵۰۸j;
            case 3:
            case 4:
                return EnumC۰۵۰۲o.f۷۵۰۹k;
            case 5:
                return EnumC۰۵۰۲o.f۷۵۱۰l;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC۰۵۰۲o.f۷۵۰۶h;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
