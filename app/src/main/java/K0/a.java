package K0;

import I0.b;
import J0.e;
import Z1.p;
import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f۴۲۶۴a = new a();

    public final Object a(b bVar) {
        ArrayList arrayList = new ArrayList(p.W(bVar));
        Iterator it = bVar.f۳۳۹۸h.iterator();
        while (it.hasNext()) {
            arrayList.add(((I0.a) it.next()).f۳۳۹۶a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(e eVar, b bVar) {
        ArrayList arrayList = new ArrayList(p.W(bVar));
        Iterator it = bVar.f۳۳۹۸h.iterator();
        while (it.hasNext()) {
            arrayList.add(((I0.a) it.next()).f۳۳۹۶a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        eVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
