package p۰۲۲g1;

import E2.a;
import H2.e;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class U extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f۸۳۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f۸۳۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۸۳۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۳۶۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(e eVar, d dVar) {
        super(dVar);
        this.f۸۳۶۶k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۳۶۵j = obj;
        this.f۸۳۶۷l |= Integer.MIN_VALUE;
        return this.f۸۳۶۶k.f(this);
    }
}
