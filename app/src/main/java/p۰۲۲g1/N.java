package p۰۲۲g1;

import c2.d;
import p۰۱۵e2.c;
import p۰۴۵m2.s;

/* JADX INFO: loaded from: classes.dex */
public final class N extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f۸۳۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۸۳۳۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(P p3, d dVar) {
        super(dVar);
        this.f۸۳۳۷j = p3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۳۳۶i = obj;
        this.f۸۳۳۸k |= Integer.MIN_VALUE;
        return this.f۸۳۳۷j.i(null, false, this);
    }
}
