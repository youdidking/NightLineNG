package p۰۹۰z2;

import B.K;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: loaded from: classes.dex */
public final class N extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۵۱۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K f۱۲۵۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۲۵۱۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(K k2, d dVar) {
        super(dVar);
        this.f۱۲۵۱۱i = k2;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۲۵۱۰h = obj;
        this.f۱۲۵۱۲j |= Integer.MIN_VALUE;
        return this.f۱۲۵۱۱i.a(0, this);
    }
}
