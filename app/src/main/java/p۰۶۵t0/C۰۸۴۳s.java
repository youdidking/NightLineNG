package p۰۶۵t0;

import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.c;

/* JADX INFO: renamed from: t0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۴۳s extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۳۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۸۴۵t f۱۱۳۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۳۳۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۴۳s(C۰۸۴۵t r3, d dVar) {
        super(dVar);
        this.f۱۱۳۳۰i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۱۱۳۲۹h = obj;
        this.f۱۱۳۳۱j |= Integer.MIN_VALUE;
        this.f۱۱۳۳۰i.I(null, this);
        return a.f۸۰۵۰h;
    }
}
