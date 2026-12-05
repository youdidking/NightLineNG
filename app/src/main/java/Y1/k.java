package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۱l2.a f۶۷۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Object f۶۷۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۶۷۶۷j;

    public k(p۰۴۱l2.a aVar) {
        p۰۴۵m2.j.f(aVar, "initializer");
        this.f۶۷۶۵h = aVar;
        this.f۶۷۶۶i = m.f۶۷۷۱a;
        this.f۶۷۶۷j = this;
    }

    @Override // Y1.d
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f۶۷۶۶i;
        m mVar = m.f۶۷۷۱a;
        if (obj != mVar) {
            return obj;
        }
        synchronized (this.f۶۷۶۷j) {
            objInvoke = this.f۶۷۶۶i;
            if (objInvoke == mVar) {
                p۰۴۱l2.a aVar = this.f۶۷۶۵h;
                p۰۴۵m2.j.c(aVar);
                objInvoke = aVar.invoke();
                this.f۶۷۶۶i = objInvoke;
                this.f۶۷۶۵h = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f۶۷۶۶i != m.f۶۷۷۱a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
