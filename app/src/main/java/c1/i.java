package c1;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public class i extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f۷۹۰۹a;

    public i(s sVar) {
        this.f۷۹۰۹a = sVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
        h hVarV = this.f۷۹۰۹a.v(i3);
        if (hVarV == null) {
            return null;
        }
        return hVarV.f۷۹۰۶a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i3) {
        this.f۷۹۰۹a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i3) {
        h hVarY = this.f۷۹۰۹a.y();
        if (hVarY == null) {
            return null;
        }
        return hVarY.f۷۹۰۶a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i3, int i4, Bundle bundle) {
        return this.f۷۹۰۹a.K(i3, i4, bundle);
    }
}
