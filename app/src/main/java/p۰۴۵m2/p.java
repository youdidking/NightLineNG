package p۰۴۵m2;

import A.k;
import p۰۶۳s2.a;
import p۰۶۳s2.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends b implements e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f۹۳۰۷n;

    public p(Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f۹۳۰۷n = false;
    }

    public final a c() {
        if (this.f۹۳۰۷n) {
            return this;
        }
        a aVar = this.f۹۲۹۲h;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a();
        this.f۹۲۹۲h = aVarA;
        return aVarA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return b().equals(pVar.b()) && this.f۹۲۹۵k.equals(pVar.f۹۲۹۵k) && this.f۹۲۹۶l.equals(pVar.f۹۲۹۶l) && j.a(this.f۹۲۹۳i, pVar.f۹۲۹۳i);
        }
        if (obj instanceof e) {
            return obj.equals(c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f۹۲۹۶l.hashCode() + k.b(b().hashCode() * 31, 31, this.f۹۲۹۵k);
    }

    public final String toString() {
        a aVarC = c();
        return aVarC != this ? aVarC.toString() : k.k(new StringBuilder("property "), this.f۹۲۹۵k, " (Kotlin reflection is not available)");
    }
}
