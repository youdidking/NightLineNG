package S2;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f۶۴۰۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۶۴۰۱h;

    public c(i iVar, boolean z3, List list, L2.a aVar, H2.a aVar2) {
        super(iVar, aVar, null);
        this.f۶۴۰۱h = false;
        if (list == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        this.f۶۴۰۰g = list;
        this.f۶۴۰۷f = z3;
    }

    @Override // S2.d
    public final e a() {
        return e.f۶۴۱۰j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (f fVar : this.f۶۴۰۰g) {
            sb.append("{ key=");
            sb.append(fVar.f۶۴۱۳a);
            sb.append("; value=");
            d dVar = fVar.f۶۴۱۴b;
            if (dVar instanceof b) {
                sb.append(System.identityHashCode(dVar));
            } else {
                sb.append(fVar);
            }
            sb.append(" }");
        }
        return "<" + c.class.getName() + " (tag=" + this.f۶۴۰۲a + ", values=" + sb.toString() + ")>";
    }
}
