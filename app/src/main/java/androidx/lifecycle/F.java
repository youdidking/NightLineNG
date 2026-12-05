package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p۰۸۱x1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۷۴۵۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۷۴۵۸b;

    public /* synthetic */ F(int i3, Object obj) {
        this.f۷۴۵۷a = i3;
        this.f۷۴۵۸b = obj;
    }

    @Override // p۰۸۱x1.d
    public final Bundle a() {
        switch (this.f۷۴۵۷a) {
            case 0:
                return G.a((G) this.f۷۴۵۸b);
            case 1:
                p۰۰۳b.l lVar = (p۰۰۳b.l) this.f۷۴۵۸b;
                p۰۴۵m2.j.f(lVar, "this$0");
                Bundle bundle = new Bundle();
                p۰۰۳b.j jVar = lVar.f۷۶۷۸p;
                jVar.getClass();
                LinkedHashMap linkedHashMap = jVar.f۷۶۶۱b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(jVar.f۷۶۶۳d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(jVar.f۷۶۶۶g));
                return bundle;
            default:
                Map mapE = ((Q.j) this.f۷۴۵۸b).e();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapE.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
