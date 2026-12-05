package p۰۳۱j;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p۰۴۵m2.i;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class F implements Set, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B f۸۵۵۳h;

    public F(B b3) {
        this.f۸۵۵۳h = b3;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f۸۵۵۳h.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        j.f(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f۸۵۵۳h.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f۸۵۵۳h.g();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f۸۵۵۳h.f۸۵۴۸d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        j.f(objArr, "array");
        return i.b(this, objArr);
    }
}
