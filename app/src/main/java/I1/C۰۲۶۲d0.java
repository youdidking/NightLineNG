package I1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۶۲d0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۵e0 f۳۶۸۷h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۶۲d0(C۰۲۶۵e0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۳۶۸۷h = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۲۶۲d0(this.f۳۶۸۷h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۶۲d0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [Y1.i] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        IOException iOException;
        Object objS;
        C۰۲۶۵e0 r3 = this.f۳۶۸۷h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            C۰۲۵۶b0 r4 = (C۰۲۵۶b0) AbstractC۰۲۶۳d1.b(new C۰۳۱۷w(5));
            objS = new ArrayList();
            int iS = X.k.s(r3.f۳۷۰۴i, 1, 10);
            for (int i3 = 0; i3 < iS; i3++) {
                String string = UUID.randomUUID().toString();
                p۰۴۵m2.j.e(string, "toString(...)");
                String str = i3 == 0 ? "WARP MASQUE" : "WARP MASQUE " + (i3 + 1);
                List list = S.f۳۵۸۱a;
                C۰۲۹۰m1 r15 = new C۰۲۹۰m1(string, str, "MASQUE", S.a(r3.f۳۶۹۷b), S.b(r3, i3), "", "udp", "", null, r3.f۳۶۹۹d, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, r4.f۳۶۷۱a, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, r3.f۳۷۰۲g, null, -67110656, -1, 3071);
                p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                E.a(r15);
                objS.add(r15);
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th) {
            L.f۳۵۲۶a.b("MASQUE", "Registration failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
            if (!(th instanceof Exception)) {
                C1.p0(th);
            }
            if (th instanceof C۰۲۶۶e1) {
                iOException = th;
            } else {
                String message = th.getMessage();
                if (message == null) {
                    message = "MASQUE registration failed";
                }
                iOException = new IOException(message, th);
            }
            objS = Y0.d.s(iOException);
        }
        return new Y1.j(objS);
    }
}
