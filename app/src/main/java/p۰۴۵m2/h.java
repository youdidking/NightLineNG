package p۰۴۵m2;

import A.k;
import Y1.c;
import p۰۶۳s2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends b implements g, a, c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۹۳۰۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۹۳۰۳o;

    public h(int i3, int i4, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f۹۳۰۲n = i3;
        this.f۹۳۰۳o = 0;
    }

    @Override // p۰۴۵m2.b
    public final a a() {
        v.f۹۳۱۳a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f۹۲۹۵k.equals(hVar.f۹۲۹۵k) && this.f۹۲۹۶l.equals(hVar.f۹۲۹۶l) && this.f۹۳۰۳o == hVar.f۹۳۰۳o && this.f۹۳۰۲n == hVar.f۹۳۰۲n && j.a(this.f۹۲۹۳i, hVar.f۹۲۹۳i) && j.a(b(), hVar.b());
        }
        if (!(obj instanceof h)) {
            return false;
        }
        a aVar = this.f۹۲۹۲h;
        if (aVar == null) {
            a();
            this.f۹۲۹۲h = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // p۰۴۵m2.g
    public final int getArity() {
        return this.f۹۳۰۲n;
    }

    public final int hashCode() {
        return this.f۹۲۹۶l.hashCode() + k.b(b() == null ? 0 : b().hashCode() * 31, 31, this.f۹۲۹۵k);
    }

    public final String toString() {
        a aVar = this.f۹۲۹۲h;
        if (aVar == null) {
            a();
            this.f۹۲۹۲h = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f۹۲۹۵k;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : k.g("function ", str, " (Kotlin reflection is not available)");
    }

    public h(int i3, Class cls, String str, String str2, int i4) {
        this(i3, i4, cls, a.f۹۲۹۱h, str, str2);
    }
}
