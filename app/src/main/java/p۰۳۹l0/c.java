package p۰۳۹l0;

import G0.C۰۱۷۲l;
import c2.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۸۸۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۷۲l f۸۸۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۸۵۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C۰۱۷۲l r3, d dVar) {
        super(dVar);
        this.f۸۸۵۲i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۸۵۱h = obj;
        this.f۸۸۵۳j |= Integer.MIN_VALUE;
        return this.f۸۸۵۲i.f(0L, this);
    }
}
