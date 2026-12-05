package p۰۶۱s;

import N0.k;
import T.c;
import T.h;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import p۰۳۸l.H;
import p۰۵۶q0.O;
import p۰۵۶q0.P;
import p۰۵۶q0.Q;
import p۰۵۶q0.S;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۴۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f۱۰۴۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۱۰۴۰۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f۱۰۴۰۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f۱۰۴۰۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f۱۰۴۰۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۱۰۴۰۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۴۱۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۱۰۴۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۱۰۴۱۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۱۰۴۱۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f۱۰۴۱۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۱۰۴۱۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۱۰۴۱۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۱۰۴۱۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۱۰۴۱۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۱۰۴۱۹q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f۱۰۴۲۰r;

    public o(int i3, List list, boolean z3, c cVar, h hVar, k kVar, boolean z4, int i4, int i5, int i6, long j3, Object obj, Object obj2, a aVar, long j4) {
        this.f۱۰۴۰۳a = i3;
        this.f۱۰۴۰۴b = list;
        this.f۱۰۴۰۵c = z3;
        this.f۱۰۴۰۶d = cVar;
        this.f۱۰۴۰۷e = hVar;
        this.f۱۰۴۰۸f = kVar;
        this.f۱۰۴۰۹g = z4;
        this.f۱۰۴۱۰h = i6;
        this.f۱۰۴۱۱i = j3;
        this.f۱۰۴۱۲j = obj;
        this.f۱۰۴۱۳k = obj2;
        this.f۱۰۴۱۴l = aVar;
        int size = list.size();
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            P p3 = (P) list.get(i8);
            boolean z5 = this.f۱۰۴۰۵c;
            i7 += z5 ? p3.f۱۰۰۴۵i : p3.f۱۰۰۴۴h;
            iMax = Math.max(iMax, !z5 ? p3.f۱۰۰۴۵i : p3.f۱۰۰۴۴h);
        }
        this.f۱۰۴۱۶n = i7;
        int i9 = i7 + this.f۱۰۴۱۰h;
        this.f۱۰۴۱۷o = i9 >= 0 ? i9 : 0;
        this.f۱۰۴۱۸p = iMax;
        this.f۱۰۴۲۰r = new int[this.f۱۰۴۰۴b.size() * 2];
    }

    public final long a(int i3) {
        int i4 = i3 * 2;
        int[] iArr = this.f۱۰۴۲۰r;
        return p۰۵۳o2.a.j(iArr[i4], iArr[i4 + 1]);
    }

    public final void b(O o3) {
        long jC;
        if (this.f۱۰۴۱۹q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first".toString());
        }
        List list = this.f۱۰۴۰۴b;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            P p3 = (P) list.get(i3);
            boolean z3 = this.f۱۰۴۰۵c;
            if (z3) {
                int i4 = p3.f۱۰۰۴۵i;
            } else {
                int i5 = p3.f۱۰۰۴۴h;
            }
            long jA = a(i3);
            H.h(this.f۱۰۴۱۴l.f۷۱۳۵a.e(this.f۱۰۴۱۲j));
            if (this.f۱۰۴۰۹g) {
                jA = p۰۵۳o2.a.j(z3 ? (int) (jA >> 32) : (this.f۱۰۴۱۹q - ((int) (jA >> 32))) - (z3 ? p3.f۱۰۰۴۵i : p3.f۱۰۰۴۴h), z3 ? (this.f۱۰۴۱۹q - ((int) (jA & 4294967295L))) - (z3 ? p3.f۱۰۰۴۵i : p3.f۱۰۰۴۴h) : (int) (jA & 4294967295L));
            }
            long jC2 = N0.h.c(jA, this.f۱۰۴۱۱i);
            Q q3 = Q.f۱۰۰۴۹j;
            if (z3) {
                int i6 = S.f۱۰۰۵۳b;
                o3.getClass();
                O.a(o3, p3);
                p3.e0(N0.h.c(jC2, p3.f۱۰۰۴۸l), 0.0f, q3);
            } else {
                int i7 = S.f۱۰۰۵۳b;
                if (o3.b() == k.f۴۶۰۷h || o3.c() == 0) {
                    O.a(o3, p3);
                    jC = N0.h.c(jC2, p3.f۱۰۰۴۸l);
                } else {
                    long j3 = p۰۵۳o2.a.j((o3.c() - p3.f۱۰۰۴۴h) - ((int) (jC2 >> 32)), (int) (jC2 & 4294967295L));
                    O.a(o3, p3);
                    jC = N0.h.c(j3, p3.f۱۰۰۴۸l);
                }
                p3.e0(jC, 0.0f, q3);
            }
        }
    }

    public final void c(int i3, int i4, int i5) {
        int i6;
        this.f۱۰۴۱۵m = i3;
        boolean z3 = this.f۱۰۴۰۵c;
        this.f۱۰۴۱۹q = z3 ? i5 : i4;
        List list = this.f۱۰۴۰۴b;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            P p3 = (P) list.get(i7);
            int i8 = i7 * 2;
            int[] iArr = this.f۱۰۴۲۰r;
            if (z3) {
                c cVar = this.f۱۰۴۰۶d;
                if (cVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i8] = cVar.a(p3.f۱۰۰۴۴h, i4, this.f۱۰۴۰۸f);
                iArr[i8 + 1] = i3;
                i6 = p3.f۱۰۰۴۵i;
            } else {
                iArr[i8] = i3;
                int i9 = i8 + 1;
                h hVar = this.f۱۰۴۰۷e;
                if (hVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr[i9] = hVar.a(p3.f۱۰۰۴۵i, i5);
                i6 = p3.f۱۰۰۴۴h;
            }
            i3 += i6;
        }
    }
}
