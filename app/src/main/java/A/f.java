package A;

import B0.C۰۰۳۴f;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۴۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۰۳۴f f۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۴۸c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f۴۹d = null;

    public f(C۰۰۳۴f r3, C۰۰۳۴f r4) {
        this.f۴۶a = r3;
        this.f۴۷b = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return p۰۴۵m2.j.a(this.f۴۶a, fVar.f۴۶a) && p۰۴۵m2.j.a(this.f۴۷b, fVar.f۴۷b) && this.f۴۸c == fVar.f۴۸c && p۰۴۵m2.j.a(this.f۴۹d, fVar.f۴۹d);
    }

    public final int hashCode() {
        int iC = H.c((this.f۴۷b.hashCode() + (this.f۴۶a.hashCode() * 31)) * 31, 31, this.f۴۸c);
        d dVar = this.f۴۹d;
        return iC + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f۴۶a) + ", substitution=" + ((Object) this.f۴۷b) + ", isShowingSubstitution=" + this.f۴۸c + ", layoutCache=" + this.f۴۹d + ')';
    }
}
