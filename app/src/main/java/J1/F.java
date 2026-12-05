package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.F[], still in use, count: 1, list:
  (r0v1 J1.F[]) from 0x0026: INVOKE (r0v1 J1.F[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:39)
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
public final class F {
    f۴۰۸۰j("auto"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("only"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("off");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۰۷۹i = new F2.n(15);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۰۸۲l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۰۸۳h;

    static {
        f۴۰۸۲l = Y0.d.v(new F[]{r0, new F("only"), new F("off")});
    }

    public F(String str) {
        super(str, i);
        this.f۴۰۸۳h = str;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) f۴۰۸۱k.clone();
    }
}
