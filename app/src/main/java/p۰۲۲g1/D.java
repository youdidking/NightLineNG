package p۰۲۲g1;

import c2.d;
import java.io.Serializable;
import p۰۱۵e2.c;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class D extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۸۲۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۸۲۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Serializable f۸۲۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u f۸۲۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۸۲۹۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۸۳۰۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۰۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۰۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۸۳۰۳p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(P p3, d dVar) {
        super(dVar);
        this.f۸۳۰۲o = p3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۳۰۱n = obj;
        this.f۸۳۰۳p |= Integer.MIN_VALUE;
        return P.e(this.f۸۳۰۲o, false, this);
    }
}
