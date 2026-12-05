package p۰۵۰o;

import A.k;
import B.C۰۰۰۴a;
import B.C۰۰۲۶x;
import B0.J;
import E.P;
import E.V;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import P.a;
import Q0.A;
import Q0.m;
import T.b;
import T.h;
import T.n;
import T.q;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p۰۰۱a0.C;
import p۰۰۱a0.K;
import p۰۰۱a0.u;
import p۰۴۱l2.f;
import p۰۴۵m2.j;
import p۰۵۶q0.H;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۵۸r.S;
import p۰۵۸r.T;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۷۵w.d;
import p۰۷۵w.e;
import p۰۷۹x.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f۹۶۰۱a = new A(14, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f۹۶۰۲b;

    static {
        long j3 = u.f۶۹۷۸c;
        long j4 = u.f۶۹۷۷b;
        f۹۶۰۲b = new b(j3, j4, j4, u.b(0.38f, j4), u.b(0.38f, j4));
    }

    public static final void a(b bVar, q qVar, a aVar, C۰۲۰۷q r14, int i3) {
        int i4;
        r14.b0(-921259293);
        if ((i3 & 6) == 0) {
            i4 = (r14.g(bVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r14.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r14.i(aVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r14.F()) {
            r14.U();
        } else {
            float f3 = j.f۹۵۸۱d;
            d dVarA = e.a(j.f۹۵۸۲e);
            float f4 = 0;
            boolean z3 = Float.compare(f3, f4) > 0;
            long j3 = C.f۶۸۹۰a;
            q qVarP = X.d.P(androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.a((Float.compare(f3, f4) > 0 || z3) ? qVar.j(new ShadowGraphicsLayerElement(dVarA, z3, j3, j3)) : qVar, bVar.f۹۵۵۵a, K.f۶۸۹۷a)), 0.0f, j.f۹۵۸۶i, 1), X.d.J(r14));
            int i5 = (i4 << 3) & 7168;
            C۰۷۴۴d r3 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            C۰۷۶۰u r4 = AbstractC۰۷۵۸s.a(b.f۶۴۵۳t, r14, 0);
            int i6 = r14.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r5 = r14.n();
            q qVarD = T.a.d(r14, qVarP);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r6 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r14.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r14.d0();
            if (r14.f۲۸۰۹O) {
                r14.m(r6);
            } else {
                r14.m0();
            }
            C۰۱۸۱d.V(r14, r4, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r14, r5, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r7 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r14.f۲۸۰۹O || !j.a(r14.P(), Integer.valueOf(i6))) {
                k.p(i6, r14, i6, r7);
            }
            C۰۱۸۱d.V(r14, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            aVar.f(C۰۷۶۱v.f۱۰۲۷۶a, r14, Integer.valueOf(((i5 >> 6) & 112) | 6));
            r14.r(true);
        }
        C۰۲۱۵u0 r15 = r14.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new C۰۰۰۴a(bVar, qVar, aVar, i3, 5);
        }
    }

    public static final void b(String str, boolean z3, b bVar, q qVar, f fVar, p۰۴۱l2.a aVar, C۰۲۰۷q r37, int i3) {
        int i4;
        boolean z4;
        r37.b0(791018367);
        if ((i3 & 6) == 0) {
            i4 = (r37.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r37.h(z3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r37.g(bVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r37.g(qVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r37.i(fVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r37.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && r37.F()) {
            r37.U();
        } else {
            h hVar = j.f۹۵۸۳f;
            C۰۷۴۴d r6 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            float f3 = j.f۹۵۸۵h;
            C۰۷۴۹i r7 = new C۰۷۴۹i(f3);
            boolean z5 = ((i4 & 112) == 32) | ((458752 & i4) == 131072);
            Object objP = r37.P();
            if (z5 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new c.a(aVar, z3);
                r37.j0(objP);
            }
            q qVarC = c.c(androidx.compose.foundation.a.d(qVar, z3, str, (p۰۴۱l2.a) objP, 4), 1.0f);
            float f4 = j.f۹۵۷۸a;
            float f5 = j.f۹۵۷۹b;
            float f6 = j.f۹۵۸۰c;
            q qVarI = androidx.compose.foundation.layout.a.i(c.k(qVarC, f4, f6, f5, f6), f3, 0.0f, 2);
            T tA = S.a(r7, hVar, r37, 54);
            int i5 = r37.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r5 = r37.n();
            q qVarD = T.a.d(r37, qVarI);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z6 = r37.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z6) {
                C۰۱۸۱d.J();
                throw null;
            }
            r37.d0();
            if (r37.f۲۸۰۹O) {
                r37.m(r8);
            } else {
                r37.m0();
            }
            C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r37, tA, r9);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r37, r5, r3);
            C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r37.f۲۸۰۹O || !j.a(r37.P(), Integer.valueOf(i5))) {
                k.p(i5, r37, i5, r10);
            }
            C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r37, qVarD, r4);
            if (fVar == null) {
                r37.Z(554568909);
                z4 = false;
            } else {
                r37.Z(554568910);
                n nVar = n.f۶۴۶۹b;
                float f7 = j.f۹۵۸۷j;
                q qVarH = c.h(nVar, f7, 0.0f, f7, f7, 2);
                H hE = AbstractC۰۷۵۶p.e(b.f۶۴۴۱h, false);
                int i6 = r37.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r12 = r37.n();
                q qVarD2 = T.a.d(r37, qVarH);
                if (!z6) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r37.d0();
                if (r37.f۲۸۰۹O) {
                    r37.m(r8);
                } else {
                    r37.m0();
                }
                C۰۱۸۱d.V(r37, hE, r9);
                C۰۱۸۱d.V(r37, r12, r3);
                if (r37.f۲۸۰۹O || !j.a(r37.P(), Integer.valueOf(i6))) {
                    k.p(i6, r37, i6, r10);
                }
                C۰۱۸۱d.V(r37, qVarD2, r4);
                z4 = false;
                fVar.f(new u(z3 ? bVar.f۹۵۵۷c : bVar.f۹۵۵۹e), r37, 0);
                r37.r(true);
            }
            r37.r(z4);
            J j3 = new J(z3 ? bVar.f۹۵۵۶b : bVar.f۹۵۵۸d, j.f۹۵۸۸k, j.f۹۵۸۹l, null, j.f۹۵۹۱n, j.f۹۵۸۴g, j.f۹۵۹۰m, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            L.a(str, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true), j3, null, 0, false, 1, 0, null, r37, (i4 & 14) | 1572864, 440);
            r37.r(true);
        }
        C۰۲۱۵u0 r11 = r37.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new E.K(str, z3, bVar, qVar, fVar, aVar, i3);
        }
    }

    public static final void c(g gVar, p۰۴۱l2.a aVar, q qVar, C۰۰۲۶x r28, C۰۲۰۷q r29, int i3) {
        int i4;
        r29.b0(712057293);
        if ((i3 & 6) == 0) {
            i4 = (r29.g(gVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r29.i(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r29.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r29.i(r28) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && r29.F()) {
            r29.U();
        } else {
            Context context = (Context) r29.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
            boolean zG = r29.g((Configuration) r29.l(AndroidCompositionLocals_androidKt.f۷۲۴۶a)) | r29.g(context);
            Object objP = r29.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                b bVar = f۹۶۰۲b;
                long jC = bVar.f۹۵۵۵a;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int iC = K.C(jC);
                int color = typedArrayObtainStyledAttributes.getColor(0, iC);
                typedArrayObtainStyledAttributes.recycle();
                if (color != iC) {
                    jC = K.c(color);
                }
                long j3 = jC;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                long jC2 = bVar.f۹۵۵۶b;
                int iC2 = K.C(jC2);
                Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iC2)) : null;
                if (numValueOf != null && numValueOf.intValue() != iC2) {
                    jC2 = K.c(numValueOf.intValue());
                }
                long j4 = jC2;
                long jC3 = bVar.f۹۵۵۸d;
                int iC3 = K.C(jC3);
                Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iC3)) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != iC3) {
                    jC3 = K.c(numValueOf2.intValue());
                }
                long j5 = jC3;
                objP = new b(j3, j4, j4, j5, j5);
                r29.j0(objP);
            }
            d(gVar, aVar, qVar, (b) objP, r28, r29, (i4 & 1022) | ((i4 << 3) & 57344));
        }
        C۰۲۱۵u0 r7 = r29.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new P(gVar, aVar, qVar, r28, i3, 2);
        }
    }

    public static final void d(g gVar, p۰۴۱l2.a aVar, q qVar, b bVar, C۰۰۲۶x r13, C۰۲۰۷q r14, int i3) {
        int i4;
        r14.b0(1447189339);
        if ((i3 & 6) == 0) {
            i4 = (r14.g(gVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r14.i(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r14.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r14.g(bVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r14.i(r13) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && r14.F()) {
            r14.U();
        } else {
            m.a(gVar, aVar, f۹۶۰۱a, P.b.c(795909757, new V(bVar, qVar, r13), r14), r14, (i4 & 14) | 3456 | (i4 & 112), 0);
        }
        C۰۲۱۵u0 r15 = r14.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new o(gVar, aVar, qVar, bVar, r13, i3);
        }
    }
}
