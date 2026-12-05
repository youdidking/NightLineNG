package p۰۸۴y0;

import J.d;
import Y1.n;
import java.io.Serializable;
import p۰۴۱l2.c;
import p۰۴۵m2.g;
import p۰۴۵m2.v;
import p۰۴۵m2.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements c, g, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۱۲۲۰۸h;

    public j(d dVar) {
        this.f۱۲۲۰۸h = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        jVar.getClass();
        return p۰۴۵m2.j.a(this.f۱۲۲۰۸h, jVar.f۱۲۲۰۸h) && d.class.equals(d.class);
    }

    @Override // p۰۴۵m2.g
    public final int getArity() {
        return 1;
    }

    public final int hashCode() {
        Object obj = this.f۱۲۲۰۸h;
        return ((((((((((d.class.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        ((d) this.f۱۲۲۰۸h).b((l) obj);
        return n.f۶۷۷۲a;
    }

    public final String toString() {
        v.f۹۳۱۳a.getClass();
        return w.a(this);
    }
}
