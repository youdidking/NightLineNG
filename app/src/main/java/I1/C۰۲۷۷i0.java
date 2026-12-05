package I1;

import java.net.Socket;

/* JADX INFO: renamed from: I1.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۲۷۷i0 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۷۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۷۳۴i;

    public /* synthetic */ C۰۲۷۷i0(AbstractC۰۳۲۴z0 r3, int i3) {
        this.f۳۷۳۳h = i3;
        this.f۳۷۳۴i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۳۷۳۳h) {
            case 0:
                Socket socket = (Socket) obj;
                p۰۴۵m2.j.f(socket, "sock");
                return Boolean.valueOf(this.f۳۷۳۴i.protect(socket));
            case 1:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "step");
                this.f۳۷۳۴i.l(str);
                return Y1.n.f۶۷۷۲a;
            case 2:
                String str2 = (String) obj;
                p۰۴۵m2.j.f(str2, "step");
                this.f۳۷۳۴i.l(str2);
                return Y1.n.f۶۷۷۲a;
            default:
                return Boolean.valueOf(this.f۳۷۳۴i.protect(((Integer) obj).intValue()));
        }
    }
}
