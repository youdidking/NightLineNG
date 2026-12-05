package p۰۴۳m0;

import J.d;
import Y1.n;
import java.util.concurrent.CancellationException;
import p۰۳۱j.l;
import p۰۵۴p.C۰۶۷۹h;
import p۰۵۶q0.r;
import p۰۶۴t.C۰۸۰۶i;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۹۲۳۴a;

    public g(int i3) {
        switch (i3) {
            case 1:
                this.f۹۲۳۴a = new d(new C۰۶۷۹h[16]);
                break;
            case 2:
                this.f۹۲۳۴a = new d(new C۰۸۰۶i[16]);
                break;
            default:
                this.f۹۲۳۴a = new d(new f[16]);
                break;
        }
    }

    public boolean a(l lVar, r rVar, s sVar, boolean z3) {
        d dVar = this.f۹۲۳۴a;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f۴۰۱۳h;
        int i4 = 0;
        boolean z4 = false;
        do {
            z4 = ((f) objArr[i4]).a(lVar, rVar, sVar, z3) || z4;
            i4++;
        } while (i4 < i3);
        return z4;
    }

    public void b(CancellationException cancellationException) {
        d dVar = this.f۹۲۳۴a;
        int i3 = dVar.f۴۰۱۵j;
        InterfaceC۰۸۶۴f[] r3 = new InterfaceC۰۸۶۴f[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            r3[i4] = ((C۰۶۷۹h) dVar.f۴۰۱۳h[i4]).f۹۸۶۰b;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            r3[i5].q(cancellationException);
        }
        if (!dVar.l()) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }

    public void c(s sVar) {
        d dVar = this.f۹۲۳۴a;
        int i3 = dVar.f۴۰۱۵j;
        while (true) {
            i3--;
            if (-1 >= i3) {
                return;
            }
            if (((f) dVar.f۴۰۱۳h[i3]).f۹۲۲۷c.f۴۴۶۴b == 0) {
                dVar.o(i3);
            }
        }
    }

    public void d() {
        int i3 = 0;
        while (true) {
            d dVar = this.f۹۲۳۴a;
            if (i3 >= dVar.f۴۰۱۵j) {
                return;
            }
            f fVar = (f) dVar.f۴۰۱۳h[i3];
            if (fVar.f۹۲۲۶b.f۶۴۸۲t) {
                i3++;
                fVar.d();
            } else {
                fVar.f();
                dVar.o(i3);
            }
        }
    }

    public void e() {
        d dVar = this.f۹۲۳۴a;
        int i3 = 0;
        int i4 = new p۰۶۰r2.d(0, dVar.f۴۰۱۵j - 1, 1).f۱۰۳۰۲i;
        if (i4 >= 0) {
            while (true) {
                ((C۰۶۷۹h) dVar.f۴۰۱۳h[i3]).f۹۸۶۰b.resumeWith(n.f۶۷۷۲a);
                if (i3 == i4) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        dVar.h();
    }
}
