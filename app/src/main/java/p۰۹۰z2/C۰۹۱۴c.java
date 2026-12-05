package p۰۹۰z2;

import A2.D;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: renamed from: z2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۱۴c extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۵۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f۱۲۵۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۲۵۴۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۱۴c(D d3, d dVar) {
        super(dVar);
        this.f۱۲۵۴۱i = d3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۲۵۴۰h = obj;
        this.f۱۲۵۴۲j |= Integer.MIN_VALUE;
        return this.f۱۲۵۴۱i.c(null, this);
    }
}
