package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.i[], still in use, count: 1, list:
  (r0v1 J1.i[]) from 0x004e: INVOKE (r0v1 J1.i[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:79)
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
/* JADX INFO: renamed from: J1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۳۳۳i {
    f۴۱۶۰j("all"),
    f۴۱۶۱k("wg"),
    f۴۱۶۲l("masque"),
    f۴۱۶۳m("gool-classic"),
    f۴۱۶۴n("mim"),
    f۴۱۶۵o("gool");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۱۵۹i = new F2.n(8);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۱۶۷q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۱۶۸h;

    static {
        f۴۱۶۷q = Y0.d.v(new EnumC۰۳۳۳i[]{r0, r1, r2, r3, r4, r5});
    }

    public EnumC۰۳۳۳i(String str) {
        super(str, i);
        this.f۴۱۶۸h = str;
    }

    public static EnumC۰۳۳۳i valueOf(String str) {
        return (EnumC۰۳۳۳i) Enum.valueOf(EnumC۰۳۳۳i.class, str);
    }

    public static EnumC۰۳۳۳i[] values() {
        return (EnumC۰۳۳۳i[]) f۴۱۶۶p.clone();
    }
}
