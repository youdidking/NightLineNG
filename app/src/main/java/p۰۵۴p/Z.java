package p۰۵۴p;

import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۶۶۶a0 f۹۸۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۸۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۸۱۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C۰۶۶۶a0 r3, d dVar) {
        super(dVar);
        this.f۹۸۱۵j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۸۱۴i = obj;
        this.f۹۸۱۶k |= Integer.MIN_VALUE;
        return this.f۹۸۱۵j.c(this);
    }
}
