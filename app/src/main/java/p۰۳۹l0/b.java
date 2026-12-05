package p۰۳۹l0;

import G0.C۰۱۷۲l;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۸۸۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۷۲l f۸۸۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۸۵۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C۰۱۷۲l r3, d dVar) {
        super(dVar);
        this.f۸۸۴۹i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۸۴۸h = obj;
        this.f۸۸۵۰j |= Integer.MIN_VALUE;
        return this.f۸۸۴۹i.e(0L, 0L, this);
    }
}
