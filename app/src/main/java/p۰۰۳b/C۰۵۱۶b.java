package p۰۰۳b;

import A.k;
import android.window.BackEvent;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: b.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۱۶b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۷۶۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۶۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۶۴۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۷۶۴۷d;

    public C۰۵۱۶b(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        C۰۵۱۵a r3 = C۰۵۱۵a.f۷۶۴۳a;
        float fD = r3.d(backEvent);
        float fE = r3.e(backEvent);
        float fB = r3.b(backEvent);
        int iC = r3.c(backEvent);
        this.f۷۶۴۴a = fD;
        this.f۷۶۴۵b = fE;
        this.f۷۶۴۶c = fB;
        this.f۷۶۴۷d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f۷۶۴۴a);
        sb.append(", touchY=");
        sb.append(this.f۷۶۴۵b);
        sb.append(", progress=");
        sb.append(this.f۷۶۴۶c);
        sb.append(", swipeEdge=");
        return k.j(sb, this.f۷۶۴۷d, '}');
    }
}
