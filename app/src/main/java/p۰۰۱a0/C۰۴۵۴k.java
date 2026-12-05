package p۰۰۱a0;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: a0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۵۴k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f۶۹۶۶a;

    public C۰۴۵۴k(PathMeasure pathMeasure) {
        this.f۶۹۶۶a = pathMeasure;
    }

    public final void a(float f3, float f4, J j3) {
        if (!(j3 instanceof C۰۴۵۳j)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f۶۹۶۶a.getSegment(f3, f4, ((C۰۴۵۳j) j3).f۶۹۶۳a, true);
    }
}
