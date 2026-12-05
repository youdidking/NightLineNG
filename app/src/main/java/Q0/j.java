package Q0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۲۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f۶۲۰۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(w wVar, int i3) {
        super(1);
        this.f۶۲۰۸i = i3;
        this.f۶۲۰۹j = wVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۲۰۸i) {
            case 0:
                p۰۵۶q0.r rVarV = ((p۰۵۶q0.r) obj).v();
                p۰۴۵m2.j.c(rVarV);
                this.f۶۲۰۹j.m(rVarV);
                break;
            case 1:
                N0.j jVar = new N0.j(((N0.j) obj).f۴۶۰۶a);
                w wVar = this.f۶۲۰۹j;
                wVar.m۲setPopupContentSizefhxjrPA(jVar);
                wVar.n();
                break;
            default:
                p۰۴۱l2.a aVar = (p۰۴۱l2.a) obj;
                w wVar2 = this.f۶۲۰۹j;
                Handler handler = wVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.invoke();
                } else {
                    Handler handler2 = wVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new u(aVar, 0));
                    }
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
