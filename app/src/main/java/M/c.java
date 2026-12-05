package M;

import Z1.AbstractC۰۴۴۱g;

/* JADX INFO: loaded from: classes.dex */
public class c extends AbstractC۰۴۴۱g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f۴۴۴۴j = new c(n.f۴۴۶۶e, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f۴۴۴۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۴۴۶i;

    public c(n nVar, int i3) {
        this.f۴۴۴۵h = nVar;
        this.f۴۴۴۶i = i3;
    }

    public final c a(Object obj, N.a aVar) {
        m mVarU = this.f۴۴۴۵h.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return mVarU == null ? this : new c((n) mVarU.f۴۴۶۵c, this.f۴۴۴۶i + mVarU.f۴۴۶۴b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f۴۴۴۵h.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f۴۴۴۵h.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
