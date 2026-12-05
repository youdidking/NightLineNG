package p۰۵۸r;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import N0.b;
import N0.k;
import W0.c;
import p۰۰۵b1.T;

/* JADX INFO: renamed from: r.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۳c implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۲۱۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۱۰۲۱۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۲۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۲۲۰d;

    public C۰۷۴۳c(int i3, String str) {
        this.f۱۰۲۱۷a = i3;
        this.f۱۰۲۱۸b = str;
        c cVar = c.f۶۶۲۳e;
        X x3 = X.f۲۷۲۶m;
        this.f۱۰۲۱۹c = C۰۱۸۱d.O(cVar, x3);
        this.f۱۰۲۲۰d = C۰۱۸۱d.O(Boolean.TRUE, x3);
    }

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        return e().f۶۶۲۵b;
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        return e().f۶۶۲۴a;
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        return e().f۶۶۲۶c;
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        return e().f۶۶۲۷d;
    }

    public final c e() {
        return (c) this.f۱۰۲۱۹c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C۰۷۴۳c) {
            return this.f۱۰۲۱۷a == ((C۰۷۴۳c) obj).f۱۰۲۱۷a;
        }
        return false;
    }

    public final void f(T t3, int i3) {
        int i4 = this.f۱۰۲۱۷a;
        if (i3 == 0 || (i3 & i4) != 0) {
            this.f۱۰۲۱۹c.setValue(t3.f۷۸۳۲a.f(i4));
            this.f۱۰۲۲۰d.setValue(Boolean.valueOf(t3.f۷۸۳۲a.o(i4)));
        }
    }

    public final int hashCode() {
        return this.f۱۰۲۱۷a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f۱۰۲۱۸b);
        sb.append('(');
        sb.append(e().f۶۶۲۴a);
        sb.append(", ");
        sb.append(e().f۶۶۲۵b);
        sb.append(", ");
        sb.append(e().f۶۶۲۶c);
        sb.append(", ");
        return A.k.j(sb, e().f۶۶۲۷d, ')');
    }
}
