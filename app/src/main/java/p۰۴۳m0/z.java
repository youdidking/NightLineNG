package p۰۴۳m0;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class z extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۹۲۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f۹۲۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۹۲۹۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(A a3, d dVar) {
        super(dVar);
        this.f۹۲۸۹i = a3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۲۸۸h = obj;
        this.f۹۲۹۰j |= Integer.MIN_VALUE;
        return this.f۹۲۸۹i.i(0L, null, this);
    }
}
