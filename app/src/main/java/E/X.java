package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import java.util.ArrayList;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class X extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۱۸۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(p۰۴۱l2.e eVar, int i3) {
        super(2);
        this.f۱۱۸۵i = i3;
        this.f۱۱۸۶j = eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Q.j jVar;
        switch (this.f۱۱۸۵i) {
            case 0:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r7.F()) {
                    r7.U();
                } else {
                    T.q qVarB = androidx.compose.foundation.layout.c.b(T.n.f۶۴۶۹b, G.f.f۲۲۱۸d, 0.0f, 2);
                    p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i3 = r7.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r3 = r7.n();
                    T.q qVarD = T.a.d(r7, qVarB);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r7.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r7.d0();
                    if (r7.f۲۸۰۹O) {
                        r7.m(r4);
                    } else {
                        r7.m0();
                    }
                    C۰۱۸۱d.V(r7, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r7, r3, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r7.f۲۸۰۹O || !p۰۴۵m2.j.a(r7.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r7, i3, r5);
                    }
                    C۰۱۸۱d.V(r7, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    this.f۱۱۸۶j.invoke(r7, 0);
                    r7.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
                    r8.U();
                } else {
                    T.q qVarB2 = androidx.compose.foundation.layout.c.b(T.n.f۶۴۶۹b, G.f.f۲۲۱۹e, 0.0f, 2);
                    p۰۵۶q0.H hE2 = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i4 = r8.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r8.n();
                    T.q qVarD2 = T.a.d(r8, qVarB2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r8.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r8.d0();
                    if (r8.f۲۸۰۹O) {
                        r8.m(r9);
                    } else {
                        r8.m0();
                    }
                    C۰۱۸۱d.V(r8, hE2, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r8, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r8.f۲۸۰۹O || !p۰۴۵m2.j.a(r8.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r8, i4, r10);
                    }
                    C۰۱۸۱d.V(r8, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    this.f۱۱۸۶j.invoke(r8, 0);
                    r8.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            case 2:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r11.F()) {
                    r11.U();
                } else {
                    this.f۱۱۸۶j.invoke(r11, 0);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                Q.b bVar = (Q.b) obj;
                List list = (List) this.f۱۱۸۶j.invoke(bVar, obj2);
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj3 = list.get(i5);
                    if (obj3 != null && (jVar = bVar.f۶۱۳۶i) != null && !jVar.c(obj3)) {
                        throw new IllegalArgumentException("item can't be saved".toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
        }
    }
}
