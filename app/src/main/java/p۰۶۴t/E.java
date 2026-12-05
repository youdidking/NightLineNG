package p۰۶۴t;

import Q.j;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class E extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۹۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f۱۰۹۱۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(j jVar, int i3) {
        super(1);
        this.f۱۰۹۱۳i = i3;
        this.f۱۰۹۱۴j = jVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۰۹۱۳i) {
            case 0:
                j jVar = this.f۱۰۹۱۴j;
                return Boolean.valueOf(jVar != null ? jVar.c(obj) : true);
            default:
                return new G(this.f۱۰۹۱۴j, (Map) obj);
        }
    }
}
