package com.youdidking.nightlineng.engine.mihomo;

import Y1.n;
import c2.d;
import p۰۱۵e2.e;
import p۰۱۵e2.i;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.InterfaceC۰۸۷۱m;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
@e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine$runQuickSetup$result$1", f = "ClashEngine.kt", l = {322}, m = "invokeSuspend")
public final class ClashEngine$runQuickSetup$result$1 extends i implements p۰۴۱l2.e {
    final /* synthetic */ InterfaceC۰۸۷۱m $deferred;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClashEngine$runQuickSetup$result$1(InterfaceC۰۸۷۱m r3, d dVar) {
        super(2, dVar);
        this.$deferred = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new ClashEngine$runQuickSetup$result$1(this.$deferred, dVar);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.label;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۷۱m r4 = this.$deferred;
            this.label = 1;
            obj = ((C۰۸۷۲n) r4).f0(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(InterfaceC۰۸۸۲y r3, d dVar) {
        return ((ClashEngine$runQuickSetup$result$1) create(r3, dVar)).invokeSuspend(n.f۶۷۷۲a);
    }
}
