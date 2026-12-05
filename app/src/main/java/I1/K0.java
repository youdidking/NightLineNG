package I1;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۱۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۵۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۳۵۲۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(String str, boolean z3, c2.d dVar) {
        super(2, dVar);
        this.f۳۵۱۹i = str;
        this.f۳۵۲۰j = z3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        K0 k2 = new K0(this.f۳۵۱۹i, this.f۳۵۲۰j, dVar);
        k2.f۳۵۱۸h = obj;
        return k2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        String str = this.f۳۵۱۹i;
        try {
            X0 x3 = X0.f۳۶۳۵a;
            InputStream inputStream = X0.a(str + "/api/client-info").getInputStream();
            p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
            try {
                String strK = Y0.d.K(bufferedReader);
                X.d.q(bufferedReader, null);
                C0 c0N = X0.n(strK);
                if (c0N == null) {
                    throw new IllegalStateException("Unexpected client-info response");
                }
                String str2 = c0N.f۳۴۲۰f;
                String str3 = c0N.f۳۴۲۱g;
                String str4 = c0N.f۳۴۱۵a;
                String str5 = c0N.f۳۴۱۶b;
                String str6 = c0N.f۳۴۱۸d;
                boolean z3 = this.f۳۵۲۰j;
                if (z3) {
                    String str7 = c0N.f۳۴۱۷c;
                    if (str7 != null) {
                        str4 = str7;
                    } else if (str5 != null) {
                        str4 = str5;
                    }
                } else if (str5 != null) {
                    str4 = str5;
                }
                if (z3) {
                    String str8 = c0N.f۳۴۲۲h;
                    if (str8 != null) {
                        str2 = str8;
                    } else if (str3 != null) {
                        str2 = str3;
                    }
                } else if (str3 != null) {
                    str2 = str3;
                }
                objS = new B0(str6, str4, str2, X0.p(strK));
                return new Y1.j(objS);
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
