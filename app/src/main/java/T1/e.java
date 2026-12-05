package T1;

import E1.j;
import F2.n;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f۶۴۹۶d = new n(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f۶۴۹۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f۶۴۹۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۶۴۹۹c;

    public e(Map map, Q q3, j jVar) {
        this.f۶۴۹۷a = map;
        this.f۶۴۹۸b = q3;
        this.f۶۴۹۹c = new c(0, jVar);
    }

    @Override // androidx.lifecycle.Q
    public final O a(Class cls) {
        if (!this.f۶۴۹۷a.containsKey(cls)) {
            return this.f۶۴۹۸b.a(cls);
        }
        this.f۶۴۹۹c.getClass();
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, p1.c cVar) {
        return this.f۶۴۹۷a.containsKey(cls) ? this.f۶۴۹۹c.b(cls, cVar) : this.f۶۴۹۸b.b(cls, cVar);
    }
}
