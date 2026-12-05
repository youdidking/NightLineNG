package p۰۴۲m;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: m.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۴c extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۰۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۶۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۴c(C۰۶۱۵d r3, Object obj, d dVar) {
        super(1, dVar);
        this.f۹۰۵۹h = r3;
        this.f۹۰۶۰i = obj;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new C۰۶۱۴c(this.f۹۰۵۹h, this.f۹۰۶۰i, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws Throwable {
        C۰۶۱۴c r3 = (C۰۶۱۴c) create((d) obj);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        C۰۶۱۵d r3 = this.f۹۰۵۹h;
        C۰۶۱۵d.b(r3);
        Object objA = C۰۶۱۵d.a(r3, this.f۹۰۶۰i);
        r3.f۹۰۶۵c.f۹۱۴۴i.setValue(objA);
        r3.f۹۰۶۷e.setValue(objA);
        return n.f۶۷۷۲a;
    }
}
