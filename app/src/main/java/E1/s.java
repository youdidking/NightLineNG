package E1;

import E.C۰۰۹۱k;
import I1.E;
import com.youdidking.nightlineng.NightLineApp;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class s extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۸۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۸۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ NightLineApp f۱۸۶۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(NightLineApp nightLineApp, c2.d dVar) {
        super(2, dVar);
        this.f۱۸۶۶j = nightLineApp;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        s sVar = new s(this.f۱۸۶۶j, dVar);
        sVar.f۱۸۶۵i = obj;
        return sVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((s) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۸۶۴h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new B1.c();
        }
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r6 = (InterfaceC۰۸۸۲y) this.f۱۸۶۵i;
        V v3 = E.f۳۴۴۱g;
        C۰۰۹۱k r3 = new C۰۰۹۱k(r6, this.f۱۸۶۶j);
        this.f۱۸۶۴h = 1;
        v3.k(r3, this);
        return aVar;
    }
}
