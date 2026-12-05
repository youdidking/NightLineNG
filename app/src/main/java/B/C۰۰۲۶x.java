package B;

import E.AbstractC۰۰۹۰j1;
import E.AbstractC۰۰۹۳k1;
import E.C0;
import E.D0;
import E.D1;
import E.L0;
import E.d2;
import G0.C۰۱۶۲b;
import G0.C۰۱۶۸h;
import G0.C۰۱۶۹i;
import G0.C۰۱۷۰j;
import G0.C۰۱۷۲l;
import G0.C۰۱۷۳m;
import H.B0;
import H.C۰۱۸۷g;
import H.C۰۱۸۹h;
import H.C۰۱۹۸l0;
import H.C۰۲۱۶v;
import H.EnumC۰۲۱۷v0;
import H.Y0;
import H0.C۰۲۲۶a;
import H0.C۰۲۳۱f;
import H0.C۰۲۳۲g;
import H0.C۰۲۳۳h;
import H0.InterfaceC۰۲۳۴i;
import android.content.ClipDescription;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import io.nekohasekai.libbox.Libbox;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۸o;
import p۰۳۸l.C۰۶۰۶k;
import p۰۳۸l.C۰۶۰۷l;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.C۰۶۲۲k;
import p۰۴۲m.InterfaceC۰۶۳۶z;
import p۰۴۲m.m0;
import p۰۴۲m.n0;
import p۰۵۸r.C۰۷۶۴y;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۹x.C۰۸۹۲i;

/* JADX INFO: renamed from: B.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۶x extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۳۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۳۶۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۰۲۶x(Object obj, int i3, Object obj2) {
        super(1);
        this.f۳۶۰i = i3;
        this.f۳۶۱j = obj;
        this.f۳۶۲k = obj2;
    }

    private final Object a(Object obj) {
        C۰۱۸۹h r4 = (C۰۱۸۹h) this.f۳۶۱j;
        Object obj2 = r4.f۲۷۵۶i;
        C۰۱۸۷g r3 = (C۰۱۸۷g) this.f۳۶۲k;
        synchronized (obj2) {
            r4.f۲۷۵۸k.remove(r3);
            if (r4.f۲۷۵۸k.isEmpty()) {
                r4.f۲۷۶۰m.set(0);
            }
        }
        return Y1.n.f۶۷۷۲a;
    }

    private final Object b(Object obj) {
        H.U u3 = (H.U) this.f۳۶۱j;
        Object obj2 = u3.f۲۷۰۰b;
        InterfaceC۰۸۶۴f r3 = (InterfaceC۰۸۶۴f) this.f۳۶۲k;
        synchronized (obj2) {
            ((List) u3.f۲۷۰۱c).remove(r3);
        }
        return Y1.n.f۶۷۷۲a;
    }

    private final Object c(Object obj) {
        Throwable th = (Throwable) obj;
        B0 b3 = (B0) this.f۳۶۱j;
        Object obj2 = b3.f۲۵۶۳b;
        Throwable th2 = (Throwable) this.f۳۶۲k;
        synchronized (obj2) {
            if (th2 == null) {
                th2 = null;
            } else if (th != null) {
                try {
                    if (th instanceof CancellationException) {
                        th = null;
                    }
                    if (th != null) {
                        X.d.k(th2, th);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            b3.f۲۵۶۵d = th2;
            p۰۹۰z2.V v3 = b3.f۲۵۷۹r;
            EnumC۰۲۱۷v0 r3 = EnumC۰۲۱۷v0.f۲۸۸۷h;
            v3.getClass();
            v3.l(null, r3);
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039e  */
    /* JADX WARN: Code duplicated, block: B:153:0x03af  */
    /* JADX WARN: Code duplicated, block: B:155:0x03be  */
    /* JADX WARN: Code duplicated, block: B:178:0x040d  */
    /* JADX WARN: Code duplicated, block: B:181:0x041e  */
    /* JADX WARN: Code duplicated, block: B:183:0x042d  */
    /* JADX WARN: Code duplicated, block: B:206:0x047e  */
    /* JADX WARN: Code duplicated, block: B:209:0x048f  */
    /* JADX WARN: Code duplicated, block: B:211:0x049e  */
    /* JADX WARN: Code duplicated, block: B:215:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:217:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:226:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:230:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:231:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:233:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:238:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:241:0x050a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0519  */
    /* JADX WARN: Code duplicated, block: B:342:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:343:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:410:0x0929  */
    /* JADX WARN: Code duplicated, block: B:411:0x092b  */
    /* JADX WARN: Code duplicated, block: B:447:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x04f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x051c A[SYNTHETIC] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean z3;
        boolean z4;
        InterfaceC۰۸۱۹f0 r3;
        Y1.g gVar;
        Object l3;
        Object objC;
        C۰۱۶۹i r10;
        Object objS;
        ArrayList arrayList;
        int size;
        int i3;
        G0.z zVar;
        int size2;
        G0.z zVar2;
        G0.z zVar3;
        int i4;
        int size3;
        int i5;
        Object obj2;
        G0.z zVar4;
        int iG;
        int i6;
        Object obj3;
        int size4;
        int i7;
        Object obj4;
        int size5;
        int i8;
        Object obj5;
        G0.M m3;
        Typeface typefaceF;
        String strConcat;
        StringBuilder sb;
        int i9;
        int i10 = 3;
        int i11 = 2;
        int i12 = 0;
        int i13 = 1;
        switch (this.f۳۶۰i) {
            case 0:
                p۰۴۳m0.r rVar = (p۰۴۳m0.r) obj;
                if (((X) this.f۳۶۱j).k(rVar.f۹۲۵۳c, (r) this.f۳۶۲k)) {
                    rVar.a();
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                p۰۵۰o.i iVar = (p۰۵۰o.i) obj;
                Z z5 = (Z) this.f۳۶۱j;
                boolean z6 = z5.f۲۳۹f instanceof H0.u;
                boolean z7 = !B0.I.b(z5.l().f۲۹۲۰b);
                C۰۱۹۸l0 r6 = z5.f۲۴۴k;
                boolean z8 = z7 && ((Boolean) r6.getValue()).booleanValue() && !z6;
                C۰۸۹۲i r8 = new C۰۸۹۲i(1);
                p۰۵۰o.n nVar = (p۰۵۰o.n) this.f۳۶۲k;
                p۰۵۰o.i.b(iVar, r8, z8, new d0(nVar, z5, 0));
                p۰۵۰o.i.b(iVar, new C۰۸۹۲i(2), z7 && !z6, new d0(nVar, z5, 1));
                if (((Boolean) r6.getValue()).booleanValue() && (r3 = z5.f۲۴۰g) != null) {
                    ClipDescription primaryClipDescription = ((C۰۸۲۲h) r3).f۱۱۲۳۶a.getPrimaryClipDescription();
                    z3 = true;
                    boolean z9 = primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false;
                    p۰۵۰o.i.b(iVar, new C۰۸۹۲i(3), z9, new d0(nVar, z5, 2));
                    if (B0.I.c(z5.l().f۲۹۲۰b) != z5.l().f۲۹۱۹a.f۴۶۳a.length()) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    p۰۵۰o.i.b(iVar, new C۰۸۹۲i(4), z4, new d0(nVar, z5, i10));
                    return Y1.n.f۶۷۷۲a;
                }
                z3 = true;
                p۰۵۰o.i.b(iVar, new C۰۸۹۲i(3), z9, new d0(nVar, z5, 2));
                if (B0.I.c(z5.l().f۲۹۲۰b) != z5.l().f۲۹۱۹a.f۴۶۳a.length()) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                p۰۵۰o.i.b(iVar, new C۰۸۹۲i(4), z4, new d0(nVar, z5, i10));
                return Y1.n.f۶۷۷۲a;
            case 2:
                p۰۰۱a0.M m4 = (p۰۰۱a0.M) obj;
                float fE = ((D1) this.f۳۶۱j).f۹۲۲c.e();
                float fB = Z.f.b(m4.f۶۹۲۰y);
                if (!Float.isNaN(fE) && !Float.isNaN(fB) && fB != 0.0f) {
                    float fFloatValue = ((Number) ((C۰۶۱۵d) this.f۳۶۲k).d()).floatValue();
                    m4.e(L0.d(m4, fFloatValue));
                    m4.g(L0.e(m4, fFloatValue));
                    m4.m(p۰۰۱a0.K.i(0.5f, (fE + fB) / fB));
                }
                return Y1.n.f۶۷۷۲a;
            case 3:
                p۰۸۸z0.j jVar = (p۰۸۸z0.j) obj;
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۳۵n;
                p۰۶۳s2.e eVar = p۰۸۸z0.s.f۱۲۴۴۹a[9];
                tVar.a(jVar, Float.valueOf(1.0f));
                p۰۸۸z0.s.d(jVar, (String) this.f۳۶۱j);
                jVar.c(p۰۸۸z0.i.f۱۲۳۶۴b, new p۰۸۸z0.a(null, new D0((p۰۴۱l2.a) this.f۳۶۲k, 1)));
                return Y1.n.f۶۷۷۲a;
            case 4:
                p۰۶۲s0.G g3 = (p۰۶۲s0.G) obj;
                long j3 = ((Z.f) ((p۰۴۱l2.a) this.f۳۶۱j).invoke()).f۶۸۰۸a;
                float fD = Z.f.d(j3);
                if (fD > 0.0f) {
                    float fO = g3.O(AbstractC۰۰۹۳k1.f۱۵۳۸a);
                    float fO2 = g3.O(((p۰۵۸r.M) this.f۳۶۲k).c(g3.getLayoutDirection())) - fO;
                    float f3 = 2;
                    float fD2 = (fO * f3) + fD + fO2;
                    N0.k layoutDirection = g3.getLayoutDirection();
                    int[] iArr = AbstractC۰۰۹۰j1.f۱۵۳۴a;
                    int i14 = iArr[layoutDirection.ordinal()];
                    p۰۰۷c0.b bVar = g3.f۱۰۵۰۹h;
                    float fD3 = i14 == 1 ? Z.f.d(bVar.f()) - fD2 : X.k.o(fO2, 0.0f);
                    if (iArr[g3.getLayoutDirection().ordinal()] == 1) {
                        fD2 = Z.f.d(bVar.f()) - X.k.o(fO2, 0.0f);
                    }
                    float f4 = fD2;
                    float fB2 = Z.f.b(j3);
                    float f5 = (-fB2) / f3;
                    float f6 = fB2 / f3;
                    C۰۱۷۲l r4 = bVar.f۷۸۸۲i;
                    long jN = r4.n();
                    r4.h().f();
                    try {
                        ((C۰۱۷۲l) ((X) r4.f۲۴۴۱b).f۲۳۱h).h().s(fD3, f5, f4, f6, 0);
                        g3.a();
                    } finally {
                        r4.h().b();
                        r4.A(jN);
                    }
                } else {
                    g3.a();
                }
                return Y1.n.f۶۷۷۲a;
            case 5:
                ((F.G) this.f۳۶۱j).f۱۹۱۰a.setValue(new C۰۷۶۴y((p۰۵۸r.Z) this.f۳۶۲k, (p۰۵۸r.Z) obj));
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۰۱a0.K.m((p۰۰۷c0.d) obj, (p۰۰۱a0.I) this.f۳۶۱j, ((p۰۰۱a0.v) this.f۳۶۲k).a());
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                X.c cVar = (X.c) obj;
                return cVar.a(new H.Z(i10, new C۰۰۲۶x(((p۰۰۱a0.O) this.f۳۶۱j).b(cVar.f۶۶۶۲h.f(), cVar.f۶۶۶۲h.getLayoutDirection(), cVar), 6, (d2) ((p۰۰۱a0.v) this.f۳۶۲k))));
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                p۰۴۱l2.c cVar2 = (p۰۴۱l2.c) obj;
                G0.q qVar = (G0.q) this.f۳۶۱j;
                G0.u uVar = qVar.f۲۴۴۹d;
                G0.K k2 = (G0.K) this.f۳۶۲k;
                C۰۱۶۲b r15 = qVar.f۲۴۴۶a;
                C0 c3 = qVar.f۲۴۵۱f;
                uVar.getClass();
                G0.p pVar = k2.f۲۳۹۲a;
                if (pVar instanceof G0.s) {
                    List list = ((G0.s) pVar).f۲۴۵۴j;
                    G0.z zVar5 = k2.f۲۳۹۳b;
                    int i15 = k2.f۲۳۹۴c;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    int size6 = list.size();
                    for (int i16 = 0; i16 < size6; i16++) {
                        Object obj6 = list.get(i16);
                        G0.F f7 = (G0.F) obj6;
                        if (p۰۴۵m2.j.a(f7.f۲۳۸۶b, zVar5) && G0.v.a(f7.f۲۳۸۷c, i15)) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (!(!arrayList2.isEmpty())) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size7 = list.size();
                        for (int i17 = 0; i17 < size7; i17++) {
                            Object obj7 = list.get(i17);
                            if (G0.v.a(((G0.F) obj7).f۲۳۸۷c, i15)) {
                                arrayList3.add(obj7);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list = arrayList3;
                        }
                        int iCompareTo = zVar5.compareTo(G0.z.f۲۴۶۳i);
                        int i18 = zVar5.f۲۴۷۰h;
                        if (iCompareTo < 0) {
                            int size8 = list.size();
                            G0.z zVar6 = null;
                            G0.z zVar7 = null;
                            for (int i19 = 0; i19 < size8; i19++) {
                                G0.z zVar8 = ((G0.F) list.get(i19)).f۲۳۸۶b;
                                int iG2 = p۰۴۵m2.j.g(zVar8.f۲۴۷۰h, i18);
                                int i20 = zVar8.f۲۴۷۰h;
                                if (iG2 < 0) {
                                    if (zVar6 == null || p۰۴۵m2.j.g(i20, zVar6.f۲۴۷۰h) > 0) {
                                        zVar6 = zVar8;
                                    }
                                } else if (p۰۴۵m2.j.g(i20, i18) <= 0) {
                                    zVar6 = zVar8;
                                    zVar7 = zVar6;
                                    if (zVar6 == null) {
                                        zVar6 = zVar7;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size5 = list.size();
                                    for (i8 = 0; i8 < size5; i8++) {
                                        obj5 = list.get(i8);
                                        if (p۰۴۵m2.j.a(((G0.F) obj5).f۲۳۸۶b, zVar6)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                } else if (zVar7 == null || p۰۴۵m2.j.g(i20, zVar7.f۲۴۷۰h) < 0) {
                                    zVar7 = zVar8;
                                }
                            }
                            if (zVar6 == null) {
                                zVar6 = zVar7;
                            }
                            arrayList = new ArrayList(list.size());
                            size5 = list.size();
                            while (i8 < size5) {
                                obj5 = list.get(i8);
                                if (p۰۴۵m2.j.a(((G0.F) obj5).f۲۳۸۶b, zVar6)) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            G0.z zVar9 = G0.z.f۲۴۶۴j;
                            if (zVar5.compareTo(zVar9) > 0) {
                                int size9 = list.size();
                                G0.z zVar10 = null;
                                G0.z zVar11 = null;
                                for (int i21 = 0; i21 < size9; i21++) {
                                    G0.z zVar12 = ((G0.F) list.get(i21)).f۲۳۸۶b;
                                    int iG3 = p۰۴۵m2.j.g(zVar12.f۲۴۷۰h, i18);
                                    int i22 = zVar12.f۲۴۷۰h;
                                    if (iG3 < 0) {
                                        if (zVar10 == null || p۰۴۵m2.j.g(i22, zVar10.f۲۴۷۰h) > 0) {
                                            zVar10 = zVar12;
                                        }
                                    } else if (p۰۴۵m2.j.g(i22, i18) <= 0) {
                                        zVar10 = zVar12;
                                        zVar11 = zVar10;
                                        if (zVar11 != null) {
                                            zVar10 = zVar11;
                                        }
                                        arrayList = new ArrayList(list.size());
                                        size4 = list.size();
                                        for (i7 = 0; i7 < size4; i7++) {
                                            obj4 = list.get(i7);
                                            if (p۰۴۵m2.j.a(((G0.F) obj4).f۲۳۸۶b, zVar10)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    } else if (zVar11 == null || p۰۴۵m2.j.g(i22, zVar11.f۲۴۷۰h) < 0) {
                                        zVar11 = zVar12;
                                    }
                                }
                                if (zVar11 != null) {
                                    zVar10 = zVar11;
                                }
                                arrayList = new ArrayList(list.size());
                                size4 = list.size();
                                while (i7 < size4) {
                                    obj4 = list.get(i7);
                                    if (p۰۴۵m2.j.a(((G0.F) obj4).f۲۳۸۶b, zVar10)) {
                                        arrayList.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = list.size();
                                G0.z zVar13 = null;
                                G0.z zVar14 = null;
                                for (int i23 = 0; i23 < size10; i23++) {
                                    G0.z zVar15 = ((G0.F) list.get(i23)).f۲۳۸۶b;
                                    if (p۰۴۵m2.j.g(zVar15.f۲۴۷۰h, zVar9.f۲۴۷۰h) <= 0) {
                                        int iG4 = p۰۴۵m2.j.g(zVar15.f۲۴۷۰h, i18);
                                        int i24 = zVar15.f۲۴۷۰h;
                                        if (iG4 < 0) {
                                            if (zVar13 == null || p۰۴۵m2.j.g(i24, zVar13.f۲۴۷۰h) > 0) {
                                                zVar13 = zVar15;
                                            }
                                        } else if (p۰۴۵m2.j.g(i24, i18) <= 0) {
                                            zVar13 = zVar15;
                                            zVar14 = zVar13;
                                            if (zVar14 != null) {
                                                zVar13 = zVar14;
                                            }
                                            arrayList = new ArrayList(list.size());
                                            size = list.size();
                                            for (i3 = 0; i3 < size; i3++) {
                                                obj3 = list.get(i3);
                                                if (p۰۴۵m2.j.a(((G0.F) obj3).f۲۳۸۶b, zVar13)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                zVar = G0.z.f۲۴۶۴j;
                                                size2 = list.size();
                                                zVar2 = null;
                                                zVar3 = null;
                                                for (i4 = 0; i4 < size2; i4++) {
                                                    zVar4 = ((G0.F) list.get(i4)).f۲۳۸۶b;
                                                    if (zVar != null || p۰۴۵m2.j.g(zVar4.f۲۴۷۰h, zVar.f۲۴۷۰h) >= 0) {
                                                        iG = p۰۴۵m2.j.g(zVar4.f۲۴۷۰h, i18);
                                                        i6 = zVar4.f۲۴۷۰h;
                                                        if (iG < 0) {
                                                            if (zVar2 != null || p۰۴۵m2.j.g(i6, zVar2.f۲۴۷۰h) > 0) {
                                                                zVar2 = zVar4;
                                                            }
                                                        } else if (p۰۴۵m2.j.g(i6, i18) <= 0) {
                                                            zVar2 = zVar4;
                                                            zVar3 = zVar2;
                                                            if (zVar3 != null) {
                                                                zVar2 = zVar3;
                                                            }
                                                            arrayList = new ArrayList(list.size());
                                                            size3 = list.size();
                                                            for (i5 = 0; i5 < size3; i5++) {
                                                                obj2 = list.get(i5);
                                                                if (p۰۴۵m2.j.a(((G0.F) obj2).f۲۳۸۶b, zVar2)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                        } else if (zVar3 != null || p۰۴۵m2.j.g(i6, zVar3.f۲۴۷۰h) < 0) {
                                                            zVar3 = zVar4;
                                                        }
                                                    }
                                                }
                                                if (zVar3 != null) {
                                                    zVar2 = zVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i5 < size3) {
                                                    obj2 = list.get(i5);
                                                    if (p۰۴۵m2.j.a(((G0.F) obj2).f۲۳۸۶b, zVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (zVar14 == null || p۰۴۵m2.j.g(i24, zVar14.f۲۴۷۰h) < 0) {
                                            zVar14 = zVar15;
                                        }
                                    }
                                }
                                if (zVar14 != null) {
                                    zVar13 = zVar14;
                                }
                                arrayList = new ArrayList(list.size());
                                size = list.size();
                                while (i3 < size) {
                                    obj3 = list.get(i3);
                                    if (p۰۴۵m2.j.a(((G0.F) obj3).f۲۳۸۶b, zVar13)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    zVar = G0.z.f۲۴۶۴j;
                                    size2 = list.size();
                                    zVar2 = null;
                                    zVar3 = null;
                                    while (i4 < size2) {
                                        zVar4 = ((G0.F) list.get(i4)).f۲۳۸۶b;
                                        if (zVar != null) {
                                            iG = p۰۴۵m2.j.g(zVar4.f۲۴۷۰h, i18);
                                            i6 = zVar4.f۲۴۷۰h;
                                            if (iG < 0) {
                                                if (zVar2 != null) {
                                                    zVar2 = zVar4;
                                                } else {
                                                    zVar2 = zVar4;
                                                }
                                            } else if (p۰۴۵m2.j.g(i6, i18) <= 0) {
                                                zVar2 = zVar4;
                                                zVar3 = zVar2;
                                                if (zVar3 != null) {
                                                    zVar2 = zVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i5 < size3) {
                                                    obj2 = list.get(i5);
                                                    if (p۰۴۵m2.j.a(((G0.F) obj2).f۲۳۸۶b, zVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (zVar3 != null) {
                                                zVar3 = zVar4;
                                            } else {
                                                zVar3 = zVar4;
                                            }
                                        } else {
                                            iG = p۰۴۵m2.j.g(zVar4.f۲۴۷۰h, i18);
                                            i6 = zVar4.f۲۴۷۰h;
                                            if (iG < 0) {
                                                if (zVar2 != null) {
                                                    zVar2 = zVar4;
                                                } else {
                                                    zVar2 = zVar4;
                                                }
                                            } else if (p۰۴۵m2.j.g(i6, i18) <= 0) {
                                                zVar2 = zVar4;
                                                zVar3 = zVar2;
                                                if (zVar3 != null) {
                                                    zVar2 = zVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i5 < size3) {
                                                    obj2 = list.get(i5);
                                                    if (p۰۴۵m2.j.a(((G0.F) obj2).f۲۳۸۶b, zVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (zVar3 != null) {
                                                zVar3 = zVar4;
                                            } else {
                                                zVar3 = zVar4;
                                            }
                                        }
                                    }
                                    if (zVar3 != null) {
                                        zVar2 = zVar3;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size3 = list.size();
                                    while (i5 < size3) {
                                        obj2 = list.get(i5);
                                        if (p۰۴۵m2.j.a(((G0.F) obj2).f۲۳۸۶b, zVar2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList;
                    }
                    C۰۱۷۲l r5 = uVar.f۲۴۵۸a;
                    int size11 = arrayList2.size();
                    ArrayList arrayListT = null;
                    int i25 = 0;
                    while (true) {
                        if (i25 < size11) {
                            G0.F f8 = (G0.F) arrayList2.get(i25);
                            int i26 = f8.f۲۳۸۹e;
                            if (p۰۵۳o2.a.O(i26, 0)) {
                                synchronized (((F2.n) r5.f۲۴۴۳d)) {
                                    try {
                                        r15.getClass();
                                        C۰۱۷۰j r7 = new C۰۱۷۰j(f8);
                                        C۰۱۶۹i r9 = (C۰۱۶۹i) ((F0.b) r5.f۲۴۴۱b).a(r7);
                                        if (r9 == null) {
                                            r9 = (C۰۱۶۹i) ((F0.c) r5.f۲۴۴۲c).a(r7);
                                        }
                                        if (r9 != null) {
                                            objC = r9.f۲۴۳۲a;
                                        } else {
                                            try {
                                                objC = r15.c(f8);
                                                C۰۱۷۲l.t(r5, f8, r15, objC);
                                            } catch (Exception e3) {
                                                throw new IllegalStateException("Unable to load font " + f8, e3);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (objC == null) {
                                    throw new IllegalStateException("Unable to load font " + f8);
                                }
                                gVar = new Y1.g(arrayListT, p۰۰۰a.a.k0(k2.f۲۳۹۵d, objC, f8, k2.f۲۳۹۳b, k2.f۲۳۹۴c));
                            } else if (p۰۵۳o2.a.O(i26, 1)) {
                                synchronized (((F2.n) r5.f۲۴۴۳d)) {
                                    try {
                                        r15.getClass();
                                        C۰۱۷۰j r11 = new C۰۱۷۰j(f8);
                                        C۰۱۶۹i r12 = (C۰۱۶۹i) ((F0.b) r5.f۲۴۴۱b).a(r11);
                                        if (r12 == null) {
                                            r12 = (C۰۱۶۹i) ((F0.c) r5.f۲۴۴۲c).a(r11);
                                        }
                                        if (r12 != null) {
                                            objS = r12.f۲۴۳۲a;
                                        } else {
                                            try {
                                                objS = r15.c(f8);
                                            } catch (Throwable th2) {
                                                objS = Y0.d.s(th2);
                                            }
                                            if (objS instanceof Y1.i) {
                                                objS = null;
                                            }
                                            C۰۱۷۲l.t(r5, f8, r15, objS);
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                    break;
                                }
                                if (objS != null) {
                                    gVar = new Y1.g(arrayListT, p۰۰۰a.a.k0(k2.f۲۳۹۵d, objS, f8, k2.f۲۳۹۳b, k2.f۲۳۹۴c));
                                }
                                i25++;
                            } else {
                                if (!p۰۵۳o2.a.O(i26, 2)) {
                                    throw new IllegalStateException("Unknown font type " + f8);
                                }
                                r5.getClass();
                                r15.getClass();
                                C۰۱۷۰j r13 = new C۰۱۷۰j(f8);
                                synchronized (((F2.n) r5.f۲۴۴۳d)) {
                                    r10 = (C۰۱۶۹i) ((F0.b) r5.f۲۴۴۱b).a(r13);
                                    if (r10 == null) {
                                        r10 = (C۰۱۶۹i) ((F0.c) r5.f۲۴۴۲c).a(r13);
                                    }
                                    break;
                                }
                                if (r10 != null) {
                                    Object obj8 = r10.f۲۴۳۲a;
                                    if (obj8 != null) {
                                        gVar = new Y1.g(arrayListT, p۰۰۰a.a.k0(k2.f۲۳۹۵d, obj8, f8, k2.f۲۳۹۳b, k2.f۲۳۹۴c));
                                    }
                                } else if (arrayListT == null) {
                                    arrayListT = Z1.o.T(f8);
                                } else {
                                    arrayListT.add(f8);
                                }
                                i25++;
                            }
                        } else {
                            gVar = new Y1.g(arrayListT, c3.i(k2));
                        }
                    }
                    List list2 = (List) gVar.f۶۷۶۱h;
                    Object obj9 = gVar.f۶۷۶۲i;
                    if (list2 == null) {
                        l3 = new G0.M(obj9, true);
                    } else {
                        C۰۱۶۸h r14 = new C۰۱۶۸h(list2, obj9, k2, uVar.f۲۴۵۸a, cVar2, r15);
                        AbstractC۰۸۸۳z.r(uVar.f۲۴۵۹b, null, 4, new G0.t(r14, null), 1);
                        l3 = new G0.L(r14);
                    }
                } else {
                    l3 = null;
                }
                if (l3 != null) {
                    return l3;
                }
                X x3 = ((G0.q) this.f۳۶۱j).f۲۴۵۰e;
                G0.K k3 = (G0.K) this.f۳۶۲k;
                x3.getClass();
                G0.p pVar2 = k3.f۲۳۹۲a;
                boolean z10 = pVar2 == null ? true : pVar2 instanceof C۰۱۷۳m;
                F2.n nVar2 = (F2.n) x3.f۲۳۱h;
                int i27 = k3.f۲۳۹۴c;
                G0.z zVar16 = k3.f۲۳۹۳b;
                if (!z10) {
                    if (pVar2 instanceof G0.B) {
                        typefaceF = nVar2.f((G0.B) pVar2, zVar16, i27);
                    } else {
                        m3 = null;
                    }
                    if (m3 != null) {
                        return m3;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                typefaceF = nVar2.e(i27, zVar16);
                m3 = new G0.M(typefaceF, true);
                if (m3 != null) {
                    return m3;
                }
                throw new IllegalStateException("Could not load font");
            case 9:
                G0.N n3 = (G0.N) obj;
                p۰۸۷z.s sVar = (p۰۸۷z.s) this.f۳۶۱j;
                F2.n nVar3 = (F2.n) sVar.f۱۲۳۰۵i;
                G0.K k4 = (G0.K) this.f۳۶۲k;
                synchronized (nVar3) {
                    try {
                        if (n3.a()) {
                            ((F0.b) sVar.f۱۲۳۰۶j).b(k4, n3);
                        } else {
                            ((F0.b) sVar.f۱۲۳۰۶j).c(k4);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case 10:
                return a(obj);
            case 11:
                return b(obj);
            case 12:
                return c(obj);
            case 13:
                ((C۰۲۱۶v) this.f۳۶۱j).A(obj);
                p۰۳۱j.B b3 = (p۰۳۱j.B) this.f۳۶۲k;
                if (b3 != null) {
                    b3.a(obj);
                }
                return Y1.n.f۶۷۷۲a;
            case 14:
                InterfaceC۰۲۳۴i r16 = (InterfaceC۰۲۳۴i) obj;
                String str = ((InterfaceC۰۲۳۴i) this.f۳۶۱j) == r16 ? " > " : "   ";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                ((p۰۸۷z.s) this.f۳۶۲k).getClass();
                if (!(r16 instanceof C۰۲۲۶a)) {
                    if (r16 instanceof H0.y) {
                        sb = new StringBuilder("SetComposingTextCommand(text.length=");
                        H0.y yVar = (H0.y) r16;
                        sb.append(yVar.f۳۰۱۱a.f۴۶۳a.length());
                        sb.append(", newCursorPosition=");
                        i9 = yVar.f۳۰۱۲b;
                    } else if ((r16 instanceof H0.x) || (r16 instanceof C۰۲۳۲g) || (r16 instanceof C۰۲۳۳h) || (r16 instanceof H0.z)) {
                        strConcat = r16.toString();
                    } else if (r16 instanceof H0.k) {
                        ((H0.k) r16).getClass();
                        strConcat = "FinishComposingTextCommand()";
                    } else if (r16 instanceof C۰۲۳۱f) {
                        ((C۰۲۳۱f) r16).getClass();
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strB = p۰۴۵m2.v.a(r16.getClass()).b();
                        if (strB == null) {
                            strB = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strB);
                    }
                    sb2.append(strConcat);
                    return sb2.toString();
                }
                sb = new StringBuilder("CommitTextCommand(text.length=");
                C۰۲۲۶a r17 = (C۰۲۲۶a) r16;
                sb.append(r17.f۲۹۵۱a.f۴۶۳a.length());
                sb.append(", newCursorPosition=");
                i9 = r17.f۲۹۵۲b;
                strConcat = A.k.j(sb, i9, ')');
                sb2.append(strConcat);
                return sb2.toString();
            case 15:
                Q0.w wVar = (Q0.w) this.f۳۶۱j;
                wVar.setPositionProvider((Q0.z) this.f۳۶۲k);
                wVar.n();
                return new Q0.h();
            case 16:
                p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
                float f9 = ((T.u) this.f۳۶۲k).f۶۴۹۱u;
                o3.getClass();
                long j4 = p۰۵۳o2.a.j(0, 0);
                p۰۵۶q0.P p3 = (p۰۵۶q0.P) this.f۳۶۱j;
                p۰۵۶q0.O.a(o3, p3);
                p3.e0(N0.h.c(j4, p3.f۱۰۰۴۸l), f9, null);
                return Y1.n.f۶۷۷۲a;
            case 17:
                p۰۵۶q0.O.h((p۰۵۶q0.O) obj, (p۰۵۶q0.P) this.f۳۶۱j, 0, 0, ((C۰۴۵۸o) this.f۳۶۲k).f۶۹۷۱u, 4);
                return Y1.n.f۶۷۷۲a;
            case 18:
                p۰۵۶q0.O.h((p۰۵۶q0.O) obj, (p۰۵۶q0.P) this.f۳۶۱j, 0, 0, ((p۰۰۱a0.P) this.f۳۶۲k).f۶۹۳۵K, 4);
                return Y1.n.f۶۷۷۲a;
            case 19:
                CancellationSignal cancellationSignal = (CancellationSignal) this.f۳۶۱j;
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                ((p۰۷۸w2.X) this.f۳۶۲k).b(null);
                return Y1.n.f۶۷۷۲a;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                p۰۵۶q0.O o4 = (p۰۵۶q0.O) obj;
                float fH = ((p۰۳۸l.u) this.f۳۶۲k).f۸۸۲۸c.h();
                o4.getClass();
                long j5 = p۰۵۳o2.a.j(0, 0);
                p۰۵۶q0.P p4 = (p۰۵۶q0.P) this.f۳۶۱j;
                p۰۵۶q0.O.a(o4, p4);
                p4.e0(N0.h.c(j5, p4.f۱۰۰۴۸l), fH, null);
                return Y1.n.f۶۷۷۲a;
            case 21:
                p۰۴۲m.b0 b0Var = (p۰۴۲m.b0) obj;
                C۰۶۰۷l r18 = (C۰۶۰۷l) this.f۳۶۱j;
                Y0 y3 = (Y0) r18.f۸۸۰۱d.e(b0Var.b());
                long j6 = y3 != null ? ((N0.j) y3.getValue()).f۴۶۰۶a : 0L;
                Y0 y4 = (Y0) r18.f۸۸۰۱d.e(b0Var.c());
                long j7 = y4 != null ? ((N0.j) y4.getValue()).f۴۶۰۶a : 0L;
                p۰۳۸l.M m5 = (p۰۳۸l.M) ((C۰۶۰۶k) this.f۳۶۲k).f۸۷۹۶c.getValue();
                if (m5 != null) {
                    InterfaceC۰۶۳۶z r19 = (InterfaceC۰۶۳۶z) m5.f۸۷۶۵b.invoke(new N0.j(j6), new N0.j(j7));
                    if (r19 != null) {
                        return r19;
                    }
                }
                return AbstractC۰۶۱۶e.h(0.0f, null, 7);
            case 22:
                p۰۴۲m.H h3 = (p۰۴۲m.H) this.f۳۶۱j;
                J.d dVar = h3.f۸۹۵۱a;
                p۰۴۲m.E e4 = (p۰۴۲m.E) this.f۳۶۲k;
                dVar.b(e4);
                h3.f۸۹۵۲b.setValue(Boolean.TRUE);
                return new p۰۴۲m.I(h3, i12, e4);
            case 23:
                C۰۶۲۲k r20 = (C۰۶۲۲k) obj;
                ((p۰۴۱l2.e) this.f۳۶۱j).invoke(r20.f۹۱۳۴e.getValue(), ((m0) this.f۳۶۲k).f۹۱۵۰b.i(r20.f۹۱۳۵f));
                return Y1.n.f۶۷۷۲a;
            case 24:
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۳۶۱j, null, 4, new p۰۴۲m.e0((p۰۴۲m.g0) this.f۳۶۲k, null), 1);
                return new p۰۴۲m.f0(0);
            case 25:
                p۰۴۲m.g0 g0Var = (p۰۴۲m.g0) this.f۳۶۱j;
                R.r rVar2 = g0Var.f۹۱۲۱j;
                p۰۴۲m.g0 g0Var2 = (p۰۴۲m.g0) this.f۳۶۲k;
                rVar2.add(g0Var2);
                return new p۰۴۲m.I(g0Var, i13, g0Var2);
            case 26:
                return new p۰۴۲m.I((p۰۴۲m.g0) this.f۳۶۱j, i11, (p۰۴۲m.a0) this.f۳۶۲k);
            case 27:
                p۰۴۲m.g0 g0Var3 = (p۰۴۲m.g0) this.f۳۶۱j;
                R.r rVar3 = g0Var3.f۹۱۲۰i;
                p۰۴۲m.d0 d0Var = (p۰۴۲m.d0) this.f۳۶۲k;
                rVar3.add(d0Var);
                return new p۰۴۲m.I(g0Var3, i10, d0Var);
            case 28:
                p۰۶۲s0.G g4 = (p۰۶۲s0.G) obj;
                g4.a();
                p۰۰۷c0.d.u(g4, ((p۰۰۱a0.F) this.f۳۶۱j).f۶۸۹۳a, (AbstractC۰۴۵۹p) this.f۳۶۲k, 0.0f, null, 60);
                return Y1.n.f۶۷۷۲a;
            default:
                p۰۶۲s0.G g5 = (p۰۶۲s0.G) obj;
                g5.a();
                p۰۰۷c0.d.u(g5, (p۰۰۱a0.J) this.f۳۶۱j, (AbstractC۰۴۵۹p) this.f۳۶۲k, 0.0f, null, 60);
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۲۶x(p۰۴۱l2.e eVar) {
        super(1);
        this.f۳۶۰i = 23;
        m0 m0Var = n0.f۹۱۵۲a;
        this.f۳۶۱j = eVar;
        this.f۳۶۲k = m0Var;
    }
}
