package E;

import B0.C۰۰۳۴f;
import H0.C۰۲۲۶a;
import p۰۷۹x.C۰۹۰۰q;

/* JADX INFO: loaded from: classes.dex */
public final class C1 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۰۸i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۱۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۱۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۹۱۲m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(boolean z3, N0.b bVar, p۰۴۱l2.c cVar, boolean z4) {
        super(1);
        this.f۹۰۹j = z3;
        this.f۹۱۱l = bVar;
        this.f۹۱۲m = cVar;
        this.f۹۱۰k = z4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Object obj2 = this.f۹۱۲m;
        Object obj3 = this.f۹۱۱l;
        switch (this.f۹۰۸i) {
            case 0:
                return new D1(this.f۹۰۹j, (N0.b) obj3, (E1) obj, (p۰۴۱l2.c) obj2, this.f۹۱۰k);
            default:
                C۰۰۳۴f r11 = (C۰۰۳۴f) obj;
                if (this.f۹۰۹j || !this.f۹۱۰k) {
                    return Boolean.FALSE;
                }
                p۰۷۹x.O o3 = (p۰۷۹x.O) obj3;
                H0.G g3 = o3.f۱۱۸۲۰e;
                C۰۹۰۰q r5 = o3.f۱۱۸۳۵t;
                Y1.n nVar = null;
                if (g3 != null) {
                    H0.A aR = o3.f۱۱۸۱۹d.r(Z1.o.S(new H0.k(), new C۰۲۲۶a(r11, 1)));
                    g3.a(null, aR);
                    r5.i(aR);
                    nVar = Y1.n.f۶۷۷۲a;
                }
                if (nVar == null) {
                    H0.A a3 = (H0.A) obj2;
                    String str = a3.f۲۹۱۹a.f۴۶۳a;
                    int i3 = B0.I.f۴۳۷c;
                    long j3 = a3.f۲۹۲۰b;
                    int i4 = (int) (j3 >> 32);
                    int i5 = (int) (j3 & 4294967295L);
                    p۰۴۵m2.j.f(str, "<this>");
                    p۰۴۵m2.j.f(r11, "replacement");
                    if (i5 < i4) {
                        throw new IndexOutOfBoundsException("End index (" + i5 + ") is less than start index (" + i4 + ").");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) str, 0, i4);
                    sb.append((CharSequence) r11);
                    sb.append((CharSequence) str, i5, str.length());
                    String string = sb.toString();
                    int length = r11.f۴۶۳a.length() + i4;
                    r5.i(new H0.A(string, p۰۳۶k0.c.u(length, length), 4));
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(boolean z3, boolean z4, p۰۷۹x.O o3, p۰۸۸z0.j jVar, H0.A a3) {
        super(1);
        this.f۹۰۹j = z3;
        this.f۹۱۰k = z4;
        this.f۹۱۱l = o3;
        this.f۹۱۲m = a3;
    }
}
