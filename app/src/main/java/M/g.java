package M;

import java.util.Iterator;
import java.util.Map;
import p۰۲۱g0.F;
import p۰۲۱g0.H;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۵۶h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Iterator f۴۴۵۷i;

    public g(P.d dVar) {
        o[] oVarArr = new o[8];
        for (int i3 = 0; i3 < 8; i3++) {
            oVarArr[i3] = new q(this);
        }
        this.f۴۴۵۷i = new e(dVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۴۴۵۶h) {
            case 0:
                return ((e) this.f۴۴۵۷i).f۴۴۴۹j;
            default:
                return this.f۴۴۵۷i.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۴۴۵۶h) {
            case 0:
                return (Map.Entry) ((e) this.f۴۴۵۷i).next();
            default:
                return (H) this.f۴۴۵۷i.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۴۴۵۶h) {
            case 0:
                ((e) this.f۴۴۵۷i).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(F f3) {
        this.f۴۴۵۷i = f3.f۸۱۲۰q.iterator();
    }
}
