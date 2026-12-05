package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۵۰d2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۵۴۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۵۴۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۰۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۵۴۰۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۵۰d2(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۴۰۲j = r3;
        this.f۵۴۰۳k = r4;
        this.f۵۴۰۴l = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۵۰d2(this.f۵۴۰۲j, this.f۵۴۰۳k, this.f۵۴۰۴l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۵۰d2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۴۰۱i;
        if (i3 == 0) {
            Y0.d.T(obj);
            if (((Boolean) this.f۵۴۰۲j.getValue()).booleanValue()) {
                InterfaceC۰۱۸۲d0 r7 = this.f۵۴۰۳k;
                if (((List) r7.getValue()).isEmpty()) {
                    D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
                    C۰۳۴۶c2 r4 = new C۰۳۴۶c2(this.f۵۴۰۴l, null);
                    this.f۵۴۰۰h = r7;
                    this.f۵۴۰۱i = 1;
                    Object objZ = AbstractC۰۸۸۳z.z(cVar, r4, this);
                    if (objZ == aVar) {
                        return aVar;
                    }
                    r3 = r7;
                    obj = objZ;
                }
            }
            return Y1.n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r3 = this.f۵۴۰۰h;
        Y0.d.T(obj);
        r3.setValue((List) obj);
        return Y1.n.f۶۷۷۲a;
    }
}
