package p۰۲۲g1;

import E2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class X extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f۸۳۷۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۸۳۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۸۳۷۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۳۸۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Z z3, c2.d dVar) {
        super(dVar);
        this.f۸۳۷۹k = z3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۳۷۸j = obj;
        this.f۸۳۸۰l |= Integer.MIN_VALUE;
        return this.f۸۳۷۹k.c(null, this);
    }
}
