package p۰۴۶n;

import N0.b;
import Z.f;
import android.view.View;
import android.widget.Magnifier;
import p۰۵۳o2.a;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f۹۴۵۸a = new m0();

    @Override // p۰۴۶n.i0
    public final boolean a() {
        return true;
    }

    @Override // p۰۴۶n.i0
    public final h0 b(View view, boolean z3, long j3, float f3, float f4, boolean z4, b bVar, float f5) {
        if (z3) {
            return new l0(new Magnifier(view));
        }
        long jI = bVar.I(j3);
        float fO = bVar.O(f3);
        float fO2 = bVar.O(f4);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jI != 9205357640488583168L) {
            builder.setSize(a.r0(f.d(jI)), a.r0(f.b(jI)));
        }
        if (!Float.isNaN(fO)) {
            builder.setCornerRadius(fO);
        }
        if (!Float.isNaN(fO2)) {
            builder.setElevation(fO2);
        }
        if (!Float.isNaN(f5)) {
            builder.setInitialZoom(f5);
        }
        builder.setClippingEnabled(z4);
        return new l0(builder.build());
    }
}
