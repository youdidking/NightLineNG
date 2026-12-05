package p۰۶۵t0;

import B1.c;
import H0.B;
import T.t;
import android.view.View;
import c2.d;
import c2.i;
import java.util.concurrent.atomic.AtomicReference;
import p۰۱۱d2.a;
import p۰۴۶n.G;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۷z.y;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC۰۸۸۲y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f۱۱۱۵۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f۱۱۱۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC۰۸۸۲y f۱۱۱۵۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference f۱۱۱۵۳k = new AtomicReference(null);

    public T(View view, B b3, InterfaceC۰۸۸۲y r3) {
        this.f۱۱۱۵۰h = view;
        this.f۱۱۱۵۱i = b3;
        this.f۱۱۱۵۲j = r3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(y yVar, d dVar) throws Throwable {
        Q q3;
        if (dVar instanceof Q) {
            q3 = (Q) dVar;
            int i3 = q3.f۱۱۱۴۵j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                q3.f۱۱۱۴۵j = i3 - Integer.MIN_VALUE;
            } else {
                q3 = new Q(this, dVar);
            }
        } else {
            q3 = new Q(this, dVar);
        }
        Object obj = q3.f۱۱۱۴۳h;
        a aVar = a.f۸۰۵۰h;
        int i4 = q3.f۱۱۱۴۵j;
        if (i4 == 0) {
            Y0.d.T(obj);
            AtomicReference atomicReference = this.f۱۱۱۵۳k;
            G g3 = new G(yVar, 11, this);
            S s3 = new S(this, null);
            q3.f۱۱۱۴۵j = 1;
            if (AbstractC۰۸۸۳z.e(new t(g3, atomicReference, s3, null), q3) == aVar) {
                return;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        throw new c();
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۸۲y
    public final i l() {
        return this.f۱۱۱۵۲j.l();
    }
}
