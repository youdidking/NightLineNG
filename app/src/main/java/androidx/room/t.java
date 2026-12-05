package androidx.room;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f۷۶۰۴a;

    public t(int i3) {
        switch (i3) {
            case 1:
                this.f۷۶۰۴a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f۷۶۰۴a = new LinkedHashMap();
                break;
        }
    }

    public void a(v1.a... aVarArr) {
        p۰۴۵m2.j.f(aVarArr, "migrations");
        for (v1.a aVar : aVarArr) {
            int i3 = aVar.startVersion;
            int i4 = aVar.endVersion;
            LinkedHashMap linkedHashMap = this.f۷۶۰۴a;
            Integer numValueOf = Integer.valueOf(i3);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i4))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i4)) + " with " + aVar);
            }
            treeMap2.put(Integer.valueOf(i4), aVar);
        }
    }
}
