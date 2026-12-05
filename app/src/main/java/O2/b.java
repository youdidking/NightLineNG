package O2;

import X.k;
import Y0.d;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;
import p۰۶۵t0.X;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۰۹a;

    public /* synthetic */ b(int i3) {
        this.f۶۱۰۹a = i3;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f۶۱۰۹a) {
            case 0:
                return new char[1024];
            case 1:
                return new Random();
            default:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread".toString());
                }
                X x3 = new X(choreographer, d.r(looperMyLooper));
                return k.I(x3, x3.f۱۱۱۹۰s);
        }
    }
}
