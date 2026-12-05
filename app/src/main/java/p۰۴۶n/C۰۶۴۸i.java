package p۰۴۶n;

import E.C0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۵۴p.C۰۶۶۶a0;
import p۰۵۴p.J0;
import p۰۵۴p.O;
import p۰۵۴p.Z0;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: n.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۸i extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۴۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۴۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۳۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۸i(C۰۶۶۱w r3, d dVar) {
        super(2, dVar);
        this.f۹۴۳۶j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۴۸i r3 = new C۰۶۴۸i(this.f۹۴۳۶j, dVar);
        r3.f۹۴۳۵i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۸i) create((C) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۳۴h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = (C) this.f۹۴۳۵i;
            this.f۹۴۳۴h = 1;
            C۰۶۶۱w r11 = this.f۹۴۳۶j;
            r11.getClass();
            C۰۶۶۰v r6 = new C۰۶۶۰v(r11, null);
            C0 c4 = new C0(24, r11);
            O o3 = Z0.f۹۸۱۷a;
            Object objE = AbstractC۰۸۸۳z.e(new J0(c3, r6, c4, new C۰۶۶۶a0(c3), null), this);
            if (objE != aVar) {
                objE = nVar;
            }
            if (objE != aVar) {
                objE = nVar;
            }
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
