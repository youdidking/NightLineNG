package c1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۷۸۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f۷۸۹۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۷۸۹۳c;

    public a(int i3, h hVar, int i4) {
        this.f۷۸۹۱a = i3;
        this.f۷۸۹۲b = hVar;
        this.f۷۸۹۳c = i4;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f۷۸۹۱a);
        this.f۷۸۹۲b.f۷۹۰۶a.performAction(this.f۷۸۹۳c, bundle);
    }
}
