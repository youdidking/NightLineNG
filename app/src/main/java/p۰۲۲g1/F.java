package p۰۲۲g1;

import Y1.n;
import c2.d;
import java.io.Serializable;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۵m2.s;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Serializable f۸۳۰۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۳۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۸۳۱۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۱۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ s f۸۳۱۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(u uVar, P p3, s sVar, d dVar) {
        super(1, dVar);
        this.f۸۳۱۱j = uVar;
        this.f۸۳۱۲k = p3;
        this.f۸۳۱۳l = sVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new F(this.f۸۳۱۱j, this.f۸۳۱۲k, this.f۸۳۱۳l, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((F) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        u uVar;
        s sVar;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۱۰i;
        s sVar2 = this.f۸۳۱۳l;
        u uVar2 = this.f۸۳۱۱j;
        P p3 = this.f۸۳۱۲k;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    uVar = (u) this.f۸۳۰۹h;
                    Y0.d.T(obj);
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sVar2 = (s) this.f۸۳۰۹h;
                        Y0.d.T(obj);
                        sVar2.f۹۳۱۰h = ((Number) obj).intValue();
                        return n.f۶۷۷۲a;
                    }
                    sVar = (s) this.f۸۳۰۹h;
                    Y0.d.T(obj);
                }
                sVar.f۹۳۱۰h = ((Number) obj).intValue();
                return n.f۶۷۷۲a;
            }
            Y0.d.T(obj);
            this.f۸۳۰۹h = uVar2;
            this.f۸۳۱۰i = 1;
            obj = p3.h(this);
            if (obj == aVar) {
                return aVar;
            }
            uVar = uVar2;
            uVar.f۹۳۱۲h = obj;
            Z zF = p3.f();
            this.f۸۳۰۹h = sVar2;
            this.f۸۳۱۰i = 2;
            obj = zF.a();
            if (obj == aVar) {
                return aVar;
            }
            sVar = sVar2;
            sVar.f۹۳۱۰h = ((Number) obj).intValue();
            return n.f۶۷۷۲a;
        } catch (C۰۵۶۲b unused) {
            Object obj2 = uVar2.f۹۳۱۲h;
            this.f۸۳۰۹h = sVar2;
            this.f۸۳۱۰i = 3;
            obj = p3.i(obj2, true, this);
            if (obj == aVar) {
                return aVar;
            }
        }
    }
}
