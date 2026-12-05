package M;

import Z1.AbstractC۰۴۳۵a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC۰۴۳۵a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f۴۴۶۲h;

    public l(c cVar) {
        this.f۴۴۶۲h = cVar;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        c cVar = this.f۴۴۶۲h;
        cVar.getClass();
        return cVar.f۴۴۴۶i;
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f۴۴۶۲h.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        n nVar = this.f۴۴۶۲h.f۴۴۴۵h;
        o[] oVarArr = new o[8];
        for (int i3 = 0; i3 < 8; i3++) {
            oVarArr[i3] = new p(2);
        }
        return new k(nVar, oVarArr);
    }
}
