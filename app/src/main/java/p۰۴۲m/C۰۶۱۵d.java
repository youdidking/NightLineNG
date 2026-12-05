package p۰۴۲m;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import X.k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۵d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f۹۰۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۹۰۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۶۲۴m f۹۰۶۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۶۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۶۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N f۹۰۶۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final P f۹۰۶۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f۹۰۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f۹۰۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f۹۰۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f۹۰۷۳k;

    public C۰۶۱۵d(Object obj, m0 m0Var, Object obj2) {
        this.f۹۰۶۳a = m0Var;
        this.f۹۰۶۴b = obj2;
        C۰۶۲۴m r3 = new C۰۶۲۴m(m0Var, obj, null, 60);
        this.f۹۰۶۵c = r3;
        Boolean bool = Boolean.FALSE;
        X x3 = X.f۲۷۲۶m;
        this.f۹۰۶۶d = C۰۱۸۱d.O(bool, x3);
        this.f۹۰۶۷e = C۰۱۸۱d.O(obj, x3);
        this.f۹۰۶۸f = new N();
        this.f۹۰۶۹g = new P(obj2);
        r rVar = r3.f۹۱۴۵j;
        boolean z3 = rVar instanceof C۰۶۲۵n;
        r rVar2 = z3 ? AbstractC۰۶۱۶e.f۹۰۹۱e : rVar instanceof C۰۶۲۶o ? AbstractC۰۶۱۶e.f۹۰۹۲f : rVar instanceof C۰۶۲۷p ? AbstractC۰۶۱۶e.f۹۰۹۳g : AbstractC۰۶۱۶e.f۹۰۹۴h;
        this.f۹۰۷۰h = rVar2;
        r rVar3 = z3 ? AbstractC۰۶۱۶e.f۹۰۸۷a : rVar instanceof C۰۶۲۶o ? AbstractC۰۶۱۶e.f۹۰۸۸b : rVar instanceof C۰۶۲۷p ? AbstractC۰۶۱۶e.f۹۰۸۹c : AbstractC۰۶۱۶e.f۹۰۹۰d;
        this.f۹۰۷۱i = rVar3;
        this.f۹۰۷۲j = rVar2;
        this.f۹۰۷۳k = rVar3;
    }

    public static final Object a(C۰۶۱۵d r8, Object obj) {
        r rVar = r8.f۹۰۷۰h;
        r rVar2 = r8.f۹۰۷۲j;
        boolean zA = j.a(rVar2, rVar);
        r rVar3 = r8.f۹۰۷۳k;
        if (zA && j.a(rVar3, r8.f۹۰۷۱i)) {
            return obj;
        }
        m0 m0Var = r8.f۹۰۶۳a;
        r rVar4 = (r) m0Var.f۹۱۴۹a.i(obj);
        int iB = rVar4.b();
        boolean z3 = false;
        for (int i3 = 0; i3 < iB; i3++) {
            if (rVar4.a(i3) < rVar2.a(i3) || rVar4.a(i3) > rVar3.a(i3)) {
                rVar4.e(k.r(rVar4.a(i3), rVar2.a(i3), rVar3.a(i3)), i3);
                z3 = true;
            }
        }
        return z3 ? m0Var.f۹۱۵۰b.i(rVar4) : obj;
    }

    public static final void b(C۰۶۱۵d r3) {
        C۰۶۲۴m r4 = r3.f۹۰۶۵c;
        r4.f۹۱۴۵j.d();
        r4.f۹۱۴۶k = Long.MIN_VALUE;
        r3.f۹۰۶۶d.setValue(Boolean.FALSE);
    }

    public static Object c(C۰۶۱۵d r10, Object obj, InterfaceC۰۶۲۳l r12, c cVar, d dVar, int i3) {
        if ((i3 & 2) != 0) {
            r12 = r10.f۹۰۶۹g;
        }
        InterfaceC۰۶۲۳l r3 = r12;
        Object objI = r10.f۹۰۶۳a.f۹۱۵۰b.i(r10.f۹۰۶۵c.f۹۱۴۵j);
        if ((i3 & 8) != 0) {
            cVar = null;
        }
        Object objD = r10.d();
        m0 m0Var = r10.f۹۰۶۳a;
        return N.a(r10.f۹۰۶۸f, new C۰۶۱۳b(r10, objI, new Y(r3, m0Var, objD, obj, (r) m0Var.f۹۱۴۹a.i(objI)), r10.f۹۰۶۵c.f۹۱۴۶k, cVar, null), dVar);
    }

    public final Object d() {
        return this.f۹۰۶۵c.f۹۱۴۴i.getValue();
    }

    public final Object e(d dVar, Object obj) {
        Object objA = N.a(this.f۹۰۶۸f, new C۰۶۱۴c(this, obj, null), dVar);
        return objA == a.f۸۰۵۰h ? objA : n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۶۱۵d(Object obj, m0 m0Var, Object obj2, int i3) {
        this(obj, m0Var, (i3 & 4) != 0 ? null : obj2);
    }
}
