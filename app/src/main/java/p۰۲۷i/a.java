package p۰۲۷i;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f۸۴۸۲l = new HashMap();

    @Override // p۰۲۷i.f
    public final c b(Object obj) {
        return (c) this.f۸۴۸۲l.get(obj);
    }

    @Override // p۰۲۷i.f
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.f۸۴۸۲l.remove(obj);
        return objC;
    }

    public final Object g(Object obj, Object obj2) {
        c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f۸۴۸۷i;
        }
        HashMap map = this.f۸۴۸۲l;
        c cVar = new c(obj, obj2);
        this.f۸۴۹۶k++;
        c cVar2 = this.f۸۴۹۴i;
        if (cVar2 == null) {
            this.f۸۴۹۳h = cVar;
        } else {
            cVar2.f۸۴۸۸j = cVar;
            cVar.f۸۴۸۹k = cVar2;
        }
        this.f۸۴۹۴i = cVar;
        map.put(obj, cVar);
        return null;
    }
}
