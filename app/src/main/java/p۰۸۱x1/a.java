package p۰۸۱x1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f۱۲۱۴۱a;

    public a(e eVar) {
        j.f(eVar, "registry");
        this.f۱۲۱۴۱a = new LinkedHashSet();
        eVar.d("androidx.savedstate.Restarter", this);
    }

    @Override // p۰۸۱x1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f۱۲۱۴۱a));
        return bundle;
    }
}
