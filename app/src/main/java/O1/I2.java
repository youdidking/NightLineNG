package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۴۹۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۹۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۴۹۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۱۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I2(Context context, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۴۹۱۵j = context;
        this.f۴۹۱۶k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new I2(this.f۴۹۱۵j, this.f۴۹۱۶k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۹۱۴i;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            H2 h3 = new H2(this.f۴۹۱۵j, null);
            InterfaceC۰۱۸۲d0 r4 = this.f۴۹۱۶k;
            this.f۴۹۱۳h = r4;
            this.f۴۹۱۴i = 1;
            obj = AbstractC۰۸۸۳z.z(cVar, h3, this);
            if (obj == aVar) {
                return aVar;
            }
            r3 = r4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3 = this.f۴۹۱۳h;
            Y0.d.T(obj);
        }
        List list = S2.f۵۱۸۵a;
        r3.setValue((I1.H) obj);
        return Y1.n.f۶۷۷۲a;
    }
}
