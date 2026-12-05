package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۹۴g implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۵۰۲h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۷۵۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۷۵۰۴j;

    public C۰۴۹۴g(InterfaceC۰۴۹۲e r3, r rVar) {
        p۰۴۵m2.j.f(r3, "defaultLifecycleObserver");
        this.f۷۵۰۳i = r3;
        this.f۷۵۰۴j = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r4, EnumC۰۵۰۱n r5) {
        switch (this.f۷۵۰۲h) {
            case 0:
                int i3 = AbstractC۰۴۹۳f.f۷۵۰۱a[r5.ordinal()];
                InterfaceC۰۴۹۲e r3 = (InterfaceC۰۴۹۲e) this.f۷۵۰۳i;
                switch (i3) {
                    case 1:
                    case 4:
                        r3.getClass();
                        break;
                    case 2:
                        r3.g(r4);
                        break;
                    case 3:
                        r3.b(r4);
                        break;
                    case 5:
                        r3.f(r4);
                        break;
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        r3.getClass();
                        break;
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f۷۵۰۴j;
                if (rVar != null) {
                    rVar.e(r4, r5);
                    return;
                }
                return;
            case 1:
                if (r5 == EnumC۰۵۰۱n.ON_START) {
                    ((C۰۵۰۸v) this.f۷۵۰۳i).f(this);
                    ((p۰۸۱x1.e) this.f۷۵۰۴j).e();
                    return;
                }
                return;
            default:
                HashMap map = ((C۰۴۸۹b) this.f۷۵۰۴j).f۷۴۹۴a;
                List list = (List) map.get(r5);
                Object obj = this.f۷۵۰۳i;
                C۰۴۸۹b.a(list, r4, r5, obj);
                C۰۴۸۹b.a((List) map.get(EnumC۰۵۰۱n.ON_ANY), r4, r5, obj);
                return;
        }
    }

    public C۰۴۹۴g(C۰۵۰۸v r3, p۰۸۱x1.e eVar) {
        this.f۷۵۰۳i = r3;
        this.f۷۵۰۴j = eVar;
    }

    public C۰۴۹۴g(Object obj) {
        this.f۷۵۰۳i = obj;
        C۰۴۹۱d r3 = C۰۴۹۱d.f۷۴۹۸c;
        Class<?> cls = obj.getClass();
        C۰۴۸۹b r4 = (C۰۴۸۹b) r3.f۷۴۹۹a.get(cls);
        this.f۷۵۰۴j = r4 == null ? r3.a(cls, null) : r4;
    }
}
