package M1;

import H.C۰۲۲۲y;
import s1.D;
import s1.x;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f۴۵۲۳i;

    public /* synthetic */ g(z zVar, int i3) {
        this.f۴۵۲۲h = i3;
        this.f۴۵۲۳i = zVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        z zVar = this.f۴۵۲۳i;
        switch (this.f۴۵۲۲h) {
            case 0:
                D d3 = (D) obj;
                p۰۴۵m2.j.f(d3, "$this$navigate");
                int i3 = s1.w.f۱۰۸۵۴u;
                d3.f۱۰۷۶۵d = X.d.y(zVar.f()).f۱۰۸۴۹n;
                C۰۲۲۲y r3 = new C۰۲۲۲y();
                r3.f۲۹۰۲a = true;
                d3.f۱۰۷۶۶e = r3.f۲۹۰۲a;
                d3.f۱۰۷۶۳b = true;
                d3.f۱۰۷۶۴c = true;
                break;
            default:
                x xVar = (x) obj;
                p۰۴۵m2.j.f(xVar, "$this$NavHost");
                X.d.s(xVar, "home", new P.a(-1810259604, new q(zVar, 6), true));
                X.d.s(xVar, "servers", new P.a(-1140046941, new q(zVar, 7), true));
                X.d.s(xVar, "subscriptions", c.f۴۵۱۲b);
                X.d.s(xVar, "settings", new P.a(1430078117, new q(zVar, 8), true));
                X.d.s(xVar, "editor", new P.a(-1579826650, new q(zVar, 9), true));
                X.d.s(xVar, "warp", new P.a(-294764121, new q(zVar, 10), true));
                X.d.s(xVar, "masque", new P.a(990298408, new q(zVar, 11), true));
                X.d.s(xVar, "aether", new P.a(-2019606359, new q(zVar, 12), true));
                X.d.s(xVar, "advxray", new P.a(-734543830, new q(zVar, 13), true));
                X.d.s(xVar, "advsingbox", new P.a(550518699, new q(zVar, 14), true));
                X.d.s(xVar, "advalan", new P.a(-1554988039, new q(zVar, 0), true));
                X.d.s(xVar, "coresassets", new P.a(-269925510, new q(zVar, 1), true));
                X.d.s(xVar, "logs", new P.a(1015137019, new q(zVar, 2), true));
                X.d.s(xVar, "paneltools", new P.a(-1994767748, new q(zVar, 3), true));
                X.d.s(xVar, "install", new P.a(-709705219, new q(zVar, 4), true));
                X.d.s(xVar, "about", new P.a(575357310, new q(zVar, 5), true));
                break;
        }
        return nVar;
    }
}
