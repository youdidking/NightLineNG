package p۰۶۴t;

import T.o;
import Y1.n;
import c2.d;
import c2.k;
import p۰۱۱d2.a;

/* JADX INFO: renamed from: t.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۰۱d implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۹۴۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f۱۰۹۴۷c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(d dVar) throws Throwable {
        C۰۸۰۰c r3;
        d dVar2;
        if (dVar instanceof C۰۸۰۰c) {
            r3 = (C۰۸۰۰c) dVar;
            int i3 = r3.f۱۰۹۴۵k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۰۹۴۵k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۸۰۰c(this, dVar);
            }
        } else {
            r3 = new C۰۸۰۰c(this, dVar);
        }
        Object obj = r3.f۱۰۹۴۳i;
        a aVar = a.f۸۰۵۰h;
        int i4 = r3.f۱۰۹۴۵k;
        n nVar = n.f۶۷۷۲a;
        if (i4 == 0) {
            Y0.d.T(obj);
            if (!this.f۱۰۹۴۶b) {
                k kVar = this.f۱۰۹۴۷c;
                r3.getClass();
                r3.f۱۰۹۴۲h = kVar;
                r3.f۱۰۹۴۵k = 1;
                k kVar2 = new k(X.k.C(r3), a.f۸۰۵۱i);
                this.f۱۰۹۴۷c = kVar2;
                if (kVar2.b() == aVar) {
                    return aVar;
                }
                dVar2 = kVar;
            }
            return nVar;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar2 = r3.f۱۰۹۴۲h;
        Y0.d.T(obj);
        if (dVar2 != null) {
            dVar2.resumeWith(nVar);
        }
        return nVar;
    }
}
