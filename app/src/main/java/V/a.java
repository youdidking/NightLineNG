package V;

import B0.C۰۰۳۴f;
import I1.N;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p۰۴۵m2.j;
import p۰۶۵t0.O0;
import p۰۶۸u.k;
import p۰۸۸z0.i;
import p۰۸۸z0.n;
import p۰۸۸z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f۶۵۵۰a = new a();

    public static void a(c cVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        O0 o3;
        n nVar;
        p۰۴۱l2.c cVar2;
        int i3 = 0;
        while (i3 < longSparseArray.size()) {
            int i4 = i3 + 1;
            long jKeyAt = longSparseArray.keyAt(i3);
            ViewTranslationResponse viewTranslationResponseI = C0.n.i(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseI != null && (value = viewTranslationResponseI.getValue("android:text")) != null && (text = value.getText()) != null && (o3 = (O0) cVar.d().f((int) jKeyAt)) != null && (nVar = o3.f۱۱۱۴۰a) != null) {
                p۰۸۸z0.a aVar = (p۰۸۸z0.a) k.e(nVar.f۱۲۳۹۷d, i.f۱۲۳۷۲j);
                if (aVar != null && (cVar2 = (p۰۴۱l2.c) aVar.f۱۲۳۴۸b) != null) {
                }
            }
            i3 = i4;
        }
    }

    public final void b(c cVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        n nVar;
        String strY;
        for (long j3 : jArr) {
            O0 o3 = (O0) cVar.d().f((int) j3);
            if (o3 != null && (nVar = o3.f۱۱۱۴۰a) != null) {
                C0.n.k();
                ViewTranslationRequest.Builder builderG = C0.n.g(cVar.f۶۵۵۶h.getAutofillId(), nVar.f۱۲۴۰۰g);
                List list = (List) k.e(nVar.f۱۲۳۹۷d, q.f۱۲۴۴۲u);
                if (list != null && (strY = p۰۳۶k0.c.Y(list, "\n", null, 62)) != null) {
                    builderG.setValue("android:text", TranslationRequestValue.forText(new C۰۰۳۴f(strY, null, 6)));
                    consumer.accept(builderG.build());
                }
            }
        }
    }

    public final void c(c cVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (j.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(cVar, longSparseArray);
        } else {
            cVar.f۶۵۵۶h.post(new N(cVar, 2, longSparseArray));
        }
    }
}
