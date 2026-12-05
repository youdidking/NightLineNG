package I1;

import java.security.SecureRandom;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۳۵۸۱a = Z1.o.S(8095, 443, 8443, 4443, 1701, 4500, 500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f۳۵۸۲b = Z1.o.S("tgju.org", "www.cloudflare.com", "repo.steampowered.com", "profile.activision.com", "store.steampowered.com", "dynu.com", "speed.cloudflare.com", "cdnjs.cloudflare.com", "cloudflare.dev", "research.cloudflare.com", "consumer-masque.cloudflareclient.com", "www.deepseek.com", "www.speedtest.net", "zt-masque.cloudflareclient.com", "www.microsoft.com", "www.apple.com", "www.bing.com", "www.oracle.com", "www.kimi.ai", "www.um.edu.mo", "www.hku.hk", "www.ntu.edu.sg", "www.ox.ac.uk", "www.harvard.edu", "www.mit.edu", "www.stanford.edu", "cdn.jsdelivr.net", "www.visa.cn", "visa.com");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SecureRandom f۳۵۸۳c = new SecureRandom();

    public static String a(U u3) {
        p۰۴۵m2.j.f(u3, "set");
        int iOrdinal = u3.ordinal();
        if (iOrdinal == 0) {
            return "162.159.198.2";
        }
        if (iOrdinal == 1) {
            return "162.159.199.2";
        }
        if (iOrdinal == 2) {
            return "2606:4700:103::2";
        }
        if (iOrdinal == 3) {
            return "162.159.197.2";
        }
        if (iOrdinal == 4) {
            return A.k.d(f۳۵۸۳c.nextInt(253) + 2, "162.159.198.");
        }
        throw new B1.c();
    }

    public static int b(C۰۲۶۵e0 r3, int i3) {
        p۰۴۵m2.j.f(r3, "settings");
        int i4 = r3.f۳۶۹۸c;
        if (i4 != -1) {
            return i4;
        }
        List list = f۳۵۸۱a;
        return ((Number) list.get(i3 % list.size())).intValue();
    }
}
