package M;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f۴۴۴۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f۴۴۴۳k;

    public b(g gVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f۴۴۴۲j = gVar;
        this.f۴۴۴۳k = obj2;
    }

    @Override // M.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f۴۴۴۳k;
    }

    @Override // M.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f۴۴۴۳k;
        this.f۴۴۴۳k = obj;
        e eVar = (e) this.f۴۴۴۲j.f۴۴۵۷i;
        P.d dVar = eVar.f۴۴۵۰k;
        Object obj3 = this.f۴۴۴۰h;
        if (dVar.containsKey(obj3)) {
            boolean z3 = eVar.f۴۴۴۹j;
            if (!z3) {
                dVar.put(obj3, obj);
            } else {
                if (!z3) {
                    throw new NoSuchElementException();
                }
                o oVar = eVar.f۴۴۴۷h[eVar.f۴۴۴۸i];
                Object obj4 = oVar.f۴۴۷۱h[oVar.f۴۴۷۳j];
                dVar.put(obj3, obj);
                eVar.c(obj4 != null ? obj4.hashCode() : 0, dVar.f۶۱۲۰i, obj4, 0);
            }
            eVar.f۴۴۵۳n = dVar.f۶۱۲۲k;
        }
        return obj2;
    }
}
