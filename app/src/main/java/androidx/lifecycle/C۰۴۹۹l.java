package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۹۹l {
    public static EnumC۰۵۰۱n a(EnumC۰۵۰۲o r3) {
        p۰۴۵m2.j.f(r3, "state");
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 1) {
            return EnumC۰۵۰۱n.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC۰۵۰۱n.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC۰۵۰۱n.ON_RESUME;
    }
}
