package M;

import Z1.AbstractC۰۴۴۳i;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC۰۴۴۳i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۵۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P.d f۴۴۵۵i;

    public /* synthetic */ f(int i3, P.d dVar) {
        this.f۴۴۵۴h = i3;
        this.f۴۴۵۵i = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f۴۴۵۴h) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // Z1.AbstractC۰۴۴۳i
    public final int b() {
        switch (this.f۴۴۵۴h) {
            case 0:
                P.d dVar = this.f۴۴۵۵i;
                dVar.getClass();
                return dVar.f۶۱۲۳l;
            default:
                P.d dVar2 = this.f۴۴۵۵i;
                dVar2.getClass();
                return dVar2.f۶۱۲۳l;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f۴۴۵۴h) {
            case 0:
                this.f۴۴۵۵i.clear();
                break;
            default:
                this.f۴۴۵۵i.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f۴۴۵۴h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                P.d dVar = this.f۴۴۵۵i;
                Object obj2 = dVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && dVar.containsKey(entry.getKey());
            default:
                return this.f۴۴۵۵i.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f۴۴۵۴h) {
            case 0:
                return new g(this.f۴۴۵۵i);
            default:
                o[] oVarArr = new o[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    oVarArr[i3] = new p(1);
                }
                return new h(this.f۴۴۵۵i, oVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f۴۴۵۴h) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.f۴۴۵۵i.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                P.d dVar = this.f۴۴۵۵i;
                if (!dVar.containsKey(obj)) {
                    return false;
                }
                dVar.remove(obj);
                return true;
        }
    }
}
