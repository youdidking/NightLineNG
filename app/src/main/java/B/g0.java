package B;

import H.InterfaceC۰۱۸۲d0;
import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import p۰۴۶n.m0;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۳۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N0.b f۳۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۳۰۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(N0.b bVar, InterfaceC۰۱۸۲d0 r3, int i3) {
        super(1);
        this.f۳۰۱i = i3;
        this.f۳۰۲j = bVar;
        this.f۳۰۳k = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۳۰۱i) {
            case 0:
                long j3 = ((N0.g) obj).f۴۵۹۹a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
                N0.b bVar = this.f۳۰۲j;
                this.f۳۰۳k.setValue(new N0.j(p۰۰۰a.a.m(bVar.l(fIntBitsToFloat), bVar.l(Float.intBitsToFloat((int) (j3 & 4294967295L))))));
                return Y1.n.f۶۷۷۲a;
            default:
                T.n nVar = T.n.f۶۴۶۹b;
                f0 f0Var = new f0((p۰۴۱l2.a) obj, 0);
                g0 g0Var = new g0(this.f۳۰۲j, this.f۳۰۳k, 0);
                if (p۰۴۶n.Y.a()) {
                    return p۰۴۶n.Y.a() ? new MagnifierElement(f0Var, null, g0Var, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, Build.VERSION.SDK_INT == 28 ? p۰۴۶n.k0.f۹۴۴۶a : m0.f۹۴۵۸a) : nVar;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
