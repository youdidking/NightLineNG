package G0;

import B.X;
import H.AbstractC۰۱۷۷b;
import H.Y0;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p۰۰۵b1.C۰۵۳۱i;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۵t0.P0;

/* JADX INFO: renamed from: G0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۷۲l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۴۴۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۲۴۴۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۲۴۴۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۲۴۴۳d;

    public C۰۱۷۲l(int i3) {
        this.f۲۴۴۰a = i3;
        switch (i3) {
            case 1:
                this.f۲۴۴۱b = new AtomicReference(P.b.f۶۱۱۷b);
                this.f۲۴۴۲c = new Object();
                break;
            case 3:
                this.f۲۴۴۳d = new F2.n(4);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f۲۴۴۱b = new WeakHashMap();
                this.f۲۴۴۲c = new WeakHashMap();
                this.f۲۴۴۳d = new WeakHashMap();
                break;
            case 11:
                this.f۲۴۴۲c = new A.h(20, this);
                break;
            default:
                this.f۲۴۴۱b = new F0.b();
                F0.c cVar = new F0.c();
                cVar.f۲۰۹۲a = F0.a.f۲۰۸۴a;
                cVar.f۲۰۹۳b = F0.a.f۲۰۸۵b;
                cVar.f۲۰۹۴c = 0;
                this.f۲۴۴۲c = cVar;
                this.f۲۴۴۳d = new F2.n(4);
                break;
        }
    }

    public static void t(C۰۱۷۲l r3, F f3, C۰۱۶۲b r4, Object obj) {
        r3.getClass();
        r4.getClass();
        C۰۱۷۰j r5 = new C۰۱۷۰j(f3);
        synchronized (((F2.n) r3.f۲۴۴۳d)) {
            try {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A(long j3) {
        ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۸۰d = j3;
    }

    public void B() {
        Q.k kVar = (Q.k) this.f۲۴۴۱b;
        LinkedHashMap linkedHashMap = kVar.f۶۱۶۴c;
        String str = (String) this.f۲۴۴۲c;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((p۰۴۱l2.a) this.f۲۴۴۳d);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        kVar.f۶۱۶۴c.put(str, list);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public void a(long j3, List list, boolean z3) {
        long[] jArr;
        boolean z4;
        long[] jArr2;
        boolean z5;
        int i3;
        p۰۴۳m0.f fVar;
        Object objC;
        p۰۳۱j.w wVar;
        Object obj;
        p۰۴۳m0.g gVar = (p۰۴۳m0.g) this.f۲۴۴۲c;
        p۰۳۱j.s sVar = (p۰۳۱j.s) this.f۲۴۴۳d;
        int i4 = 0;
        sVar.f۸۶۲۱e = 0;
        long[] jArr3 = sVar.f۸۶۱۷a;
        char c3 = 7;
        if (jArr3 != p۰۳۱j.E.f۸۵۵۲a) {
            Z1.m.g0(jArr3);
            long[] jArr4 = sVar.f۸۶۱۷a;
            int i5 = sVar.f۸۶۲۰d;
            int i6 = i5 >> 3;
            long j4 = 255 << ((i5 & 7) << 3);
            jArr4[i6] = (jArr4[i6] & (~j4)) | j4;
        }
        Z1.m.f0(sVar.f۸۶۱۹c, 0, sVar.f۸۶۲۰d);
        sVar.f۸۶۲۲f = p۰۳۱j.E.a(sVar.f۸۶۲۰d) - sVar.f۸۶۲۱e;
        int size = list.size();
        boolean z6 = true;
        p۰۴۳m0.g gVar2 = gVar;
        int i7 = 0;
        boolean z7 = true;
        while (i7 < size) {
            T.p pVar = (T.p) list.get(i7);
            if (z7) {
                J.d dVar = gVar2.f۹۲۳۴a;
                int i8 = dVar.f۴۰۱۵j;
                if (i8 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = dVar.f۴۰۱۳h;
                int i9 = i4;
                while (true) {
                    obj = objArr[i9];
                    if (p۰۴۵m2.j.a(((p۰۴۳m0.f) obj).f۹۲۲۶b, pVar)) {
                        break;
                    }
                    int i10 = i9 + 1;
                    if (i10 >= i8) {
                        obj = null;
                        break;
                    }
                    i9 = i10;
                }
                fVar = (p۰۴۳m0.f) obj;
                if (fVar != null) {
                    fVar.f۹۲۳۲h = true;
                    fVar.f۹۲۲۷c.a(j3);
                    Object objC2 = sVar.c(j3);
                    p۰۳۱j.w wVar2 = objC2;
                    if (objC2 == null) {
                        p۰۳۱j.w wVar3 = new p۰۳۱j.w();
                        sVar.f(j3, wVar3);
                        wVar2 = wVar3;
                    }
                    wVar2.a(fVar);
                } else {
                    z7 = false;
                    fVar = new p۰۴۳m0.f(pVar);
                    fVar.f۹۲۲۷c.a(j3);
                    objC = sVar.c(j3);
                    wVar = objC;
                    if (objC == null) {
                        p۰۳۱j.w wVar4 = new p۰۳۱j.w();
                        sVar.f(j3, wVar4);
                        wVar = wVar4;
                    }
                    wVar.a(fVar);
                    gVar2.f۹۲۳۴a.b(fVar);
                }
            } else {
                fVar = new p۰۴۳m0.f(pVar);
                fVar.f۹۲۲۷c.a(j3);
                objC = sVar.c(j3);
                wVar = objC;
                if (objC == null) {
                    p۰۳۱j.w wVar5 = new p۰۳۱j.w();
                    sVar.f(j3, wVar5);
                    wVar = wVar5;
                }
                wVar.a(fVar);
                gVar2.f۹۲۳۴a.b(fVar);
            }
            gVar2 = fVar;
            i7++;
            i4 = 0;
        }
        if (!z3) {
            return;
        }
        long[] jArr5 = sVar.f۸۶۱۸b;
        Object[] objArr2 = sVar.f۸۶۱۹c;
        long[] jArr6 = sVar.f۸۶۱۷a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j5 = jArr6[i11];
            if ((((~j5) << c3) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((j5 & 255) < 128) {
                        int i15 = (i11 << 3) + i14;
                        long j6 = jArr5[i15];
                        p۰۳۱j.w wVar6 = (p۰۳۱j.w) objArr2[i15];
                        J.d dVar2 = gVar.f۹۲۳۴a;
                        int i16 = dVar2.f۴۰۱۵j;
                        if (i16 > 0) {
                            Object[] objArr3 = dVar2.f۴۰۱۳h;
                            int i17 = 0;
                            while (true) {
                                ((p۰۴۳m0.f) objArr3[i17]).i(j6, wVar6);
                                jArr2 = jArr5;
                                z5 = true;
                                int i18 = i17 + 1;
                                if (i18 >= i16) {
                                    break;
                                }
                                i17 = i18;
                                jArr5 = jArr2;
                            }
                        } else {
                            jArr2 = jArr5;
                            z5 = true;
                        }
                        i3 = 8;
                    } else {
                        jArr2 = jArr5;
                        z5 = z6;
                        i3 = i12;
                    }
                    j5 >>= i3;
                    i14++;
                    z6 = z5;
                    i12 = i3;
                    jArr5 = jArr2;
                }
                jArr = jArr5;
                z4 = z6;
                if (i13 != i12) {
                    return;
                }
            } else {
                jArr = jArr5;
                z4 = z6;
            }
            if (i11 == length) {
                return;
            }
            i11++;
            z6 = z4;
            jArr5 = jArr;
            c3 = 7;
        }
    }

    public void b() {
        while (true) {
            I2.a aVar = (I2.a) this.f۲۴۴۲c;
            M2.e eVar = (M2.e) aVar.peek();
            if (eVar == null || eVar.b() != 2) {
                return;
            }
            M2.c cVar = (M2.c) eVar;
            for (int i3 : (int[]) this.f۲۴۴۳d) {
                if (cVar.f۴۵۶۷c == i3) {
                    ((ArrayList) this.f۲۴۴۱b).add(new I2.b((M2.c) aVar.poll()));
                }
            }
            return;
        }
    }

    public List c() {
        try {
            return (ArrayList) this.f۲۴۴۱b;
        } finally {
            this.f۲۴۴۱b = new ArrayList();
        }
    }

    public boolean d(p۰۸۷z.s sVar, boolean z3) {
        boolean z4;
        boolean z5;
        p۰۴۳m0.g gVar = (p۰۴۳m0.g) this.f۲۴۴۲c;
        if (!gVar.a((p۰۳۱j.l) sVar.f۱۲۳۰۵i, (p۰۵۶q0.r) this.f۲۴۴۱b, sVar, z3)) {
            return false;
        }
        J.d dVar = gVar.f۹۲۳۴a;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            int i4 = 0;
            z4 = false;
            do {
                z4 = ((p۰۴۳m0.f) objArr[i4]).h(sVar, z3) || z4;
                i4++;
            } while (i4 < i3);
        } else {
            z4 = false;
        }
        int i5 = dVar.f۴۰۱۵j;
        if (i5 > 0) {
            Object[] objArr2 = dVar.f۴۰۱۳h;
            int i6 = 0;
            z5 = false;
            do {
                z5 = ((p۰۴۳m0.f) objArr2[i6]).g(sVar) || z5;
                i6++;
            } while (i6 < i5);
        } else {
            z5 = false;
        }
        gVar.c(sVar);
        return z5 || z4;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object e(long j3, long j4, c2.d dVar) throws Throwable {
        p۰۳۹l0.b bVar;
        long j5;
        if (dVar instanceof p۰۳۹l0.b) {
            bVar = (p۰۳۹l0.b) dVar;
            int i3 = bVar.f۸۸۵۰j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f۸۸۵۰j = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new p۰۳۹l0.b(this, dVar);
            }
        } else {
            bVar = new p۰۳۹l0.b(this, dVar);
        }
        p۰۳۹l0.b bVar2 = bVar;
        Object objV = bVar2.f۸۸۴۸h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = bVar2.f۸۸۵۰j;
        if (i4 == 0) {
            Y0.d.T(objV);
            p۰۳۹l0.f fVar = (p۰۳۹l0.f) this.f۲۴۴۱b;
            p۰۳۹l0.f fVar2 = null;
            if (fVar != null && fVar.f۶۴۸۲t) {
                fVar2 = (p۰۳۹l0.f) AbstractC۰۷۷۲g.k(fVar);
            }
            if (fVar2 != null) {
                bVar2.f۸۸۵۰j = 1;
                objV = fVar2.v(j3, j4, bVar2);
                if (objV == aVar) {
                    return aVar;
                }
            } else {
                j5 = 0;
            }
            return new N0.o(j5);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(objV);
        j5 = ((N0.o) objV).f۴۶۱۵a;
        return new N0.o(j5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(long j3, c2.d dVar) throws Throwable {
        p۰۳۹l0.c cVar;
        long j4;
        if (dVar instanceof p۰۳۹l0.c) {
            cVar = (p۰۳۹l0.c) dVar;
            int i3 = cVar.f۸۸۵۳j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f۸۸۵۳j = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new p۰۳۹l0.c(this, dVar);
            }
        } else {
            cVar = new p۰۳۹l0.c(this, dVar);
        }
        Object objQ = cVar.f۸۸۵۱h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = cVar.f۸۸۵۳j;
        if (i4 == 0) {
            Y0.d.T(objQ);
            p۰۳۹l0.f fVar = (p۰۳۹l0.f) this.f۲۴۴۱b;
            p۰۳۹l0.f fVar2 = null;
            if (fVar != null && fVar.f۶۴۸۲t) {
                fVar2 = (p۰۳۹l0.f) AbstractC۰۷۷۲g.k(fVar);
            }
            if (fVar2 != null) {
                cVar.f۸۸۵۳j = 1;
                objQ = fVar2.q(j3, cVar);
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                j4 = 0;
            }
            return new N0.o(j4);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(objQ);
        j4 = ((N0.o) objQ).f۴۶۱۵a;
        return new N0.o(j4);
    }

    public Object g() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC۰۱۷۷b.f۲۷۳۶a) {
            return this.f۲۴۴۳d;
        }
        P.f fVar = (P.f) ((AtomicReference) this.f۲۴۴۱b).get();
        int iA = fVar.a(id);
        if (iA >= 0) {
            return fVar.f۶۱۲۸c[iA];
        }
        return null;
    }

    public p۰۰۱a0.r h() {
        return ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۹c;
    }

    public I0.b i() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((F2.n) this.f۲۴۴۳d)) {
            try {
                I0.b bVar = (I0.b) this.f۲۴۴۲c;
                if (bVar != null && localeList == ((LocaleList) this.f۲۴۴۱b)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(new I0.a(localeList.get(i3)));
                }
                I0.b bVar2 = new I0.b(arrayList);
                this.f۲۴۴۱b = localeList;
                this.f۲۴۴۲c = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public N0.b j() {
        return ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۷a;
    }

    public p۰۰۹d0.b k() {
        return (p۰۰۹d0.b) this.f۲۴۴۲c;
    }

    public p۰۷۹x.M l() {
        p۰۷۹x.M m3 = (p۰۷۹x.M) this.f۲۴۴۲c;
        if (m3 != null) {
            return m3;
        }
        p۰۴۵m2.j.j("keyboardActions");
        throw null;
    }

    public N0.k m() {
        return ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۸b;
    }

    public long n() {
        return ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۸۰d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public O o(p۰۴۵m2.d dVar, String str) {
        boolean zIsInstance;
        O oA;
        p۰۴۵m2.j.f(str, "key");
        U u3 = (U) this.f۲۴۴۱b;
        u3.getClass();
        LinkedHashMap linkedHashMap = u3.f۷۴۸۸a;
        O o3 = (O) linkedHashMap.get(str);
        Class clsE = dVar.f۹۳۰۱a;
        p۰۴۵m2.j.f(clsE, "jClass");
        Map map = p۰۴۵m2.d.f۹۲۹۸b;
        p۰۴۵m2.j.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsE);
        if (num != null) {
            zIsInstance = p۰۴۵m2.x.e(num.intValue(), o3);
        } else {
            if (clsE.isPrimitive()) {
                clsE = Y0.d.E(p۰۴۵m2.v.a(clsE));
            }
            zIsInstance = clsE.isInstance(o3);
        }
        Q q3 = (Q) this.f۲۴۴۲c;
        if (zIsInstance) {
            if (q3 instanceof T) {
                p۰۴۵m2.j.c(o3);
                ((T) q3).d(o3);
            }
            p۰۴۵m2.j.d(o3, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return o3;
        }
        p1.c cVar = new p1.c((p1.b) this.f۲۴۴۳d);
        cVar.f۹۹۹۳a.put(r1.c.f۱۰۲۹۸a, str);
        p۰۴۵m2.j.f(q3, "factory");
        try {
            try {
                oA = q3.c(dVar, cVar);
            } catch (AbstractMethodError unused) {
                oA = q3.a(Y0.d.D(dVar));
            }
        } catch (AbstractMethodError unused2) {
            oA = q3.b(Y0.d.D(dVar), cVar);
        }
        p۰۴۵m2.j.f(oA, "viewModel");
        O o4 = (O) linkedHashMap.put(str, oA);
        if (o4 != null) {
            o4.b();
        }
        return oA;
    }

    public boolean p(CharSequence charSequence, int i3, int i4, p۰۴۰l1.t tVar) {
        if ((tVar.f۸۹۱۸c & 3) == 0) {
            p۰۴۰l1.g gVar = (p۰۴۰l1.g) this.f۲۴۴۳d;
            p۰۴۴m1.a aVarC = tVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarC.f۷۰۰۴k).getShort(iA + aVarC.f۷۰۰۱h);
            }
            p۰۴۰l1.d dVar = (p۰۴۰l1.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = p۰۴۰l1.d.f۸۸۶۹b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i3 < i4) {
                sb.append(charSequence.charAt(i3));
                i3++;
            }
            TextPaint textPaint = dVar.f۸۸۷۰a;
            String string = sb.toString();
            int i5 = W0.e.f۶۶۲۸a;
            boolean zA = W0.d.a(textPaint, string);
            int i6 = tVar.f۸۹۱۸c & 4;
            tVar.f۸۹۱۸c = zA ? i6 | 2 : i6 | 1;
        }
        return (tVar.f۸۹۱۸c & 3) == 2;
    }

    public boolean q() {
        C۰۱۷۲l r3;
        return ((Y0) this.f۲۴۴۱b).getValue() != this.f۲۴۴۳d || ((r3 = (C۰۱۷۲l) this.f۲۴۴۲c) != null && r3.q());
    }

    public void r(Object obj) throws Exception {
        p۰۰۳b.j jVar = (p۰۰۳b.j) this.f۲۴۴۱b;
        LinkedHashMap linkedHashMap = jVar.f۷۶۶۱b;
        String str = (String) this.f۲۴۴۲c;
        Object obj2 = linkedHashMap.get(str);
        X.d dVar = (X.d) this.f۲۴۴۳d;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + dVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        ArrayList arrayList = jVar.f۷۶۶۳d;
        arrayList.add(str);
        try {
            jVar.b(iIntValue, dVar, obj);
        } catch (Exception e3) {
            arrayList.remove(str);
            throw e3;
        }
    }

    public Object s(CharSequence charSequence, int i3, int i4, int i5, boolean z3, p۰۴۰l1.n nVar) {
        char c3;
        p۰۴۰l1.s sVar = null;
        p۰۴۰l1.p pVar = new p۰۴۰l1.p((p۰۴۰l1.s) ((H2.e) this.f۲۴۴۲c).f۳۳۳۶k, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i3);
        int i6 = 0;
        boolean zE = true;
        int iCharCount = i3;
        int i7 = iCharCount;
        while (iCharCount < i4 && i6 < i5 && zE) {
            SparseArray sparseArray = ((p۰۴۰l1.s) pVar.f۸۸۹۸f).f۸۹۱۳a;
            p۰۴۰l1.s sVar2 = sparseArray == null ? sVar : (p۰۴۰l1.s) sparseArray.get(iCodePointAt);
            if (pVar.f۸۸۹۴b == 2) {
                if (sVar2 != null) {
                    pVar.f۸۸۹۸f = sVar2;
                    pVar.f۸۸۹۶d++;
                } else {
                    if (iCodePointAt != 65038) {
                        if (iCodePointAt != 65039) {
                            p۰۴۰l1.s sVar3 = (p۰۴۰l1.s) pVar.f۸۸۹۸f;
                            if (sVar3.f۸۹۱۴b != null) {
                                if (pVar.f۸۸۹۶d == 1) {
                                    if (pVar.d()) {
                                        sVar3 = (p۰۴۰l1.s) pVar.f۸۸۹۸f;
                                    }
                                }
                                pVar.f۸۸۹۹g = sVar3;
                                pVar.c();
                                c3 = 3;
                            }
                        }
                    }
                    pVar.c();
                    c3 = 1;
                }
                c3 = 2;
            } else if (sVar2 == null) {
                pVar.c();
                c3 = 1;
            } else {
                pVar.f۸۸۹۴b = 2;
                pVar.f۸۸۹۸f = sVar2;
                pVar.f۸۸۹۶d = 1;
                c3 = 2;
            }
            pVar.f۸۸۹۵c = iCodePointAt;
            if (c3 != 1) {
                if (c3 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i4) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c3 == 3) {
                    if (z3 || !p(charSequence, i7, iCharCount, ((p۰۴۰l1.s) pVar.f۸۸۹۹g).f۸۹۱۴b)) {
                        zE = nVar.e(charSequence, i7, iCharCount, ((p۰۴۰l1.s) pVar.f۸۸۹۹g).f۸۹۱۴b);
                        i6++;
                    }
                }
                sVar = null;
            } else {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i7)) + i7;
                if (iCharCount < i4) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            }
            i7 = iCharCount;
            sVar = null;
        }
        if (pVar.f۸۸۹۴b == 2 && ((p۰۴۰l1.s) pVar.f۸۸۹۸f).f۸۹۱۴b != null && ((pVar.f۸۸۹۶d > 1 || pVar.d()) && i6 < i5 && zE && (z3 || !p(charSequence, i7, iCharCount, ((p۰۴۰l1.s) pVar.f۸۸۹۸f).f۸۹۱۴b)))) {
            nVar.e(charSequence, i7, iCharCount, ((p۰۴۰l1.s) pVar.f۸۸۹۸f).f۸۹۱۴b);
        }
        return nVar.c();
    }

    public String toString() {
        switch (this.f۲۴۴۰a) {
            case 15:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f۲۴۴۱b;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                String str = (String) this.f۲۴۴۲c;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                String str2 = (String) this.f۲۴۴۳d;
                if (str2 != null) {
                    sb.append(" mimetype=");
                    sb.append(str2);
                }
                sb.append(" }");
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "sb.toString()");
                return string;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(F f3, C۰۱۶۲b r7, C۰۱۶۵e r8, c2.d dVar) throws Throwable {
        C۰۱۷۱k r3;
        boolean z3;
        C۰۱۷۲l r9;
        C۰۱۷۰j r10;
        F0.c cVar;
        C۰۱۶۹i r11;
        if (dVar instanceof C۰۱۷۱k) {
            r3 = (C۰۱۷۱k) dVar;
            int i3 = r3.f۲۴۳۹m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۲۴۳۹m = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۷۱k(this, dVar);
            }
        } else {
            r3 = new C۰۱۷۱k(this, dVar);
        }
        Object obj = r3.f۲۴۳۷k;
        Object obj2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۲۴۳۹m;
        if (i4 == 0) {
            Y0.d.T(obj);
            r7.getClass();
            C۰۱۷۰j r12 = new C۰۱۷۰j(f3);
            synchronized (((F2.n) this.f۲۴۴۳d)) {
                try {
                    C۰۱۶۹i r13 = (C۰۱۶۹i) ((F0.b) this.f۲۴۴۱b).a(r12);
                    if (r13 == null) {
                        r13 = (C۰۱۶۹i) ((F0.c) this.f۲۴۴۲c).a(r12);
                    }
                    if (r13 != null) {
                        return r13.f۲۴۳۲a;
                    }
                    r3.f۲۴۳۴h = this;
                    r3.f۲۴۳۵i = r12;
                    z3 = false;
                    r3.f۲۴۳۶j = false;
                    r3.f۲۴۳۹m = 1;
                    Object objI = r8.i(r3);
                    if (objI == obj2) {
                        return obj2;
                    }
                    r9 = this;
                    obj = objI;
                    r10 = r12;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = r3.f۲۴۳۶j;
            r10 = r3.f۲۴۳۵i;
            r9 = r3.f۲۴۳۴h;
            Y0.d.T(obj);
        }
        synchronized (((F2.n) r9.f۲۴۴۳d)) {
            try {
                if (obj == null) {
                    cVar = (F0.c) r9.f۲۴۴۲c;
                    r11 = new C۰۱۶۹i(null);
                } else if (z3) {
                    cVar = (F0.c) r9.f۲۴۴۲c;
                    r11 = new C۰۱۶۹i(obj);
                } else {
                    ((F0.b) r9.f۲۴۴۱b).b(r10, new C۰۱۶۹i(obj));
                }
                cVar.d(r10, r11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public void v(Object obj) {
        boolean z3;
        long id = Thread.currentThread().getId();
        if (id == AbstractC۰۱۷۷b.f۲۷۳۶a) {
            this.f۲۴۴۳d = obj;
            return;
        }
        synchronized (this.f۲۴۴۲c) {
            P.f fVar = (P.f) ((AtomicReference) this.f۲۴۴۱b).get();
            int iA = fVar.a(id);
            if (iA < 0) {
                z3 = false;
            } else {
                fVar.f۶۱۲۸c[iA] = obj;
                z3 = true;
            }
            if (z3) {
                return;
            }
            ((AtomicReference) this.f۲۴۴۱b).set(fVar.b(id, obj));
        }
    }

    public void w(p۰۰۱a0.r rVar) {
        ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۹c = rVar;
    }

    public void x(N0.b bVar) {
        ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۷a = bVar;
    }

    public void y(p۰۰۹d0.b bVar) {
        this.f۲۴۴۲c = bVar;
    }

    public void z(N0.k kVar) {
        ((p۰۰۷c0.b) this.f۲۴۴۳d).f۷۸۸۱h.f۷۸۷۸b = kVar;
    }

    public C۰۱۷۲l(N n3, C۰۱۷۲l r3) {
        this.f۲۴۴۰a = 5;
        this.f۲۴۴۱b = n3;
        this.f۲۴۴۲c = r3;
        this.f۲۴۴۳d = n3.getValue();
    }

    public C۰۱۷۲l(H2.e eVar, V2.d dVar, p۰۴۰l1.g gVar, Set set) {
        this.f۲۴۴۰a = 12;
        this.f۲۴۴۱b = dVar;
        this.f۲۴۴۲c = eVar;
        this.f۲۴۴۳d = gVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            s(str, 0, str.length(), 1, true, new B2.x(str, 1));
        }
    }

    public C۰۱۷۲l(T2.f fVar, int[] iArr) {
        this.f۲۴۴۰a = 4;
        this.f۲۴۴۲c = new I2.a(fVar);
        this.f۲۴۴۳d = iArr;
        this.f۲۴۴۱b = new ArrayList();
    }

    public C۰۱۷۲l(View view) {
        Object x3;
        this.f۲۴۴۰a = 2;
        this.f۲۴۴۱b = view;
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        this.f۲۴۴۲c = X.k.D(new A.h(9, this));
        X x4 = new X();
        if (Build.VERSION.SDK_INT >= 30) {
            C۰۵۳۱i r3 = new C۰۵۳۱i(view);
            r3.f۷۸۴۵i = view;
            x3 = r3;
        } else {
            x3 = new X(view);
        }
        x4.f۲۳۱h = x3;
        this.f۲۴۴۳d = x4;
    }

    public C۰۱۷۲l(U u3, Q q3, p1.b bVar) {
        this.f۲۴۴۰a = 14;
        p۰۴۵m2.j.f(u3, "store");
        p۰۴۵m2.j.f(bVar, "extras");
        this.f۲۴۴۱b = u3;
        this.f۲۴۴۲c = q3;
        this.f۲۴۴۳d = bVar;
    }

    public C۰۱۷۲l(p۰۰۷c0.b bVar) {
        this.f۲۴۴۰a = 8;
        this.f۲۴۴۳d = bVar;
        this.f۲۴۴۱b = new X(this);
    }

    public /* synthetic */ C۰۱۷۲l(Object obj, Object obj2, Object obj3, int i3) {
        this.f۲۴۴۰a = i3;
        this.f۲۴۴۱b = obj;
        this.f۲۴۴۲c = obj2;
        this.f۲۴۴۳d = obj3;
    }

    public C۰۱۷۲l(p۰۵۶q0.r rVar) {
        this.f۲۴۴۰a = 13;
        this.f۲۴۴۱b = rVar;
        this.f۲۴۴۲c = new p۰۴۳m0.g(0);
        p۰۳۱j.s sVar = new p۰۳۱j.s();
        sVar.f۸۶۱۷a = p۰۳۱j.E.f۸۵۵۲a;
        sVar.f۸۶۱۸b = p۰۳۱j.k.f۸۵۸۵a;
        sVar.f۸۶۱۹c = p۰۳۵k.a.f۸۶۹۸c;
        sVar.d(p۰۳۱j.E.d(10));
        this.f۲۴۴۳d = sVar;
    }

    public C۰۱۷۲l(P0 p0) {
        this.f۲۴۴۰a = 17;
        this.f۲۴۴۱b = p0;
    }
}
