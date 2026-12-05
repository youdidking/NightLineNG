package I1;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class T0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۹۵h;

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        T0 t3 = new T0(2, dVar);
        t3.f۳۵۹۵h = obj;
        return t3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            X0 x3 = X0.f۳۶۳۵a;
            InputStream inputStream = X0.a("https://ipapi.co/json/").getInputStream();
            p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
            try {
                String strK = Y0.d.K(bufferedReader);
                X.d.q(bufferedReader, null);
                objS = X0.q(strK);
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
        return new Y1.j(objS);
    }
}
