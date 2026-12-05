package androidx.room;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c2.i f۷۶۱۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۶۴f f۷۶۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۷۶۱۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۷۶۱۳k;

    public w(c2.i iVar, C۰۸۶۵g r3, u uVar, x xVar) {
        this.f۷۶۱۰h = iVar;
        this.f۷۶۱۱i = r3;
        this.f۷۶۱۲j = uVar;
        this.f۷۶۱۳k = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC۰۸۶۴f r3 = this.f۷۶۱۱i;
        try {
            AbstractC۰۸۸۳z.u(this.f۷۶۱۰h.A(c2.e.f۷۹۱۶h), new v(this.f۷۶۱۲j, (C۰۸۶۵g) r3, (x) this.f۷۶۱۳k, null));
        } catch (Throwable th) {
            r3.q(th);
        }
    }
}
