package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: p.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۰m0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۹۹۰۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۹۰m0(long j3, d dVar) {
        super(2, dVar);
        this.f۹۹۰۸i = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۹۰m0 r3 = new C۰۶۹۰m0(this.f۹۹۰۸i, dVar);
        r3.f۹۹۰۷h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۶۹۰m0 r3 = (C۰۶۹۰m0) create((C۰۷۱۱x0) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        A0 a1 = ((C۰۷۱۱x0) this.f۹۹۰۷h).f۹۹۷۶a;
        A0.a(a1, a1.f۹۶۳۴h, this.f۹۹۰۸i, 1);
        return n.f۶۷۷۲a;
    }
}
