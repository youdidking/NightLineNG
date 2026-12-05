package p۰۵۴p;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۶۶۶a0 f۹۸۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۸۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۸۰۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(C۰۶۶۶a0 r3, d dVar) {
        super(dVar);
        this.f۹۸۰۷j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۸۰۶i = obj;
        this.f۹۸۰۸k |= Integer.MIN_VALUE;
        return this.f۹۸۰۷j.a(this);
    }
}
