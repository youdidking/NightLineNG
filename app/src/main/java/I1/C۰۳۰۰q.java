package I1;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: I1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۰q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f۳۸۸۶a = Z1.H.X("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP", "WIREGUARD");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f۳۸۸۷b = Z1.H.X("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP", "WIREGUARD", "HYSTERIA2", "TUIC", "ANYTLS", "SHADOWTLS", "SSH", "MASQUE");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f۳۸۸۸c = Z1.H.X("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP", "WIREGUARD", "HYSTERIA2", "TUIC", "MASQUE");

    public static boolean a(H1.o oVar) {
        p۰۴۵m2.j.f(oVar, "settings");
        return oVar.f۳۲۲۷h == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Z1.w] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    public static String b(String str, boolean z3, H1.o oVar) {
        Object objS;
        ?? arrayList;
        p۰۴۵m2.j.f(oVar, "settings");
        if (!z3 || !a(oVar)) {
            return str;
        }
        try {
            URI uri = new URI(str);
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                List listS = p۰۷۱u2.g.S(rawQuery, new char[]{'&'}, 0, 6);
                arrayList = new ArrayList();
                for (Object obj : listS) {
                    if (!p۰۷۱u2.g.H((String) obj)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = Z1.w.f۶۸۷۷h;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                String strB0 = p۰۷۱u2.g.b0((String) obj2, '=');
                if (!strB0.equals("format") && !strB0.equals("profile")) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayListA0 = Z1.n.A0(arrayList2);
            arrayListA0.add("format=xray");
            arrayListA0.add("profile=auto");
            objS = new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getRawPath(), Z1.n.k0(arrayListA0, "&", null, null, null, 62), null).toString();
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Object obj3 = str;
        if (!(objS instanceof Y1.i)) {
            obj3 = objS;
        }
        return (String) obj3;
    }
}
