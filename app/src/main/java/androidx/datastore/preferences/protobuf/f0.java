package androidx.datastore.preferences.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import p۰۳۱j.C۰۵۸۸c;
import p۰۳۱j.C۰۵۹۰e;

/* JADX INFO: loaded from: classes.dex */
public class f0 extends AbstractSet {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۳۴۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f۷۳۵۰i;

    public /* synthetic */ f0(Map map, int i3) {
        this.f۷۳۴۹h = i3;
        this.f۷۳۵۰i = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f۷۳۴۹h) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((Z) this.f۷۳۵۰i).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f۷۳۴۹h) {
            case 0:
                ((Z) this.f۷۳۵۰i).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f۷۳۴۹h) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((Z) this.f۷۳۵۰i).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f۷۳۴۹h) {
            case 0:
                return new e0((Z) this.f۷۳۵۰i);
            default:
                return new C۰۵۸۸c((C۰۵۹۰e) this.f۷۳۵۰i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f۷۳۴۹h) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((Z) this.f۷۳۵۰i).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f۷۳۴۹h) {
            case 0:
                return ((Z) this.f۷۳۵۰i).size();
            default:
                return ((C۰۵۹۰e) this.f۷۳۵۰i).f۸۵۵۷j;
        }
    }
}
