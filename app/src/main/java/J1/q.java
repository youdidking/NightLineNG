package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.q[], still in use, count: 1, list:
  (r0v1 J1.q[]) from 0x004e: INVOKE (r0v1 J1.q[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:79)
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
public final class q {
    f۴۱۹۸j("auto"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("off"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("light"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("firewall"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("balanced"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("gfw"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("aggressive");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۱۹۷i = new F2.n(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۲۰۰l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۲۰۱h;

    static {
        f۴۲۰۰l = Y0.d.v(new q[]{r0, new q("off"), new q("light"), new q("firewall"), new q("balanced"), new q("gfw"), new q("aggressive")});
    }

    public q(String str) {
        super(str, i);
        this.f۴۲۰۱h = str;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f۴۱۹۹k.clone();
    }
}
