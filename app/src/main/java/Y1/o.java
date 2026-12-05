package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements d, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۱l2.a f۶۷۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۶۷۷۴i;

    @Override // Y1.d
    public final Object getValue() {
        if (this.f۶۷۷۴i == m.f۶۷۷۱a) {
            p۰۴۱l2.a aVar = this.f۶۷۷۳h;
            p۰۴۵m2.j.c(aVar);
            this.f۶۷۷۴i = aVar.invoke();
            this.f۶۷۷۳h = null;
        }
        return this.f۶۷۷۴i;
    }

    public final String toString() {
        return this.f۶۷۷۴i != m.f۶۷۷۱a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
