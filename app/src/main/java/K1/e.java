package K1;

import I1.C۰۲۹۰m1;
import Z1.H;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f۴۲۶۹a = H.X("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP");

    public static boolean a(String str, String str2) {
        p۰۴۵m2.j.f(str, "protocol");
        p۰۴۵m2.j.f(str2, "transport");
        return f۴۲۶۹a.contains(str) && !str2.equals("kcp");
    }

    public static d b(String str) {
        p۰۴۵m2.j.f(str, "raw");
        String string = p۰۷۱u2.g.d0(str).toString();
        boolean zU = p۰۷۱u2.n.u(string, "fragment:", true);
        c cVar = c.f۴۲۶۸a;
        if (zU) {
            List list = o.f۴۳۴۴a;
            f fVarA = o.a(p۰۷۱u2.g.X(string, ':', string));
            return p۰۴۵m2.j.a(fVarA.f۴۲۷۲c, "FRAGMENT") ? new b(fVarA) : cVar;
        }
        if (!p۰۷۱u2.n.u(string, "bridge:", true)) {
            return cVar;
        }
        List list2 = o.f۴۳۴۴a;
        return new a(o.a(p۰۷۱u2.g.X(string, ':', string)), 400);
    }

    public static d c(C۰۲۹۰m1 r3, H1.o oVar) {
        int i3;
        p۰۴۵m2.j.f(r3, "server");
        p۰۴۵m2.j.f(oVar, "settings");
        c cVar = c.f۴۲۶۸a;
        if (!oVar.f۳۲۵۷w0) {
            return cVar;
        }
        String str = r3.f۳۷۶۴A;
        if ((str != null && !p۰۷۱u2.g.H(str)) || !a(r3.f۳۷۹۳c, r3.f۳۸۰۱g)) {
            return cVar;
        }
        String str2 = r3.f۳۷۷۸P;
        if (p۰۷۱u2.g.H(str2)) {
            str2 = oVar.f۳۲۵۹x0;
        }
        d dVarB = b(str2);
        if (!(dVarB instanceof a) || (i3 = r3.f۳۷۷۹Q) <= 0) {
            return dVarB;
        }
        f fVar = ((a) dVarB).f۴۲۶۵a;
        p۰۴۵m2.j.f(fVar, "vector");
        return new a(fVar, i3);
    }
}
