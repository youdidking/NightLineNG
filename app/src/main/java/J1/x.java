package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.x[], still in use, count: 1, list:
  (r0v1 J1.x[]) from 0x0042: INVOKE (r0v1 J1.x[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:67)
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
public final class x {
    MASQUE(0, "masque"),
    WIREGUARD(1, "wg"),
    GOOL(2, "gool"),
    MIM(3, "mim"),
    WG_OVER_MASQUE(4, "gool");


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final F2.n f۴۲۲۶j = new F2.n(10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۲۳۳q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۲۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۴۲۳۵i;

    static {
        f۴۲۳۳q = Y0.d.v(new x[]{r0, r1, r2, r3, r4});
    }

    public x(int i3, String str) {
        super(str, i3);
        this.f۴۲۳۴h = str;
        this.f۴۲۳۵i = str;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f۴۲۳۲p.clone();
    }

    public final boolean a() {
        return this == MASQUE || this == MIM || this == WG_OVER_MASQUE;
    }

    public final boolean b() {
        return this == GOOL || this == MIM || this == WG_OVER_MASQUE;
    }
}
