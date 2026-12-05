package J0;

import B0.C۰۰۳۷i;
import B0.J;
import B0.n;
import B0.q;
import B0.v;
import B0.x;
import android.text.TextPaint;
import java.util.ArrayList;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.N;
import p۰۰۱a0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f۴۰۵۵a = new k(false);

    public static final boolean a(J j3) {
        v vVar;
        x xVar = j3.f۴۴۲c;
        C۰۰۳۷i r3 = (xVar == null || (vVar = xVar.f۵۲۸b) == null) ? null : new C۰۰۳۷i(vVar.f۵۲۵b);
        boolean z3 = false;
        if (r3 != null && r3.f۴۷۶a == 1) {
            z3 = true;
        }
        return !z3;
    }

    public static final void b(n nVar, r rVar, AbstractC۰۴۵۹p r14, float f3, N n3, M0.j jVar, p۰۰۷c0.e eVar, int i3) {
        ArrayList arrayList = nVar.f۴۹۳h;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            q qVar = (q) arrayList.get(i4);
            qVar.f۵۰۲a.g(rVar, r14, f3, n3, jVar, eVar, i3);
            rVar.t(0.0f, qVar.f۵۰۲a.b());
        }
    }

    public static final void c(TextPaint textPaint, float f3) {
        if (Float.isNaN(f3)) {
            return;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f3 * 255));
    }
}
