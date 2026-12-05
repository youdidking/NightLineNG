package H1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x f۳۲۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f۳۲۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۳۲۹۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ x f۳۲۹۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۳۲۹۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, c2.d dVar) {
        super(dVar);
        this.f۳۲۹۲k = xVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۲۹۱j = obj;
        this.f۳۲۹۳l |= Integer.MIN_VALUE;
        return this.f۳۲۹۲k.b(null, this);
    }
}
