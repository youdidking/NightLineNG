package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.E[], still in use, count: 1, list:
  (r0v1 J1.E[]) from 0x0034: INVOKE (r0v1 J1.E[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:53)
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
public final class E {
    f۴۰۷۳j("auto"),
    f۴۰۷۴k("first"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("never"),
    f۴۰۷۵l("own");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۰۷۲i = new F2.n(14);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۰۷۷n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۰۷۸h;

    static {
        f۴۰۷۷n = Y0.d.v(new E[]{r0, r1, r2, r3});
    }

    public E(String str) {
        super(str, i);
        this.f۴۰۷۸h = str;
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f۴۰۷۶m.clone();
    }
}
