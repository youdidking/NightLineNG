package s1;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: s1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۹۲b extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۱j = new C۰۷۹۲b(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۲k = new C۰۷۹۲b(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۳l = new C۰۷۹۲b(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۴m = new C۰۷۹۲b(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۵n = new C۰۷۹۲b(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C۰۷۹۲b f۱۰۷۷۶o = new C۰۷۹۲b(1, 5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۷۷۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۹۲b(int i3, int i4) {
        super(i3);
        this.f۱۰۷۷۷i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۰۷۷۷i) {
            case 0:
                Context context = (Context) obj;
                p۰۴۵m2.j.f(context, "it");
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                Context context2 = (Context) obj;
                p۰۴۵m2.j.f(context2, "it");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            case 2:
                u uVar = (u) obj;
                p۰۴۵m2.j.f(uVar, "destination");
                w wVar = uVar.f۱۰۸۴۴i;
                if (wVar == null || wVar.f۱۰۸۵۶r != uVar.f۱۰۸۴۹n) {
                    return null;
                }
                return wVar;
            case 3:
                u uVar2 = (u) obj;
                p۰۴۵m2.j.f(uVar2, "destination");
                w wVar2 = uVar2.f۱۰۸۴۴i;
                if (wVar2 == null || wVar2.f۱۰۸۵۶r != uVar2.f۱۰۸۴۹n) {
                    return null;
                }
                return wVar2;
            case 4:
                u uVar3 = (u) obj;
                p۰۴۵m2.j.f(uVar3, "it");
                return uVar3.f۱۰۸۴۴i;
            default:
                u uVar4 = (u) obj;
                p۰۴۵m2.j.f(uVar4, "it");
                if (!(uVar4 instanceof w)) {
                    return null;
                }
                w wVar3 = (w) uVar4;
                return wVar3.k(wVar3.f۱۰۸۵۶r, true);
        }
    }
}
