package p۰۴۳m0;

import J.d;
import M.m;
import T.p;
import Z.c;
import Z1.w;
import java.util.ArrayList;
import java.util.List;
import p۰۳۱j.l;
import p۰۳۵k.a;
import p۰۴۵m2.j;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.b0;
import p۰۶۲s0.m0;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f۹۲۲۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f۹۲۲۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f۹۲۲۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f۹۲۲۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f۹۲۳۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۹۲۳۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۹۲۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۹۲۳۳i;

    public f(p pVar) {
        super(0);
        this.f۹۲۲۶b = pVar;
        m mVar = new m();
        mVar.f۴۴۶۵c = new long[2];
        this.f۹۲۲۷c = mVar;
        this.f۹۲۲۸d = new l(2);
        this.f۹۲۳۲h = true;
        this.f۹۲۳۳i = true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0245  */
    /* JADX WARN: Code duplicated, block: B:117:0x024d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0258  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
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
    @Override // p۰۴۳m0.g
    public final boolean a(l lVar, r rVar, s sVar, boolean z3) {
        l lVar2;
        m mVar;
        Object obj;
        boolean z4;
        boolean z5;
        boolean z6;
        h hVar;
        int i3;
        boolean zA = super.a(lVar, rVar, sVar, z3);
        ?? F3 = this.f۹۲۲۶b;
        if (!F3.f۶۴۸۲t) {
            return true;
        }
        ?? dVar = 0;
        while (F3 != 0) {
            if (F3 instanceof m0) {
                this.f۹۲۲۹e = AbstractC۰۷۷۲g.r((m0) F3, 16);
            } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                p pVar = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                int i4 = 0;
                F3 = F3;
                dVar = dVar;
                while (pVar != null) {
                    if ((pVar.f۶۴۷۲j & 16) != 0) {
                        i4++;
                        dVar = dVar;
                        if (i4 == 1) {
                            F3 = pVar;
                        } else {
                            if (dVar == 0) {
                                dVar = new d(new p[16]);
                            }
                            if (F3 != 0) {
                                dVar.b(F3);
                                F3 = 0;
                            }
                            dVar.b(pVar);
                        }
                    }
                    pVar = pVar.f۶۴۷۵m;
                    F3 = F3;
                    dVar = dVar;
                }
                if (i4 == 1) {
                }
            }
            F3 = AbstractC۰۷۷۲g.f(dVar);
        }
        int iC = lVar.c();
        int i5 = 0;
        while (true) {
            lVar2 = this.f۹۲۲۸d;
            mVar = this.f۹۲۲۷c;
            if (i5 >= iC) {
                break;
            }
            long jA = lVar.a(i5);
            r rVar2 = (r) lVar.d(i5);
            if (mVar.b(jA)) {
                long j3 = rVar2.f۹۲۵۷g;
                if (c.f(j3)) {
                    long j4 = rVar2.f۹۲۵۳c;
                    if (c.f(j4)) {
                        List list = rVar2.f۹۲۶۱k;
                        w wVar = w.f۶۸۷۷h;
                        if (list == null) {
                            list = wVar;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = rVar2.f۹۲۶۱k;
                        if (list2 == null) {
                            list2 = wVar;
                        }
                        int size = list2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            C۰۶۳۹c r5 = (C۰۶۳۹c) list2.get(i6);
                            long j5 = jA;
                            long j6 = r5.f۹۲۱۷b;
                            if (c.f(j6)) {
                                b0 b0Var = this.f۹۲۲۹e;
                                j.c(b0Var);
                                arrayList.add(new C۰۶۳۹c(r5.f۹۲۱۶a, b0Var.Y0(rVar, j6), r5.f۹۲۱۸c));
                            }
                            i6++;
                            i5 = i5;
                            list2 = list2;
                            size = i7;
                            j4 = j4;
                            jA = j5;
                        }
                        i3 = i5;
                        b0 b0Var2 = this.f۹۲۲۹e;
                        j.c(b0Var2);
                        long jY0 = b0Var2.Y0(rVar, j3);
                        b0 b0Var3 = this.f۹۲۲۹e;
                        j.c(b0Var3);
                        r rVar3 = new r(rVar2.f۹۲۵۱a, rVar2.f۹۲۵۲b, b0Var3.Y0(rVar, j4), rVar2.f۹۲۵۴d, rVar2.f۹۲۵۵e, rVar2.f۹۲۵۶f, jY0, rVar2.f۹۲۵۸h, rVar2.f۹۲۵۹i, arrayList, rVar2.f۹۲۶۰j, rVar2.f۹۲۶۲l);
                        rVar3.f۹۲۶۳m = rVar2.f۹۲۶۳m;
                        lVar2.b(jA, rVar3);
                    } else {
                        i3 = i5;
                    }
                } else {
                    i3 = i5;
                }
            } else {
                i3 = i5;
            }
            i5 = i3 + 1;
            iC = iC;
            zA = zA;
        }
        boolean z7 = zA;
        if (lVar2.c() == 0) {
            mVar.f۴۴۶۴b = 0;
            this.f۹۲۳۴a.h();
            return true;
        }
        for (int i8 = mVar.f۴۴۶۴b - 1; -1 < i8; i8--) {
            long j7 = ((long[]) mVar.f۴۴۶۵c)[i8];
            if (lVar.f۸۵۸۶h) {
                int i9 = lVar.f۸۵۸۹k;
                long[] jArr = lVar.f۸۵۸۷i;
                Object[] objArr = lVar.f۸۵۸۸j;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj2 = objArr[i11];
                    if (obj2 != p۰۳۱j.m.f۸۵۹۰a) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj2;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                lVar.f۸۵۸۶h = false;
                lVar.f۸۵۸۹k = i10;
            }
            if (a.b(lVar.f۸۵۸۷i, lVar.f۸۵۸۹k, j7) < 0) {
                mVar.d(i8);
            }
        }
        ArrayList arrayList2 = new ArrayList(lVar2.c());
        int iC2 = lVar2.c();
        for (int i12 = 0; i12 < iC2; i12++) {
            arrayList2.add(lVar2.d(i12));
        }
        h hVar2 = new h(arrayList2, sVar);
        int size2 = arrayList2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i13);
            if (sVar.o(((r) obj).f۹۲۵۱a)) {
                break;
            }
            i13++;
        }
        r rVar4 = (r) obj;
        if (rVar4 != null) {
            boolean z8 = rVar4.f۹۲۵۴d;
            z4 = false;
            if (z3) {
                if (!this.f۹۲۳۲h && (z8 || rVar4.f۹۲۵۸h)) {
                    b0 b0Var4 = this.f۹۲۲۹e;
                    j.c(b0Var4);
                    boolean zF = p.f(rVar4, b0Var4.f۱۰۰۴۶j);
                    z5 = true;
                    this.f۹۲۳۲h = !zF;
                }
                if (this.f۹۲۳۲h == this.f۹۲۳۱g && (p.d(hVar2.f۹۲۳۷c, 3) || p.d(hVar2.f۹۲۳۷c, 4) || p.d(hVar2.f۹۲۳۷c, 5))) {
                    hVar2.f۹۲۳۷c = this.f۹۲۳۲h ? 4 : 5;
                } else if ((p.d(hVar2.f۹۲۳۷c, 4) && this.f۹۲۳۱g && !this.f۹۲۳۳i) || (p.d(hVar2.f۹۲۳۷c, 5) && this.f۹۲۳۲h && z8)) {
                    hVar2.f۹۲۳۷c = 3;
                }
            } else {
                this.f۹۲۳۲h = false;
            }
            z5 = true;
            if (this.f۹۲۳۲h == this.f۹۲۳۱g) {
                if (p.d(hVar2.f۹۲۳۷c, 4)) {
                    hVar2.f۹۲۳۷c = 3;
                } else {
                    hVar2.f۹۲۳۷c = 3;
                }
            } else if (p.d(hVar2.f۹۲۳۷c, 4)) {
                hVar2.f۹۲۳۷c = 3;
            } else {
                hVar2.f۹۲۳۷c = 3;
            }
        } else {
            z4 = false;
            z5 = true;
        }
        if (!z7 && p.d(hVar2.f۹۲۳۷c, 3) && (hVar = this.f۹۲۳۰f) != null) {
            ?? r3 = hVar.f۹۲۳۵a;
            int size3 = r3.size();
            ?? r6 = hVar2.f۹۲۳۵a;
            if (size3 != r6.size()) {
                z6 = z5;
                break;
            }
            int size4 = r6.size();
            ?? r7 = z4;
            while (true) {
                if (r7 >= size4) {
                    z6 = z4;
                    break;
                }
                if (!c.b(((r) r3.get(r7)).f۹۲۵۳c, ((r) r6.get(r7)).f۹۲۵۳c)) {
                    z6 = z5;
                    break;
                }
                r7++;
            }
        } else {
            z6 = z5;
            break;
        }
        this.f۹۲۳۰f = hVar2;
        return z6;
    }

    @Override // p۰۴۳m0.g
    public final void c(s sVar) {
        super.c(sVar);
        h hVar = this.f۹۲۳۰f;
        if (hVar == null) {
            return;
        }
        this.f۹۲۳۱g = this.f۹۲۳۲h;
        List list = hVar.f۹۲۳۵a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            r rVar = (r) list.get(i3);
            boolean z3 = !rVar.f۹۲۵۴d;
            long j3 = rVar.f۹۲۵۱a;
            boolean z4 = !sVar.o(j3);
            boolean z5 = !this.f۹۲۳۲h;
            if ((z3 && z4) || (z3 && z5)) {
                m mVar = this.f۹۲۲۷c;
                int i4 = mVar.f۴۴۶۴b;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (j3 == ((long[]) mVar.f۴۴۶۵c)[i5]) {
                        mVar.d(i5);
                        break;
                    }
                }
            }
        }
        this.f۹۲۳۲h = false;
        this.f۹۲۳۳i = p.d(hVar.f۹۲۳۷c, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void f() {
        d dVar = this.f۹۲۳۴a;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            int i4 = 0;
            do {
                ((f) objArr[i4]).f();
                i4++;
            } while (i4 < i3);
        }
        ?? F3 = this.f۹۲۲۶b;
        ?? dVar2 = 0;
        while (F3 != 0) {
            if (F3 instanceof m0) {
                ((m0) F3).T();
            } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                p pVar = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                int i5 = 0;
                F3 = F3;
                dVar2 = dVar2;
                while (pVar != null) {
                    if ((pVar.f۶۴۷۲j & 16) != 0) {
                        i5++;
                        dVar2 = dVar2;
                        if (i5 == 1) {
                            F3 = pVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new p[16]);
                            }
                            if (F3 != 0) {
                                dVar2.b(F3);
                                F3 = 0;
                            }
                            dVar2.b(pVar);
                        }
                    }
                    pVar = pVar.f۶۴۷۵m;
                    F3 = F3;
                    dVar2 = dVar2;
                }
                if (i5 == 1) {
                }
            }
            F3 = AbstractC۰۷۷۲g.f(dVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(s sVar) {
        d dVar;
        int i3;
        l lVar = this.f۹۲۲۸d;
        boolean z3 = true;
        if (lVar.c() == 0) {
            z3 = false;
        } else {
            p pVar = this.f۹۲۲۶b;
            if (pVar.f۶۴۸۲t) {
                h hVar = this.f۹۲۳۰f;
                j.c(hVar);
                b0 b0Var = this.f۹۲۲۹e;
                j.c(b0Var);
                long j3 = b0Var.f۱۰۰۴۶j;
                ?? F3 = pVar;
                ?? dVar2 = 0;
                while (F3 != 0) {
                    if (F3 instanceof m0) {
                        ((m0) F3).m0(hVar, i.f۹۲۴۰j, j3);
                    } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                        p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                        int i4 = 0;
                        F3 = F3;
                        dVar2 = dVar2;
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 16) != 0) {
                                i4++;
                                dVar2 = dVar2;
                                if (i4 == 1) {
                                    F3 = pVar2;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar2.b(F3);
                                        F3 = 0;
                                    }
                                    dVar2.b(pVar2);
                                }
                            }
                            pVar2 = pVar2.f۶۴۷۵m;
                            F3 = F3;
                            dVar2 = dVar2;
                        }
                        if (i4 == 1) {
                        }
                    }
                    F3 = AbstractC۰۷۷۲g.f(dVar2);
                }
                if (pVar.f۶۴۸۲t && (i3 = (dVar = this.f۹۲۳۴a).f۴۰۱۵j) > 0) {
                    Object[] objArr = dVar.f۴۰۱۳h;
                    int i5 = 0;
                    do {
                        ((f) objArr[i5]).g(sVar);
                        i5++;
                    } while (i5 < i3);
                }
            } else {
                z3 = false;
            }
        }
        c(sVar);
        int i6 = lVar.f۸۵۸۹k;
        Object[] objArr2 = lVar.f۸۵۸۸j;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr2[i7] = null;
        }
        lVar.f۸۵۸۹k = 0;
        lVar.f۸۵۸۶h = false;
        this.f۹۲۲۹e = null;
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [J.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [J.d] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(s sVar, boolean z3) {
        d dVar;
        int i3;
        if (this.f۹۲۲۸d.c() == 0) {
            return false;
        }
        ?? F3 = this.f۹۲۲۶b;
        if (!F3.f۶۴۸۲t) {
            return false;
        }
        h hVar = this.f۹۲۳۰f;
        j.c(hVar);
        b0 b0Var = this.f۹۲۲۹e;
        j.c(b0Var);
        long j3 = b0Var.f۱۰۰۴۶j;
        ?? F4 = F3;
        ?? dVar2 = 0;
        while (F4 != 0) {
            if (F4 instanceof m0) {
                ((m0) F4).m0(hVar, i.f۹۲۳۸h, j3);
            } else if ((F4.f۶۴۷۲j & 16) != 0 && (F4 instanceof AbstractC۰۷۷۹n)) {
                p pVar = ((AbstractC۰۷۷۹n) F4).f۱۰۷۱۲v;
                int i4 = 0;
                F4 = F4;
                dVar2 = dVar2;
                while (pVar != null) {
                    if ((pVar.f۶۴۷۲j & 16) != 0) {
                        i4++;
                        dVar2 = dVar2;
                        if (i4 == 1) {
                            F4 = pVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new p[16]);
                            }
                            if (F4 != 0) {
                                dVar2.b(F4);
                                F4 = 0;
                            }
                            dVar2.b(pVar);
                        }
                    }
                    pVar = pVar.f۶۴۷۵m;
                    F4 = F4;
                    dVar2 = dVar2;
                }
                if (i4 == 1) {
                }
            }
            F4 = AbstractC۰۷۷۲g.f(dVar2);
        }
        if (F3.f۶۴۸۲t && (i3 = (dVar = this.f۹۲۳۴a).f۴۰۱۵j) > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            int i5 = 0;
            do {
                f fVar = (f) objArr[i5];
                j.c(this.f۹۲۲۹e);
                fVar.h(sVar, z3);
                i5++;
            } while (i5 < i3);
        }
        if (F3.f۶۴۸۲t) {
            ?? dVar3 = 0;
            while (F3 != 0) {
                if (F3 instanceof m0) {
                    ((m0) F3).m0(hVar, i.f۹۲۳۹i, j3);
                } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                    p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                    int i6 = 0;
                    F3 = F3;
                    dVar3 = dVar3;
                    while (pVar2 != null) {
                        if ((pVar2.f۶۴۷۲j & 16) != 0) {
                            i6++;
                            dVar3 = dVar3;
                            if (i6 == 1) {
                                F3 = pVar2;
                            } else {
                                if (dVar3 == 0) {
                                    dVar3 = new d(new p[16]);
                                }
                                if (F3 != 0) {
                                    dVar3.b(F3);
                                    F3 = 0;
                                }
                                dVar3.b(pVar2);
                            }
                        }
                        pVar2 = pVar2.f۶۴۷۵m;
                        F3 = F3;
                        dVar3 = dVar3;
                    }
                    if (i6 == 1) {
                    }
                }
                F3 = AbstractC۰۷۷۲g.f(dVar3);
            }
        }
        return true;
    }

    public final void i(long j3, p۰۳۱j.w wVar) {
        m mVar = this.f۹۲۲۷c;
        int i3 = 0;
        if (mVar.b(j3)) {
            Object[] objArr = wVar.f۸۶۴۰a;
            int i4 = wVar.f۸۶۴۱b;
            int i5 = 0;
            while (true) {
                if (i5 >= i4) {
                    i5 = -1;
                    break;
                } else if (equals(objArr[i5])) {
                    break;
                } else {
                    i5++;
                }
            }
            if (!(i5 >= 0)) {
                int i6 = mVar.f۴۴۶۴b;
                for (int i7 = 0; i7 < i6; i7++) {
                    if (j3 == ((long[]) mVar.f۴۴۶۵c)[i7]) {
                        mVar.d(i7);
                        break;
                    }
                }
                l lVar = this.f۹۲۲۸d;
                int iB = a.b(lVar.f۸۵۸۷i, lVar.f۸۵۸۹k, j3);
                if (iB >= 0) {
                    Object[] objArr2 = lVar.f۸۵۸۸j;
                    Object obj = objArr2[iB];
                    Object obj2 = p۰۳۱j.m.f۸۵۹۰a;
                    if (obj != obj2) {
                        objArr2[iB] = obj2;
                        lVar.f۸۵۸۶h = true;
                    }
                }
            }
        }
        d dVar = this.f۹۲۳۴a;
        int i8 = dVar.f۴۰۱۵j;
        if (i8 > 0) {
            Object[] objArr3 = dVar.f۴۰۱۳h;
            do {
                ((f) objArr3[i3]).i(j3, wVar);
                i3++;
            } while (i3 < i8);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f۹۲۲۶b + ", children=" + this.f۹۲۳۴a + ", pointerIds=" + this.f۹۲۲۷c + ')';
    }
}
