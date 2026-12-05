package p۰۳۱j;

import androidx.datastore.preferences.protobuf.f0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: j.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۹۰e extends H implements Map {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f0 f۸۵۷۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C۰۵۸۷b f۸۵۷۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C۰۵۸۹d f۸۵۷۷m;

    @Override // java.util.Map
    public final Set entrySet() {
        f0 f0Var = this.f۸۵۷۵k;
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(this, 1);
        this.f۸۵۷۵k = f0Var2;
        return f0Var2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i3 = this.f۸۵۵۷j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i3 != this.f۸۵۵۷j;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C۰۵۸۷b r3 = this.f۸۵۷۶l;
        if (r3 != null) {
            return r3;
        }
        C۰۵۸۷b r4 = new C۰۵۸۷b(this);
        this.f۸۵۷۶l = r4;
        return r4;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f۸۵۵۷j;
        int i3 = this.f۸۵۵۷j;
        int[] iArr = this.f۸۵۵۵h;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۵۵h = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f۸۵۵۶i, size * 2);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۵۶i = objArrCopyOf;
        }
        if (this.f۸۵۵۷j != i3) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C۰۵۸۹d r3 = this.f۸۵۷۷m;
        if (r3 != null) {
            return r3;
        }
        C۰۵۸۹d r4 = new C۰۵۸۹d(this);
        this.f۸۵۷۷m = r4;
        return r4;
    }
}
