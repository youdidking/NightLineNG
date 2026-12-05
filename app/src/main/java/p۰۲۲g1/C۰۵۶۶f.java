package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: g1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۶۶f extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۹۸h;

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new C۰۵۶۶f(1, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws Throwable {
        C۰۵۶۶f r3 = (C۰۵۶۶f) create((d) obj);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۹۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۸۳۹۸h = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(obj);
        return n.f۶۷۷۲a;
    }
}
