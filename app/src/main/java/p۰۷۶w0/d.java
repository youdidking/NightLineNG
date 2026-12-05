package p۰۷۶w0;

import I1.C۰۲۷۴h0;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;
import p۰۶۵t0.G0;
import p۰۶۵t0.K;
import p۰۶۹u0.a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۱۱۶۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f۱۱۶۴۵b;

    public d(ContentCaptureSession contentCaptureSession, View view) {
        this.f۱۱۶۴۴a = contentCaptureSession;
        this.f۱۱۶۴۵b = view;
    }

    public final AutofillId a(long j3) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionB = G0.b(this.f۱۱۶۴۴a);
        C۰۲۷۴h0 r3 = a.f(this.f۱۱۶۴۵b);
        Objects.requireNonNull(r3);
        return b.a(contentCaptureSessionB, K.a(r3.f۳۷۲۹h), j3);
    }
}
