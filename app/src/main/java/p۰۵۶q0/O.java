package p۰۵۶q0;

import N0.h;
import N0.k;
import p۰۴۱l2.c;
import p۰۵۳o2.a;
import p۰۶۲s0.V;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f۱۰۰۴۳a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(O o3, P p3) {
        o3.getClass();
        if (p3 instanceof V) {
            ((V) p3).w(o3.f۱۰۰۴۳a);
        }
    }

    public static void d(O o3, P p3, int i3, int i4) {
        o3.getClass();
        long j3 = a.j(i3, i4);
        a(o3, p3);
        p3.e0(h.c(j3, p3.f۱۰۰۴۸l), 0.0f, null);
    }

    public static void e(O o3, P p3, long j3) {
        o3.getClass();
        a(o3, p3);
        p3.e0(h.c(j3, p3.f۱۰۰۴۸l), 0.0f, null);
    }

    public static void f(O o3, P p3, int i3, int i4) {
        long j3;
        long j4 = a.j(i3, i4);
        if (o3.b() == k.f۴۶۰۷h || o3.c() == 0) {
            a(o3, p3);
            j3 = p3.f۱۰۰۴۸l;
        } else {
            j4 = a.j((o3.c() - p3.f۱۰۰۴۴h) - ((int) (j4 >> 32)), (int) (j4 & 4294967295L));
            a(o3, p3);
            j3 = p3.f۱۰۰۴۸l;
        }
        p3.e0(h.c(j4, j3), 0.0f, null);
    }

    public static void g(O o3, P p3, int i3, int i4) {
        long j3;
        int i5 = S.f۱۰۰۵۳b;
        Q q3 = Q.f۱۰۰۴۹j;
        long j4 = a.j(i3, i4);
        if (o3.b() == k.f۴۶۰۷h || o3.c() == 0) {
            a(o3, p3);
            j3 = p3.f۱۰۰۴۸l;
        } else {
            j4 = a.j((o3.c() - p3.f۱۰۰۴۴h) - ((int) (j4 >> 32)), (int) (j4 & 4294967295L));
            a(o3, p3);
            j3 = p3.f۱۰۰۴۸l;
        }
        p3.e0(h.c(j4, j3), 0.0f, q3);
    }

    public static void h(O o3, P p3, int i3, int i4, c cVar, int i5) {
        if ((i5 & 8) != 0) {
            int i6 = S.f۱۰۰۵۳b;
            cVar = Q.f۱۰۰۴۹j;
        }
        o3.getClass();
        long j3 = a.j(i3, i4);
        a(o3, p3);
        p3.e0(h.c(j3, p3.f۱۰۰۴۸l), 0.0f, cVar);
    }

    public abstract k b();

    public abstract int c();
}
