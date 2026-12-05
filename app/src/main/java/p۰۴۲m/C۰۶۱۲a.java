package p۰۴۲m;

import E.N0;
import G0.C۰۱۷۲l;
import H.C۰۱۹۸l0;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import H0.A;
import H0.B;
import H0.G;
import H0.m;
import H0.v;
import J.d;
import Y1.n;
import Z1.w;
import android.os.Bundle;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۴۵m2.q;
import p۰۴۵m2.r;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۴p.InterfaceC۰۶۶۸b0;
import p۰۵۶q0.Y;
import p۰۶۴t.RunnableC۰۷۹۹b;
import p۰۶۴t.y;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۹x.C۰۸۹۵l;
import p۰۷۹x.O;
import s1.h;
import s1.u;
import s1.z;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۲a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۰۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۴۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۴۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۴۷m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۶۱۲a(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        super(1);
        this.f۹۰۴۳i = i3;
        this.f۹۰۴۴j = obj;
        this.f۹۰۴۵k = obj2;
        this.f۹۰۴۶l = obj3;
        this.f۹۰۴۷m = obj4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean z3;
        switch (this.f۹۰۴۳i) {
            case 0:
                C۰۶۲۲k r14 = (C۰۶۲۲k) obj;
                C۰۶۱۵d r3 = (C۰۶۱۵d) this.f۹۰۴۴j;
                AbstractC۰۶۱۶e.j(r14, r3.f۹۰۶۵c);
                C۰۱۹۸l0 r4 = r14.f۹۱۳۴e;
                Object objA = C۰۶۱۵d.a(r3, r4.getValue());
                boolean zA = j.a(objA, r4.getValue());
                c cVar = (c) this.f۹۰۴۶l;
                if (!zA) {
                    r3.f۹۰۶۵c.f۹۱۴۴i.setValue(objA);
                    ((C۰۶۲۴m) this.f۹۰۴۵k).f۹۱۴۴i.setValue(objA);
                    if (cVar != null) {
                        cVar.i(r3);
                    }
                    r14.f۹۱۳۸i.setValue(Boolean.FALSE);
                    r14.f۹۱۳۳d.invoke();
                    ((q) this.f۹۰۴۷m).f۹۳۰۸h = true;
                } else if (cVar != null) {
                    cVar.i(r3);
                }
                return n.f۶۷۷۲a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                Y0 y3 = (Y0) ((InterfaceC۰۱۸۲d0) this.f۹۰۴۴j).getValue();
                long jLongValue2 = y3 != null ? ((Number) y3.getValue()).longValue() : jLongValue;
                H h3 = (H) this.f۹۰۴۵k;
                long j3 = h3.f۸۹۵۳c;
                d dVar = h3.f۸۹۵۱a;
                InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۹۰۴۷m;
                int i3 = 0;
                r rVar = (r) this.f۹۰۴۶l;
                if (j3 == Long.MIN_VALUE || rVar.f۹۳۰۹h != AbstractC۰۶۱۶e.g(r7.l())) {
                    h3.f۸۹۵۳c = jLongValue;
                    int i4 = dVar.f۴۰۱۵j;
                    if (i4 > 0) {
                        Object[] objArr = dVar.f۴۰۱۳h;
                        int i5 = 0;
                        do {
                            ((E) objArr[i5]).f۸۹۴۲n = true;
                            i5++;
                        } while (i5 < i4);
                    }
                    rVar.f۹۳۰۹h = AbstractC۰۶۱۶e.g(r7.l());
                }
                float f3 = rVar.f۹۳۰۹h;
                if (f3 == 0.0f) {
                    int i6 = dVar.f۴۰۱۵j;
                    if (i6 > 0) {
                        Object[] objArr2 = dVar.f۴۰۱۳h;
                        do {
                            E e3 = (E) objArr2[i3];
                            e3.f۸۹۳۹k.setValue(e3.f۸۹۴۰l.f۹۰۳۲c);
                            e3.f۸۹۴۲n = true;
                            i3++;
                        } while (i3 < i6);
                    }
                } else {
                    long j4 = (long) ((jLongValue2 - h3.f۸۹۵۳c) / f3);
                    int i7 = dVar.f۴۰۱۵j;
                    if (i7 > 0) {
                        Object[] objArr3 = dVar.f۴۰۱۳h;
                        z3 = true;
                        int i8 = 0;
                        do {
                            E e4 = (E) objArr3[i8];
                            if (!e4.f۸۹۴۱m) {
                                e4.f۸۹۴۴p.f۸۹۵۲b.setValue(Boolean.FALSE);
                                if (e4.f۸۹۴۲n) {
                                    e4.f۸۹۴۲n = false;
                                    e4.f۸۹۴۳o = j4;
                                }
                                long j5 = j4 - e4.f۸۹۴۳o;
                                e4.f۸۹۳۹k.setValue(e4.f۸۹۴۰l.b(j5));
                                e4.f۸۹۴۱m = e4.f۸۹۴۰l.f(j5);
                            }
                            if (!e4.f۸۹۴۱m) {
                                z3 = false;
                            }
                            i8++;
                        } while (i8 < i7);
                    } else {
                        z3 = true;
                    }
                    h3.f۸۹۵۴d.setValue(Boolean.valueOf(!z3));
                }
                return n.f۶۷۷۲a;
            case 2:
                C۰۶۲۲k r15 = (C۰۶۲۲k) obj;
                float fFloatValue = ((Number) r15.f۹۱۳۴e.getValue()).floatValue();
                r rVar2 = (r) this.f۹۰۴۴j;
                float f4 = fFloatValue - rVar2.f۹۳۰۹h;
                float fA = ((InterfaceC۰۶۶۸b0) this.f۹۰۴۵k).a(f4);
                rVar2.f۹۳۰۹h = ((Number) r15.f۹۱۳۴e.getValue()).floatValue();
                ((r) this.f۹۰۴۶l).f۹۳۰۹h = ((Number) r15.f۹۱۳۰a.f۹۱۵۰b.i(r15.f۹۱۳۵f)).floatValue();
                if (Math.abs(f4 - fA) > 0.5f) {
                    r15.f۹۱۳۸i.setValue(Boolean.FALSE);
                    r15.f۹۱۳۳d.invoke();
                }
                ((C۰۶۸۹m) this.f۹۰۴۷m).getClass();
                return n.f۶۷۷۲a;
            case 3:
                h hVar = (h) obj;
                j.f(hVar, "it");
                ((q) this.f۹۰۴۷m).f۹۳۰۸h = true;
                ((z) this.f۹۰۴۴j).a((u) this.f۹۰۴۵k, (Bundle) this.f۹۰۴۶l, hVar, w.f۶۸۷۷h);
                return n.f۶۷۷۲a;
            case 4:
                C۰۱۷۲l r16 = new C۰۱۷۲l((p۰۶۴t.q) this.f۹۰۴۵k, (Y) this.f۹۰۴۶l, (RunnableC۰۷۹۹b) this.f۹۰۴۷m, 16);
                y yVar = (y) this.f۹۰۴۴j;
                yVar.f۱۰۹۹۳c = r16;
                return new N0(5, yVar);
            default:
                O o3 = (O) this.f۹۰۴۴j;
                if (o3.b()) {
                    p۰۴۵m2.u uVar = new p۰۴۵m2.u();
                    B2.q qVar = new B2.q(o3.f۱۱۸۱۹d, o3.f۱۱۸۳۵t, uVar);
                    B b3 = (B) this.f۹۰۴۵k;
                    v vVar = b3.f۲۹۲۲a;
                    vVar.b((A) this.f۹۰۴۶l, (m) this.f۹۰۴۷m, qVar, o3.f۱۱۸۳۶u);
                    G g3 = new G(b3, vVar);
                    b3.f۲۹۲۳b.set(g3);
                    uVar.f۹۳۱۲h = g3;
                    o3.f۱۱۸۲۰e = g3;
                }
                return new C۰۸۹۵l();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۲a(q qVar, z zVar, u uVar, Bundle bundle) {
        super(1);
        this.f۹۰۴۳i = 3;
        this.f۹۰۴۷m = qVar;
        this.f۹۰۴۴j = zVar;
        this.f۹۰۴۵k = uVar;
        this.f۹۰۴۶l = bundle;
    }
}
