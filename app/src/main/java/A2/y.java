package A2;

import E.AbstractC۰۰۶۲a0;
import E.AbstractC۰۱۰۵o1;
import E.AbstractC۰۱۳۴y1;
import E.C۰۱۳۶z0;
import E.D1;
import E.E1;
import H.B0;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.EnumC۰۲۱۷v0;
import H.InterfaceC۰۱۸۲d0;
import android.graphics.RectF;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p۰۰۱a0.K;
import p۰۰۱a0.S;
import p۰۳۸l.F;
import p۰۵۴p.C۰۶۹۸q0;
import p۰۵۴p.C۰۷۰۱s0;
import p۰۵۴p.C۰۷۰۲t;
import p۰۵۴p.M;
import p۰۵۴p.N;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۱f;
import p۰۶۲s0.H;
import p۰۶۲s0.b0;
import p۰۶۲s0.j0;
import p۰۶۵t0.AbstractC۰۸۰۸a;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.X;

/* JADX INFO: loaded from: classes.dex */
public final class y extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۵۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i3, Object obj) {
        super(2);
        this.f۱۵۷i = i3;
        this.f۱۵۸j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0455  */
    /* JADX WARN: Code duplicated, block: B:208:0x047d  */
    /* JADX WARN: Code duplicated, block: B:235:0x050e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x0511  */
    /* JADX WARN: Code duplicated, block: B:240:0x0517  */
    /* JADX WARN: Code duplicated, block: B:253:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0258 A[LOOP:2: B:80:0x021d->B:94:0x0258, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:240:0x0517, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        float fMin2;
        char c3;
        Object objQ0;
        long j3 = 255;
        long j4 = -9187201950435737472L;
        int i3 = 7;
        X x3 = null;
        InterfaceC۰۸۶۴f r12 = null;
        boolean z3 = false;
        switch (this.f۱۵۷i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                c2.g gVar = (c2.g) obj2;
                c2.h key = gVar.getKey();
                c2.g gVarO = ((v) this.f۱۵۸j).f۱۵۱i.O(key);
                if (key != C۰۸۷۹v.f۱۱۷۶۲i) {
                    return Integer.valueOf(gVar != gVarO ? Integer.MIN_VALUE : iIntValue + 1);
                }
                X x4 = (X) gVarO;
                for (X parent = (X) gVar; parent != null; parent = parent.getParent()) {
                    if (parent == x4 || !(parent instanceof B2.u)) {
                        x3 = parent;
                        if (x3 == x4) {
                            if (x4 != null) {
                                iIntValue++;
                            }
                            return Integer.valueOf(iIntValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + x3 + ", expected child of " + x4 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (x3 == x4) {
                    if (x4 != null) {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + x3 + ", expected child of " + x4 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            case 1:
                return Boolean.valueOf(((B.r) this.f۱۵۸j).f(K.E((RectF) obj), K.E((RectF) obj2)));
            case 2:
                N0.i iVar = (N0.i) obj;
                N0.i iVar2 = (N0.i) obj2;
                float f3 = AbstractC۰۰۶۲a0.f۱۲۴۴a;
                int i4 = iVar2.f۴۶۰۲a;
                if (i4 < iVar.f۴۶۰۴c) {
                    int i5 = iVar2.f۴۶۰۴c;
                    int i6 = iVar.f۴۶۰۲a;
                    if (i5 <= i6) {
                        fMin = 1.0f;
                    } else if (i5 - i4 == 0) {
                        fMin = 0.0f;
                    } else {
                        fMin = (((Math.min(iVar.f۴۶۰۴c, i5) + Math.max(i6, i4)) / 2) - i4) / (i5 - iVar2.f۴۶۰۲a);
                    }
                } else {
                    fMin = 0.0f;
                }
                int i7 = iVar2.f۴۶۰۳b;
                int i8 = iVar.f۴۶۰۵d;
                if (i7 < i8) {
                    int i9 = iVar2.f۴۶۰۵d;
                    int i10 = iVar.f۴۶۰۳b;
                    if (i9 <= i10) {
                        fMin2 = 1.0f;
                    } else if (iVar2.a() == 0) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = (((Math.min(i8, i9) + Math.max(i10, i7)) / 2) - i7) / iVar2.a();
                    }
                } else {
                    fMin2 = 0.0f;
                }
                ((InterfaceC۰۱۸۲d0) this.f۱۵۸j).setValue(new S(K.i(fMin, fMin2)));
                return Y1.n.f۶۷۷۲a;
            case 3:
                long j5 = ((N0.j) obj).f۴۶۰۶a;
                float fG = N0.a.g(((N0.a) obj2).f۴۵۹۱a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                E1 e3 = E1.f۹۲۷h;
                linkedHashMap.put(e3, Float.valueOf(fG));
                int i11 = (int) (j5 & 4294967295L);
                float f4 = i11;
                float f5 = fG / 2;
                E1 e4 = E1.f۹۲۹j;
                D1 d3 = (D1) this.f۱۵۸j;
                if (f4 > f5 && !d3.f۹۲۰a) {
                    linkedHashMap.put(e4, Float.valueOf(fG / 2.0f));
                }
                E1 e5 = E1.f۹۲۸i;
                if (i11 != 0) {
                    linkedHashMap.put(e5, Float.valueOf(Math.max(0.0f, fG - f4)));
                }
                F.B b3 = new F.B(linkedHashMap);
                int iOrdinal = ((E1) d3.f۹۲۲c.f۲۰۴۳h.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        throw new B1.c();
                    }
                    if (linkedHashMap.containsKey(e4)) {
                        e3 = e4;
                    } else if (linkedHashMap.containsKey(e5)) {
                        e3 = e5;
                    }
                }
                return new Y1.g(b3, e3);
            case 4:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
                    r3.U();
                } else {
                    T.q qVarC = androidx.compose.ui.layout.a.c(T.n.f۶۴۶۹b, "indicatorRipple");
                    float f6 = G.h.f۲۲۲۸a;
                    AbstractC۰۷۵۶p.a(androidx.compose.foundation.d.a(X.d.o(qVarC, AbstractC۰۱۳۴y1.a(5, r3)), (F.D) this.f۱۵۸j, AbstractC۰۱۰۵o1.a(false, 0.0f, r3, 0, 7)), r3, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 5:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !r4.F()) {
                    throw null;
                }
                r4.U();
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                Set set = (Set) obj;
                B0 b4 = (B0) this.f۱۵۸j;
                synchronized (b4.f۲۵۶۳b) {
                    try {
                        if (((EnumC۰۲۱۷v0) b4.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۹۱l) >= 0) {
                            p۰۳۱j.B b5 = b4.f۲۵۶۸g;
                            if (set instanceof J.f) {
                                p۰۳۱j.B b6 = ((J.f) set).f۴۰۲۶h;
                                Object[] objArr = b6.f۸۵۴۶b;
                                long[] jArr = b6.f۸۵۴۵a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i12 = 0;
                                    while (true) {
                                        long j6 = jArr[i12];
                                        if ((((~j6) << 7) & j6 & j4) != j4) {
                                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                                            for (int i14 = 0; i14 < i13; i14++) {
                                                if ((j6 & 255) < 128) {
                                                    Object obj3 = objArr[(i12 << 3) + i14];
                                                    if (!(obj3 instanceof R.x) || ((R.x) obj3).e(1)) {
                                                        b5.a(obj3);
                                                    }
                                                }
                                                j6 >>= 8;
                                            }
                                            c3 = '\b';
                                            if (i13 == 8) {
                                            }
                                        } else {
                                            c3 = '\b';
                                        }
                                        if (i12 != length) {
                                            i12++;
                                            j4 = -9187201950435737472L;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof R.x) || ((R.x) obj4).e(1)) {
                                        b5.a(obj4);
                                    }
                                }
                            }
                            r12 = b4.u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (r12 != null) {
                    r12.resumeWith(Y1.n.f۶۷۷۲a);
                }
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                Set set2 = (Set) obj;
                if (set2 instanceof J.f) {
                    p۰۳۱j.B b7 = ((J.f) set2).f۴۰۲۶h;
                    Object[] objArr2 = b7.f۸۵۴۶b;
                    long[] jArr2 = b7.f۸۵۴۵a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j7 = jArr2[i15];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                int i17 = 0;
                                while (true) {
                                    if (i17 < i16) {
                                        if ((j7 & j3) < 128) {
                                            Object obj5 = objArr2[(i15 << 3) + i17];
                                            if (!(obj5 instanceof R.x) || ((R.x) obj5).e(4)) {
                                            }
                                        }
                                        j7 >>= 8;
                                        i17++;
                                        j3 = 255;
                                    } else if (i16 == 8) {
                                        if (i15 != length2) {
                                            i15++;
                                            j3 = 255;
                                        }
                                    }
                                }
                            } else if (i15 != length2) {
                                i15++;
                                j3 = 255;
                            }
                        }
                        ((p۰۸۶y2.f) this.f۱۵۸j).j(set2);
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj6 : set3) {
                            if (!(obj6 instanceof R.x) || ((R.x) obj6).e(4)) {
                                ((p۰۸۶y2.f) this.f۱۵۸j).j(set2);
                            }
                        }
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                Set set4 = (Set) obj;
                while (true) {
                    R.u uVar = (R.u) this.f۱۵۸j;
                    AtomicReference atomicReference = uVar.f۶۳۵۱b;
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        objQ0 = set4;
                    } else if (obj7 instanceof Set) {
                        objQ0 = Z1.o.S(obj7, set4);
                    } else {
                        if (!(obj7 instanceof List)) {
                            C۰۱۸۱d.z("Unexpected notification");
                            throw null;
                        }
                        objQ0 = Z1.n.q0((Collection) obj7, X.d.F(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj7, objQ0)) {
                            if (R.u.a(uVar)) {
                                uVar.f۶۳۵۰a.i(new A.h(15, uVar));
                            }
                            return Y1.n.f۶۷۷۲a;
                        }
                    } while (atomicReference.get() == obj7);
                }
                break;
            case 9:
                T.q qVar = (T.q) obj;
                T.q qVarC2 = (T.o) obj2;
                if (qVarC2 instanceof T.l) {
                    p۰۴۱l2.f fVar = ((T.l) qVarC2).f۶۴۶۷f;
                    p۰۴۵m2.j.d(fVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    p۰۴۵m2.x.d(3, fVar);
                    T.n nVar = T.n.f۶۴۶۹b;
                    C۰۲۰۷q r5 = (C۰۲۰۷q) this.f۱۵۸j;
                    qVarC2 = T.a.c(r5, (T.q) fVar.f(nVar, r5, 0));
                }
                return qVar.j(qVarC2);
            case 10:
                p۰۳۸l.v vVar = (p۰۳۸l.v) obj;
                p۰۳۸l.v vVar2 = (p۰۳۸l.v) obj2;
                p۰۳۸l.v vVar3 = p۰۳۸l.v.f۸۸۳۲j;
                if (vVar == vVar3 && vVar2 == vVar3 && !((F) this.f۱۵۸j).f۸۷۵۵a.f۸۷۷۱c) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 11:
                long j8 = ((Z.c) obj2).f۶۷۹۴a;
                ((p۰۴۱l2.c) this.f۱۵۸j).i(new Z.c(((p۰۴۳m0.r) obj).f۹۲۵۳c));
                return Y1.n.f۶۷۷۲a;
            case 12:
                p۰۴۳m0.r rVar = (p۰۴۳m0.r) obj;
                long j9 = ((Z.c) obj2).f۶۷۹۴a;
                N n3 = (N) this.f۱۵۸j;
                if (((Boolean) n3.f۹۷۳۲x.i(rVar)).booleanValue()) {
                    if (!n3.C) {
                        if (n3.f۹۷۲۸A == null) {
                            n3.f۹۷۲۸A = p۰۸۶y2.i.a(Integer.MAX_VALUE, 0, 6);
                        }
                        n3.C = true;
                        AbstractC۰۸۸۳z.r(n3.w0(), null, 0, new M(n3, null), 3);
                    }
                    float fSignum = Math.signum(Z.c.d(rVar.f۹۲۵۳c));
                    long j10 = rVar.f۹۲۵۳c;
                    long jG = Z.c.g(j10, X.d.g(Z.c.d(j9) * fSignum, Z.c.e(j9) * Math.signum(Z.c.e(j10))));
                    p۰۸۶y2.f fVar2 = n3.f۹۷۲۸A;
                    if (fVar2 != null) {
                        fVar2.j(new C۰۷۰۲t(jG));
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case 13:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                C۰۷۰۱s0 r6 = (C۰۷۰۱s0) this.f۱۵۸j;
                AbstractC۰۸۸۳z.r(r6.w0(), null, 0, new C۰۶۹۸q0(r6, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 14:
                return new N0.h(p۰۵۳o2.a.j(0, ((T.h) this.f۱۵۸j).a(0, (int) (((N0.j) obj).f۴۶۰۶a & 4294967295L))));
            case 15:
                p۰۰۱a0.r rVar2 = (p۰۰۱a0.r) obj;
                p۰۰۹d0.b bVar = (p۰۰۹d0.b) obj2;
                b0 b0Var = (b0) this.f۱۵۸j;
                if (b0Var.f۱۰۶۵۴s.E()) {
                    j0 snapshotObserver = ((C۰۸۴۵t) H.a(b0Var.f۱۰۶۵۴s)).getSnapshotObserver();
                    p۰۰۱a0.M m3 = b0.f۱۰۶۳۷N;
                    snapshotObserver.a(b0Var, C۰۷۷۱f.f۱۰۶۷۲l, new C۰۱۳۶z0(b0Var, rVar2, bVar, i3));
                    b0Var.f۱۰۶۵۱K = false;
                } else {
                    b0Var.f۱۰۶۵۱K = true;
                }
                return Y1.n.f۶۷۷۲a;
            case 16:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r7.F()) {
                    r7.U();
                } else {
                    ((AbstractC۰۸۰۸a) this.f۱۵۸j).a(0, r7);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                ((p۰۷۹x.X) this.f۱۵۸j).d(((Z.c) obj2).f۶۷۹۴a);
                return Y1.n.f۶۷۷۲a;
        }
    }
}
