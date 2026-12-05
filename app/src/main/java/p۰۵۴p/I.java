package p۰۵۴p;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class I extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N f۹۶۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N f۹۶۸۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۶۸۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(N n3, d dVar) {
        super(dVar);
        this.f۹۶۸۶j = n3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۶۸۵i = obj;
        this.f۹۶۸۷k |= Integer.MIN_VALUE;
        return N.L0(this.f۹۶۸۶j, this);
    }
}
