package p۰۶۶t1;

import Z1.D;
import Z1.l;
import Z1.o;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۴۱l2.e;
import p۰۴۵m2.k;
import s1.F;
import s1.h;
import s1.i;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q f۱۱۴۸۵i = new q(2);

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Bundle bundle;
        z zVar = (z) obj2;
        zVar.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : D.V(zVar.f۱۰۸۹۳v.f۱۰۷۷۰a).entrySet()) {
            ((F) entry.getValue()).getClass();
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        } else {
            bundle = null;
        }
        l lVar = zVar.f۱۰۸۷۸g;
        if (!lVar.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[lVar.f۶۸۷۳j];
            Iterator<E> it = lVar.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                parcelableArr[i3] = new i((h) it.next());
                i3++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        LinkedHashMap linkedHashMap = zVar.f۱۰۸۸۴m;
        if (!linkedHashMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[linkedHashMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i4 = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String str = (String) entry2.getValue();
                iArr[i4] = iIntValue;
                arrayList2.add(str);
                i4++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        LinkedHashMap linkedHashMap2 = zVar.f۱۰۸۸۵n;
        if (!linkedHashMap2.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str2 = (String) entry3.getKey();
                l lVar2 = (l) entry3.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[lVar2.f۶۸۷۳j];
                int i5 = 0;
                for (Object obj3 : lVar2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        o.V();
                        throw null;
                    }
                    parcelableArr2[i5] = (i) obj3;
                    i5 = i6;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + str2, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (zVar.f۱۰۸۷۷f) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", zVar.f۱۰۸۷۷f);
        }
        return bundle;
    }
}
