package p۰۰۲a2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e implements Iterator, a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۶۹۹۸l;

    public c(f fVar, int i3) {
        this.f۶۹۹۸l = i3;
        j.f(fVar, "map");
        this.f۷۰۰۴k = fVar;
        this.f۷۰۰۲i = -1;
        this.f۷۰۰۳j = fVar.f۷۰۱۳o;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۶۹۹۸l) {
            case 0:
                b();
                int i3 = this.f۷۰۰۱h;
                f fVar = (f) this.f۷۰۰۴k;
                if (i3 >= fVar.f۷۰۱۱m) {
                    throw new NoSuchElementException();
                }
                this.f۷۰۰۱h = i3 + 1;
                this.f۷۰۰۲i = i3;
                d dVar = new d(fVar, i3);
                e();
                return dVar;
            case 1:
                b();
                int i4 = this.f۷۰۰۱h;
                f fVar2 = (f) this.f۷۰۰۴k;
                if (i4 >= fVar2.f۷۰۱۱m) {
                    throw new NoSuchElementException();
                }
                this.f۷۰۰۱h = i4 + 1;
                this.f۷۰۰۲i = i4;
                Object obj = fVar2.f۷۰۰۶h[i4];
                e();
                return obj;
            default:
                b();
                int i5 = this.f۷۰۰۱h;
                f fVar3 = (f) this.f۷۰۰۴k;
                if (i5 >= fVar3.f۷۰۱۱m) {
                    throw new NoSuchElementException();
                }
                this.f۷۰۰۱h = i5 + 1;
                this.f۷۰۰۲i = i5;
                Object[] objArr = fVar3.f۷۰۰۷i;
                j.c(objArr);
                Object obj2 = objArr[this.f۷۰۰۲i];
                e();
                return obj2;
        }
    }
}
