package P;

import H.AbstractC۰۲۰۹r0;
import H.InterfaceC۰۲۰۶p0;
import H.b1;
import M.n;

/* JADX INFO: loaded from: classes.dex */
public final class e extends M.c implements InterfaceC۰۲۰۶p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f۶۱۲۵k = new e(n.f۴۴۶۶e, 0);

    @Override // M.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC۰۲۰۹r0) {
            return super.containsKey((AbstractC۰۲۰۹r0) obj);
        }
        return false;
    }

    @Override // Z1.AbstractC۰۴۴۱g, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof b1) {
            return super.containsValue((b1) obj);
        }
        return false;
    }

    @Override // M.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC۰۲۰۹r0) {
            return (b1) super.get((AbstractC۰۲۰۹r0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC۰۲۰۹r0) ? obj2 : (b1) super.getOrDefault((AbstractC۰۲۰۹r0) obj, (b1) obj2);
    }
}
