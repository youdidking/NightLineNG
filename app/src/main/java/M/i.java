package M;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, p۰۴۹n2.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۵۸h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۴۴۵۹i;

    public i(P.d dVar) {
        this.f۴۴۵۹i = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f۴۴۵۸h) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f۴۴۵۸h) {
            case 1:
                p۰۴۵m2.j.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    public final int b() {
        switch (this.f۴۴۵۸h) {
            case 0:
                P.d dVar = (P.d) this.f۴۴۵۹i;
                dVar.getClass();
                return dVar.f۶۱۲۳l;
            default:
                return ((p۰۰۲a2.f) this.f۴۴۵۹i).f۷۰۱۴p;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f۴۴۵۸h) {
            case 0:
                ((P.d) this.f۴۴۵۹i).clear();
                break;
            default:
                ((p۰۰۲a2.f) this.f۴۴۵۹i).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f۴۴۵۸h) {
            case 0:
                return ((P.d) this.f۴۴۵۹i).containsValue(obj);
            default:
                return ((p۰۰۲a2.f) this.f۴۴۵۹i).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f۴۴۵۸h) {
            case 1:
                return ((p۰۰۲a2.f) this.f۴۴۵۹i).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f۴۴۵۸h) {
            case 0:
                o[] oVarArr = new o[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    oVarArr[i3] = new p(2);
                }
                return new h((P.d) this.f۴۴۵۹i, oVarArr);
            default:
                p۰۰۲a2.f fVar = (p۰۰۲a2.f) this.f۴۴۵۹i;
                fVar.getClass();
                return new p۰۰۲a2.c(fVar, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f۴۴۵۸h) {
            case 1:
                p۰۰۲a2.f fVar = (p۰۰۲a2.f) this.f۴۴۵۹i;
                fVar.c();
                int i3 = fVar.i(obj);
                if (i3 < 0) {
                    return false;
                }
                fVar.l(i3);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f۴۴۵۸h) {
            case 1:
                p۰۴۵m2.j.f(collection, "elements");
                ((p۰۰۲a2.f) this.f۴۴۵۹i).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f۴۴۵۸h) {
            case 1:
                p۰۴۵m2.j.f(collection, "elements");
                ((p۰۰۲a2.f) this.f۴۴۵۹i).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    public i(p۰۰۲a2.f fVar) {
        p۰۴۵m2.j.f(fVar, "backing");
        this.f۴۴۵۹i = fVar;
    }
}
