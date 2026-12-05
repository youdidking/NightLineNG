package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.C[], still in use, count: 1, list:
  (r0v1 J1.C[]) from 0x003c: INVOKE (r0v1 J1.C[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:61)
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
public final class C {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("turbo"),
    f۴۰۶۵j("balanced"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("thorough"),
    f۴۰۶۶k("verified"),
    /* JADX INFO: Fake field, exist only in values array */
    EF51("ironclad");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۰۶۴i = new F2.n(13);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۰۶۸m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۰۶۹h;

    static {
        f۴۰۶۸m = Y0.d.v(new C[]{r0, r1, r2, r3, new C("ironclad")});
    }

    public C(String str) {
        super(str, i);
        this.f۴۰۶۹h = str;
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f۴۰۶۷l.clone();
    }
}
