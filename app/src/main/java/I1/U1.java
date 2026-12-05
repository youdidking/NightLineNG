package I1;

import java.util.concurrent.atomic.AtomicReference;
import libv2ray.CoreController;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۰۵h;

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        U1 u3 = new U1(2, dVar);
        u3.f۳۶۰۵h = obj;
        return u3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        U1 u3 = (U1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        u3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            CoreController coreController = V1.f۳۶۱۶f;
            if (coreController != null) {
                try {
                    objS = Boolean.valueOf(coreController.getIsRunning());
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                Object obj2 = Boolean.FALSE;
                if (objS instanceof Y1.i) {
                    objS = obj2;
                }
                if (((Boolean) objS).booleanValue()) {
                    try {
                        coreController.stopLoop();
                    } catch (Throwable th2) {
                        Y0.d.s(th2);
                    }
                }
            }
            AtomicReference atomicReference = (AtomicReference) V1.f۳۶۱۳c.f۲۳۱h;
            F f3 = F.f۳۴۵۹k;
            F f4 = F.f۳۴۵۶h;
            while (!atomicReference.compareAndSet(f3, f4) && atomicReference.get() == f3) {
            }
            return Y1.n.f۶۷۷۲a;
        } catch (Throwable th3) {
            AtomicReference atomicReference2 = (AtomicReference) V1.f۳۶۱۳c.f۲۳۱h;
            F f5 = F.f۳۴۵۹k;
            F f6 = F.f۳۴۵۶h;
            while (!atomicReference2.compareAndSet(f5, f6) && atomicReference2.get() == f5) {
            }
            throw th3;
        }
    }
}
