package p۰۲۱g0;

import B.X;
import G0.C۰۱۷۲l;
import Y1.n;
import p۰۰۷c0.d;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class D extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۰۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E f۸۰۹۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(E e3, int i3) {
        super(1);
        this.f۸۰۹۷i = i3;
        this.f۸۰۹۸j = e3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۸۰۹۷i) {
            case 0:
                E e3 = this.f۸۰۹۸j;
                e3.f۸۱۰۱d = true;
                e3.f۸۱۰۳f.invoke();
                return n.f۶۷۷۲a;
            default:
                d dVar = (d) obj;
                E e4 = this.f۸۰۹۸j;
                C۰۵۵۳c r3 = e4.f۸۰۹۹b;
                float f3 = e4.f۸۱۰۸k;
                float f4 = e4.f۸۱۰۹l;
                C۰۱۷۲l r4 = dVar.a0();
                long jN = r4.n();
                r4.h().f();
                try {
                    ((X) r4.f۲۴۴۱b).q(f3, f4, 0L);
                    r3.a(dVar);
                    return n.f۶۷۷۲a;
                } finally {
                    r4.h().b();
                    r4.A(jN);
                }
        }
    }
}
