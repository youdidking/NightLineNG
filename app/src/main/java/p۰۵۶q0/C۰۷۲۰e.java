package p۰۵۶q0;

import N0.k;
import Y0.d;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۶۲s0.C۰۷۹۰z;

/* JADX INFO: renamed from: q0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۲۰e implements J, InterfaceC۰۷۳۰o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۷۹۰z f۱۰۰۷۷h;

    public C۰۷۲۰e(C۰۷۹۰z r3) {
        this.f۱۰۰۷۷h = r3;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final boolean H() {
        return false;
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۱۰۰۷۷h.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۱۰۰۷۷h.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۱۰۰۷۷h.L(j3);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۱۰۰۷۷h.b() * f3;
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۱۰۰۷۷h.Q(j3);
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۰۷۷h.b();
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۱۰۰۷۷h.b0(f3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۰۷۷h.f۱۰۶۵۴s.f۱۰۴۹۷y;
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۱۰۰۷۷h.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۱۰۰۷۷h.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۱۰۰۷۷h.n0(j3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return f3 / this.f۱۰۰۷۷h.b();
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۰۷۷h.r();
    }

    @Override // p۰۵۶q0.J
    public final I s(int i3, int i4, Map map, c cVar) {
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i4) == 0) {
            return new C۰۷۱۹d(i3, i4, map, cVar, this, 0);
        }
        d.R("Size(" + i3 + " x " + i4 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p۰۵۶q0.J
    public final I v0(int i3, int i4, Map map, c cVar) {
        return this.f۱۰۰۷۷h.s(i3, i4, map, cVar);
    }
}
