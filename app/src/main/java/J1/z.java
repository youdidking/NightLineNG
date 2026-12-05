package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.z[], still in use, count: 1, list:
  (r0v1 J1.z[]) from 0x0028: INVOKE (r0v1 J1.z[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:41)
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
public final class z {
    f۴۲۴۱j("auto"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("cdn"),
    f۴۲۴۲k("direct");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۲۴۰i = new F2.n(12);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۲۴۴m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۲۴۵h;

    static {
        f۴۲۴۴m = Y0.d.v(new z[]{r0, r1, r2});
    }

    public z(String str) {
        super(str, i);
        this.f۴۲۴۵h = str;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f۴۲۴۳l.clone();
    }
}
