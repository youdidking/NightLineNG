package p۰۵۴p;

import c2.d;
import p۰۱۵e2.c;
import p۰۴۵m2.t;

/* JADX INFO: renamed from: p.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۰۵u0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f۹۹۵۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۵۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۹۵۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۹۹۵۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۰۵u0(A0 a1, d dVar) {
        super(dVar);
        this.f۹۹۵۶j = a1;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۹۹۵۵i = obj;
        this.f۹۹۵۷k |= Integer.MIN_VALUE;
        return this.f۹۹۵۶j.b(0L, this);
    }
}
