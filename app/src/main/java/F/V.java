package F;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V f۱۹۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ V[] f۱۹۷۴i;

    /* JADX INFO: Fake field, exist only in values array */
    V EF0;

    static {
        V v3 = new V("Filled", 0);
        V v4 = new V("Outlined", 1);
        f۱۹۷۳h = v4;
        f۱۹۷۴i = new V[]{v3, v4};
    }

    public static V valueOf(String str) {
        return (V) Enum.valueOf(V.class, str);
    }

    public static V[] values() {
        return (V[]) f۱۹۷۴i.clone();
    }
}
