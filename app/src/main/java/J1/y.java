package J1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J1.y[], still in use, count: 1, list:
  (r0v1 J1.y[]) from 0x0061: INVOKE (r0v1 J1.y[]) STATIC call: Y0.d.v(java.lang.Enum[]):f2.b A[MD:(java.lang.Enum[]):f2.b (m), WRAPPED] (LINE:98)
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
public final class y {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("cloudflare"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("fastly"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("cloudfront"),
    /* JADX INFO: Fake field, exist only in values array */
    EF37("psiphon-akamai"),
    /* JADX INFO: Fake field, exist only in values array */
    EF47("psiphon-bunny"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("vercel"),
    /* JADX INFO: Fake field, exist only in values array */
    EF67("github"),
    /* JADX INFO: Fake field, exist only in values array */
    EF77("curated-fronting"),
    /* JADX INFO: Fake field, exist only in values array */
    EF88("legacy-android-overrides");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2.n f۴۲۳۶i = new F2.n(11);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ p۰۱۹f2.b f۴۲۳۸k = Y0.d.v(new y[]{new y("cloudflare"), new y("fastly"), new y("cloudfront"), new y("psiphon-akamai"), new y("psiphon-bunny"), new y("vercel"), new y("github"), new y("curated-fronting"), new y("legacy-android-overrides")});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۲۳۹h;

    static {
    }

    public y(String str) {
        super(str, i);
        this.f۴۲۳۹h = str;
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f۴۲۳۷j.clone();
    }
}
