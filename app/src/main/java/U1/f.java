package U1;

import B.X;
import E1.i;
import G0.C۰۱۶۲b;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class f implements W1.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile i f۶۵۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۵۳۴i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final X f۶۵۳۵j;

    public f(X x3) {
        this.f۶۵۳۵j = x3;
    }

    @Override // W1.b
    public final Object generatedComponent() {
        if (this.f۶۵۳۳h == null) {
            synchronized (this.f۶۵۳۴i) {
                try {
                    if (this.f۶۵۳۳h == null) {
                        this.f۶۵۳۳h = new i(new C۰۱۶۲b((Context) this.f۶۵۳۵j.f۲۳۱h, (byte) 0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f۶۵۳۳h;
    }
}
