package p۰۶۶t1;

import Q.c;
import androidx.lifecycle.G;
import androidx.lifecycle.O;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۱۱۴۵۲b = "SaveableStateHolder_BackStackEntryKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f۱۱۴۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f۱۱۴۵۴d;

    public a(G g3) {
        Object obj;
        LinkedHashMap linkedHashMap = g3.f۷۴۶۰a;
        try {
            obj = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            H.h(g3.f۷۴۶۲c.remove("SaveableStateHolder_BackStackEntryKey"));
            g3.f۷۴۶۳d.remove("SaveableStateHolder_BackStackEntryKey");
            obj = null;
        }
        UUID uuidRandomUUID = (UUID) obj;
        if (uuidRandomUUID == null) {
            uuidRandomUUID = UUID.randomUUID();
            g3.b(uuidRandomUUID, this.f۱۱۴۵۲b);
        }
        this.f۱۱۴۵۳c = uuidRandomUUID;
    }

    @Override // androidx.lifecycle.O
    public final void c() {
        WeakReference weakReference = this.f۱۱۴۵۴d;
        if (weakReference == null) {
            j.j("saveableStateHolderRef");
            throw null;
        }
        c cVar = (c) weakReference.get();
        if (cVar != null) {
            cVar.b(this.f۱۱۴۵۳c);
        }
        WeakReference weakReference2 = this.f۱۱۴۵۴d;
        if (weakReference2 != null) {
            weakReference2.clear();
        } else {
            j.j("saveableStateHolderRef");
            throw null;
        }
    }
}
