package p۰۶۵t0;

import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۱۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f۱۱۱۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۱۴۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t3, d dVar) {
        super(dVar);
        this.f۱۱۱۴۴i = t3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۱۱۱۴۳h = obj;
        this.f۱۱۱۴۵j |= Integer.MIN_VALUE;
        this.f۱۱۱۴۴i.a(null, this);
        return a.f۸۰۵۰h;
    }
}
