package p۰۸۴y0;

import C0.q;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f۱۲۲۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۲۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f۱۲۲۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۲۲۰۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, d dVar) {
        super(dVar);
        this.f۱۲۲۰۶j = qVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۲۲۰۵i = obj;
        this.f۱۲۲۰۷k |= Integer.MIN_VALUE;
        return this.f۱۲۲۰۶j.b(0.0f, this);
    }
}
