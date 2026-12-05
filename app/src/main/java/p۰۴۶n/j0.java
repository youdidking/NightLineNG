package p۰۴۶n;

import Z.c;
import android.widget.Magnifier;
import p۰۰۰a.a;

/* JADX INFO: loaded from: classes.dex */
public class j0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f۹۴۴۲a;

    public j0(Magnifier magnifier) {
        this.f۹۴۴۲a = magnifier;
    }

    @Override // p۰۴۶n.h0
    public void a(long j3, long j4, float f3) {
        this.f۹۴۴۲a.show(c.d(j3), c.e(j3));
    }

    public final void b() {
        this.f۹۴۴۲a.dismiss();
    }

    public final long c() {
        return a.m(this.f۹۴۴۲a.getWidth(), this.f۹۴۴۲a.getHeight());
    }

    public final void d() {
        this.f۹۴۴۲a.update();
    }
}
