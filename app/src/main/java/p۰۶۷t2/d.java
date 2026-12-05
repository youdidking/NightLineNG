package p۰۶۷t2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Iterator f۱۱۵۱۸i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۱۱۵۲۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f۱۱۵۲۱l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۵۱۷h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۵۱۹j = -1;

    public d(e eVar) {
        this.f۱۱۵۲۱l = eVar;
        this.f۱۱۵۱۸i = eVar.f۱۱۵۲۳b.iterator();
    }

    public void a() {
        int i3;
        Object next;
        boolean zBooleanValue;
        do {
            Iterator it = this.f۱۱۵۱۸i;
            if (it.hasNext()) {
                next = it.next();
                e eVar = (e) this.f۱۱۵۲۱l;
                zBooleanValue = ((Boolean) eVar.f۱۱۵۲۴c.i(next)).booleanValue();
                eVar.getClass();
            } else {
                i3 = 0;
            }
            this.f۱۱۵۱۹j = i3;
        } while (zBooleanValue);
        this.f۱۱۵۲۰k = next;
        i3 = 1;
        this.f۱۱۵۱۹j = i3;
    }

    public void b() {
        Iterator it = this.f۱۱۵۱۸i;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((e) this.f۱۱۵۲۱l).f۱۱۵۲۴c.i(next)).booleanValue()) {
                this.f۱۱۵۱۹j = 1;
                this.f۱۱۵۲۰k = next;
                return;
            }
        }
        this.f۱۱۵۱۹j = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۱۱۵۱۷h) {
            case 0:
                if (this.f۱۱۵۱۹j == -1) {
                    a();
                }
                return this.f۱۱۵۱۹j == 1;
            default:
                if (this.f۱۱۵۱۹j == -1) {
                    b();
                }
                return this.f۱۱۵۱۹j == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۱۱۵۱۷h) {
            case 0:
                if (this.f۱۱۵۱۹j == -1) {
                    a();
                }
                if (this.f۱۱۵۱۹j == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f۱۱۵۲۰k;
                this.f۱۱۵۲۰k = null;
                this.f۱۱۵۱۹j = -1;
                return obj;
            default:
                if (this.f۱۱۵۱۹j == -1) {
                    b();
                }
                if (this.f۱۱۵۱۹j == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f۱۱۵۲۰k;
                this.f۱۱۵۲۰k = null;
                this.f۱۱۵۱۹j = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۱۱۵۱۷h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(e eVar, byte b3) {
        this.f۱۱۵۲۱l = eVar;
        this.f۱۱۵۱۸i = eVar.f۱۱۵۲۳b.iterator();
    }
}
