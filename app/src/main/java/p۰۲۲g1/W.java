package p۰۲۲g1;

import E2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class W extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۸۳۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f۸۳۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۸۳۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۳۷۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Z z3, c2.d dVar) {
        super(dVar);
        this.f۸۳۷۴k = z3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۳۷۳j = obj;
        this.f۸۳۷۵l |= Integer.MIN_VALUE;
        return this.f۸۳۷۴k.b(null, this);
    }
}
