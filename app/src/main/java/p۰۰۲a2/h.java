package p۰۰۲a2;

import Z1.AbstractC۰۴۴۳i;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC۰۴۴۳i implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f۷۰۲۱i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f۷۰۲۲h;

    static {
        f fVar = f.f۷۰۰۵u;
        f۷۰۲۱i = new h(f.f۷۰۰۵u);
    }

    public h() {
        this(new f());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f۷۰۲۲h.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        j.f(collection, "elements");
        this.f۷۰۲۲h.c();
        return super.addAll(collection);
    }

    @Override // Z1.AbstractC۰۴۴۳i
    public final int b() {
        return this.f۷۰۲۲h.f۷۰۱۴p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f۷۰۲۲h.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f۷۰۲۲h.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f۷۰۲۲h.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        f fVar = this.f۷۰۲۲h;
        fVar.getClass();
        return new c(fVar, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        f fVar = this.f۷۰۲۲h;
        fVar.c();
        int iH = fVar.h(obj);
        if (iH < 0) {
            return false;
        }
        fVar.l(iH);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        j.f(collection, "elements");
        this.f۷۰۲۲h.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        j.f(collection, "elements");
        this.f۷۰۲۲h.c();
        return super.retainAll(collection);
    }

    public h(f fVar) {
        j.f(fVar, "backing");
        this.f۷۰۲۲h = fVar;
    }
}
