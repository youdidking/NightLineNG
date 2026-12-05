package p۰۴۷n0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f۹۵۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۹۵۴۵b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f۹۵۴۴a == aVar.f۹۵۴۴a && Float.compare(this.f۹۵۴۵b, aVar.f۹۵۴۵b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۹۵۴۵b) + (Long.hashCode(this.f۹۵۴۴a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f۹۵۴۴a);
        sb.append(", dataPoint=");
        return k.i(sb, this.f۹۵۴۵b, ')');
    }
}
