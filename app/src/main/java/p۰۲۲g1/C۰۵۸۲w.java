package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: g1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۲w extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۵۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a0 f۸۴۵۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۲w(a0 a0Var, d dVar) {
        super(2, dVar);
        this.f۸۴۵۳i = a0Var;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۵۸۲w r3 = new C۰۵۸۲w(this.f۸۴۵۳i, dVar);
        r3.f۸۴۵۲h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۸۲w) create((a0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        a0 a0Var = (a0) this.f۸۴۵۲h;
        return Boolean.valueOf((a0Var instanceof C۰۵۶۳c) && a0Var.f۸۳۸۴a <= this.f۸۴۵۳i.f۸۳۸۴a);
    }
}
