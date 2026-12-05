package F;

import E.AbstractC۰۰۶۲a0;
import java.util.List;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: F.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۸v implements Q0.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۲۰۵۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N0.b f۲۰۵۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۲۰۵۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۱l2.e f۲۰۵۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۳۸a f۲۰۵۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۳۸a f۲۰۵۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final W f۲۰۶۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final W f۲۰۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۳۹b f۲۰۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۳۹b f۲۰۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۳۹b f۲۰۶۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final X f۲۰۶۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final X f۲۰۶۶m;

    public C۰۱۵۸v(long j3, N0.b bVar, A2.y yVar) {
        int iL = bVar.l(AbstractC۰۰۶۲a0.f۱۲۴۴a);
        this.f۲۰۵۴a = j3;
        this.f۲۰۵۵b = bVar;
        this.f۲۰۵۶c = iL;
        this.f۲۰۵۷d = yVar;
        int iL2 = bVar.l(Float.intBitsToFloat((int) (j3 >> 32)));
        T.g gVar = T.b.f۶۴۵۳t;
        this.f۲۰۵۸e = new C۰۱۳۸a(gVar, gVar, iL2);
        T.g gVar2 = T.b.f۶۴۵۵v;
        this.f۲۰۵۹f = new C۰۱۳۸a(gVar2, gVar2, iL2);
        this.f۲۰۶۰g = new W(T.a.f۶۴۳۸c);
        this.f۲۰۶۱h = new W(T.a.f۶۴۳۹d);
        int iL3 = bVar.l(Float.intBitsToFloat((int) (j3 & 4294967295L)));
        T.h hVar = T.b.f۶۴۵۰q;
        T.h hVar2 = T.b.f۶۴۵۲s;
        this.f۲۰۶۲i = new C۰۱۳۹b(hVar, hVar2, iL3);
        this.f۲۰۶۳j = new C۰۱۳۹b(hVar2, hVar, iL3);
        this.f۲۰۶۴k = new C۰۱۳۹b(T.b.f۶۴۵۱r, hVar, iL3);
        this.f۲۰۶۵l = new X(hVar, iL);
        this.f۲۰۶۶m = new X(hVar2, iL);
    }

    @Override // Q0.z
    public final long a(N0.i iVar, long j3, N0.k kVar, long j4) {
        int iA;
        int i3;
        int i4 = iVar.f۴۶۰۴c;
        int i5 = iVar.f۴۶۰۲a;
        int iA2 = iVar.a() / 2;
        int i6 = iVar.f۴۶۰۳b;
        int i7 = (int) (j3 >> 32);
        List listS = Z1.o.S(this.f۲۰۵۸e, this.f۲۰۵۹f, ((int) (p۰۵۳o2.a.j(((i4 - i5) / 2) + i5, iA2 + i6) >> 32)) < i7 / 2 ? this.f۲۰۶۰g : this.f۲۰۶۱h);
        int size = listS.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                iA = 0;
                break;
            }
            int i9 = (int) (j4 >> 32);
            int i10 = size;
            int i11 = i8;
            List list = listS;
            int i12 = i7;
            iA = ((E) listS.get(i8)).a(iVar, j3, i9, kVar);
            if (i11 == Z1.o.R(list) || (iA >= 0 && i9 + iA <= i12)) {
                break;
            }
            i8 = i11 + 1;
            size = i10;
            i7 = i12;
            listS = list;
        }
        int i13 = (int) (j3 & 4294967295L);
        int i14 = 0;
        List listS2 = Z1.o.S(this.f۲۰۶۲i, this.f۲۰۶۳j, this.f۲۰۶۴k, ((int) (p۰۵۳o2.a.j(((iVar.f۴۶۰۴c - i5) / 2) + i5, (iVar.a() / 2) + i6) & 4294967295L)) < i13 / 2 ? this.f۲۰۶۵l : this.f۲۰۶۶m);
        int size2 = listS2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            int i16 = (int) (j4 & 4294967295L);
            int iA3 = ((F) listS2.get(i15)).a(iVar, j3, i16);
            if (i15 == Z1.o.R(listS2) || (iA3 >= (i3 = this.f۲۰۵۶c) && i16 + iA3 <= i13 - i3)) {
                i14 = iA3;
                break;
            }
        }
        long j5 = p۰۵۳o2.a.j(iA, i14);
        int i17 = (int) (j5 >> 32);
        int i18 = (int) (j5 & 4294967295L);
        this.f۲۰۵۷d.invoke(iVar, new N0.i(i17, i18, ((int) (j4 >> 32)) + i17, ((int) (j4 & 4294967295L)) + i18));
        return j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۵۸v)) {
            return false;
        }
        C۰۱۵۸v r8 = (C۰۱۵۸v) obj;
        return this.f۲۰۵۴a == r8.f۲۰۵۴a && p۰۴۵m2.j.a(this.f۲۰۵۵b, r8.f۲۰۵۵b) && this.f۲۰۵۶c == r8.f۲۰۵۶c && p۰۴۵m2.j.a(this.f۲۰۵۷d, r8.f۲۰۵۷d);
    }

    public final int hashCode() {
        return this.f۲۰۵۷d.hashCode() + AbstractC۰۶۲۱j.a(this.f۲۰۵۶c, (this.f۲۰۵۵b.hashCode() + (Long.hashCode(this.f۲۰۵۴a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) N0.f.a(this.f۲۰۵۴a)) + ", density=" + this.f۲۰۵۵b + ", verticalMargin=" + this.f۲۰۵۶c + ", onPositionCalculated=" + this.f۲۰۵۷d + ')';
    }
}
