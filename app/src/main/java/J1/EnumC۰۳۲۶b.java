package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.b[], still in use, count: 1, list:
  (r0v1 J1.b[]) from 0x0036: INVOKE (r0v1 J1.b[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:55)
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
/* JADX INFO: renamed from: J1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۳۲۶b {
    f۴۱۱۷j("off"),
    f۴۱۱۸k("chain"),
    f۴۱۱۹l("reverse"),
    f۴۱۲۰m("only");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۱۱۶i = new F2.n(5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۱۲۲o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۱۲۳h;

    static {
        f۴۱۲۲o = Y0.d.v(new EnumC۰۳۲۶b[]{r0, r1, r2, r3});
    }

    public EnumC۰۳۲۶b(String str) {
        super(str, i);
        this.f۴۱۲۳h = str;
    }

    public static EnumC۰۳۲۶b valueOf(String str) {
        return (EnumC۰۳۲۶b) Enum.valueOf(EnumC۰۳۲۶b.class, str);
    }

    public static EnumC۰۳۲۶b[] values() {
        return (EnumC۰۳۲۶b[]) f۴۱۲۱n.clone();
    }
}
