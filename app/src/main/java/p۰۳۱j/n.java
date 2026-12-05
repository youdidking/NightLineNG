package p۰۳۱j;

import V2.d;
import android.graphics.Typeface;
import androidx.room.t;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f۸۵۹۳a = new t(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f۸۵۹۴b = new d(17);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۵۹۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۵۹۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۵۹۷e;

    public final Object a(Object obj) {
        j.f(obj, "key");
        synchronized (this.f۸۵۹۴b) {
            t tVar = this.f۸۵۹۳a;
            tVar.getClass();
            Object obj2 = tVar.f۷۶۰۴a.get(obj);
            if (obj2 != null) {
                this.f۸۵۹۶d++;
                return obj2;
            }
            this.f۸۵۹۷e++;
            return null;
        }
    }

    public final void b(Object obj, Typeface typeface) {
        j.f(obj, "key");
        synchronized (this.f۸۵۹۴b) {
            this.f۸۵۹۵c++;
            t tVar = this.f۸۵۹۳a;
            tVar.getClass();
            if (tVar.f۷۶۰۴a.put(obj, typeface) != null) {
                this.f۸۵۹۵c--;
            }
        }
        while (true) {
            synchronized (this.f۸۵۹۴b) {
                try {
                    if (this.f۸۵۹۵c < 0 || (this.f۸۵۹۳a.f۷۶۰۴a.isEmpty() && this.f۸۵۹۵c != 0)) {
                        break;
                    }
                    if (this.f۸۵۹۵c > 16 && !this.f۸۵۹۳a.f۷۶۰۴a.isEmpty()) {
                        Set setEntrySet = this.f۸۵۹۳a.f۷۶۰۴a.entrySet();
                        j.e(setEntrySet, "map.entries");
                        Set set = setEntrySet;
                        Object next = null;
                        if (set instanceof List) {
                            List list = (List) set;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator it = set.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            t tVar2 = this.f۸۵۹۳a;
                            tVar2.getClass();
                            j.f(key, "key");
                            tVar2.f۷۶۰۴a.remove(key);
                            int i3 = this.f۸۵۹۵c;
                            j.f(value, "value");
                            this.f۸۵۹۵c = i3 - 1;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!".toString());
    }

    public final String toString() {
        String str;
        synchronized (this.f۸۵۹۴b) {
            try {
                int i3 = this.f۸۵۹۶d;
                int i4 = this.f۸۵۹۷e + i3;
                str = "LruCache[maxSize=16,hits=" + this.f۸۵۹۶d + ",misses=" + this.f۸۵۹۷e + ",hitRate=" + (i4 != 0 ? (i3 * 100) / i4 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
