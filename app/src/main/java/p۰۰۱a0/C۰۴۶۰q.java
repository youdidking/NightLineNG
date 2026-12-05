package p۰۰۱a0;

import Z.f;
import android.graphics.Shader;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: a0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۶۰q extends AbstractC۰۴۵۹p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Shader f۶۹۷۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f۶۹۷۳b = 9205357640488583168L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Shader f۶۹۷۴c;

    public C۰۴۶۰q(Shader shader) {
        this.f۶۹۷۴c = shader;
    }

    @Override // p۰۰۱a0.AbstractC۰۴۵۹p
    public final void a(float f3, long j3, C۰۴۵۱h r7) {
        Shader shader = this.f۶۹۷۲a;
        if (shader == null || !f.a(this.f۶۹۷۳b, j3)) {
            if (f.e(j3)) {
                shader = null;
                this.f۶۹۷۲a = null;
                j3 = 9205357640488583168L;
            } else {
                shader = this.f۶۹۷۴c;
                this.f۶۹۷۲a = shader;
            }
            this.f۶۹۷۳b = j3;
        }
        long jC = K.c(r7.f۶۹۵۷a.getColor());
        long j4 = u.f۶۹۷۷b;
        if (!u.c(jC, j4)) {
            r7.e(j4);
        }
        if (!j.a(r7.f۶۹۵۹c, shader)) {
            r7.h(shader);
        }
        if (r7.f۶۹۵۷a.getAlpha() / 255.0f == f3) {
            return;
        }
        r7.c(f3);
    }
}
