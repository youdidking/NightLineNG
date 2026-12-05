package F;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f۱۹۰۳a;

    public B(Map map) {
        this.f۱۹۰۳a = map;
    }

    public final Object a(float f3) {
        Object next;
        Iterator it = this.f۱۹۰۳a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(f3 - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    Object next2 = it.next();
                    float fAbs2 = Math.abs(f3 - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public final Object b(float f3, boolean z3) {
        Object next;
        Iterator it = this.f۱۹۰۳a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f4 = z3 ? fFloatValue - f3 : f3 - fFloatValue;
                if (f4 < 0.0f) {
                    f4 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = it.next();
                    float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f5 = z3 ? fFloatValue2 - f3 : f3 - fFloatValue2;
                    if (f5 < 0.0f) {
                        f5 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f4, f5) > 0) {
                        next = next2;
                        f4 = f5;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public final float c() {
        Float fValueOf;
        Collection collectionValues = this.f۱۹۰۳a.values();
        p۰۴۵m2.j.f(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return Float.NaN;
    }

    public final float d(Object obj) {
        Float f3 = (Float) this.f۱۹۰۳a.get(obj);
        if (f3 != null) {
            return f3.floatValue();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        return p۰۴۵m2.j.a(this.f۱۹۰۳a, ((B) obj).f۱۹۰۳a);
    }

    public final int hashCode() {
        return this.f۱۹۰۳a.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f۱۹۰۳a + ')';
    }
}
