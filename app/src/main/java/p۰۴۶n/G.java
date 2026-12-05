package p۰۴۶n;

import B.Z;
import F.C۰۱۵۳p;
import F.C۰۱۵۵s;
import H.C۰۲۰۲n0;
import H.C۰۲۲۲y;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import H.Z0;
import I1.Q;
import N0.o;
import Y0.d;
import Y1.n;
import Z1.m;
import android.content.Context;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import io.nekohasekai.libbox.Libbox;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p۰۰۵b1.AbstractC۰۵۳۴l;
import p۰۰۵b1.AbstractC۰۵۴۰s;
import p۰۳۳j1.i;
import p۰۳۶k0.b;
import p۰۴۰l1.p;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۲m.I;
import p۰۴۲m.f0;
import p۰۴۳m0.g;
import p۰۴۳m0.r;
import p۰۴۵m2.k;
import p۰۴۵m2.s;
import p۰۵۳o2.a;
import p۰۵۴p.A0;
import p۰۵۴p.C۰۶۷۹h;
import p۰۵۴p.C۰۷۰۰s;
import p۰۵۴p.C۰۷۰۴u;
import p۰۵۴p.C۰۷۱۱x0;
import p۰۵۴p.N;
import p۰۵۴p.O;
import p۰۵۴p.P;
import p۰۵۴p.U;
import p۰۵۴p.X;
import p۰۵۴p.d1;
import p۰۵۵q.j;
import p۰۵۵q.l;
import p۰۵۸r.C;
import p۰۵۸r.a0;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.M;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.C۰۸۳۰l;
import p۰۶۵t0.C۰۸۳۱l0;
import p۰۶۵t0.C۰۸۵۰v0;
import p۰۶۵t0.P0;
import p۰۶۵t0.T;
import p۰۶۵t0.T0;
import p۰۶۵t0.o1;
import p۰۶۵t0.p1;
import p۰۷۹x.E;
import p۰۷۹x.L;
import p۰۸۶y2.f;
import p۰۸۷z.y;
import s1.B;
import s1.D;
import s1.h;
import s1.u;
import s1.w;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final class G extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۳۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۹۳۳۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۹۳۴۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC۰۱۸۲d0 r3, l lVar) {
        super(1);
        this.f۹۳۳۸i = 20;
        this.f۹۳۴۰k = r3;
        this.f۹۳۳۹j = lVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        u uVar;
        u uVar2;
        InputConnection inputConnection;
        C۰۵۰۸v r3;
        int i3 = 6;
        int i4 = 5;
        int i5 = 4;
        int i6 = 0;
        zD = false;
        zD = false;
        zD = false;
        zD = false;
        zD = false;
        boolean zD = false;
        z = false;
        z = false;
        boolean z3 = false;
        int i7 = 1;
        switch (this.f۹۳۳۸i) {
            case 0:
                ((l) this.f۹۳۳۹j).c((j) this.f۹۳۴۰k);
                return n.f۶۷۷۲a;
            case 1:
                ((g) this.f۹۳۳۹j).f۹۲۳۴a.n((C۰۶۷۹h) this.f۹۳۴۰k);
                return n.f۶۷۷۲a;
            case 2:
                Q q3 = (Q) this.f۹۳۳۹j;
                d.i(q3, (r) obj);
                Z0 z4 = AbstractC۰۸۲۷j0.f۱۱۲۷۰q;
                N n3 = (N) this.f۹۳۴۰k;
                float fD = ((T0) AbstractC۰۷۷۲g.i(n3, z4)).d();
                long jW = a.w(fD, fD);
                if (o.b(jW) <= 0.0f || o.c(jW) <= 0.0f) {
                    d.R("maximumVelocity should be a positive value. You specified=" + ((Object) o.g(jW)));
                    throw null;
                }
                float fB = o.b(jW);
                p pVar = (p) q3.f۳۵۷۲b;
                float fB2 = pVar.b(fB);
                float fC = o.c(jW);
                p pVar2 = (p) q3.f۳۵۷۳c;
                long jW2 = a.w(fB2, pVar2.b(fC));
                p۰۴۷n0.a[] aVarArr = (p۰۴۷n0.a[]) pVar.f۸۸۹۷e;
                m.f0(aVarArr, 0, aVarArr.length);
                pVar.f۸۸۹۶d = 0;
                p۰۴۷n0.a[] aVarArr2 = (p۰۴۷n0.a[]) pVar2.f۸۸۹۷e;
                m.f0(aVarArr2, 0, aVarArr2.length);
                pVar2.f۸۸۹۶d = 0;
                q3.f۳۵۷۱a = 0L;
                f fVar = n3.f۹۷۲۸A;
                if (fVar != null) {
                    O o3 = P.f۹۷۳۹a;
                    fVar.j(new C۰۷۰۴u(a.w(Float.isNaN(o.b(jW2)) ? 0.0f : o.b(jW2), Float.isNaN(o.c(jW2)) ? 0.0f : o.c(jW2))));
                }
                return n.f۶۷۷۲a;
            case 3:
                long j3 = ((C۰۷۰۰s) obj).f۹۹۴۰a;
                U u3 = (U) this.f۹۳۴۰k;
                long jI = Z.c.i(u3.f۹۷۶۷J ? -1.0f : 1.0f, j3);
                X x3 = u3.f۹۷۶۳F;
                O o4 = P.f۹۷۳۹a;
                float fE = x3 == X.f۹۷۹۵h ? Z.c.e(jI) : Z.c.d(jI);
                C۰۱۵۵s r4 = ((F.r) this.f۹۳۳۹j).f۲۰۳۵a;
                C۰۱۵۳p.a(r4.f۲۰۴۸m, r4.f(fE));
                return n.f۶۷۷۲a;
            case 4:
                long j4 = ((C۰۷۰۰s) obj).f۹۹۴۰a;
                long jA = ((A0) this.f۹۳۴۰k).f۹۶۳۰d == X.f۹۷۹۶i ? Z.c.a(j4, 0.0f, 1) : Z.c.a(j4, 0.0f, 2);
                A0 a1 = ((C۰۷۱۱x0) this.f۹۳۳۹j).f۹۹۷۶a;
                a1.f۹۶۳۳g = 1;
                g0 g0Var = a1.f۹۶۲۸b;
                if (g0Var == null || !(a1.f۹۶۲۷a.a() || a1.f۹۶۲۷a.c())) {
                    A0.a(a1, a1.f۹۶۳۴h, jA, 1);
                } else {
                    g0Var.e(jA, a1.f۹۶۳۳g, a1.f۹۶۳۶j);
                }
                return n.f۶۷۷۲a;
            case 5:
                ((Number) obj).longValue();
                d1 d1Var = (d1) this.f۹۳۳۹j;
                float f3 = d1Var.f۹۸۴۷e;
                d1Var.f۹۸۴۷e = 0.0f;
                ((c) this.f۹۳۴۰k).i(Float.valueOf(f3));
                return n.f۶۷۷۲a;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                a0 a0Var = (a0) this.f۹۳۳۹j;
                int i8 = a0Var.f۱۰۲۱۱t;
                View view = (View) this.f۹۳۴۰k;
                if (i8 == 0) {
                    int i9 = AbstractC۰۵۴۰s.f۷۸۵۳a;
                    C c3 = a0Var.f۱۰۲۱۲u;
                    AbstractC۰۵۳۴l.u(view, c3);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(c3);
                    AbstractC۰۵۴۰s.a(view, c3);
                }
                a0Var.f۱۰۲۱۱t++;
                return new I(a0Var, i4, view);
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                D d3 = (D) obj;
                p۰۴۵m2.j.f(d3, "$this$navOptions");
                B b3 = d3.f۱۰۷۶۲a;
                b3.f۱۰۷۴۹a = 0;
                b3.f۱۰۷۵۰b = 0;
                b3.f۱۰۷۵۱c = -1;
                b3.f۱۰۷۵۲d = -1;
                u uVar3 = (u) this.f۹۳۳۹j;
                if (uVar3 instanceof w) {
                    int i10 = u.f۱۰۸۴۲p;
                    Iterator it = d.C(uVar3).iterator();
                    do {
                        boolean zHasNext = it.hasNext();
                        z zVar = (z) this.f۹۳۴۰k;
                        if (zHasNext) {
                            uVar = (u) it.next();
                            h hVar = (h) zVar.f۱۰۸۷۸g.m();
                            uVar2 = hVar != null ? hVar.f۱۰۷۸۶i : null;
                        } else {
                            int i11 = w.f۱۰۸۵۴u;
                            d3.f۱۰۷۶۵d = X.d.y(zVar.f()).f۱۰۸۴۹n;
                            C۰۲۲۲y r5 = new C۰۲۲۲y();
                            r5.f۲۹۰۲a = true;
                            d3.f۱۰۷۶۶e = r5.f۲۹۰۲a;
                        }
                    } while (!p۰۴۵m2.j.a(uVar, uVar2 != null ? uVar2.f۱۰۸۴۴i : null));
                }
                return n.f۶۷۷۲a;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                p۰۶۴t.G g3 = (p۰۶۴t.G) this.f۹۳۳۹j;
                LinkedHashSet linkedHashSet = g3.f۱۰۹۱۸c;
                Object obj2 = this.f۹۳۴۰k;
                linkedHashSet.remove(obj2);
                return new I(g3, i3, obj2);
            case 9:
                Context context = (Context) this.f۹۳۳۹j;
                Context applicationContext = context.getApplicationContext();
                p۰۶۵t0.O o5 = (p۰۶۵t0.O) this.f۹۳۴۰k;
                applicationContext.registerComponentCallbacks(o5);
                return new I(context, 7, o5);
            case 10:
                Context context2 = (Context) this.f۹۳۳۹j;
                Context applicationContext2 = context2.getApplicationContext();
                p۰۶۵t0.P p3 = (p۰۶۵t0.P) this.f۹۳۴۰k;
                applicationContext2.registerComponentCallbacks(p3);
                return new I(context2, 8, p3);
            case 11:
                return new C۰۸۵۰v0((y) this.f۹۳۳۹j, new M(i5, (T) this.f۹۳۴۰k));
            case 12:
                C۰۸۵۰v0 r11 = (C۰۸۵۰v0) this.f۹۳۳۹j;
                synchronized (r11.f۱۱۴۳۳c) {
                    try {
                        r11.f۱۱۴۳۵e = true;
                        J.d dVar = r11.f۱۱۴۳۴d;
                        int i12 = dVar.f۴۰۱۵j;
                        if (i12 > 0) {
                            Object[] objArr = dVar.f۴۰۱۳h;
                            do {
                                H0.p pVar3 = (H0.p) ((WeakReference) objArr[i6]).get();
                                if (pVar3 != null && (inputConnection = pVar3.f۲۹۹۸b) != null) {
                                    pVar3.a(inputConnection);
                                    pVar3.f۲۹۹۸b = null;
                                }
                                i6++;
                            } while (i6 < i12);
                        }
                        r11.f۱۱۴۳۴d.h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((T) this.f۹۳۴۰k).f۱۱۱۵۱i.f۲۹۲۲a.g();
                return n.f۶۷۷۲a;
            case 13:
                p۰۶۵t0.X x4 = (p۰۶۵t0.X) this.f۹۳۳۹j;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.f۹۳۴۰k;
                synchronized (x4.f۱۱۱۸۳l) {
                    x4.f۱۱۱۸۵n.remove(frameCallback);
                }
                return n.f۶۷۷۲a;
            case 14:
                ((Choreographer) ((C۰۲۰۲n0) this.f۹۳۳۹j).f۲۷۷۹i).removeFrameCallback((Choreographer.FrameCallback) this.f۹۳۴۰k);
                return n.f۶۷۷۲a;
            case 15:
                C۰۸۳۰l r12 = (C۰۸۳۰l) obj;
                p1 p1Var = (p1) this.f۹۳۳۹j;
                if (!p1Var.f۱۱۳۱۶j) {
                    C۰۵۰۸v r13 = r12.f۱۱۲۸۵a.e();
                    e eVar = (e) this.f۹۳۴۰k;
                    p1Var.f۱۱۳۱۸l = eVar;
                    if (p1Var.f۱۱۳۱۷k == null) {
                        p1Var.f۱۱۳۱۷k = r13;
                        r13.a(p1Var);
                    } else if (r13.f۷۵۱۷c.compareTo(EnumC۰۵۰۲o.f۷۵۰۸j) >= 0) {
                        p1Var.f۱۱۳۱۵i.c(new P.a(-2000640158, new o1(p1Var, eVar, i7), true));
                    }
                }
                return n.f۶۷۷۲a;
            case 16:
                z zVar2 = (z) this.f۹۳۳۹j;
                zVar2.getClass();
                InterfaceC۰۵۰۶t r6 = (InterfaceC۰۵۰۶t) this.f۹۳۴۰k;
                p۰۴۵m2.j.f(r6, "owner");
                if (!r6.equals(zVar2.f۱۰۸۸۶o)) {
                    InterfaceC۰۵۰۶t r7 = zVar2.f۱۰۸۸۶o;
                    s1.j jVar = zVar2.f۱۰۸۹۰s;
                    if (r7 != null && (r3 = r7.e()) != null) {
                        r3.f(jVar);
                    }
                    zVar2.f۱۰۸۸۶o = r6;
                    r6.e().a(jVar);
                }
                return new f0(1);
            case 17:
                return new I((Y0) this.f۹۳۳۹j, 10, (p۰۶۶t1.i) this.f۹۳۴۰k);
            case 18:
                KeyEvent keyEvent = ((b) obj).f۸۷۱۳a;
                if (((p۰۷۹x.O) this.f۹۳۳۹j).a() == E.f۱۱۷۸۸i && keyEvent.getKeyCode() == 4 && X.d.w(p۰۳۶k0.c.i0(keyEvent), 1)) {
                    ((Z) this.f۹۳۴۰k).g(null);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 19:
                KeyEvent keyEvent2 = ((b) obj).f۸۷۱۳a;
                InputDevice device = keyEvent2.getDevice();
                if (device != null && device.supportsSource(513) && !device.isVirtual() && X.d.w(p۰۳۶k0.c.i0(keyEvent2), 2) && keyEvent2.getSource() != 257) {
                    boolean zI = L.i(keyEvent2, 19);
                    Y.g gVar = (Y.g) this.f۹۳۳۹j;
                    if (zI) {
                        zD = ((androidx.compose.ui.focus.b) gVar).d(5);
                    } else if (L.i(keyEvent2, 20)) {
                        zD = ((androidx.compose.ui.focus.b) gVar).d(6);
                    } else if (L.i(keyEvent2, 21)) {
                        zD = ((androidx.compose.ui.focus.b) gVar).d(3);
                    } else if (L.i(keyEvent2, 22)) {
                        zD = ((androidx.compose.ui.focus.b) gVar).d(4);
                    } else if (L.i(keyEvent2, 23)) {
                        P0 p0 = ((p۰۷۹x.O) this.f۹۳۴۰k).f۱۱۸۱۸c;
                        if (p0 != null) {
                            ((C۰۸۳۱l0) p0).b();
                        }
                        zD = true;
                    }
                }
                return Boolean.valueOf(zD);
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                return new I((InterfaceC۰۱۸۲d0) this.f۹۳۴۰k, 11, (l) this.f۹۳۳۹j);
            case 21:
                ((p۰۸۲x2.d) this.f۹۳۳۹j).f۱۲۱۵۵j.removeCallbacks((Runnable) this.f۹۳۴۰k);
                return n.f۶۷۷۲a;
            default:
                p۰۷۱u2.d dVar2 = (p۰۷۱u2.d) obj;
                s sVar = (s) this.f۹۳۳۹j;
                if (sVar.f۹۳۱۰h == -1) {
                    sVar.f۹۳۱۰h = dVar2.b().f۱۰۳۰۱h;
                }
                ((s) this.f۹۳۴۰k).f۹۳۱۰h = dVar2.b().f۱۰۳۰۲i + 1;
                return "";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(Object obj, int i3, Object obj2) {
        super(1);
        this.f۹۳۳۸i = i3;
        this.f۹۳۳۹j = obj;
        this.f۹۳۴۰k = obj2;
    }
}
