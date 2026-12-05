package V;

import c2.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۶۵۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۸۶y2.a f۶۵۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۶۵۵۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۶۵۵۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۶۵۵۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(dVar);
        this.f۶۵۵۴k = cVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۶۵۵۳j = obj;
        this.f۶۵۵۵l |= Integer.MIN_VALUE;
        return this.f۶۵۵۴k.a(this);
    }
}
