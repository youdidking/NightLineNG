package androidx.room;

import java.util.concurrent.Callable;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: renamed from: androidx.room.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۱۴e extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۵۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۵۶۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۷۵۶۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String[] f۷۵۶۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Callable f۷۵۶۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۱۴e(u uVar, String[] strArr, Callable callable, c2.d dVar) {
        super(2, dVar);
        this.f۷۵۶۲j = uVar;
        this.f۷۵۶۳k = strArr;
        this.f۷۵۶۴l = callable;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۵۱۴e r3 = new C۰۵۱۴e(this.f۷۵۶۲j, this.f۷۵۶۳k, this.f۷۵۶۴l, dVar);
        r3.f۷۵۶۱i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۱۴e) create((InterfaceC۰۹۱۷f) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۵۶۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۵۱۳d r10 = new C۰۵۱۳d(this.f۷۵۶۲j, (InterfaceC۰۹۱۷f) this.f۷۵۶۱i, this.f۷۵۶۳k, this.f۷۵۶۴l, null);
            this.f۷۵۶۰h = 1;
            if (AbstractC۰۸۸۳z.e(r10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
