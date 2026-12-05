package U;

import C0.AbstractC۰۰۵۲h;
import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f۶۵۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f۶۵۲۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f۶۵۲۱c;

    public a(View view, g gVar) {
        this.f۶۵۱۹a = view;
        this.f۶۵۲۰b = gVar;
        AutofillManager autofillManagerD = AbstractC۰۰۵۲h.d(view.getContext().getSystemService(AbstractC۰۰۵۲h.f()));
        if (autofillManagerD == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.f۶۵۲۱c = autofillManagerD;
        view.setImportantForAutofill(1);
    }
}
