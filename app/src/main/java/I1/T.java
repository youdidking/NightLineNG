package I1;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 I1.T[], still in use, count: 1, list:
  (r0v1 I1.T[]) from 0x0070: INVOKE (r0v1 I1.T[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m)] (LINE:113)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    CLOUDFLARE_GOOGLE(Z1.o.S("1.1.1.1", "8.8.8.8")),
    CLOUDFLARE(Z1.o.S("1.1.1.1", "1.0.0.1")),
    GOOGLE(Z1.o.S("8.8.8.8", "8.8.4.4")),
    ADGUARD(Z1.o.S("94.140.14.14", "94.140.15.15")),
    QUAD9(Z1.o.S("9.9.9.9", "149.112.112.112"));


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۳۵۹۴h;

    static {
        Y0.d.v(tArr);
    }

    public T(List list) {
        super(str, i);
        this.f۳۵۹۴h = list;
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f۳۵۹۳n.clone();
    }
}
