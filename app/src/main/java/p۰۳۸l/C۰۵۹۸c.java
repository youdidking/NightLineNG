package p۰۳۸l;

import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: l.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۹۸c extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۷۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۵۹۸c(int i3, Object obj) {
        super(1);
        this.f۸۷۷۶i = i3;
        this.f۸۷۷۷j = obj;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۸۷۷۶i) {
            case 0:
                return Boolean.valueOf(j.a(obj, this.f۸۷۷۷j));
            case 1:
                ((Number) obj).intValue();
                return this.f۸۷۷۷j;
            default:
                ((Number) obj).intValue();
                return this.f۸۷۷۷j;
        }
    }
}
