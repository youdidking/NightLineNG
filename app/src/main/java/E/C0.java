package E;

import B.C۰۰۲۶x;
import G0.C۰۱۷۲l;
import H.C۰۱۹۲i0;
import H.C۰۲۱۶v;
import H.EnumC۰۲۱۷v0;
import Z1.AbstractC۰۴۳۵a;
import Z1.AbstractC۰۴۴۱g;
import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.view.Choreographer;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import io.nekohasekai.libbox.Libbox;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.C۰۴۵۷n;
import p۰۲۱g0.C۰۵۵۳c;
import p۰۳۸l.C۰۶۰۷l;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.C۰۶۲۸q;
import p۰۴۶n.C۰۶۵۵p;
import p۰۴۶n.C۰۶۵۶q;
import p۰۴۶n.C۰۶۵۷s;
import p۰۴۶n.C۰۶۶۱w;
import p۰۵۴p.C۰۷۰۱s0;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0(int i3, Object obj) {
        super(1);
        this.f۹۰۶i = i3;
        this.f۹۰۷j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:118:0x0308  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3;
        C۰۴۵۶m r11;
        int i4;
        p۰۰۷c0.b bVar;
        float f3;
        float f4;
        C۰۱۷۲l r12;
        long jN;
        boolean z3;
        float f5;
        int i5 = 12;
        int i6 = 29;
        int i7 = 0;
        float f6 = 0.0f;
        switch (this.f۹۰۶i) {
            case 0:
                p۰۰۱a0.M m3 = (p۰۰۱a0.M) obj;
                float fFloatValue = ((Number) ((C۰۶۱۵d) this.f۹۰۷j).d()).floatValue();
                float fD = L0.d(m3, fFloatValue);
                float fE = L0.e(m3, fFloatValue);
                m3.g(fE != 0.0f ? fD / fE : 1.0f);
                m3.m(L0.f۱۰۲۱c);
                return Y1.n.f۶۷۷۲a;
            case 1:
                ((C۰۱۹۲i0) this.f۹۰۷j).i((int) (((N0.j) obj).f۴۶۰۶a >> 32));
                return Y1.n.f۶۷۷۲a;
            case 2:
                ((Number) obj).floatValue();
                return Float.valueOf(((N0.b) this.f۹۰۷j).O(56));
            case 3:
                p۰۸۸z0.j jVar = (p۰۸۸z0.j) obj;
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۳۱j;
                p۰۶۳s2.e eVar = p۰۸۸z0.s.f۱۲۴۴۹a[3];
                tVar.a(jVar, new p۰۸۸z0.e());
                jVar.c(p۰۸۸z0.i.f۱۲۳۸۲t, new p۰۸۸z0.a(null, new F1((K1) this.f۹۰۷j, i7)));
                return Y1.n.f۶۷۷۲a;
            case 4:
                ((E2.h) this.f۹۰۷j).b();
                return Y1.n.f۶۷۷۲a;
            case 5:
                G0.K k2 = (G0.K) obj;
                return ((G0.q) this.f۹۰۷j).a(new G0.K(null, k2.f۲۳۹۳b, k2.f۲۳۹۴c, k2.f۲۳۹۵d, k2.f۲۳۹۶e)).getValue();
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                H.E.f۲۵۸۹i.removeFrameCallback((Choreographer.FrameCallback) this.f۹۰۷j);
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                H.B0 b3 = (H.B0) this.f۹۰۷j;
                synchronized (b3.f۲۵۶۳b) {
                    try {
                        p۰۷۸w2.X x3 = b3.f۲۵۶۴c;
                        if (x3 != null) {
                            p۰۹۰z2.V v3 = b3.f۲۵۷۹r;
                            EnumC۰۲۱۷v0 r8 = EnumC۰۲۱۷v0.f۲۸۸۸i;
                            v3.getClass();
                            v3.l(null, r8);
                            p۰۹۰z2.V v4 = H.B0.f۲۵۶۰v;
                            x3.b(cancellationException);
                            b3.f۲۵۷۶o = null;
                            x3.Q(new C۰۰۲۶x(b3, i5, th));
                        } else {
                            b3.f۲۵۶۵d = cancellationException;
                            p۰۹۰z2.V v5 = b3.f۲۵۷۹r;
                            EnumC۰۲۱۷v0 r3 = EnumC۰۲۱۷v0.f۲۸۸۷h;
                            v5.getClass();
                            v5.l(null, r3);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                ((C۰۲۱۶v) this.f۹۰۷j).z(obj);
                return Y1.n.f۶۷۷۲a;
            case 9:
                if (obj instanceof R.x) {
                    ((R.x) obj).f(4);
                }
                ((p۰۳۱j.B) this.f۹۰۷j).a(obj);
                return Y1.n.f۶۷۷۲a;
            case 10:
                Q.j jVar2 = ((Q.h) this.f۹۰۷j).f۶۱۵۸c;
                return Boolean.valueOf(jVar2 != null ? jVar2.c(obj) : true);
            case 11:
                R.u uVar = (R.u) this.f۹۰۷j;
                if (!uVar.f۶۳۵۷h) {
                    synchronized (uVar.f۶۳۵۵f) {
                        R.t tVar2 = uVar.f۶۳۵۸i;
                        p۰۴۵m2.j.c(tVar2);
                        Object obj2 = tVar2.f۶۳۳۹b;
                        p۰۴۵m2.j.c(obj2);
                        int i8 = tVar2.f۶۳۴۱d;
                        p۰۳۱j.v vVar = tVar2.f۶۳۴۰c;
                        if (vVar == null) {
                            vVar = new p۰۳۱j.v();
                            tVar2.f۶۳۴۰c = vVar;
                            tVar2.f۶۳۴۳f.j(obj2, vVar);
                        }
                        tVar2.c(obj, i8, obj2, vVar);
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case 12:
                W.d dVar = (W.d) obj;
                if (!dVar.f۶۴۷۰h.f۶۴۸۲t) {
                    return p۰۶۲s0.q0.f۱۰۷۱۸i;
                }
                W.d dVar2 = dVar.f۶۶۲۲v;
                p۰۶۲s0.q0 q0Var = p۰۶۲s0.q0.f۱۰۷۱۷h;
                if (dVar2 != null) {
                    C0 c3 = new C0(i5, (B.X) this.f۹۰۷j);
                    if (c3.i(dVar2) == q0Var) {
                        AbstractC۰۷۷۲g.x(dVar2, c3);
                    }
                }
                dVar.f۶۶۲۲v = null;
                dVar.f۶۶۲۱u = null;
                return q0Var;
            case 13:
                p۰۰۱a0.M m4 = (p۰۰۱a0.M) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f۹۰۷j;
                m4.h(m4.b() * shadowGraphicsLayerElement.f۷۱۹۵b);
                m4.i(shadowGraphicsLayerElement.f۷۱۹۶c);
                m4.d(shadowGraphicsLayerElement.f۷۱۹۷d);
                m4.c(shadowGraphicsLayerElement.f۷۱۹۸e);
                m4.k(shadowGraphicsLayerElement.f۷۱۹۹f);
                return Y1.n.f۶۷۷۲a;
            case 14:
                return obj == ((AbstractC۰۴۳۵a) this.f۹۰۷j) ? "(this Collection)" : String.valueOf(obj);
            case 15:
                Map.Entry entry = (Map.Entry) obj;
                p۰۴۵m2.j.f(entry, "it");
                AbstractC۰۴۴۱g r4 = (AbstractC۰۴۴۱g) this.f۹۰۷j;
                r4.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == r4 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != r4 ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 16:
                p۰۰۱a0.M m5 = (p۰۰۱a0.M) obj;
                p۰۰۱a0.P p3 = (p۰۰۱a0.P) this.f۹۰۷j;
                m5.e(p3.f۶۹۳۶u);
                m5.g(p3.f۶۹۳۷v);
                m5.a(p3.f۶۹۳۸w);
                float f7 = p3.f۶۹۳۹x;
                if (m5.f۶۹۰۷l != f7) {
                    m5.f۶۹۰۳h |= 8;
                    m5.f۶۹۰۷l = f7;
                }
                float f8 = p3.f۶۹۴۰y;
                if (m5.f۶۹۰۸m != f8) {
                    m5.f۶۹۰۳h |= 16;
                    m5.f۶۹۰۸m = f8;
                }
                m5.h(p3.f۶۹۴۱z);
                float f9 = p3.f۶۹۲۶A;
                if (m5.f۶۹۱۲q != f9) {
                    m5.f۶۹۰۳h |= 256;
                    m5.f۶۹۱۲q = f9;
                }
                float f10 = p3.f۶۹۲۷B;
                if (m5.f۶۹۱۳r != f10) {
                    m5.f۶۹۰۳h |= 512;
                    m5.f۶۹۱۳r = f10;
                }
                float f11 = p3.C;
                if (m5.f۶۹۱۴s != f11) {
                    m5.f۶۹۰۳h |= 1024;
                    m5.f۶۹۱۴s = f11;
                }
                float f12 = p3.f۶۹۲۸D;
                if (m5.f۶۹۱۵t != f12) {
                    m5.f۶۹۰۳h |= 2048;
                    m5.f۶۹۱۵t = f12;
                }
                m5.m(p3.f۶۹۲۹E);
                m5.i(p3.f۶۹۳۰F);
                m5.d(p3.f۶۹۳۱G);
                if (!p۰۴۵m2.j.a(null, null)) {
                    m5.f۶۹۰۳h |= 131072;
                }
                m5.c(p3.f۶۹۳۲H);
                m5.k(p3.f۶۹۳۳I);
                int i9 = p3.f۶۹۳۴J;
                if (!p۰۰۱a0.K.p(m5.f۶۹۱۹x, i9)) {
                    m5.f۶۹۰۳h |= 32768;
                    m5.f۶۹۱۹x = i9;
                }
                return Y1.n.f۶۷۷۲a;
            case 17:
                p۰۲۱g0.C c4 = (p۰۲۱g0.C) obj;
                C۰۵۵۳c r5 = (C۰۵۵۳c) this.f۹۰۷j;
                r5.g(c4);
                p۰۴۱l2.c cVar = r5.f۸۱۵۷i;
                if (cVar != null) {
                    cVar.i(c4);
                }
                return Y1.n.f۶۷۷۲a;
            case 18:
                Throwable th3 = (Throwable) obj;
                p۰۲۲g1.P p4 = (p۰۲۲g1.P) this.f۹۰۷j;
                if (th3 != null) {
                    p4.f۸۳۵۲n.u(new p۰۲۲g1.Q(th3));
                }
                if (p4.f۸۳۵۴p.f۶۷۶۶i != Y1.m.f۶۷۷۱a) {
                    ((p۰۲۹i1.i) p4.f۸۳۵۴p.getValue()).close();
                }
                return Y1.n.f۶۷۷۲a;
            case 19:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "it");
                ((ArrayList) this.f۹۰۷j).add(str);
                return Y1.n.f۶۷۷۲a;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                H.Y0 y3 = (H.Y0) ((C۰۶۰۷l) this.f۹۰۷j).f۸۸۰۱d.e(obj);
                return new N0.j(y3 != null ? ((N0.j) y3.getValue()).f۴۶۰۶a : 0L);
            case 21:
                C۰۶۲۸q r6 = (C۰۶۲۸q) obj;
                float f13 = r6.f۹۱۶۷b;
                if (f13 < 0.0f) {
                    f13 = 0.0f;
                }
                if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                float f14 = r6.f۹۱۶۸c;
                if (f14 < -0.5f) {
                    f14 = -0.5f;
                }
                if (f14 > 0.5f) {
                    f14 = 0.5f;
                }
                float f15 = r6.f۹۱۶۹d;
                float f16 = f15 >= -0.5f ? f15 : -0.5f;
                float f17 = f16 <= 0.5f ? f16 : 0.5f;
                float f18 = r6.f۹۱۶۶a;
                f6 = f18 >= 0.0f ? f18 : 0.0f;
                return new p۰۰۱a0.u(p۰۰۱a0.u.a(p۰۰۱a0.K.b(f13, f14, f17, f6 <= 1.0f ? f6 : 1.0f, p۰۰۴b0.d.f۷۷۳۸t), (p۰۰۴b0.c) this.f۹۰۷j));
            case 22:
                Throwable th4 = (Throwable) obj;
                p۰۴۳m0.A a3 = (p۰۴۳m0.A) this.f۹۰۷j;
                InterfaceC۰۸۶۴f r7 = a3.f۹۲۰۰j;
                if (r7 != null) {
                    r7.q(th4);
                }
                a3.f۹۲۰۰j = null;
                return Y1.n.f۶۷۷۲a;
            case 23:
                X.c cVar2 = (X.c) obj;
                C۰۶۵۷s r9 = (C۰۶۵۷s) this.f۹۰۷j;
                if (cVar2.b() * r9.f۹۴۹۵x < 0.0f || Z.f.c(cVar2.f۶۶۶۲h.f()) <= 0.0f) {
                    return cVar2.a(C۰۶۵۶q.f۹۴۷۸j);
                }
                float f19 = 2;
                float fMin = Math.min(N0.e.a(r9.f۹۴۹۵x, 0.0f) ? 1.0f : (float) Math.ceil(cVar2.b() * r9.f۹۴۹۵x), (float) Math.ceil(Z.f.c(cVar2.f۶۶۶۲h.f()) / f19));
                float f20 = fMin / f19;
                long jG = X.d.g(f20, f20);
                long jH = X.d.h(Z.f.d(cVar2.f۶۶۶۲h.f()) - fMin, Z.f.b(cVar2.f۶۶۶۲h.f()) - fMin);
                float f21 = fMin * f19;
                boolean z4 = f21 > Z.f.c(cVar2.f۶۶۶۲h.f());
                p۰۰۱a0.I iB = r9.f۹۴۹۷z.b(cVar2.f۶۶۶۲h.f(), cVar2.f۶۶۶۲h.getLayoutDirection(), cVar2);
                if (!(iB instanceof p۰۰۱a0.F)) {
                    if (!(iB instanceof p۰۰۱a0.H)) {
                        if (!(iB instanceof p۰۰۱a0.G)) {
                            throw new B1.c();
                        }
                        AbstractC۰۴۵۹p r10 = r9.f۹۴۹۶y;
                        long j3 = z4 ? 0L : jG;
                        if (z4) {
                            jH = cVar2.f۶۶۶۲h.f();
                        }
                        return cVar2.a(new p۰۳۸l.A(r10, j3, jH, z4 ? p۰۰۷c0.g.f۷۸۸۶a : new p۰۰۷c0.h(fMin, 0.0f, 0, 0, 30), 1));
                    }
                    AbstractC۰۴۵۹p r13 = r9.f۹۴۹۶y;
                    Z.e eVar2 = ((p۰۰۱a0.H) iB).f۶۸۹۵a;
                    if (Y0.d.G(eVar2)) {
                        return cVar2.a(new p۰۴۶n.r(z4, r13, eVar2.f۶۸۰۴e, f20, fMin, jG, jH, new p۰۰۷c0.h(fMin, 0.0f, 0, 0, 30)));
                    }
                    if (r9.f۹۴۹۴w == null) {
                        r9.f۹۴۹۴w = new C۰۶۵۵p();
                    }
                    C۰۶۵۵p r14 = r9.f۹۴۹۴w;
                    p۰۴۵m2.j.c(r14);
                    p۰۰۱a0.J jH2 = r14.f۹۴۷۴d;
                    if (jH2 == null) {
                        jH2 = p۰۰۱a0.K.h();
                        r14.f۹۴۷۴d = jH2;
                    }
                    C۰۴۵۳j r15 = (C۰۴۵۳j) jH2;
                    r15.f();
                    p۰۰۱a0.J.b(r15, eVar2);
                    if (!z4) {
                        p۰۰۱a0.J jH3 = p۰۰۱a0.K.h();
                        p۰۰۱a0.J.b(jH3, new Z.e(fMin, fMin, eVar2.b() - fMin, eVar2.a() - fMin, X.d.M(fMin, eVar2.f۶۸۰۴e), X.d.M(fMin, eVar2.f۶۸۰۵f), X.d.M(fMin, eVar2.f۶۸۰۶g), X.d.M(fMin, eVar2.f۶۸۰۷h)));
                        r15.e(r15, jH3, 0);
                    }
                    return cVar2.a(new C۰۰۲۶x(r15, i6, r13));
                }
                AbstractC۰۴۵۹p r16 = r9.f۹۴۹۶y;
                p۰۰۱a0.F f22 = (p۰۰۱a0.F) iB;
                if (z4) {
                    return cVar2.a(new C۰۰۲۶x(f22, 28, r16));
                }
                if (r16 instanceof p۰۰۱a0.Q) {
                    long j4 = ((p۰۰۱a0.Q) r16).f۶۹۴۲a;
                    r11 = new C۰۴۵۶m(j4, 5, Build.VERSION.SDK_INT >= 29 ? C۰۴۵۷n.f۶۹۷۰a.a(j4, 5) : new PorterDuffColorFilter(p۰۰۱a0.K.C(j4), p۰۰۱a0.K.F(5)));
                    i3 = 1;
                } else {
                    i3 = 0;
                    r11 = null;
                }
                p۰۰۱a0.J j5 = f22.f۶۸۹۳a;
                Z.d dVarC = ((C۰۴۵۳j) j5).c();
                if (r9.f۹۴۹۴w == null) {
                    r9.f۹۴۹۴w = new C۰۶۵۵p();
                }
                C۰۶۵۵p r17 = r9.f۹۴۹۴w;
                p۰۴۵m2.j.c(r17);
                p۰۰۱a0.J jH4 = r17.f۹۴۷۴d;
                if (jH4 == null) {
                    jH4 = p۰۰۱a0.K.h();
                    r17.f۹۴۷۴d = jH4;
                }
                p۰۰۱a0.J j6 = jH4;
                C۰۴۵۳j r18 = (C۰۴۵۳j) j6;
                r18.f();
                p۰۰۱a0.J.a(j6, dVarC);
                r18.e(r18, j5, 0);
                p۰۴۵m2.u uVar2 = new p۰۴۵m2.u();
                C۰۴۵۶m r36 = r11;
                int i10 = i3;
                long jM = p۰۰۰a.a.m((int) Math.ceil(dVarC.d()), (int) Math.ceil(dVarC.c()));
                C۰۶۵۵p r19 = r9.f۹۴۹۴w;
                p۰۴۵m2.j.c(r19);
                C۰۴۵۰g r20 = r19.f۹۴۷۱a;
                p۰۰۱a0.r rVarA = r19.f۹۴۷۲b;
                p۰۰۱a0.D d3 = r20 != null ? new p۰۰۱a0.D(r20.a()) : null;
                try {
                    try {
                        if (!(d3 == null ? false : p۰۰۱a0.D.a(d3.f۶۸۹۱a, 0))) {
                            p۰۰۱a0.D d4 = r20 != null ? new p۰۰۱a0.D(r20.a()) : null;
                            if (d4 instanceof p۰۰۱a0.D) {
                                int i11 = d4.f۶۸۹۱a;
                                i4 = i10;
                                z3 = i4 == i11;
                            } else {
                                z3 = false;
                                i4 = i10;
                            }
                            if (z3) {
                            }
                            if (r20 != null || rVarA == null) {
                                r20 = p۰۰۱a0.K.f((int) (jM >> 32), (int) (jM & 4294967295L), i4);
                                r19.f۹۴۷۱a = r20;
                                rVarA = p۰۰۱a0.K.a(r20);
                                r19.f۹۴۷۲b = rVarA;
                            } else {
                                float fD2 = Z.f.d(cVar2.f۶۶۶۲h.f());
                                Bitmap bitmap = r20.f۶۹۵۶a;
                                if (fD2 > bitmap.getWidth() || Z.f.b(cVar2.f۶۶۶۲h.f()) > bitmap.getHeight() || i7 == 0) {
                                    r20 = p۰۰۱a0.K.f((int) (jM >> 32), (int) (jM & 4294967295L), i4);
                                    r19.f۹۴۷۱a = r20;
                                    rVarA = p۰۰۱a0.K.a(r20);
                                    r19.f۹۴۷۲b = rVarA;
                                }
                            }
                            bVar = r19.f۹۴۷۳c;
                            if (bVar == null) {
                                bVar = new p۰۰۷c0.b();
                                r19.f۹۴۷۳c = bVar;
                            }
                            long jL0 = p۰۰۰a.a.l0(jM);
                            N0.k layoutDirection = cVar2.f۶۶۶۲h.getLayoutDirection();
                            p۰۰۷c0.a aVar = bVar.f۷۸۸۱h;
                            N0.b bVar2 = aVar.f۷۸۷۷a;
                            N0.k kVar = aVar.f۷۸۷۸b;
                            p۰۰۱a0.r rVar = aVar.f۷۸۷۹c;
                            C۰۴۵۰g r33 = r20;
                            long j7 = aVar.f۷۸۸۰d;
                            aVar.f۷۸۷۷a = cVar2;
                            aVar.f۷۸۷۸b = layoutDirection;
                            aVar.f۷۸۷۹c = rVarA;
                            aVar.f۷۸۸۰d = jL0;
                            rVarA.f();
                            p۰۰۷c0.d.W(bVar, p۰۰۱a0.u.f۶۹۷۷b, 0L, jL0, 0.0f, 58);
                            f3 = -dVarC.f۶۷۹۶a;
                            f4 = -dVarC.f۶۷۹۷b;
                            r12 = bVar.f۷۸۸۲i;
                            ((B.X) r12.f۲۴۴۱b).t(f3, f4);
                            p۰۰۷c0.d.u(bVar, f22.f۶۸۹۳a, r16, 0.0f, new p۰۰۷c0.h(f21, 0.0f, 0, 0, 30), 52);
                            float f23 = 1;
                            float fD3 = (Z.f.d(bVar.f()) + f23) / Z.f.d(bVar.f());
                            float fB = (Z.f.b(bVar.f()) + f23) / Z.f.b(bVar.f());
                            long jY = bVar.y();
                            jN = r12.n();
                            r12.h().f();
                            ((B.X) r12.f۲۴۴۱b).q(fD3, fB, jY);
                            p۰۰۷c0.d.u(bVar, j6, r16, 0.0f, null, 28);
                            r12.h().b();
                            r12.A(jN);
                            ((B.X) r12.f۲۴۴۱b).t(-f3, -f4);
                            rVarA.b();
                            aVar.f۷۸۷۷a = bVar2;
                            aVar.f۷۸۷۸b = kVar;
                            aVar.f۷۸۷۹c = rVar;
                            aVar.f۷۸۸۰d = j7;
                            r33.f۶۹۵۶a.prepareToDraw();
                            uVar2.f۹۳۱۲h = r33;
                            return cVar2.a(new B0.m(dVarC, uVar2, jM, r36));
                        }
                        i4 = i10;
                        ((B.X) r12.f۲۴۴۱b).q(fD3, fB, jY);
                        p۰۰۷c0.d.u(bVar, j6, r16, 0.0f, null, 28);
                        r12.h().b();
                        r12.A(jN);
                        ((B.X) r12.f۲۴۴۱b).t(-f3, -f4);
                        rVarA.b();
                        aVar.f۷۸۷۷a = bVar2;
                        aVar.f۷۸۷۸b = kVar;
                        aVar.f۷۸۷۹c = rVar;
                        aVar.f۷۸۸۰d = j7;
                        r33.f۶۹۵۶a.prepareToDraw();
                        uVar2.f۹۳۱۲h = r33;
                        return cVar2.a(new B0.m(dVarC, uVar2, jM, r36));
                    } catch (Throwable th5) {
                        r12.h().b();
                        r12.A(jN);
                        throw th5;
                    }
                    p۰۰۷c0.d.u(bVar, f22.f۶۸۹۳a, r16, 0.0f, new p۰۰۷c0.h(f21, 0.0f, 0, 0, 30), 52);
                    float f24 = 1;
                    float fD4 = (Z.f.d(bVar.f()) + f24) / Z.f.d(bVar.f());
                    float fB2 = (Z.f.b(bVar.f()) + f24) / Z.f.b(bVar.f());
                    long jY2 = bVar.y();
                    jN = r12.n();
                    r12.h().f();
                } catch (Throwable th6) {
                    ((B.X) r12.f۲۴۴۱b).t(-f3, -f4);
                    throw th6;
                }
                i7 = 1;
                if (r20 != null) {
                    r20 = p۰۰۱a0.K.f((int) (jM >> 32), (int) (jM & 4294967295L), i4);
                    r19.f۹۴۷۱a = r20;
                    rVarA = p۰۰۱a0.K.a(r20);
                    r19.f۹۴۷۲b = rVarA;
                } else {
                    r20 = p۰۰۱a0.K.f((int) (jM >> 32), (int) (jM & 4294967295L), i4);
                    r19.f۹۴۷۱a = r20;
                    rVarA = p۰۰۱a0.K.a(r20);
                    r19.f۹۴۷۲b = rVarA;
                }
                bVar = r19.f۹۴۷۳c;
                if (bVar == null) {
                    bVar = new p۰۰۷c0.b();
                    r19.f۹۴۷۳c = bVar;
                }
                long jL1 = p۰۰۰a.a.l0(jM);
                N0.k layoutDirection2 = cVar2.f۶۶۶۲h.getLayoutDirection();
                p۰۰۷c0.a aVar2 = bVar.f۷۸۸۱h;
                N0.b bVar3 = aVar2.f۷۸۷۷a;
                N0.k kVar2 = aVar2.f۷۸۷۸b;
                p۰۰۱a0.r rVar2 = aVar2.f۷۸۷۹c;
                C۰۴۵۰g r34 = r20;
                long j8 = aVar2.f۷۸۸۰d;
                aVar2.f۷۸۷۷a = cVar2;
                aVar2.f۷۸۷۸b = layoutDirection2;
                aVar2.f۷۸۷۹c = rVarA;
                aVar2.f۷۸۸۰d = jL1;
                rVarA.f();
                p۰۰۷c0.d.W(bVar, p۰۰۱a0.u.f۶۹۷۷b, 0L, jL1, 0.0f, 58);
                f3 = -dVarC.f۶۷۹۶a;
                f4 = -dVarC.f۶۷۹۷b;
                r12 = bVar.f۷۸۸۲i;
                ((B.X) r12.f۲۴۴۱b).t(f3, f4);
                break;
            case 24:
                long j9 = ((Z.c) obj).f۶۷۹۴a;
                C۰۶۶۱w r21 = (C۰۶۶۱w) this.f۹۰۷j;
                if (r21.f۹۵۲۱A) {
                    r21.f۹۵۲۲B.invoke();
                }
                return Y1.n.f۶۷۷۲a;
            case 25:
                float fFloatValue2 = ((Number) obj).floatValue();
                p۰۴۶n.s0 s0Var = (p۰۴۶n.s0) this.f۹۰۷j;
                float fH = s0Var.f۹۴۹۹a.h() + fFloatValue2 + s0Var.f۹۵۰۳e;
                float fR = X.k.r(fH, 0.0f, s0Var.f۹۵۰۲d.h());
                int i12 = (fH == fR ? 1 : 0) ^ 1;
                C۰۱۹۲i0 r22 = s0Var.f۹۴۹۹a;
                float fH2 = fR - r22.h();
                int iRound = Math.round(fH2);
                r22.i(r22.h() + iRound);
                s0Var.f۹۵۰۳e = fH2 - iRound;
                if (i12 != 0) {
                    fFloatValue2 = fH2;
                }
                return Float.valueOf(fFloatValue2);
            case 26:
                ((p۰۵۰o.n) this.f۹۰۷j).f۹۵۹۴a.setValue(new p۰۵۰o.l(((Z.c) obj).f۶۷۹۴a));
                return Y1.n.f۶۷۷۲a;
            case 27:
                ((C۰۷۰۱s0) this.f۹۰۷j).f۹۹۴۸L.f۹۸۹۱z = (p۰۵۶q0.r) obj;
                return Y1.n.f۶۷۷۲a;
            case 28:
                long j10 = ((Z.c) obj).f۶۷۹۴a;
                p۰۵۴p.A0 a1 = (p۰۵۴p.A0) this.f۹۰۷j;
                return new Z.c(p۰۵۴p.A0.a(a1, a1.f۹۶۳۴h, j10, a1.f۹۶۳۳g));
            default:
                float f25 = -((Number) obj).floatValue();
                p۰۶۱s.v vVar2 = (p۰۶۱s.v) this.f۹۰۷j;
                if ((f25 >= 0.0f || vVar2.a()) && (f25 <= 0.0f || vVar2.c())) {
                    if (Math.abs(vVar2.f۱۰۴۴۳g) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + vVar2.f۱۰۴۴۳g).toString());
                    }
                    float f26 = vVar2.f۱۰۴۴۳g + f25;
                    vVar2.f۱۰۴۴۳g = f26;
                    if (Math.abs(f26) > 0.5f) {
                        p۰۶۱s.n nVarG = (p۰۶۱s.n) vVar2.f۱۰۴۴۱e.getValue();
                        float f27 = vVar2.f۱۰۴۴۳g;
                        int iRound2 = Math.round(f27);
                        p۰۶۱s.n nVar = vVar2.f۱۰۴۳۹c;
                        boolean zA = nVarG.a(iRound2, !vVar2.f۱۰۴۳۸b);
                        if (zA && nVar != null) {
                            zA = nVar.a(iRound2, true);
                        }
                        if (zA) {
                            vVar2.f(nVarG, vVar2.f۱۰۴۳۸b, true);
                            vVar2.f۱۰۴۵۷u.setValue(Y1.n.f۶۷۷۲a);
                            f5 = f27 - vVar2.f۱۰۴۴۳g;
                        } else {
                            p۰۶۲s0.E e3 = vVar2.f۱۰۴۴۶j;
                            if (e3 != null) {
                                e3.k();
                            }
                            f5 = f27 - vVar2.f۱۰۴۴۳g;
                            nVarG = vVar2.g();
                        }
                        vVar2.h(f5, nVarG);
                    }
                    if (Math.abs(vVar2.f۱۰۴۴۳g) > 0.5f) {
                        f25 -= vVar2.f۱۰۴۴۳g;
                        vVar2.f۱۰۴۴۳g = 0.0f;
                    }
                    f6 = f25;
                }
                return Float.valueOf(-f6);
        }
    }
}
