package H0;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public class q extends p {
    @Override // H0.p, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        InputConnection inputConnection = this.f۲۹۹۸b;
        if (inputConnection != null) {
            return ((p۰۸۷z.A) inputConnection).commitContent(inputContentInfo, i3, bundle);
        }
        return false;
    }
}
