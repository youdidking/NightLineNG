package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class N1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.d f۱۰۴۲a = E2.e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۴۳b = C۰۱۸۱d.O(null, H.X.f۲۷۲۶m);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(L1 l3, c2.d dVar) throws Throwable {
        M1 m3;
        N1 n3;
        E2.a aVar;
        L1 l4;
        N1 n4;
        Throwable th;
        E2.a aVar2;
        if (dVar instanceof M1) {
            m3 = (M1) dVar;
            int i3 = m3.f۱۰۳۸m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                m3.f۱۰۳۸m = i3 - Integer.MIN_VALUE;
            } else {
                m3 = new M1(this, dVar);
            }
        } else {
            m3 = new M1(this, dVar);
        }
        Object obj = m3.f۱۰۳۶k;
        p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = m3.f۱۰۳۸m;
        try {
            try {
                if (i4 == 0) {
                    Y0.d.T(obj);
                    m3.f۱۰۳۳h = this;
                    m3.f۱۰۳۴i = l3;
                    E2.d dVar2 = this.f۱۰۴۲a;
                    m3.f۱۰۳۵j = dVar2;
                    m3.f۱۰۳۸m = 1;
                    if (dVar2.c(m3, null) == aVar3) {
                        return aVar3;
                    }
                    n3 = this;
                    l4 = l3;
                    aVar = dVar2;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        E2.a aVar4 = m3.f۱۰۳۵j;
                        n4 = m3.f۱۰۳۳h;
                        try {
                            Y0.d.T(obj);
                            aVar2 = aVar4;
                            n4.f۱۰۴۳b.setValue(null);
                            ((E2.d) aVar2).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            n4.f۱۰۴۳b.setValue(null);
                            throw th;
                        }
                    }
                    E2.a aVar5 = m3.f۱۰۳۵j;
                    L1 l5 = m3.f۱۰۳۴i;
                    n3 = m3.f۱۰۳۳h;
                    Y0.d.T(obj);
                    aVar = aVar5;
                    l4 = l5;
                }
                m3.f۱۰۳۳h = n3;
                m3.f۱۰۳۴i = l4;
                m3.f۱۰۳۵j = aVar;
                m3.getClass();
                m3.f۱۰۳۸m = 2;
                C۰۸۶۵g r3 = new C۰۸۶۵g(1, X.k.C(m3));
                r3.t();
                n3.f۱۰۴۳b.setValue(new K1(l4, r3));
                Object objS = r3.s();
                if (objS == aVar3) {
                    return aVar3;
                }
                n4 = n3;
                E2.a aVar6 = aVar;
                obj = objS;
                aVar2 = aVar6;
                n4.f۱۰۴۳b.setValue(null);
                ((E2.d) aVar2).e(null);
                return obj;
            } catch (Throwable th3) {
                n4 = n3;
                th = th3;
                n4.f۱۰۴۳b.setValue(null);
                throw th;
            }
        } catch (Throwable th4) {
            ((E2.d) l3).e(null);
            throw th4;
        }
    }
}
