package p۰۶۷t2;

import Y1.n;
import c2.d;
import c2.i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, d, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۵۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۱۱۵۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f۱۱۵۲۷j;

    public final RuntimeException b() {
        int i3 = this.f۱۱۵۲۵h;
        if (i3 == 4) {
            return new NoSuchElementException();
        }
        if (i3 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f۱۱۵۲۵h);
    }

    public final void c(d dVar, Object obj) {
        this.f۱۱۵۲۶i = obj;
        this.f۱۱۵۲۵h = 3;
        this.f۱۱۵۲۷j = dVar;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        j.f(dVar, "frame");
    }

    @Override // c2.d
    public final i getContext() {
        return c2.j.f۷۹۱۸h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3;
        while (true) {
            i3 = this.f۱۱۵۲۵h;
            if (i3 != 0) {
                break;
            }
            this.f۱۱۵۲۵h = 5;
            d dVar = this.f۱۱۵۲۷j;
            j.c(dVar);
            this.f۱۱۵۲۷j = null;
            dVar.resumeWith(n.f۶۷۷۲a);
        }
        if (i3 == 1) {
            j.c(null);
            throw null;
        }
        if (i3 == 2 || i3 == 3) {
            return true;
        }
        if (i3 == 4) {
            return false;
        }
        throw b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f۱۱۵۲۵h;
        if (i3 == 0 || i3 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i3 == 2) {
            this.f۱۱۵۲۵h = 1;
            j.c(null);
            throw null;
        }
        if (i3 != 3) {
            throw b();
        }
        this.f۱۱۵۲۵h = 0;
        Object obj = this.f۱۱۵۲۶i;
        this.f۱۱۵۲۶i = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // c2.d
    public final void resumeWith(Object obj) throws Throwable {
        Y0.d.T(obj);
        this.f۱۱۵۲۵h = 4;
    }
}
