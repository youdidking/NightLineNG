package p۰۲۷i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۸۴۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۸۴۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۸۴۸۵j;

    public b(c cVar, c cVar2, int i3) {
        this.f۸۴۸۵j = i3;
        this.f۸۴۸۳h = cVar2;
        this.f۸۴۸۴i = cVar;
    }

    @Override // p۰۲۷i.e
    public final void a(c cVar) {
        c cVarC = null;
        if (this.f۸۴۸۳h == cVar && cVar == this.f۸۴۸۴i) {
            this.f۸۴۸۴i = null;
            this.f۸۴۸۳h = null;
        }
        c cVar2 = this.f۸۴۸۳h;
        if (cVar2 == cVar) {
            this.f۸۴۸۳h = b(cVar2);
        }
        c cVar3 = this.f۸۴۸۴i;
        if (cVar3 == cVar) {
            c cVar4 = this.f۸۴۸۳h;
            if (cVar3 != cVar4 && cVar4 != null) {
                cVarC = c(cVar3);
            }
            this.f۸۴۸۴i = cVarC;
        }
    }

    public final c b(c cVar) {
        switch (this.f۸۴۸۵j) {
            case 0:
                return cVar.f۸۴۸۹k;
            default:
                return cVar.f۸۴۸۸j;
        }
    }

    public final c c(c cVar) {
        switch (this.f۸۴۸۵j) {
            case 0:
                return cVar.f۸۴۸۸j;
            default:
                return cVar.f۸۴۸۹k;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۸۴۸۴i != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f۸۴۸۴i;
        c cVar2 = this.f۸۴۸۳h;
        this.f۸۴۸۴i = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
        return cVar;
    }
}
