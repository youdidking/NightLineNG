package I1;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import org.json.JSONObject;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۶۱d extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۶۸۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۶۱d(String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۶۸۶i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۶۱d r3 = new C۰۲۶۱d(this.f۳۶۸۶i, dVar);
        r3.f۳۶۸۵h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۶۱d) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        String str = this.f۳۶۸۶i;
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://api.github.com/repos/youdidking/NightLineNG/releases/latest").openConnection();
            p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty("User-Agent", "NightLineNG");
            httpURLConnection.setRequestProperty("Accept", "application/vnd.github+json");
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                throw new IllegalStateException(("GitHub answered HTTP " + httpURLConnection.getResponseCode()).toString());
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                p۰۴۵m2.j.c(inputStream);
                String str2 = new String(Y0.d.J(inputStream), p۰۷۱u2.a.f۱۱۶۰۰a);
                X.d.q(inputStream, null);
                httpURLConnection.disconnect();
                String strOptString = new JSONObject(str2).optString("tag_name");
                p۰۴۵m2.j.c(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                objS = new C۰۲۵۵b(C1.I0(str, strOptString), strOptString != null ? p۰۷۱u2.g.N(p۰۷۱u2.g.N(strOptString, "v"), "V") : null);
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
        return Y1.j.a(objS) == null ? objS : new C۰۲۵۵b(EnumC۰۲۵۸c.f۳۶۷۷j, null);
    }
}
