package p۰۴۳m0;

import c2.d;
import p۰۱۵e2.c;
import p۰۷۸w2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n0 f۹۲۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۲۸۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f۹۲۸۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۲۸۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(A a3, d dVar) {
        super(dVar);
        this.f۹۲۸۳j = a3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۲۸۲i = obj;
        this.f۹۲۸۴k |= Integer.MIN_VALUE;
        return this.f۹۲۸۳j.g(0L, null, this);
    }
}
