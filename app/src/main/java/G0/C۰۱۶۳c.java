package G0;

/* JADX INFO: renamed from: G0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۳c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۴۰۶a;

    public C۰۱۶۳c(int i3) {
        this.f۲۴۰۶a = i3;
    }

    @Override // G0.E
    public final z a(z zVar) {
        int i3 = this.f۲۴۰۶a;
        return (i3 == 0 || i3 == Integer.MAX_VALUE) ? zVar : new z(X.k.s(zVar.f۲۴۷۰h + i3, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C۰۱۶۳c) && this.f۲۴۰۶a == ((C۰۱۶۳c) obj).f۲۴۰۶a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۴۰۶a);
    }

    public final String toString() {
        return A.k.j(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f۲۴۰۶a, ')');
    }
}
