package p۰۱۱d2;

import c2.d;
import c2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.x;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۰۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f۸۰۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۸۰۵۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, i iVar, e eVar, Object obj) {
        super(dVar, iVar);
        this.f۸۰۵۸i = eVar;
        this.f۸۰۵۹j = obj;
        j.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i3 = this.f۸۰۵۷h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f۸۰۵۷h = 2;
            Y0.d.T(obj);
            return obj;
        }
        this.f۸۰۵۷h = 1;
        Y0.d.T(obj);
        e eVar = this.f۸۰۵۸i;
        j.d(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        x.d(2, eVar);
        return eVar.invoke(this.f۸۰۵۹j, this);
    }
}
