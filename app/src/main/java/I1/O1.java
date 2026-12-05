package I1;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class O1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f۳۵۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۵۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۵۲a f۳۵۶۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O1(String str, String str2, C۰۲۵۲a r3, c2.d dVar) {
        super(2, dVar);
        this.f۳۵۵۸h = str;
        this.f۳۵۵۹i = str2;
        this.f۳۵۶۰j = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new O1(this.f۳۵۵۸h, this.f۳۵۵۹i, this.f۳۵۶۰j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        IOException iOException;
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            List list = AbstractC۰۲۶۳d1.f۳۶۸۸a;
            objS = AbstractC۰۲۶۳d1.b(new N1(this.f۳۵۵۸h, this.f۳۵۵۹i, this.f۳۵۶۰j, 0));
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th) {
            L.f۳۵۲۶a.b("WARP", "Registration failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
            if (!(th instanceof Exception)) {
                C1.p0(th);
            }
            if (th instanceof C۰۲۶۶e1) {
                iOException = th;
            } else {
                String message = th.getMessage();
                if (message == null) {
                    message = "WARP registration failed";
                }
                iOException = new IOException(message, th);
            }
            objS = Y0.d.s(iOException);
        }
        return new Y1.j(objS);
    }
}
