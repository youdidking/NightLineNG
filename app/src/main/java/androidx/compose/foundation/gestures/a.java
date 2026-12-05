package androidx.compose.foundation.gestures;

import T.q;
import Z.c;
import c2.d;
import p۰۴۵m2.r;
import p۰۴۶n.Z;
import p۰۴۶n.g0;
import p۰۵۴p.A0;
import p۰۵۴p.C۰۶۷۲d0;
import p۰۵۴p.C۰۶۷۴e0;
import p۰۵۴p.C۰۶۷۶f0;
import p۰۵۴p.C۰۶۷۸g0;
import p۰۵۴p.C۰۶۸۰h0;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۴p.InterfaceC۰۶۷۱d;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۴p.X;
import p۰۵۵q.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۶۷۴e0 f۷۰۹۰a = new C۰۶۷۴e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۶۷۲d0 f۷۰۹۱b = new C۰۶۷۲d0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۶۷۶f0 f۷۰۹۲c = new C۰۶۷۶f0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(A0 a1, long j3, d dVar) throws Throwable {
        C۰۶۷۸g0 r3;
        r rVar;
        if (dVar instanceof C۰۶۷۸g0) {
            r3 = (C۰۶۷۸g0) dVar;
            int i3 = r3.f۹۸۵۸k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۹۸۵۸k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۶۷۸g0(dVar);
            }
        } else {
            r3 = new C۰۶۷۸g0(dVar);
        }
        Object obj = r3.f۹۸۵۷j;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۹۸۵۸k;
        if (i4 == 0) {
            Y0.d.T(obj);
            rVar = new r();
            Z z3 = Z.f۹۳۸۵h;
            C۰۶۸۰h0 r10 = new C۰۶۸۰h0(a1, j3, rVar, null);
            r3.f۹۸۵۵h = a1;
            r3.f۹۸۵۶i = rVar;
            r3.f۹۸۵۸k = 1;
            if (a1.e(z3, r10, r3) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r rVar2 = r3.f۹۸۵۶i;
            A0 a3 = r3.f۹۸۵۵h;
            Y0.d.T(obj);
            rVar = rVar2;
            a1 = a3;
        }
        return new c(a1.g(rVar.f۹۳۰۹h));
    }

    public static final q b(q qVar, InterfaceC۰۷۰۳t0 r11, X x3, g0 g0Var, boolean z3, boolean z4, C۰۶۸۹m r16, l lVar, InterfaceC۰۶۷۱d r18) {
        return qVar.j(new ScrollableElement(g0Var, r18, r16, x3, r11, lVar, z3, z4));
    }
}
