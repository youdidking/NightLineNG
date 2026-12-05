package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.h[], still in use, count: 1, list:
  (r0v1 J1.h[]) from 0x0026: INVOKE (r0v1 J1.h[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:39)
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
/* JADX INFO: renamed from: J1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC۰۳۳۲h {
    f۴۱۵۵j("v4"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("v6"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("both");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۱۵۴i = new F2.n(7);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۱۵۷l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۱۵۸h;

    static {
        f۴۱۵۷l = Y0.d.v(new EnumC۰۳۳۲h[]{r0, new EnumC۰۳۳۲h("v6"), new EnumC۰۳۳۲h("both")});
    }

    public EnumC۰۳۳۲h(String str) {
        super(str, i);
        this.f۴۱۵۸h = str;
    }

    public static EnumC۰۳۳۲h valueOf(String str) {
        return (EnumC۰۳۳۲h) Enum.valueOf(EnumC۰۳۳۲h.class, str);
    }

    public static EnumC۰۳۳۲h[] values() {
        return (EnumC۰۳۳۲h[]) f۴۱۵۶k.clone();
    }
}
