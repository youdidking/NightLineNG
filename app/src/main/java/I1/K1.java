package I1;

import android.content.Context;
import java.io.File;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۲۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۲۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۲۵l;

    public /* synthetic */ K1(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f۳۵۲۱h = i3;
        this.f۳۵۲۲i = obj;
        this.f۳۵۲۳j = obj2;
        this.f۳۵۲۴k = obj3;
        this.f۳۵۲۵l = obj4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean zWaitFor;
        Object objS;
        Integer num = null;
        num = null;
        num = null;
        boolean z3 = false;
        z3 = false;
        Object obj2 = this.f۳۵۲۲i;
        Object obj3 = this.f۳۵۲۵l;
        Object obj4 = this.f۳۵۲۴k;
        Object obj5 = this.f۳۵۲۳j;
        switch (this.f۳۵۲۱h) {
            case 0:
                String str = (String) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj;
                p۰۴۵m2.j.f(str3, "base");
                HttpURLConnection httpURLConnectionB = ((C۰۲۶۰c1) obj2).b(str3 + "/v0a737/reg/" + ((String) obj5) + "/account");
                try {
                    httpURLConnectionB.setRequestMethod("PATCH");
                    httpURLConnectionB.setRequestProperty("Content-Type", "application/json");
                    httpURLConnectionB.setRequestProperty("Authorization", "Bearer " + str);
                    httpURLConnectionB.setConnectTimeout(20000);
                    httpURLConnectionB.setReadTimeout(20000);
                    httpURLConnectionB.setDoOutput(true);
                    JSONObject jSONObjectPut = new JSONObject().put("license", str2);
                    OutputStream outputStream = httpURLConnectionB.getOutputStream();
                    try {
                        String string = jSONObjectPut.toString();
                        p۰۴۵m2.j.e(string, "toString(...)");
                        byte[] bytes = string.getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                        p۰۴۵m2.j.e(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        X.d.q(outputStream, null);
                        int responseCode = httpURLConnectionB.getResponseCode();
                        httpURLConnectionB.disconnect();
                        return Integer.valueOf(responseCode);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(outputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    httpURLConnectionB.disconnect();
                    throw th3;
                }
            default:
                File file = (File) obj;
                J1.w wVar = J1.w.f۴۲۱۰a;
                List list = (List) obj5;
                p۰۴۵m2.j.f(list, "arguments");
                long j3 = (list.contains("--tor-reverse") || list.contains("--psiphon-reverse")) ? 600000L : 240000L;
                E1.r rVar = new E1.r((InterfaceC۰۸۸۲y) obj4, 3, (R.r) obj3);
                Context context = (Context) obj2;
                p۰۴۵m2.j.f(context, "context");
                try {
                    Process processL = J1.w.l(context, list, false, file);
                    if (processL != null) {
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        Thread thread = new Thread(new J1.r(processL, countDownLatch, rVar, z3 ? 1 : 0));
                        thread.setDaemon(true);
                        thread.setName("aether-oneshot-output");
                        thread.start();
                        try {
                            zWaitFor = processL.waitFor(j3, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            zWaitFor = false;
                        }
                        if (zWaitFor) {
                            try {
                                countDownLatch.await(1L, TimeUnit.SECONDS);
                            } catch (Throwable th4) {
                                Y0.d.s(th4);
                            }
                            J1.w.j();
                            try {
                                objS = Integer.valueOf(processL.exitValue());
                            } catch (Throwable th5) {
                                objS = Y0.d.s(th5);
                            }
                            num = (Integer) (objS instanceof Y1.i ? null : objS);
                        } else {
                            L.f۳۵۲۶a.b("AETHER", "Aether one-shot timed out; ending it");
                            J1.w.d(processL);
                            J1.w.j();
                        }
                    }
                    break;
                } catch (Exception e3) {
                    A.k.q("Aether one-shot could not start: ", e3.getMessage(), L.f۳۵۲۶a, "AETHER");
                }
                if (num != null && num.intValue() == 0) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
        }
    }
}
