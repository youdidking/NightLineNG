package p۰۷۱u2;

import X.k;
import Y1.g;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;
import p۰۴۹n2.a;
import p۰۶۰r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۶۰۳h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۱۶۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۶۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f۱۱۶۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۱۱۶۰۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۶۰۸m;

    public b(c cVar) {
        this.f۱۱۶۰۸m = cVar;
        int iS = k.s(cVar.f۱۱۶۱۰b, 0, cVar.f۱۱۶۰۹a.length());
        this.f۱۱۶۰۴i = iS;
        this.f۱۱۶۰۵j = iS;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void a() {
        g gVar;
        d dVar;
        int i3 = this.f۱۱۶۰۵j;
        if (i3 < 0) {
            this.f۱۱۶۰۳h = 0;
            this.f۱۱۶۰۶k = null;
            return;
        }
        c cVar = this.f۱۱۶۰۸m;
        int i4 = cVar.f۱۱۶۱۱c;
        if (i4 > 0) {
            int i5 = this.f۱۱۶۰۷l + 1;
            this.f۱۱۶۰۷l = i5;
            if (i5 >= i4) {
                dVar = new d(this.f۱۱۶۰۴i, g.C(cVar.f۱۱۶۰۹a), 1);
                this.f۱۱۶۰۶k = dVar;
                this.f۱۱۶۰۵j = -1;
            } else if (i3 > cVar.f۱۱۶۰۹a.length() && (gVar = (g) cVar.f۱۱۶۱۲d.invoke(cVar.f۱۱۶۰۹a, Integer.valueOf(this.f۱۱۶۰۵j))) != null) {
                int iIntValue = ((Number) gVar.f۶۷۶۱h).intValue();
                int iIntValue2 = ((Number) gVar.f۶۷۶۲i).intValue();
                this.f۱۱۶۰۶k = k.P(this.f۱۱۶۰۴i, iIntValue);
                int i6 = iIntValue + iIntValue2;
                this.f۱۱۶۰۴i = i6;
                this.f۱۱۶۰۵j = i6 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                dVar = new d(this.f۱۱۶۰۴i, g.C(cVar.f۱۱۶۰۹a), 1);
                this.f۱۱۶۰۶k = dVar;
                this.f۱۱۶۰۵j = -1;
            }
        } else {
            if (i3 > cVar.f۱۱۶۰۹a.length()) {
                dVar = new d(this.f۱۱۶۰۴i, g.C(cVar.f۱۱۶۰۹a), 1);
            } else {
                int iIntValue3 = ((Number) gVar.f۶۷۶۱h).intValue();
                int iIntValue4 = ((Number) gVar.f۶۷۶۲i).intValue();
                this.f۱۱۶۰۶k = k.P(this.f۱۱۶۰۴i, iIntValue3);
                int i7 = iIntValue3 + iIntValue4;
                this.f۱۱۶۰۴i = i7;
                this.f۱۱۶۰۵j = i7 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f۱۱۶۰۶k = dVar;
            this.f۱۱۶۰۵j = -1;
        }
        this.f۱۱۶۰۳h = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f۱۱۶۰۳h == -1) {
            a();
        }
        return this.f۱۱۶۰۳h == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f۱۱۶۰۳h == -1) {
            a();
        }
        if (this.f۱۱۶۰۳h == 0) {
            throw new NoSuchElementException();
        }
        d dVar = this.f۱۱۶۰۶k;
        j.d(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f۱۱۶۰۶k = null;
        this.f۱۱۶۰۳h = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
