package S2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f۶۴۱۶g;

    public h(i iVar, boolean z3, ArrayList arrayList, L2.a aVar, H2.a aVar2) {
        super(iVar, aVar, null);
        this.f۶۴۱۶g = arrayList;
        this.f۶۴۰۷f = z3;
    }

    @Override // S2.d
    public final e a() {
        return e.f۶۴۰۹i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (d dVar : this.f۶۴۱۶g) {
            if (dVar instanceof b) {
                sb.append(System.identityHashCode(dVar));
            } else {
                sb.append(dVar.toString());
            }
            sb.append(",");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return "<" + h.class.getName() + " (tag=" + this.f۶۴۰۲a + ", value=[" + ((Object) sb) + "])>";
    }
}
