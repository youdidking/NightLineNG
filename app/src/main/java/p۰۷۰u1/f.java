package p۰۷۰u1;

import H0.F;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new F(runnable, 1));
    }
}
