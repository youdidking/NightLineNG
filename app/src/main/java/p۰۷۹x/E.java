package p۰۷۹x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final E f۱۱۷۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final E f۱۱۷۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final E f۱۱۷۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ E[] f۱۱۷۹۰k;

    static {
        E e3 = new E("None", 0);
        f۱۱۷۸۷h = e3;
        E e4 = new E("Selection", 1);
        f۱۱۷۸۸i = e4;
        E e5 = new E("Cursor", 2);
        f۱۱۷۸۹j = e5;
        f۱۱۷۹۰k = new E[]{e3, e4, e5};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f۱۱۷۹۰k.clone();
    }
}
