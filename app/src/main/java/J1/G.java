package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.G[], still in use, count: 1, list:
  (r0v1 J1.G[]) from 0x001e: INVOKE (r0v1 J1.G[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:31)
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
public final class G {
    f۴۰۸۵j("h3"),
    f۴۰۸۶k("h2");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۰۸۴i = new F2.n(16);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۰۸۸m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۰۸۹h;

    static {
        f۴۰۸۸m = Y0.d.v(new G[]{r0, r1});
    }

    public G(String str) {
        super(str, i);
        this.f۴۰۸۹h = str;
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f۴۰۸۷l.clone();
    }
}
