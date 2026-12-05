package L;

import java.util.Collection;
import java.util.List;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۳۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Collection f۴۳۷۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i3, Collection collection) {
        super(1);
        this.f۴۳۷۴i = i3;
        this.f۴۳۷۵j = collection;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۴۳۷۴i) {
            case 0:
                return Boolean.valueOf(this.f۴۳۷۵j.contains(obj));
            case 1:
                return Boolean.valueOf(this.f۴۳۷۵j.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f۴۳۷۵j));
        }
    }
}
