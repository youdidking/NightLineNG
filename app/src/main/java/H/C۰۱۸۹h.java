package H;

import B.C۰۰۲۶x;
import java.util.ArrayList;
import java.util.List;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: renamed from: H.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۹h implements Y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p۰۴۱l2.a f۲۷۵۵h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f۲۷۵۷j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۲۷۵۶i = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f۲۷۵۸k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f۲۷۵۹l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C۰۱۸۵f f۲۷۶۰m = new C۰۱۸۵f(0);

    public C۰۱۸۹h(A.h hVar) {
        this.f۲۷۵۵h = hVar;
    }

    @Override // c2.i
    public final c2.i A(c2.h hVar) {
        return X.k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final c2.g O(c2.h hVar) {
        return X.k.y(this, hVar);
    }

    public final void c(long j3) {
        Object objS;
        synchronized (this.f۲۷۵۶i) {
            try {
                List list = this.f۲۷۵۸k;
                this.f۲۷۵۸k = this.f۲۷۵۹l;
                this.f۲۷۵۹l = list;
                this.f۲۷۶۰m.set(0);
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C۰۱۸۷g r4 = (C۰۱۸۷g) list.get(i3);
                    r4.getClass();
                    try {
                        objS = r4.f۲۷۵۲a.i(Long.valueOf(j3));
                    } catch (Throwable th) {
                        objS = Y0.d.s(th);
                    }
                    r4.f۲۷۵۳b.resumeWith(objS);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // H.Y
    public final Object i(p۰۴۱l2.c cVar, c2.d dVar) {
        p۰۴۱l2.a aVar;
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, X.k.C(dVar));
        r3.t();
        C۰۱۸۷g r10 = new C۰۱۸۷g(cVar, r3);
        synchronized (this.f۲۷۵۶i) {
            Throwable th = this.f۲۷۵۷j;
            if (th != null) {
                r3.resumeWith(Y0.d.s(th));
            } else {
                boolean zIsEmpty = this.f۲۷۵۸k.isEmpty();
                boolean z3 = !zIsEmpty;
                this.f۲۷۵۸k.add(r10);
                if (!z3) {
                    this.f۲۷۶۰m.set(1);
                }
                r3.v(new C۰۰۲۶x(this, 10, r10));
                if (zIsEmpty && (aVar = this.f۲۷۵۵h) != null) {
                    try {
                        aVar.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.f۲۷۵۶i) {
                            try {
                                if (this.f۲۷۵۷j == null) {
                                    this.f۲۷۵۷j = th2;
                                    List list = this.f۲۷۵۸k;
                                    int size = list.size();
                                    for (int i3 = 0; i3 < size; i3++) {
                                        ((C۰۱۸۷g) list.get(i3)).f۲۷۵۳b.resumeWith(Y0.d.s(th2));
                                    }
                                    this.f۲۷۵۸k.clear();
                                    this.f۲۷۶۰m.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object objS = r3.s();
        p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
        return objS;
    }

    @Override // c2.i
    public final c2.i k(c2.i iVar) {
        return X.k.I(this, iVar);
    }
}
