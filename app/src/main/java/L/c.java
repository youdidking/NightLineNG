package L;

import Z1.AbstractC۰۴۴۰f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends AbstractC۰۴۴۰f implements K.b, Collection, p۰۴۹n2.a {
    public abstract c c(int i3, Object obj);

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c g(Object obj);

    public c i(Collection collection) {
        f fVarJ = j();
        fVarJ.addAll(collection);
        return fVarJ.g();
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract f j();

    public abstract c k(b bVar);

    public abstract c l(int i3);

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract c m(int i3, Object obj);

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final List subList(int i3, int i4) {
        return new K.a(this, i3, i4);
    }
}
