package p۰۹۰z2;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: z2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۳۳w extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ int f۱۲۶۰۶h;

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۹۳۳w r3 = new C۰۹۳۳w(2, dVar);
        r3.f۱۲۶۰۶h = ((Number) obj).intValue();
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۹۳۳w) create(Integer.valueOf(((Number) obj).intValue()), (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        return Boolean.valueOf(this.f۱۲۶۰۶h > 0);
    }
}
