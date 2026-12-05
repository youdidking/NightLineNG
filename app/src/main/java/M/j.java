package M;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Z1.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f۴۴۶۱i;

    public /* synthetic */ j(c cVar, int i3) {
        this.f۴۴۶۰h = i3;
        this.f۴۴۶۱i = cVar;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        switch (this.f۴۴۶۰h) {
            case 0:
                c cVar = this.f۴۴۶۱i;
                cVar.getClass();
                return cVar.f۴۴۴۶i;
            default:
                c cVar2 = this.f۴۴۶۱i;
                cVar2.getClass();
                return cVar2.f۴۴۴۶i;
        }
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f۴۴۶۰h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                c cVar = this.f۴۴۶۱i;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f۴۴۶۱i.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f۴۴۶۰h) {
            case 0:
                n nVar = this.f۴۴۶۱i.f۴۴۴۵h;
                o[] oVarArr = new o[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    oVarArr[i3] = new p(0);
                }
                return new k(nVar, oVarArr);
            default:
                n nVar2 = this.f۴۴۶۱i.f۴۴۴۵h;
                o[] oVarArr2 = new o[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    oVarArr2[i4] = new p(1);
                }
                return new k(nVar2, oVarArr2);
        }
    }
}
