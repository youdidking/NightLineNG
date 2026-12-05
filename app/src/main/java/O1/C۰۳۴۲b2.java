package O1;

import H.InterfaceC۰۱۸۲d0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۴۲b2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۱۸۲d0 f۵۳۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۵۳۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۶۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۴۲b2(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۵۳۶۴j = r3;
        this.f۵۳۶۵k = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۴۲b2(this.f۵۳۶۴j, this.f۵۳۶۵k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۴۲b2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۱۸۲d0 r3;
        InterfaceC۰۱۸۲d0 r4;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۳۶۳i;
        if (i3 != 0) {
            if (i3 == 1) {
                r3 = this.f۵۳۶۲h;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r4 = this.f۵۳۶۲h;
                Y0.d.T(obj);
            }
            r4.setValue((String) obj);
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        r3 = this.f۵۳۶۴j;
        this.f۵۳۶۲h = r3;
        this.f۵۳۶۳i = 1;
        obj = "26.11.9";
        if ("26.11.9" == aVar) {
            return aVar;
        }
        r3.setValue((String) obj);
        InterfaceC۰۱۸۲d0 r5 = this.f۵۳۶۵k;
        this.f۵۳۶۲h = r5;
        this.f۵۳۶۳i = 2;
        if ("1.14.7" == aVar) {
            return aVar;
        }
        r4 = r5;
        obj = "1.14.7";
        r4.setValue((String) obj);
        return Y1.n.f۶۷۷۲a;
    }
}
