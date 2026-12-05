package p۰۶۷t2;

import Z1.B;
import java.util.Iterator;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class l implements f, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f۱۱۵۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۱۵۳۰b;

    public l(f fVar) {
        j.f(fVar, "sequence");
        this.f۱۱۵۲۹a = fVar;
        this.f۱۱۵۳۰b = 80;
    }

    @Override // p۰۶۷t2.b
    public final f a() {
        return 80 >= this.f۱۱۵۳۰b ? this : new l(this.f۱۱۵۲۹a);
    }

    @Override // p۰۶۷t2.f
    public final Iterator iterator() {
        return new B(this);
    }
}
