package p۰۲۱g0;

import X.k;
import Y1.d;
import Y1.e;
import Z1.w;
import android.graphics.Path;
import java.util.List;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.C۰۴۵۴k;
import p۰۰۱a0.K;
import p۰۰۷c0.h;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: g0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۸h extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC۰۴۵۹p f۸۲۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۸۲۰۵c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f۸۲۰۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f۸۲۰۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f۸۲۰۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC۰۴۵۹p f۸۲۰۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۲۱۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۲۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۸۲۱۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f۸۲۱۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۸۲۱۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f۸۲۱۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۸۲۱۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۸۲۱۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۸۲۱۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f۸۲۱۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C۰۴۵۳j f۸۲۲۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C۰۴۵۳j f۸۲۲۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f۸۲۲۲t;

    public C۰۵۵۸h() {
        int i3 = G.f۸۱۲۱a;
        this.f۸۲۰۶d = w.f۶۸۷۷h;
        this.f۸۲۰۷e = 1.0f;
        this.f۸۲۱۰h = 0;
        this.f۸۲۱۱i = 0;
        this.f۸۲۱۲j = 4.0f;
        this.f۸۲۱۴l = 1.0f;
        this.f۸۲۱۶n = true;
        this.f۸۲۱۷o = true;
        C۰۴۵۳j r3 = K.h();
        this.f۸۲۲۰r = r3;
        this.f۸۲۲۱s = r3;
        e[] eVarArr = e.f۶۷۶۰h;
        this.f۸۲۲۲t = k.D(C۰۵۵۷g.f۸۲۰۱j);
    }

    @Override // p۰۲۱g0.C
    public final void a(p۰۰۷c0.d dVar) {
        if (this.f۸۲۱۶n) {
            AbstractC۰۵۵۲b.d(this.f۸۲۰۶d, this.f۸۲۲۰r);
            e();
        } else if (this.f۸۲۱۸p) {
            e();
        }
        this.f۸۲۱۶n = false;
        this.f۸۲۱۸p = false;
        AbstractC۰۴۵۹p r3 = this.f۸۲۰۴b;
        if (r3 != null) {
            p۰۰۷c0.d.u(dVar, this.f۸۲۲۱s, r3, this.f۸۲۰۵c, null, 56);
        }
        AbstractC۰۴۵۹p r9 = this.f۸۲۰۹g;
        if (r9 != null) {
            h hVar = this.f۸۲۱۹q;
            if (this.f۸۲۱۷o || hVar == null) {
                hVar = new h(this.f۸۲۰۸f, this.f۸۲۱۲j, this.f۸۲۱۰h, this.f۸۲۱۱i, 16);
                this.f۸۲۱۹q = hVar;
                this.f۸۲۱۷o = false;
            }
            p۰۰۷c0.d.u(dVar, this.f۸۲۲۱s, r9, this.f۸۲۰۷e, hVar, 48);
        }
    }

    public final void e() {
        Path path;
        float f3 = this.f۸۲۱۳k;
        C۰۴۵۳j r3 = this.f۸۲۲۰r;
        if (f3 == 0.0f && this.f۸۲۱۴l == 1.0f) {
            this.f۸۲۲۱s = r3;
            return;
        }
        if (j.a(this.f۸۲۲۱s, r3)) {
            this.f۸۲۲۱s = K.h();
        } else {
            int i3 = this.f۸۲۲۱s.f۶۹۶۳a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f۸۲۲۱s.f۶۹۶۳a.rewind();
            this.f۸۲۲۱s.g(i3);
        }
        d dVar = this.f۸۲۲۲t;
        C۰۴۵۴k r5 = (C۰۴۵۴k) dVar.getValue();
        if (r3 != null) {
            r5.getClass();
            path = r3.f۶۹۶۳a;
        } else {
            path = null;
        }
        r5.f۶۹۶۶a.setPath(path, false);
        float length = ((C۰۴۵۴k) dVar.getValue()).f۶۹۶۶a.getLength();
        float f4 = this.f۸۲۱۳k;
        float f5 = this.f۸۲۱۵m;
        float f6 = ((f4 + f5) % 1.0f) * length;
        float f7 = ((this.f۸۲۱۴l + f5) % 1.0f) * length;
        if (f6 <= f7) {
            ((C۰۴۵۴k) dVar.getValue()).a(f6, f7, this.f۸۲۲۱s);
        } else {
            ((C۰۴۵۴k) dVar.getValue()).a(f6, length, this.f۸۲۲۱s);
            ((C۰۴۵۴k) dVar.getValue()).a(0.0f, f7, this.f۸۲۲۱s);
        }
    }

    public final String toString() {
        return this.f۸۲۲۰r.toString();
    }
}
