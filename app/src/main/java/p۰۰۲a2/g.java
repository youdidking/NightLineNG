package p۰۰۲a2;

import Z1.AbstractC۰۴۴۳i;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC۰۴۴۳i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۰۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f۷۰۲۰i;

    public g(f fVar, int i3) {
        this.f۷۰۱۹h = i3;
        switch (i3) {
            case 1:
                j.f(fVar, "backing");
                this.f۷۰۲۰i = fVar;
                break;
            default:
                j.f(fVar, "backing");
                this.f۷۰۲۰i = fVar;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f۷۰۱۹h) {
            case 0:
                j.f((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f۷۰۱۹h) {
            case 0:
                j.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                j.f(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // Z1.AbstractC۰۴۴۳i
    public final int b() {
        switch (this.f۷۰۱۹h) {
            case 0:
                break;
        }
        return this.f۷۰۲۰i.f۷۰۱۴p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f۷۰۱۹h) {
            case 0:
                this.f۷۰۲۰i.clear();
                break;
            default:
                this.f۷۰۲۰i.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f۷۰۱۹h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                j.f(entry, "element");
                return this.f۷۰۲۰i.f(entry);
            default:
                return this.f۷۰۲۰i.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f۷۰۱۹h) {
            case 0:
                j.f(collection, "elements");
                return this.f۷۰۲۰i.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f۷۰۱۹h) {
            case 0:
                break;
        }
        return this.f۷۰۲۰i.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f۷۰۱۹h) {
            case 0:
                f fVar = this.f۷۰۲۰i;
                fVar.getClass();
                return new c(fVar, 0);
            default:
                f fVar2 = this.f۷۰۲۰i;
                fVar2.getClass();
                return new c(fVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f۷۰۱۹h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                j.f(entry, "element");
                f fVar = this.f۷۰۲۰i;
                fVar.getClass();
                fVar.c();
                int iH = fVar.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object[] objArr = fVar.f۷۰۰۷i;
                j.c(objArr);
                if (!j.a(objArr[iH], entry.getValue())) {
                    return false;
                }
                fVar.l(iH);
                return true;
            default:
                f fVar2 = this.f۷۰۲۰i;
                fVar2.c();
                int iH2 = fVar2.h(obj);
                if (iH2 < 0) {
                    return false;
                }
                fVar2.l(iH2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f۷۰۱۹h) {
            case 0:
                j.f(collection, "elements");
                this.f۷۰۲۰i.c();
                break;
            default:
                j.f(collection, "elements");
                this.f۷۰۲۰i.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f۷۰۱۹h) {
            case 0:
                j.f(collection, "elements");
                this.f۷۰۲۰i.c();
                break;
            default:
                j.f(collection, "elements");
                this.f۷۰۲۰i.c();
                break;
        }
        return super.retainAll(collection);
    }
}
