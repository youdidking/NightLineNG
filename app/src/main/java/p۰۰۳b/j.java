package p۰۰۳b;

import A.k;
import E1.m;
import K1.h;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p۰۱۲e.a;
import p۰۱۲e.d;
import p۰۱۲e.g;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f۷۶۶۰a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f۷۶۶۱b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f۷۶۶۲c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۷۶۶۳d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f۷۶۶۴e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f۷۶۶۵f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f۷۶۶۶g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f۷۶۶۷h;

    public j(m mVar) {
        this.f۷۶۶۷h = mVar;
    }

    public final boolean a(int i3, int i4, Intent intent) {
        String str = (String) this.f۷۶۶۰a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f۷۶۶۴e.get(str);
        if ((dVar != null ? dVar.f۸۰۶۶a : null) != null) {
            ArrayList arrayList = this.f۷۶۶۳d;
            if (arrayList.contains(str)) {
                dVar.f۸۰۶۶a.c(dVar.f۸۰۶۷b.I(intent, i4));
                arrayList.remove(str);
                return true;
            }
        }
        this.f۷۶۶۵f.remove(str);
        this.f۷۶۶۶g.putParcelable(str, new a(intent, i4));
        return true;
    }

    public final void b(int i3, X.d dVar, Object obj) {
        Bundle bundle;
        p۰۴۵m2.j.f(dVar, "contract");
        l lVar = this.f۷۶۶۷h;
        dVar.B(lVar, obj);
        Intent intentT = dVar.t(lVar, obj);
        if (intentT.getExtras() != null) {
            Bundle extras = intentT.getExtras();
            p۰۴۵m2.j.c(extras);
            if (extras.getClassLoader() == null) {
                intentT.setExtrasClassLoader(lVar.getClassLoader());
            }
        }
        if (intentT.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentT.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentT.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentT.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentT.getAction())) {
                lVar.startActivityForResult(intentT, i3, bundle);
                return;
            }
            g gVar = (g) intentT.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                p۰۴۵m2.j.c(gVar);
                lVar.startIntentSenderForResult(gVar.f۸۰۷۱h, i3, gVar.f۸۰۷۲i, gVar.f۸۰۷۳j, gVar.f۸۰۷۴k, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e3) {
                new Handler(Looper.getMainLooper()).post(new h(this, i3, e3, 1));
                return;
            }
        }
        String[] stringArrayExtra = intentT.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < stringArrayExtra.length; i4++) {
            if (TextUtils.isEmpty(stringArrayExtra[i4])) {
                throw new IllegalArgumentException(k.k(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i4], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i4));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
                if (!hashSet.contains(Integer.valueOf(i6))) {
                    strArr[i5] = stringArrayExtra[i6];
                    i5++;
                }
            }
        }
        T0.a.b(lVar, stringArrayExtra, i3);
    }
}
