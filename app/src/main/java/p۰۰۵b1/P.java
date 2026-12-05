package p۰۰۵b1;

import W0.c;
import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f۷۸۲۹b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f۷۸۳۰a;

    static {
        J h3;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            h3 = new I();
        } else {
            h3 = i3 >= 29 ? new H() : new G();
        }
        f۷۸۲۹b = h3.b().f۷۸۳۲a.a().f۷۸۳۲a.b().f۷۸۳۲a.c();
    }

    public P(T t3) {
        this.f۷۸۳۰a = t3;
    }

    public T a() {
        return this.f۷۸۳۰a;
    }

    public T b() {
        return this.f۷۸۳۰a;
    }

    public T c() {
        return this.f۷۸۳۰a;
    }

    public C۰۵۲۷e e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return n() == p3.n() && m() == p3.m() && Objects.equals(k(), p3.k()) && Objects.equals(i(), p3.i()) && Objects.equals(e(), p3.e());
    }

    public c f(int i3) {
        return c.f۶۶۲۳e;
    }

    public c g(int i3) {
        if ((i3 & 8) == 0) {
            return c.f۶۶۲۳e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public c i() {
        return c.f۶۶۲۳e;
    }

    public c j() {
        return k();
    }

    public c k() {
        return c.f۶۶۲۳e;
    }

    public c l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i3) {
        return true;
    }

    public void d(View view) {
    }

    public void p(c[] cVarArr) {
    }

    public void q(T t3) {
    }

    public void r(c cVar) {
    }
}
