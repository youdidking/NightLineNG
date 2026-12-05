package s1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۳۱j.I;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۸۵۱h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۰۸۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f۱۰۸۵۳j;

    public v(w wVar) {
        this.f۱۰۸۵۳j = wVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۱۰۸۵۱h + 1 < this.f۱۰۸۵۳j.f۱۰۸۵۵q.f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f۱۰۸۵۲i = true;
        I i3 = this.f۱۰۸۵۳j.f۱۰۸۵۵q;
        int i4 = this.f۱۰۸۵۱h + 1;
        this.f۱۰۸۵۱h = i4;
        Object objG = i3.g(i4);
        p۰۴۵m2.j.e(objG, "nodes.valueAt(++index)");
        return (u) objG;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f۱۰۸۵۲i) {
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
        I i3 = this.f۱۰۸۵۳j.f۱۰۸۵۵q;
        ((u) i3.g(this.f۱۰۸۵۱h)).f۱۰۸۴۴i = null;
        int i4 = this.f۱۰۸۵۱h;
        Object[] objArr = i3.f۸۵۶۰j;
        Object obj = objArr[i4];
        Object obj2 = p۰۳۱j.m.f۸۵۹۲c;
        if (obj != obj2) {
            objArr[i4] = obj2;
            i3.f۸۵۵۸h = true;
        }
        this.f۱۰۸۵۱h = i4 - 1;
        this.f۱۰۸۵۲i = false;
    }
}
