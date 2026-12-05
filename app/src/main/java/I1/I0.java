package I1;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۴۹۹i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۴۹۹i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        I0 i3 = new I0(this.f۳۴۹۹i, dVar);
        i3.f۳۴۹۸h = obj;
        return i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        String str = this.f۳۴۹۹i;
        try {
            X0 x3 = X0.f۳۶۳۵a;
            InputStream inputStream = X0.a(str + "/api/client-info").getInputStream();
            p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
            try {
                String strK = Y0.d.K(bufferedReader);
                X.d.q(bufferedReader, null);
                objS = X0.n(strK);
                if (objS != null) {
                    return new Y1.j(objS);
                }
                throw new IllegalStateException("Unexpected client-info response");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objS = Y0.d.s(th3);
        }
    }
}
