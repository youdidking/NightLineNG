package p۰۴۲m;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ float f۸۹۴۵h;

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        F f3 = new F(2, dVar);
        f3.f۸۹۴۵h = ((Number) obj).floatValue();
        return f3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        return Boolean.valueOf(this.f۸۹۴۵h > 0.0f);
    }
}
