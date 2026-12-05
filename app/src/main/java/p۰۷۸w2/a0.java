package p۰۷۸w2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends g0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۱۱۷۰۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(X x3) {
        super(true);
        boolean z3 = true;
        R(x3);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g0.f۱۱۷۳۰i;
        InterfaceC۰۸۶۸j r3 = (InterfaceC۰۸۶۸j) atomicReferenceFieldUpdater.get(this);
        C۰۸۶۹k r4 = r3 instanceof C۰۸۶۹k ? (C۰۸۶۹k) r3 : null;
        if (r4 != null) {
            do {
                g0 g0VarN = r4.n();
                if (!g0VarN.I()) {
                    InterfaceC۰۸۶۸j r5 = (InterfaceC۰۸۶۸j) atomicReferenceFieldUpdater.get(g0VarN);
                    r4 = r5 instanceof C۰۸۶۹k ? (C۰۸۶۹k) r5 : null;
                }
            } while (r4 != null);
            z3 = false;
        } else {
            z3 = false;
        }
        this.f۱۱۷۰۳j = z3;
    }

    @Override // p۰۷۸w2.g0
    public final boolean I() {
        return this.f۱۱۷۰۳j;
    }

    @Override // p۰۷۸w2.g0
    public final boolean J() {
        return true;
    }
}
