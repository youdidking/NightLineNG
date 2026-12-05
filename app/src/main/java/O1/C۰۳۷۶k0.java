package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import java.util.Map;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۷۶k0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۵۵۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۵۵۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۵۵۶۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۵۶۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۷۶k0(Context context, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۵۵۶۷j = context;
        this.f۵۵۶۸k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۷۶k0(this.f۵۵۶۷j, this.f۵۵۶۸k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۷۶k0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۵۶۶i;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۳۷۲j0 r4 = new C۰۳۷۲j0(this.f۵۵۶۷j, null);
            InterfaceC۰۱۸۲d0 r5 = this.f۵۵۶۸k;
            this.f۵۵۶۵h = r5;
            this.f۵۵۶۶i = 1;
            obj = AbstractC۰۸۸۳z.z(cVar, r4, this);
            if (obj == aVar) {
                return aVar;
            }
            r3 = r5;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3 = this.f۵۵۶۵h;
            Y0.d.T(obj);
        }
        r3.setValue((Map) obj);
        return Y1.n.f۶۷۷۲a;
    }
}
