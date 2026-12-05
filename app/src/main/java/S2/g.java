package S2;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۶۴۱۵g;

    public g(i iVar, boolean z3, String str, L2.a aVar, L2.a aVar2, H2.b bVar) {
        super(iVar, aVar, aVar2);
        if (str == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        this.f۶۴۱۵g = str;
        if (bVar == null) {
            throw new NullPointerException("Scalar style must be provided.");
        }
        this.f۶۴۰۷f = z3;
    }

    @Override // S2.d
    public final e a() {
        return e.f۶۴۰۸h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(g.class.getName());
        sb.append(" (tag=");
        sb.append(this.f۶۴۰۲a);
        sb.append(", value=");
        return k.k(sb, this.f۶۴۱۵g, ")>");
    }
}
