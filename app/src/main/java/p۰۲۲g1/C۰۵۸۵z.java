package p۰۲۲g1;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: renamed from: g1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۵z extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public P f۸۴۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۴۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۶۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۸۴۶۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۵z(P p3, d dVar) {
        super(dVar);
        this.f۸۴۶۴k = p3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۴۶۳j = obj;
        this.f۸۴۶۵l |= Integer.MIN_VALUE;
        return this.f۸۴۶۴k.g(this);
    }
}
