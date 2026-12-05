package O1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۴۶c2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۵۳۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۳۸۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۴۶c2(Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۳۸۴i = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۴۶c2 r3 = new C۰۳۴۶c2(this.f۵۳۸۴i, dVar);
        r3.f۵۳۸۳h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۴۶c2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        try {
            PackageManager packageManager = this.f۵۳۸۴i.getPackageManager();
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
            p۰۴۵m2.j.e(intentAddCategory, "addCategory(...)");
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory, 0);
            p۰۴۵m2.j.e(listQueryIntentActivities, "queryIntentActivities(...)");
            ArrayList arrayList = new ArrayList(Z1.p.W(listQueryIntentActivities));
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                String str = resolveInfo.activityInfo.packageName;
                p۰۴۵m2.j.e(str, "packageName");
                arrayList.add(new S(str, resolveInfo.loadLabel(packageManager).toString()));
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((S) obj2).f۵۱۶۶a)) {
                    arrayList2.add(obj2);
                }
            }
            objS = Z1.n.u0(arrayList2, new T1(1));
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return objS instanceof Y1.i ? Z1.w.f۶۸۷۷h : objS;
    }
}
