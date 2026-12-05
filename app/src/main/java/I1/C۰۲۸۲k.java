package I1;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۲k extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۷۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۳۷۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۳۷۴۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۸۲k(C۰۲۶۴e r3, Context context, c2.d dVar) {
        super(2, dVar);
        this.f۳۷۴۲i = r3;
        this.f۳۷۴۳j = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۸۲k r3 = new C۰۲۸۲k(this.f۳۷۴۲i, this.f۳۷۴۳j, dVar);
        r3.f۳۷۴۱h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۸۲k) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۲۶۴e r15 = this.f۳۷۴۲i;
        Context context = this.f۳۷۴۳j;
        try {
            String str = r15.f۳۶۹۳d;
            String str2 = r15.f۳۶۹۰a;
            if (str == null) {
                throw new IllegalStateException((str2 + " has no download source").toString());
            }
            if (!p۰۷۱u2.n.u(str, "https://", false)) {
                throw new IllegalStateException("asset source is not HTTPS".toString());
            }
            C۰۲۹۱n r4 = C۰۲۹۱n.f۳۸۳۸a;
            File fileH = C۰۲۹۱n.h(context);
            File file = new File(fileH, str2 + ".download");
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "NightLineNG");
                int responseCode = httpURLConnection.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    throw new IllegalStateException(("asset source answered HTTP " + httpURLConnection.getResponseCode()).toString());
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        long j3 = 0;
                        while (true) {
                            int i3 = inputStream.read(bArr);
                            if (i3 < 0) {
                                X.d.q(fileOutputStream, null);
                                X.d.q(inputStream, null);
                                httpURLConnection.disconnect();
                                C۰۲۹۱n r3 = C۰۲۹۱n.f۳۸۳۸a;
                                Serializable serializableD = C۰۲۹۱n.d(fileH, r15, file, EnumC۰۲۷۳h.f۳۷۲۶i);
                                Y0.d.T(serializableD);
                                file.delete();
                                C۰۲۹۱n.a(context, r15);
                                L.f۳۵۲۶a.b("ASSETS", "Updated " + str2 + " from upstream");
                                objS = Y1.n.f۶۷۷۲a;
                                break;
                            }
                            j3 += (long) i3;
                            if (j3 > r15.f۳۶۹۵f) {
                                throw new IllegalStateException((str2 + " is implausibly large").toString());
                            }
                            fileOutputStream.write(bArr, 0, i3);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                X.d.q(inputStream, th);
                                throw th;
                            }
                        }
                        return new Y1.j(objS);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            X.d.q(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable th5) {
                file.delete();
                throw th5;
            }
        } catch (Throwable th6) {
            objS = Y0.d.s(th6);
        }
    }
}
