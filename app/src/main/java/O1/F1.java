package O1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F1 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۵۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۴۸۵۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f۴۸۵۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F1(p۰۴۱l2.c cVar, List list, int i3) {
        super(1);
        this.f۴۸۵۳i = i3;
        this.f۴۸۵۴j = cVar;
        this.f۴۸۵۵k = list;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3 = this.f۴۸۵۳i;
        int iIntValue = ((Number) obj).intValue();
        switch (i3) {
            case 0:
                return this.f۴۸۵۴j.i(this.f۴۸۵۵k.get(iIntValue));
            case 1:
                return this.f۴۸۵۴j.i(this.f۴۸۵۵k.get(iIntValue));
            default:
                return this.f۴۸۵۴j.i(this.f۴۸۵۵k.get(iIntValue));
        }
    }
}
