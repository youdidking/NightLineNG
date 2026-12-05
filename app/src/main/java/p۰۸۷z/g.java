package p۰۸۷z;

import B.Z;
import V0.j;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p۰۴۱l2.c;
import p۰۶۵t0.T0;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f۱۲۲۹۲a = new g();

    public final void a(O o3, Z z3, HandwritingGesture handwritingGesture, T0 t3, Executor executor, IntConsumer intConsumer, c cVar) {
        int i3 = o3 != null ? q.f۱۲۳۰۲a.i(o3, handwritingGesture, z3, t3, cVar) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new j(i3, 1, intConsumer));
        } else {
            intConsumer.accept(i3);
        }
    }

    public final boolean b(O o3, Z z3, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (o3 != null) {
            return q.f۱۲۳۰۲a.A(o3, previewableHandwritingGesture, z3, cancellationSignal);
        }
        return false;
    }
}
