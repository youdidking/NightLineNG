package U;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AutofillManager$AutofillCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f۶۵۲۴a = new f();

    public final void a(a aVar) {
        aVar.f۶۵۲۱c.registerCallback(d.m(this));
    }

    public final void b(a aVar) {
        aVar.f۶۵۲۱c.unregisterCallback(d.m(this));
    }

    public final void onAutofillEvent(View view, int i3, int i4) {
        String str;
        super.onAutofillEvent(view, i3, i4);
        if (i4 == 1) {
            str = "Autofill popup was shown.";
        } else if (i4 != 2) {
            str = i4 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account";
        } else {
            str = "Autofill popup was hidden.";
        }
        Log.d("Autofill Status", str);
    }
}
