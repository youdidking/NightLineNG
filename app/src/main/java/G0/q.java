package G0;

import B.C۰۰۲۶x;
import B.X;
import E.C0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۶۲b f۲۴۴۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f۲۴۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۸۷z.s f۲۴۴۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f۲۴۴۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f۲۴۵۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f۲۴۵۱f;

    public q(C۰۱۶۲b r5, C۰۱۶۳c r6) {
        p۰۸۷z.s sVar = r.f۲۴۵۲a;
        u uVar = new u(r.f۲۴۵۳b);
        X x3 = new X(2);
        this.f۲۴۴۶a = r5;
        this.f۲۴۴۷b = r6;
        this.f۲۴۴۸c = sVar;
        this.f۲۴۴۹d = uVar;
        this.f۲۴۵۰e = x3;
        this.f۲۴۵۱f = new C0(5, this);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final N a(K k2) {
        N n3;
        p۰۸۷z.s sVar = this.f۲۴۴۸c;
        C۰۰۲۶x r3 = new C۰۰۲۶x(this, 8, k2);
        synchronized (((F2.n) sVar.f۱۲۳۰۵i)) {
            n3 = (N) ((F0.b) sVar.f۱۲۳۰۶j).a(k2);
            if (n3 == null) {
                try {
                    n3 = (N) r3.i(new C۰۰۲۶x(sVar, 9, k2));
                    synchronized (((F2.n) sVar.f۱۲۳۰۵i)) {
                        if (((F0.b) sVar.f۱۲۳۰۶j).a(k2) == null && n3.a()) {
                            ((F0.b) sVar.f۱۲۳۰۶j).b(k2, n3);
                        }
                    }
                } catch (Exception e3) {
                    throw new IllegalStateException("Could not load font", e3);
                }
            } else if (!n3.a()) {
                n3 = (N) r3.i(new C۰۰۲۶x(sVar, 9, k2));
                synchronized (((F2.n) sVar.f۱۲۳۰۵i)) {
                    if (((F0.b) sVar.f۱۲۳۰۶j).a(k2) == null) {
                        ((F0.b) sVar.f۱۲۳۰۶j).b(k2, n3);
                    }
                }
            }
        }
        return n3;
    }

    public final N b(p pVar, z zVar, int i3, int i4) {
        E e3 = this.f۲۴۴۷b;
        e3.getClass();
        z zVarA = e3.a(zVar);
        this.f۲۴۴۶a.getClass();
        return a(new K(pVar, zVarA, i3, i4, null));
    }
}
