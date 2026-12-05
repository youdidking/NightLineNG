package E1;

import B.P;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import H1.x;
import I1.C۰۲۶۰c1;
import I1.C۰۲۹۰m1;
import O1.C۰۳۵۵f;
import O1.C۰۳۶۶h2;
import O1.C۰۳۶۷i;
import O1.C۰۳۷۱j;
import O1.F1;
import O1.M0;
import O1.O;
import O1.V;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.youdidking.nightlineng.NightLineApp;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۶۳j;

    public /* synthetic */ r(Object obj, int i3, Object obj2) {
        this.f۱۸۶۱h = i3;
        this.f۱۸۶۲i = obj;
        this.f۱۸۶۳j = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3 = 3;
        Activity activity = null;
        byte b3 = 0;
        int i4 = 1;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj2 = this.f۱۸۶۲i;
        Object obj3 = this.f۱۸۶۳j;
        switch (this.f۱۸۶۱h) {
            case 0:
                List list = (List) obj;
                int i5 = NightLineApp.f۷۹۲۴i;
                p۰۴۵m2.j.f(list, "servers");
                AbstractC۰۸۸۳z.r(((NightLineApp) obj2).f۷۹۲۵h, null, 0, new u((x) obj3, list, null), 3);
                return nVar;
            case 1:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "base");
                String string = ((JSONObject) obj3).toString();
                p۰۴۵m2.j.e(string, "toString(...)");
                HttpURLConnection httpURLConnectionB = ((C۰۲۶۰c1) obj2).b(str.concat("/v0a737/reg"));
                try {
                    httpURLConnectionB.setRequestMethod("POST");
                    httpURLConnectionB.setRequestProperty("Content-Type", "application/json");
                    httpURLConnectionB.setConnectTimeout(20000);
                    httpURLConnectionB.setReadTimeout(20000);
                    httpURLConnectionB.setDoOutput(true);
                    OutputStream outputStream = httpURLConnectionB.getOutputStream();
                    try {
                        Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
                        byte[] bytes = string.getBytes(charset);
                        p۰۴۵m2.j.e(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        X.d.q(outputStream, null);
                        int responseCode = httpURLConnectionB.getResponseCode();
                        if (200 > responseCode || responseCode >= 300) {
                            throw new IOException("WARP registration failed (HTTP " + responseCode + ")");
                        }
                        InputStream inputStream = httpURLConnectionB.getInputStream();
                        p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                        try {
                            String strK = Y0.d.K(bufferedReader);
                            X.d.q(bufferedReader, null);
                            httpURLConnectionB.disconnect();
                            return strK;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                X.d.q(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            X.d.q(outputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    httpURLConnectionB.disconnect();
                    throw th5;
                }
            case 2:
                p۰۶۱s.g gVar = (p۰۶۱s.g) obj;
                p۰۴۵m2.j.f(gVar, "$this$DeskPage");
                p۰۶۱s.g.a(gVar, "header", new P.a(302112799, new C۰۳۵۵f((p۰۴۱l2.a) obj2, i4), true), 2);
                InterfaceC۰۱۸۲d0 r7 = (InterfaceC۰۱۸۲d0) ((Y0) obj3);
                p۰۶۱s.g.a(gVar, "tun", new P.a(-262606456, new C۰۳۷۱j(i3, r7), true), 2);
                p۰۶۱s.g.a(gVar, "sp1", V.f۵۲۴۴h, 2);
                p۰۶۱s.g.a(gVar, "dns", new P.a(-1987214778, new C۰۳۷۱j(5, r7), true), 2);
                p۰۶۱s.g.a(gVar, "sp1b", V.f۵۲۴۵i, 2);
                p۰۶۱s.g.a(gVar, "outbounds", new P.a(583144196, new C۰۳۷۱j(7, r7), true), 2);
                p۰۶۱s.g.a(gVar, "sp2", V.f۵۲۴۶j, 2);
                p۰۶۱s.g.a(gVar, "protocols", V.f۵۲۴۸l, 2);
                return nVar;
            case 3:
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj2, null, 0, new O((R.r) obj3, (String) obj, null), 3);
                return nVar;
            case 4:
                C۰۲۹۰m1 r11 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r11, "server");
                p۰۳۶k0.c.s((p۰۴۱l2.a) obj2, (p۰۴۱l2.a) obj3, r11);
                return nVar;
            case 5:
                C۰۲۹۰m1 r12 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r12, "it");
                if (((H1.o) ((Y0) obj2).getValue()).f۳۲۱۸c0) {
                    ((InterfaceC۰۱۸۲d0) obj3).setValue(r12);
                } else {
                    p۰۳۶k0.c.t(r12);
                }
                return nVar;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۶۱s.g gVar2 = (p۰۶۱s.g) obj;
                p۰۴۵m2.j.f(gVar2, "$this$LazyColumn");
                M0 m3 = new M0(10);
                List list2 = (List) obj2;
                int size = list2.size();
                ArrayList arrayList = (ArrayList) list2;
                gVar2.f۱۰۳۳۳a.a(size, new p۰۶۱s.f(new F1(m3, arrayList, 2), new P(3, arrayList), new P.a(-632812321, new C۰۳۶۶h2(arrayList, b3 == true ? 1 : 0, (H1.o) obj3), true)));
                return nVar;
            default:
                boolean z3 = ((Integer) obj).intValue() == 1;
                if (z3 != ((H1.o) ((Y0) obj3).getValue()).f۳۲۱۵b) {
                    p۰۵۳o2.a.x(new C۰۳۶۷i(16, z3));
                    for (Context baseContext = (Context) obj2; baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                        if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                            if (activity != null) {
                                activity.recreate();
                            }
                        }
                    }
                    if (activity != null) {
                        activity.recreate();
                    }
                }
                return nVar;
        }
    }
}
