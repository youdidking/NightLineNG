package p۰۶۱s;

import B2.e;
import N0.b;
import java.util.List;
import java.util.Map;
import p۰۳۸l.H;
import p۰۴۱l2.c;
import p۰۵۴p.X;
import p۰۵۶q0.I;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class n implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f۱۰۳۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۱۰۳۸۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۱۰۳۸۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f۱۰۳۸۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۱۰۳۹۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۱۰۳۹۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC۰۸۸۲y f۱۰۳۹۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f۱۰۳۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۱۰۳۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f۱۰۳۹۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۱۰۳۹۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۱۰۳۹۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۱۰۳۹۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final X f۱۰۳۹۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۱۰۴۰۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۱۰۴۰۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f۱۰۴۰۲q;

    public n(o oVar, int i3, boolean z3, float f3, I i4, float f4, boolean z4, e eVar, b bVar, long j3, List list, int i5, int i6, int i7, X x3, int i8, int i9) {
        this.f۱۰۳۸۶a = oVar;
        this.f۱۰۳۸۷b = i3;
        this.f۱۰۳۸۸c = z3;
        this.f۱۰۳۸۹d = f3;
        this.f۱۰۳۹۰e = f4;
        this.f۱۰۳۹۱f = z4;
        this.f۱۰۳۹۲g = eVar;
        this.f۱۰۳۹۳h = bVar;
        this.f۱۰۳۹۴i = j3;
        this.f۱۰۳۹۵j = list;
        this.f۱۰۳۹۶k = i5;
        this.f۱۰۳۹۷l = i6;
        this.f۱۰۳۹۸m = i7;
        this.f۱۰۳۹۹n = x3;
        this.f۱۰۴۰۰o = i8;
        this.f۱۰۴۰۱p = i9;
        this.f۱۰۴۰۲q = i4;
    }

    public final boolean a(int i3, boolean z3) {
        o oVar;
        int i4;
        if (this.f۱۰۳۹۱f) {
            return false;
        }
        List list = this.f۱۰۳۹۵j;
        if (list.isEmpty() || (oVar = this.f۱۰۳۸۶a) == null || (i4 = this.f۱۰۳۸۷b - i3) < 0 || i4 >= oVar.f۱۰۴۱۷o) {
            return false;
        }
        o oVar2 = (o) Z1.n.e0(list);
        o oVar3 = (o) Z1.n.l0(list);
        oVar2.getClass();
        oVar3.getClass();
        int i5 = this.f۱۰۳۹۷l;
        int i6 = this.f۱۰۳۹۶k;
        if (i3 < 0) {
            if (Math.min((oVar2.f۱۰۴۱۵m + oVar2.f۱۰۴۱۷o) - i6, (oVar3.f۱۰۴۱۵m + oVar3.f۱۰۴۱۷o) - i5) <= (-i3)) {
                return false;
            }
        } else if (Math.min(i6 - oVar2.f۱۰۴۱۵m, i5 - oVar3.f۱۰۴۱۵m) <= i3) {
            return false;
        }
        this.f۱۰۳۸۷b -= i3;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            o oVar4 = (o) list.get(i7);
            oVar4.getClass();
            oVar4.f۱۰۴۱۵m += i3;
            int[] iArr = oVar4.f۱۰۴۲۰r;
            int length = iArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                boolean z4 = oVar4.f۱۰۴۰۵c;
                if ((z4 && i8 % 2 == 1) || (!z4 && i8 % 2 == 0)) {
                    iArr[i8] = iArr[i8] + i3;
                }
            }
            if (z3) {
                int size2 = oVar4.f۱۰۴۰۴b.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    H.h(oVar4.f۱۰۴۱۴l.f۷۱۳۵a.e(oVar4.f۱۰۴۱۲j));
                }
            }
        }
        this.f۱۰۳۸۹d = i3;
        if (!this.f۱۰۳۸۸c && i3 > 0) {
            this.f۱۰۳۸۸c = true;
        }
        return true;
    }

    @Override // p۰۵۶q0.I
    public final int f() {
        return this.f۱۰۴۰۲q.f();
    }

    @Override // p۰۵۶q0.I
    public final int h() {
        return this.f۱۰۴۰۲q.h();
    }

    @Override // p۰۵۶q0.I
    public final Map i() {
        return this.f۱۰۴۰۲q.i();
    }

    @Override // p۰۵۶q0.I
    public final void j() {
        this.f۱۰۴۰۲q.j();
    }

    @Override // p۰۵۶q0.I
    public final c k() {
        return this.f۱۰۴۰۲q.k();
    }
}
