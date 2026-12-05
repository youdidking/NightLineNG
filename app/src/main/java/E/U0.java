package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Q0 f۱۱۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۳۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۱۳۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۴۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۱۴۱n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(Q0 q3, boolean z3, boolean z4, p۰۴۱l2.e eVar, boolean z5, P.a aVar) {
        super(2);
        this.f۱۱۳۶i = q3;
        this.f۱۱۳۷j = z3;
        this.f۱۱۳۸k = z4;
        this.f۱۱۳۹l = eVar;
        this.f۱۱۴۰m = z5;
        this.f۱۱۴۱n = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        long j3;
        T.q clearAndSetSemanticsElement;
        C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r11.F()) {
            r11.U();
        } else {
            boolean z3 = this.f۱۱۳۸k;
            boolean z4 = this.f۱۱۳۷j;
            Q0 q3 = this.f۱۱۳۶i;
            if (z3) {
                j3 = z4 ? q3.f۱۰۷۰a : q3.f۱۰۷۳d;
            } else {
                j3 = q3.f۱۰۷۵f;
            }
            H.Y0 y0A = p۰۳۸l.L.a(j3, AbstractC۰۶۱۶e.i(100, 0, null, 6), null, r11, 48, 12);
            if (this.f۱۱۳۹l == null || !(this.f۱۱۴۰m || z4)) {
                clearAndSetSemanticsElement = T.n.f۶۴۶۹b;
            } else {
                AtomicInteger atomicInteger = p۰۸۸z0.l.f۱۲۳۹۲a;
                clearAndSetSemanticsElement = new ClearAndSetSemanticsElement();
            }
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
            int i3 = r11.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r3 = r11.n();
            T.q qVarD = T.a.d(r11, clearAndSetSemanticsElement);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r11.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r11.d0();
            if (r11.f۲۸۰۹O) {
                r11.m(r4);
            } else {
                r11.m0();
            }
            C۰۱۸۱d.V(r11, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r11, r3, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r11.f۲۸۰۹O || !p۰۴۵m2.j.a(r11.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r11, i3, r5);
            }
            C۰۱۸۱d.V(r11, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            C۰۱۸۱d.a(A.f۸۸۹a.a(new p۰۰۱a0.u(((p۰۰۱a0.u) y0A.getValue()).f۶۹۸۴a)), this.f۱۱۴۱n, r11, 8);
            r11.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
