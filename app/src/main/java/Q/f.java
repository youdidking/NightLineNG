package Q;

import E.C0;
import H.Z0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۶۱۴۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۶۱۴۹b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f۶۱۵۰c;

    public f(h hVar, Object obj) {
        this.f۶۱۴۸a = obj;
        Map map = (Map) hVar.f۶۱۵۶a.get(obj);
        C0 c3 = new C0(10, hVar);
        Z0 z3 = l.f۶۱۶۵a;
        this.f۶۱۵۰c = new k(map, c3);
    }
}
