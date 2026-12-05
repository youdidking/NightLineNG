package E;

import B.C۰۰۱۵l;
import H.AbstractC۰۱۷۸b0;
import H.C۰۲۰۷q;
import I.C۰۲۴۴a;
import I.C۰۲۴۵b;
import java.util.List;
import java.util.NoSuchElementException;
import p۰۳۸l.C۰۶۰۱f;
import p۰۴۶n.C۰۶۵۴o;
import p۰۵۴p.C۰۶۷۹h;
import p۰۵۴p.C۰۶۸۵k;
import p۰۵۴p.InterfaceC۰۶۷۱d;
import p۰۶۴t.C۰۸۰۵h;
import p۰۶۵t0.AbstractC۰۸۰۸a;
import p۰۶۵t0.ViewOnAttachStateChangeListenerC۰۸۵۱w;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۶z0 extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۰۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۰۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۳۶z0(C۰۲۰۷q r3, C۰۲۴۴a r4, H.G0 g3, AbstractC۰۱۷۸b0 r5) {
        super(0);
        this.f۱۸۰۱i = 2;
        this.f۱۸۰۲j = r3;
        this.f۱۸۰۳k = r4;
        this.f۱۸۰۴l = g3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0268  */
    /* JADX WARN: Code duplicated, block: B:99:0x0277  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Z.d dVarJ0;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        int i3 = 0;
        Object obj = this.f۱۸۰۲j;
        Object obj2 = this.f۱۸۰۳k;
        Object obj3 = this.f۱۸۰۴l;
        switch (this.f۱۸۰۱i) {
            case 0:
                D1 d3 = (D1) obj;
                if (((Boolean) d3.f۹۲۲c.f۲۰۳۹d.i(E1.f۹۲۷h)).booleanValue()) {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj2, null, 0, new C۰۱۳۰x0(d3, null), 3).Q(new C۰۱۳۳y0(d3, (p۰۴۱l2.a) obj3, 0));
                }
                return nVar;
            case 1:
                if (((Boolean) ((D1) obj).f۹۲۲c.f۲۰۳۹d.i(E1.f۹۲۸i)).booleanValue()) {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj2, null, 0, new E0((D1) obj3, null), 3);
                }
                return Boolean.TRUE;
            case 2:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj;
                C۰۲۴۵b r3 = r5.f۲۸۰۶L;
                C۰۲۴۴a r6 = (C۰۲۴۴a) obj2;
                H.G0 g3 = (H.G0) obj3;
                C۰۲۴۴a r4 = r3.f۳۳۵۶b;
                try {
                    r3.f۳۳۵۶b = r6;
                    H.G0 g4 = r5.f۲۸۰۰F;
                    int[] iArr = r5.f۲۸۲۴n;
                    B.X x3 = r5.f۲۸۳۱u;
                    r5.f۲۸۲۴n = null;
                    r5.f۲۸۳۱u = null;
                    try {
                        r5.f۲۸۰۰F = g3;
                        boolean z3 = r3.f۳۳۵۹e;
                        try {
                            r3.f۳۳۵۹e = false;
                            throw null;
                        } catch (Throwable th) {
                            r3.f۳۳۵۹e = z3;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        r5.f۲۸۰۰F = g4;
                        r5.f۲۸۲۴n = iArr;
                        r5.f۲۸۳۱u = x3;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    r3.f۳۳۵۶b = r4;
                    throw th3;
                }
            case 3:
                p۰۶۲s0.G g5 = (p۰۶۲s0.G) obj3;
                ((p۰۴۵m2.u) obj).f۹۳۱۲h = ((C۰۶۵۴o) obj2).f۹۴۶۶x.b(g5.f۱۰۵۰۹h.f(), g5.getLayoutDirection(), g5);
                return nVar;
            case 4:
                C۰۶۸۵k r7 = (C۰۶۸۵k) obj;
                p۰۴۳m0.g gVar = r7.f۹۸۹۰y;
                while (gVar.f۹۲۳۴a.m()) {
                    J.d dVar = gVar.f۹۲۳۴a;
                    if (dVar.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Z.d dVar2 = (Z.d) ((C۰۶۷۹h) dVar.f۴۰۱۳h[dVar.f۴۰۱۵j - 1]).f۹۸۵۹a.invoke();
                    if (!(dVar2 == null ? true : r7.K0(dVar2, r7.C))) {
                        if (r7.f۹۸۸۴B) {
                            dVarJ0 = r7.J0();
                            if (dVarJ0 == null && r7.K0(dVarJ0, r7.C)) {
                                r7.f۹۸۸۴B = false;
                            }
                        }
                        ((p۰۵۴p.d1) obj2).f۹۸۴۷e = C۰۶۸۵k.I0(r7, (InterfaceC۰۶۷۱d) obj3);
                        return nVar;
                    }
                    ((C۰۶۷۹h) dVar.o(dVar.f۴۰۱۵j - 1)).f۹۸۶۰b.resumeWith(nVar);
                }
                if (r7.f۹۸۸۴B) {
                    dVarJ0 = r7.J0();
                    if (dVarJ0 == null && r7.K0(dVarJ0, r7.C)) {
                        r7.f۹۸۸۴B = false;
                    }
                }
                ((p۰۵۴p.d1) obj2).f۹۸۴۷e = C۰۶۸۵k.I0(r7, (InterfaceC۰۶۷۱d) obj3);
                return nVar;
            case 5:
                p۰۶۱s.g gVar2 = (p۰۶۱s.g) ((H.Y0) obj).getValue();
                p۰۶۱s.v vVar = (p۰۶۱s.v) obj2;
                p۰۶۰r2.d dVar3 = (p۰۶۰r2.d) ((p۰۶۴t.t) vVar.f۱۰۴۴۰d.f۷۳۱e).getValue();
                C۰۰۱۵l r8 = new C۰۰۱۵l();
                C۰۰۱۵l r9 = gVar2.f۱۰۳۳۳a;
                int i4 = dVar3.f۱۰۳۰۱h;
                if (i4 < 0) {
                    throw new IllegalStateException("negative nearestRange.first".toString());
                }
                int iMin = Math.min(dVar3.f۱۰۳۰۲i, r9.f۳۲۰a - 1);
                if (iMin < i4) {
                    p۰۳۱j.v vVar2 = p۰۳۱j.C.f۸۵۵۰a;
                    p۰۴۵m2.j.d(vVar2, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                    r8.f۳۲۱b = vVar2;
                    r8.f۳۲۲c = new Object[0];
                    r8.f۳۲۰a = 0;
                } else {
                    int i5 = (iMin - i4) + 1;
                    r8.f۳۲۲c = new Object[i5];
                    r8.f۳۲۰a = i4;
                    p۰۳۱j.v vVar3 = new p۰۳۱j.v(i5);
                    C۰۶۰۱f r10 = new C۰۶۰۱f(i4, iMin, vVar3, r8);
                    r9.d(i4);
                    r9.d(iMin);
                    if (iMin < i4) {
                        throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i4 + ')').toString());
                    }
                    J.d dVar4 = (J.d) r9.f۳۲۱b;
                    int i6 = X.d.i(i4, dVar4);
                    int i7 = ((C۰۸۰۵h) dVar4.f۴۰۱۳h[i6]).f۱۰۹۵۱a;
                    while (i7 <= iMin) {
                        C۰۸۰۵h r11 = (C۰۸۰۵h) dVar4.f۴۰۱۳h[i6];
                        r10.i(r11);
                        i7 += r11.f۱۰۹۵۲b;
                        i6++;
                    }
                    r8.f۳۲۱b = vVar3;
                }
                return new p۰۶۱s.i(vVar, gVar2, (p۰۶۱s.c) obj3, r8);
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۶۲s0.J j3 = (p۰۶۲s0.J) obj;
                p۰۶۲s0.N n3 = j3.f۱۰۵۱۹F;
                n3.f۱۰۵۷۵j = 0;
                J.d dVarV = n3.f۱۰۵۶۶a.v();
                int i8 = dVarV.f۴۰۱۵j;
                if (i8 > 0) {
                    Object[] objArr = dVarV.f۴۰۱۳h;
                    int i9 = 0;
                    do {
                        p۰۶۲s0.J j4 = ((p۰۶۲s0.E) objArr[i9]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j4);
                        j4.f۱۰۵۲۱n = j4.f۱۰۵۲۲o;
                        j4.f۱۰۵۲۲o = Integer.MAX_VALUE;
                        if (j4.f۱۰۵۲۳p == 2) {
                            j4.f۱۰۵۲۳p = 3;
                        }
                        i9++;
                    } while (i9 < i8);
                }
                p۰۶۲s0.N n4 = j3.f۱۰۵۱۹F;
                J.d dVarV2 = n4.f۱۰۵۶۶a.v();
                int i10 = dVarV2.f۴۰۱۵j;
                if (i10 > 0) {
                    Object[] objArr2 = dVarV2.f۴۰۱۳h;
                    int i11 = 0;
                    do {
                        p۰۶۲s0.J j5 = ((p۰۶۲s0.E) objArr2[i11]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j5);
                        j5.f۱۰۵۳۲y.f۱۰۵۰۲d = false;
                        i11++;
                    } while (i11 < i10);
                }
                p۰۶۲s0.Q q3 = j3.G().f۱۰۷۳۴T;
                p۰۶۲s0.N n5 = (p۰۶۲s0.N) obj3;
                if (q3 != null) {
                    boolean z4 = q3.f۱۰۵۹۰o;
                    List listN = n5.f۱۰۵۶۶a.n();
                    int size = listN.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        p۰۶۲s0.Q qO0 = ((p۰۶۲s0.b0) ((p۰۶۲s0.E) listN.get(i12)).C.f۲۸۵۴d).O0();
                        if (qO0 != null) {
                            qO0.f۱۰۵۹۰o = z4;
                        }
                    }
                }
                ((p۰۶۲s0.Q) obj2).z0().j();
                if (j3.G().f۱۰۷۳۴T != null) {
                    List listN2 = n5.f۱۰۵۶۶a.n();
                    int size2 = listN2.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        p۰۶۲s0.Q qO1 = ((p۰۶۲s0.b0) ((p۰۶۲s0.E) listN2.get(i13)).C.f۲۸۵۴d).O0();
                        if (qO1 != null) {
                            qO1.f۱۰۵۹۰o = false;
                        }
                    }
                }
                p۰۶۲s0.E e3 = n4.f۱۰۵۶۶a;
                J.d dVarV3 = e3.v();
                int i14 = dVarV3.f۴۰۱۵j;
                if (i14 > 0) {
                    Object[] objArr3 = dVarV3.f۴۰۱۳h;
                    int i15 = 0;
                    do {
                        p۰۶۲s0.J j6 = ((p۰۶۲s0.E) objArr3[i15]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j6);
                        int i16 = j6.f۱۰۵۲۱n;
                        int i17 = j6.f۱۰۵۲۲o;
                        if (i16 != i17 && i17 == Integer.MAX_VALUE) {
                            j6.p0();
                        }
                        i15++;
                    } while (i15 < i14);
                }
                J.d dVarV4 = e3.v();
                int i18 = dVarV4.f۴۰۱۵j;
                if (i18 > 0) {
                    Object[] objArr4 = dVarV4.f۴۰۱۳h;
                    do {
                        p۰۶۲s0.J j7 = ((p۰۶۲s0.E) objArr4[i3]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j7);
                        p۰۶۲s0.F f3 = j7.f۱۰۵۳۲y;
                        f3.f۱۰۵۰۳e = f3.f۱۰۵۰۲d;
                        i3++;
                    } while (i3 < i18);
                }
                return nVar;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۰۱a0.M m3 = p۰۶۲s0.b0.f۱۰۶۳۷N;
                ((p۰۶۲s0.b0) obj).K0((p۰۰۱a0.r) obj2, (p۰۰۹d0.b) obj3);
                return nVar;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                AbstractC۰۸۰۸a r12 = (AbstractC۰۸۰۸a) obj;
                r12.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC۰۸۵۱w) obj2);
                B.r rVar = (B.r) obj3;
                p۰۴۵m2.j.f(rVar, "listener");
                X.k.A(r12).f۸۰۹۱a.remove(rVar);
                return nVar;
            default:
                p۰۶۸u.i iVar = (p۰۶۸u.i) obj;
                Z.d dVarI0 = p۰۶۸u.i.I0(iVar, (p۰۶۲s0.b0) ((p۰۵۶q0.r) obj2), (p۰۴۱l2.a) obj3);
                if (dVarI0 == null) {
                    return null;
                }
                C۰۶۸۵k r13 = iVar.f۱۱۵۵۸u;
                if (!N0.j.a(r13.C, 0L)) {
                    return dVarI0.i(r13.M0(dVarI0, r13.C) ^ (-9223372034707292160L));
                }
                throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۳۶z0(Object obj, Object obj2, Object obj3, int i3) {
        super(0);
        this.f۱۸۰۱i = i3;
        this.f۱۸۰۲j = obj;
        this.f۱۸۰۳k = obj2;
        this.f۱۸۰۴l = obj3;
    }
}
