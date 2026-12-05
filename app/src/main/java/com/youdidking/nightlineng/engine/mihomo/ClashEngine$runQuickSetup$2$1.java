package com.youdidking.nightlineng.engine.mihomo;

import Y1.n;
import c2.d;
import p۰۱۵e2.e;
import p۰۱۵e2.i;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
@e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine$runQuickSetup$2$1", f = "ClashEngine.kt", l = {}, m = "invokeSuspend")
public final class ClashEngine$runQuickSetup$2$1 extends i implements p۰۴۱l2.e {
    int label;

    public ClashEngine$runQuickSetup$2$1(d dVar) {
        super(2, dVar);
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new ClashEngine$runQuickSetup$2$1(dVar);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(obj);
        ClashEngine clashEngine = ClashEngine.INSTANCE;
        clashEngine.nativeStop();
        clashEngine.finishCleanup();
        return n.f۶۷۷۲a;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(InterfaceC۰۸۸۲y r3, d dVar) {
        return ((ClashEngine$runQuickSetup$2$1) create(r3, dVar)).invokeSuspend(n.f۶۷۷۲a);
    }
}
