package p۰۸۷z;

import I0.a;
import I0.b;
import Z1.p;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f۱۲۳۴۶a = new z();

    public final void a(EditorInfo editorInfo, b bVar) {
        if (j.a(bVar, b.f۳۳۹۷j)) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(p.W(bVar));
        Iterator it = bVar.f۳۳۹۸h.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).f۳۳۹۶a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
