package p۰۲۲g1;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public P f۸۲۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a0 f۸۲۸۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۸۲۸۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۸۲۸۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ P f۸۲۸۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۸۲۸۶m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(P p3, d dVar) {
        super(dVar);
        this.f۸۲۸۵l = p3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۲۸۴k = obj;
        this.f۸۲۸۶m |= Integer.MIN_VALUE;
        return P.d(this.f۸۲۸۵l, false, this);
    }
}
