package H1;

import com.youdidking.nightlineng.data.local.SubscriptionEntity;

/* JADX INFO: loaded from: classes.dex */
public final class A extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f۳۰۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SubscriptionEntity f۳۰۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۱۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۱۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۳۰۱۹l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۱۸k = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۱۷j = obj;
        this.f۳۰۱۹l |= Integer.MIN_VALUE;
        return this.f۳۰۱۸k.a(null, null, this);
    }
}
