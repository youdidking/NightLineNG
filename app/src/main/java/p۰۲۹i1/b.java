package p۰۲۹i1;

import F2.s;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۸۴۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f۸۵۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۵۰۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۸۵۰۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۵۰۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(dVar);
        this.f۸۵۰۲k = cVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۵۰۱j = obj;
        this.f۸۵۰۳l |= Integer.MIN_VALUE;
        return c.a(this.f۸۵۰۲k, this);
    }
}
