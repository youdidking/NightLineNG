package E;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۶۵t0.C۰۸۱۳c0;
import p۰۶۵t0.C۰۸۲۰g;
import p۰۶۵t0.InterfaceC۰۸۱۸f;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class H1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K1 f۹۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۱۸f f۹۶۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(K1 k2, InterfaceC۰۸۱۸f r3, c2.d dVar) {
        super(2, dVar);
        this.f۹۶۳i = k2;
        this.f۹۶۴j = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new H1(this.f۹۶۳i, this.f۹۶۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۹۶۲h;
        K1 k2 = this.f۹۶۳i;
        if (i3 == 0) {
            Y0.d.T(obj);
            if (k2 != null) {
                L1 l3 = k2.f۱۰۱۲a;
                int i4 = l3.f۱۰۲۵d;
                boolean z3 = l3.f۱۰۲۳b != null;
                int iC = AbstractC۰۶۲۱j.c(i4);
                long j4 = Long.MAX_VALUE;
                if (iC == 0) {
                    j3 = 4000;
                } else if (iC == 1) {
                    j3 = 10000;
                } else {
                    if (iC != 2) {
                        throw new B1.c();
                    }
                    j3 = Long.MAX_VALUE;
                }
                InterfaceC۰۸۱۸f r3 = this.f۹۶۴j;
                if (r3 != null) {
                    C۰۸۲۰g r4 = (C۰۸۲۰g) r3;
                    if (j3 < 2147483647L) {
                        int i5 = z3 ? 7 : 3;
                        int i6 = Build.VERSION.SDK_INT;
                        AccessibilityManager accessibilityManager = r4.f۱۱۲۲۸a;
                        if (i6 >= 29) {
                            int iA = C۰۸۱۳c0.f۱۱۲۱۴a.a(accessibilityManager, (int) j3, i5);
                            if (iA != Integer.MAX_VALUE) {
                                j4 = iA;
                            }
                        } else if (!z3 || !accessibilityManager.isTouchExplorationEnabled()) {
                            j4 = j3;
                        }
                        j3 = j4;
                    }
                }
                this.f۹۶۲h = 1;
                if (AbstractC۰۸۸۳z.f(j3, this) == aVar) {
                    return aVar;
                }
            }
            return Y1.n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(obj);
        InterfaceC۰۸۶۴f r12 = k2.f۱۰۱۳b;
        if (r12.a()) {
            r12.resumeWith(X1.f۱۱۹۰h);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
