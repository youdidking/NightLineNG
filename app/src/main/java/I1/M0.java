package I1;

import java.io.InputStream;
import java.net.HttpURLConnection;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۵۳۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۵۳۸i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        M0 m3 = new M0(this.f۳۵۳۸i, dVar);
        m3.f۳۵۳۷h = obj;
        return m3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            HttpURLConnection httpURLConnectionA = X0.a(this.f۳۵۳۸i);
            long jNanoTime = System.nanoTime();
            InputStream inputStream = httpURLConnectionA.getInputStream();
            try {
                byte[] bArr = new byte[16384];
                long j3 = 0;
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 < 0) {
                        break;
                    }
                    j3 += (long) i3;
                }
                X.d.q(inputStream, null);
                objS = new C۰۳۱۳u1(j3, (System.nanoTime() - jNanoTime) / ((long) 1000000));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objS = Y0.d.s(th3);
        }
        return new Y1.j(objS);
    }
}
