package H;

/* JADX INFO: renamed from: H.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۰۹r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f۲۸۳۹a;

    public AbstractC۰۲۰۹r0(p۰۴۱l2.a aVar) {
        this.f۲۸۳۹a = new W(aVar);
    }

    public abstract C۰۲۱۱s0 a(Object obj);

    public b1 b() {
        return this.f۲۸۳۹a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 H.b1) = (r5v9 H.b1), (r5v10 H.b1) binds: [B:21:0x0041, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final b1 c(C۰۲۱۱s0 r4, b1 b1Var) {
        b1 b1Var2;
        b1 a1Var;
        b1 b1Var3 = null;
        b1Var3 = null;
        b1Var3 = null;
        b1Var3 = null;
        b1Var3 = null;
        b1Var3 = null;
        if (b1Var instanceof L) {
            if (r4.f۲۸۴۳d) {
                L l3 = (L) b1Var;
                l3.f۲۶۶۰a.setValue(r4.a());
                b1Var3 = l3;
            }
        } else if (b1Var instanceof a1) {
            if ((r4.f۲۸۴۱b || r4.f۲۸۴۴e != null) && !r4.f۲۸۴۳d) {
                a1 a1Var2 = (a1) b1Var;
                boolean zA = p۰۴۵m2.j.a(r4.a(), a1Var2.f۲۷۳۵a);
                b1Var2 = a1Var2;
                if (zA) {
                    b1Var3 = b1Var2;
                }
            }
        } else if (b1Var instanceof B) {
            r4.getClass();
            B b3 = (B) b1Var;
            p۰۴۱l2.c cVar = b3.f۲۵۵۹a;
            b1Var2 = b3;
            if (cVar == null) {
                b1Var3 = b1Var2;
            }
        }
        if (b1Var3 != null) {
            return b1Var3;
        }
        if (r4.f۲۸۴۳d) {
            O0 o3 = r4.f۲۸۴۲c;
            if (o3 == null) {
                o3 = X.f۲۷۲۶m;
            }
            a1Var = new L(C۰۱۸۱d.O(r4.f۲۸۴۴e, o3));
        } else {
            a1Var = new a1(r4.a());
        }
        return a1Var;
    }
}
