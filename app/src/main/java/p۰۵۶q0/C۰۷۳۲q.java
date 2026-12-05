package p۰۵۶q0;

import N0.k;
import Y0.d;
import java.util.Map;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: q0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۳۲q implements J, InterfaceC۰۷۳۰o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f۱۰۰۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۷۳۰o f۱۰۰۹۶i;

    public C۰۷۳۲q(InterfaceC۰۷۳۰o r3, k kVar) {
        this.f۱۰۰۹۵h = kVar;
        this.f۱۰۰۹۶i = r3;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final boolean H() {
        return this.f۱۰۰۹۶i.H();
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۱۰۰۹۶i.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۱۰۰۹۶i.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۱۰۰۹۶i.L(j3);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۱۰۰۹۶i.O(f3);
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۱۰۰۹۶i.Q(j3);
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۰۹۶i.b();
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۱۰۰۹۶i.b0(f3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۰۹۵h;
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۱۰۰۹۶i.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۱۰۰۹۶i.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۱۰۰۹۶i.n0(j3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return this.f۱۰۰۹۶i.o0(f3);
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۰۹۶i.r();
    }

    @Override // p۰۵۶q0.J
    public final I s(int i3, int i4, Map map, c cVar) {
        if (i3 < 0) {
            i3 = 0;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i4) == 0) {
            return new C۰۷۳۱p(i3, i4, map);
        }
        d.R("Size(" + i3 + " x " + i4 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }
}
