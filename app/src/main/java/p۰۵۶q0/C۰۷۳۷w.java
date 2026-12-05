package p۰۵۶q0;

import J.a;
import J.d;
import N0.k;
import Z1.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۶۲s0.E;
import p۰۶۲s0.K;

/* JADX INFO: renamed from: q0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۳۷w implements Z, J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۷۳۹y f۱۰۱۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۱۰۶i;

    public C۰۷۳۷w(D d3) {
        this.f۱۰۱۰۶i = d3;
        this.f۱۰۱۰۵h = d3.f۱۰۰۲۵o;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final boolean H() {
        return this.f۱۰۱۰۵h.H();
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۱۰۱۰۵h.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۱۰۱۰۵h.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۱۰۱۰۵h.L(j3);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۱۰۱۰۵h.b() * f3;
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۱۰۱۰۵h.Q(j3);
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۱۰۵h.f۱۰۱۱۵i;
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۱۰۱۰۵h.b0(f3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۱۰۵h.f۱۰۱۱۴h;
    }

    @Override // p۰۵۶q0.Z
    public final List j0(Object obj, e eVar) {
        D d3 = this.f۱۰۱۰۶i;
        E e3 = (E) d3.f۱۰۰۲۴n.get(obj);
        List listM = e3 != null ? e3.m() : null;
        if (listM != null) {
            return listM;
        }
        d dVar = d3.f۱۰۰۳۰t;
        int i3 = dVar.f۴۰۱۵j;
        int i4 = d3.f۱۰۰۲۲l;
        if (i3 < i4) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        if (i3 == i4) {
            dVar.b(obj);
        } else {
            Object[] objArr = dVar.f۴۰۱۳h;
            Object obj2 = objArr[i4];
            objArr[i4] = obj;
        }
        d3.f۱۰۰۲۲l++;
        HashMap map = d3.f۱۰۰۲۷q;
        if (!map.containsKey(obj)) {
            d3.f۱۰۰۲۹s.put(obj, d3.g(obj, eVar));
            E e4 = d3.f۱۰۰۱۸h;
            if (e4.f۱۰۴۷۰D.f۱۰۵۶۸c == 3) {
                e4.Q(true);
            } else {
                E.S(e4, true, 6);
            }
        }
        E e5 = (E) map.get(obj);
        if (e5 == null) {
            return w.f۶۸۷۷h;
        }
        List listM0 = e5.f۱۰۴۷۰D.f۱۰۵۸۳r.m0();
        a aVar = (a) listM0;
        int i5 = aVar.f۴۰۰۷h.f۴۰۱۵j;
        for (int i6 = 0; i6 < i5; i6++) {
            ((K) aVar.get(i6)).f۱۰۵۴۷O.f۱۰۵۶۷b = true;
        }
        return listM0;
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۱۰۱۰۵h.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۱۰۱۰۵h.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۱۰۱۰۵h.n0(j3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return f3 / this.f۱۰۱۰۵h.b();
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۱۰۵h.f۱۰۱۱۶j;
    }

    @Override // p۰۵۶q0.J
    public final I s(int i3, int i4, Map map, c cVar) {
        return this.f۱۰۱۰۵h.s(i3, i4, map, cVar);
    }

    @Override // p۰۵۶q0.J
    public final I v0(int i3, int i4, Map map, c cVar) {
        return this.f۱۰۱۰۵h.s(i3, i4, map, cVar);
    }
}
