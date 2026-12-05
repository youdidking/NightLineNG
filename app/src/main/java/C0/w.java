package C0;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class w implements C {
    @Override // C0.C
    public StaticLayout a(D d3) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(d3.f۶۴۶a, d3.f۶۴۷b, d3.f۶۴۸c, d3.f۶۴۹d, d3.f۶۵۰e);
        builderObtain.setTextDirection(d3.f۶۵۱f);
        builderObtain.setAlignment(d3.f۶۵۲g);
        builderObtain.setMaxLines(d3.f۶۵۳h);
        builderObtain.setEllipsize(d3.f۶۵۴i);
        builderObtain.setEllipsizedWidth(d3.f۶۵۵j);
        builderObtain.setLineSpacing(d3.f۶۵۷l, d3.f۶۵۶k);
        builderObtain.setIncludePad(d3.f۶۵۹n);
        builderObtain.setBreakStrategy(d3.f۶۶۱p);
        builderObtain.setHyphenationFrequency(d3.f۶۶۴s);
        builderObtain.setIndents(d3.f۶۶۵t, d3.f۶۶۶u);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            x.a(builderObtain, d3.f۶۵۸m);
        }
        if (i3 >= 28) {
            z.a(builderObtain, d3.f۶۶۰o);
        }
        if (i3 >= 33) {
            A.b(builderObtain, d3.f۶۶۲q, d3.f۶۶۳r);
        }
        return builderObtain.build();
    }
}
