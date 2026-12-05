package I1;

import java.net.HttpURLConnection;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۵۲h;

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        E0 e3 = new E0(2, dVar);
        e3.f۳۴۵۲h = obj;
        return e3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Y1.i] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            strS = 0;
            int i3 = 0;
            for (String str : Z1.o.S("geosite-ir.srs", "geoip-ir.srs")) {
                X0 x3 = X0.f۳۶۳۵a;
                HttpURLConnection httpURLConnectionA = X0.a("https://raw.githubusercontent.com/Chocolate4U/Iran-sing-box-rules/rule-set/" + str);
                httpURLConnectionA.setRequestMethod("HEAD");
                int responseCode = httpURLConnectionA.getResponseCode();
                if (200 <= responseCode && responseCode < 400) {
                    i3++;
                    String headerField = httpURLConnectionA.getHeaderField("Last-Modified");
                    if (headerField != 0 && (strS == 0 || headerField.compareTo((String) strS) > 0)) {
                        strS = headerField;
                    }
                }
                httpURLConnectionA.disconnect();
                strS = strS;
            }
            if (i3 <= 0) {
                throw new IllegalStateException("No rule source answered".toString());
            }
            if (strS == 0) {
                strS = "OK";
            }
        } catch (Throwable th) {
            strS = Y0.d.s(th);
        }
        return new Y1.j(strS);
    }
}
