package p۰۲۷i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۸۴۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۸۴۹۱i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f۸۴۹۲j;

    public d(f fVar) {
        this.f۸۴۹۲j = fVar;
    }

    @Override // p۰۲۷i.e
    public final void a(c cVar) {
        c cVar2 = this.f۸۴۹۰h;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f۸۴۸۹k;
            this.f۸۴۹۰h = cVar3;
            this.f۸۴۹۱i = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f۸۴۹۱i) {
            return this.f۸۴۹۲j.f۸۴۹۳h != null;
        }
        c cVar = this.f۸۴۹۰h;
        return (cVar == null || cVar.f۸۴۸۸j == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        if (this.f۸۴۹۱i) {
            this.f۸۴۹۱i = false;
            cVar = this.f۸۴۹۲j.f۸۴۹۳h;
        } else {
            c cVar2 = this.f۸۴۹۰h;
            cVar = cVar2 != null ? cVar2.f۸۴۸۸j : null;
        }
        this.f۸۴۹۰h = cVar;
        return this.f۸۴۹۰h;
    }
}
