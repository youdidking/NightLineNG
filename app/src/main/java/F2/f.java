package F2;

import Z1.D;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۲۱۰۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۲۱۱۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f۲۱۱۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f۲۱۱۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f۲۱۱۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f۲۱۱۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f۲۱۱۵g;

    public f(boolean z3, boolean z4, Long l3, Long l4, Long l5, Long l6) {
        Z1.x xVar = Z1.x.f۶۸۷۸h;
        this.f۲۱۰۹a = z3;
        this.f۲۱۱۰b = z4;
        this.f۲۱۱۱c = l3;
        this.f۲۱۱۲d = l4;
        this.f۲۱۱۳e = l5;
        this.f۲۱۱۴f = l6;
        this.f۲۱۱۵g = D.V(xVar);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f۲۱۰۹a) {
            arrayList.add("isRegularFile");
        }
        if (this.f۲۱۱۰b) {
            arrayList.add("isDirectory");
        }
        Long l3 = this.f۲۱۱۱c;
        if (l3 != null) {
            arrayList.add("byteCount=" + l3);
        }
        Long l4 = this.f۲۱۱۲d;
        if (l4 != null) {
            arrayList.add("createdAt=" + l4);
        }
        Long l5 = this.f۲۱۱۳e;
        if (l5 != null) {
            arrayList.add("lastModifiedAt=" + l5);
        }
        Long l6 = this.f۲۱۱۴f;
        if (l6 != null) {
            arrayList.add("lastAccessedAt=" + l6);
        }
        Map map = this.f۲۱۱۵g;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return Z1.n.k0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }
}
