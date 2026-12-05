package p۰۲۲g1;

import E.C۰۰۹۱k;
import c2.d;
import p۰۱۵e2.c;

/* JADX INFO: renamed from: g1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۳x extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۵۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۴۵۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۰۹۱k f۸۴۵۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۳x(C۰۰۹۱k r3, d dVar) {
        super(dVar);
        this.f۸۴۵۶j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۸۴۵۴h = obj;
        this.f۸۴۵۵i |= Integer.MIN_VALUE;
        return this.f۸۴۵۶j.c(null, this);
    }
}
