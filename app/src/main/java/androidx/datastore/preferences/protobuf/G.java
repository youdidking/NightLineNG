package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f۷۲۷۹b = new r(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۷۲۸۰a;

    public G() {
        L l3;
        try {
            l3 = (L) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            l3 = f۷۲۷۹b;
        }
        L[] lArr = {r.f۷۴۰۸b, l3};
        F f3 = new F();
        f3.f۷۲۷۸a = lArr;
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        this.f۷۲۸۰a = f3;
    }

    public void a(int i3, boolean z3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).N(i3, z3);
    }

    public void b(int i3, C۰۴۶۹g r3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).P(i3, r3);
    }

    public void c(double d3, int i3) throws IOException {
        C۰۴۷۳k r3 = (C۰۴۷۳k) this.f۷۲۸۰a;
        r3.getClass();
        r3.T(i3, Double.doubleToRawLongBits(d3));
    }

    public void d(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).V(i3, i4);
    }

    public void e(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).R(i3, i4);
    }

    public void f(int i3, long j3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).T(i3, j3);
    }

    public void g(float f3, int i3) throws IOException {
        C۰۴۷۳k r3 = (C۰۴۷۳k) this.f۷۲۸۰a;
        r3.getClass();
        r3.R(i3, Float.floatToRawIntBits(f3));
    }

    public void h(int i3, Object obj, X x3) throws IOException {
        C۰۴۷۳k r3 = (C۰۴۷۳k) this.f۷۲۸۰a;
        r3.b0(i3, 3);
        x3.d((AbstractC۰۴۶۳a) obj, r3.f۷۳۷۹c);
        r3.b0(i3, 4);
    }

    public void i(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).V(i3, i4);
    }

    public void j(int i3, long j3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).e0(i3, j3);
    }

    public void k(int i3, Object obj, X x3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).X(i3, (AbstractC۰۴۶۳a) obj, x3);
    }

    public void l(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).R(i3, i4);
    }

    public void m(int i3, long j3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).T(i3, j3);
    }

    public void n(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).c0(i3, (i4 >> 31) ^ (i4 << 1));
    }

    public void o(int i3, long j3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).e0(i3, (j3 >> 63) ^ (j3 << 1));
    }

    public void p(int i3, int i4) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).c0(i3, i4);
    }

    public void q(int i3, long j3) throws IOException {
        ((C۰۴۷۳k) this.f۷۲۸۰a).e0(i3, j3);
    }

    public G(C۰۴۷۳k r3) {
        AbstractC۰۴۸۴w.a(r3, "output");
        this.f۷۲۸۰a = r3;
        r3.f۷۳۷۹c = this;
    }
}
