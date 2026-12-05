package p۰۵۴p;

import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۳۱u;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۴۲m.l0;

/* JADX INFO: renamed from: p.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۷۵f implements InterfaceC۰۶۷۱d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f۹۸۵۲b = AbstractC۰۶۱۶e.i(125, 0, new C۰۶۳۱u(0.25f, 0.1f, 0.25f), 2);

    @Override // p۰۵۴p.InterfaceC۰۶۷۱d
    public final float a(float f3, float f4, float f5) {
        float fAbs = Math.abs((f4 + f3) - f3);
        float f6 = (0.3f * f5) - (0.0f * fAbs);
        float f7 = f5 - f6;
        if ((fAbs <= f5) && f7 < fAbs) {
            f6 = f5 - fAbs;
        }
        return f3 - f6;
    }

    @Override // p۰۵۴p.InterfaceC۰۶۷۱d
    public final InterfaceC۰۶۲۳l b() {
        return this.f۹۸۵۲b;
    }
}
