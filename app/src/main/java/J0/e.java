package J0;

import H.C۰۱۸۱d;
import H.H;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.K;
import p۰۰۱a0.N;
import p۰۰۱a0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class e extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C۰۴۵۱h f۴۰۴۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M0.j f۴۰۴۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۴۰۴۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N f۴۰۴۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC۰۴۵۹p f۴۰۴۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public H f۴۰۴۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z.f f۴۰۴۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۰۷c0.e f۴۰۴۹h;

    public final C۰۴۵۱h a() {
        C۰۴۵۱h r3 = this.f۴۰۴۲a;
        if (r3 != null) {
            return r3;
        }
        C۰۴۵۱h r4 = new C۰۴۵۱h(this);
        this.f۴۰۴۲a = r4;
        return r4;
    }

    public final void b(int i3) {
        if (K.o(i3, this.f۴۰۴۴c)) {
            return;
        }
        a().d(i3);
        this.f۴۰۴۴c = i3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(AbstractC۰۴۵۹p r6, long j3, float f3) {
        if (r6 == null) {
            this.f۴۰۴۷f = null;
            this.f۴۰۴۶e = null;
            this.f۴۰۴۸g = null;
            setShader(null);
            return;
        }
        if (r6 instanceof Q) {
            d(p۰۳۶k0.c.m0(f3, ((Q) r6).f۶۹۴۲a));
            return;
        }
        if (r6 instanceof C۰۴۶۰q) {
            if (p۰۴۵m2.j.a(this.f۴۰۴۶e, r6)) {
                Z.f fVar = this.f۴۰۴۸g;
                if (!(fVar == null ? false : Z.f.a(fVar.f۶۸۰۸a, j3))) {
                    if (j3 != 9205357640488583168L) {
                        this.f۴۰۴۶e = r6;
                        this.f۴۰۴۸g = new Z.f(j3);
                        this.f۴۰۴۷f = C۰۱۸۱d.F(new A.h(r6, j3));
                    }
                }
            } else {
                if (j3 != 9205357640488583168L) {
                    this.f۴۰۴۶e = r6;
                    this.f۴۰۴۸g = new Z.f(j3);
                    this.f۴۰۴۷f = C۰۱۸۱d.F(new A.h(r6, j3));
                }
            }
            C۰۴۵۱h r7 = a();
            H h3 = this.f۴۰۴۷f;
            r7.h(h3 != null ? (Shader) h3.getValue() : null);
            j.c(this, f3);
        }
    }

    public final void d(long j3) {
        if (j3 != 16) {
            setColor(K.C(j3));
            this.f۴۰۴۷f = null;
            this.f۴۰۴۶e = null;
            this.f۴۰۴۸g = null;
            setShader(null);
        }
    }

    public final void e(p۰۰۷c0.e eVar) {
        if (eVar == null || p۰۴۵m2.j.a(this.f۴۰۴۹h, eVar)) {
            return;
        }
        this.f۴۰۴۹h = eVar;
        if (eVar.equals(p۰۰۷c0.g.f۷۸۸۶a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (eVar instanceof p۰۰۷c0.h) {
            a().l(1);
            p۰۰۷c0.h hVar = (p۰۰۷c0.h) eVar;
            a().k(hVar.f۷۸۸۷a);
            a().f۶۹۵۷a.setStrokeMiter(hVar.f۷۸۸۸b);
            a().j(hVar.f۷۸۹۰d);
            a().i(hVar.f۷۸۸۹c);
            a().f۶۹۵۷a.setPathEffect(null);
        }
    }

    public final void f(N n3) {
        if (n3 == null || p۰۴۵m2.j.a(this.f۴۰۴۵d, n3)) {
            return;
        }
        this.f۴۰۴۵d = n3;
        if (n3.equals(N.f۶۹۲۲d)) {
            clearShadowLayer();
            return;
        }
        N n4 = this.f۴۰۴۵d;
        float f3 = n4.f۶۹۲۵c;
        if (f3 == 0.0f) {
            f3 = Float.MIN_VALUE;
        }
        setShadowLayer(f3, Z.c.d(n4.f۶۹۲۴b), Z.c.e(this.f۴۰۴۵d.f۶۹۲۴b), K.C(this.f۴۰۴۵d.f۶۹۲۳a));
    }

    public final void g(M0.j jVar) {
        if (jVar == null || p۰۴۵m2.j.a(this.f۴۰۴۳b, jVar)) {
            return;
        }
        this.f۴۰۴۳b = jVar;
        int i3 = jVar.f۴۴۹۶a;
        setUnderlineText((i3 | 1) == i3);
        M0.j jVar2 = this.f۴۰۴۳b;
        jVar2.getClass();
        int i4 = jVar2.f۴۴۹۶a;
        setStrikeThruText((i4 | 2) == i4);
    }
}
