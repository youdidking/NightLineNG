package N;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p۰۳۱j.B;
import p۰۳۱j.z;
import p۰۴۵m2.j;
import p۰۶۷t2.g;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۵۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۴۵۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۴۵۹۰k;

    public c(B b3) {
        this.f۴۵۸۷h = 1;
        this.f۴۵۹۰k = b3;
        this.f۴۵۸۸i = -1;
        this.f۴۵۸۹j = i.h(new z(b3, this, null));
    }

    public void a() {
        Object objI;
        int i3 = this.f۴۵۸۸i;
        p۰۳۴j2.i iVar = (p۰۳۴j2.i) this.f۴۵۹۰k;
        if (i3 == -2) {
            objI = ((p۰۴۱l2.a) iVar.f۸۶۸۹b).invoke();
        } else {
            p۰۴۱l2.c cVar = (p۰۴۱l2.c) iVar.f۸۶۹۰c;
            Object obj = this.f۴۵۸۹j;
            j.c(obj);
            objI = cVar.i(obj);
        }
        this.f۴۵۸۹j = objI;
        this.f۴۵۸۸i = objI == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۴۵۸۷h) {
            case 0:
                return this.f۴۵۸۸i < ((Map) this.f۴۵۹۰k).size();
            case 1:
                return ((g) this.f۴۵۸۹j).hasNext();
            default:
                if (this.f۴۵۸۸i < 0) {
                    a();
                }
                return this.f۴۵۸۸i == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۴۵۸۷h) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f۴۵۸۹j;
                this.f۴۵۸۸i++;
                Object obj2 = ((Map) this.f۴۵۹۰k).get(obj);
                if (obj2 != null) {
                    this.f۴۵۸۹j = ((a) obj2).f۴۵۸۲b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                return ((g) this.f۴۵۸۹j).next();
            default:
                if (this.f۴۵۸۸i < 0) {
                    a();
                }
                if (this.f۴۵۸۸i == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f۴۵۸۹j;
                j.d(obj3, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f۴۵۸۸i = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۴۵۸۷h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i3 = this.f۴۵۸۸i;
                if (i3 != -1) {
                    ((B) this.f۴۵۹۰k).k(i3);
                    this.f۴۵۸۸i = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(p۰۳۴j2.i iVar) {
        this.f۴۵۸۷h = 2;
        this.f۴۵۹۰k = iVar;
        this.f۴۵۸۸i = -2;
    }

    public c(Object obj, Map map) {
        this.f۴۵۸۷h = 0;
        this.f۴۵۸۹j = obj;
        this.f۴۵۹۰k = map;
    }
}
