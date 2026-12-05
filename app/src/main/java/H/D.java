package H;

import android.view.Choreographer;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۵۸۳h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۶۴f f۲۵۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۲۵۸۵j;

    public D(p۰۴۱l2.c cVar, C۰۸۶۵g r3) {
        this.f۲۵۸۴i = r3;
        this.f۲۵۸۵j = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        Object objS;
        Object objS2;
        InterfaceC۰۸۶۴f r3 = this.f۲۵۸۴i;
        p۰۴۱l2.c cVar = this.f۲۵۸۵j;
        switch (this.f۲۵۸۳h) {
            case 0:
                E e3 = E.f۲۵۸۸h;
                try {
                    objS2 = cVar.i(Long.valueOf(j3));
                } catch (Throwable th) {
                    objS2 = Y0.d.s(th);
                }
                r3.resumeWith(objS2);
                break;
            default:
                try {
                    objS = cVar.i(Long.valueOf(j3));
                } catch (Throwable th2) {
                    objS = Y0.d.s(th2);
                }
                r3.resumeWith(objS);
                break;
        }
    }

    public D(C۰۸۶۵g r3, C۰۲۰۲n0 r4, p۰۴۱l2.c cVar) {
        this.f۲۵۸۴i = r3;
        this.f۲۵۸۵j = cVar;
    }
}
