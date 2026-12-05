package p۰۸۷z;

import B.Z;
import B0.I;
import H0.C۰۲۲۶a;
import H0.C۰۲۳۲g;
import H0.C۰۲۳۳h;
import H0.InterfaceC۰۲۳۴i;
import H0.k;
import H0.l;
import H0.x;
import H0.y;
import H0.z;
import Z1.n;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p۰۴۲m.q0;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.T0;
import p۰۶۷t2.i;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f۱۲۲۵۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۲۲۵۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f۱۲۲۶۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z f۱۲۲۶۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T0 f۱۲۲۶۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۱۲۲۶۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H0.A f۱۲۲۶۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۲۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۲۲۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f۱۲۲۶۷j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۱۲۲۶۸k = true;

    public A(H0.A a3, q0 q0Var, boolean z3, O o3, Z z4, T0 t3) {
        this.f۱۲۲۵۸a = q0Var;
        this.f۱۲۲۵۹b = z3;
        this.f۱۲۲۶۰c = o3;
        this.f۱۲۲۶۱d = z4;
        this.f۱۲۲۶۲e = t3;
        this.f۱۲۲۶۴g = a3;
    }

    public final void a(InterfaceC۰۲۳۴i r3) {
        this.f۱۲۲۶۳f++;
        try {
            this.f۱۲۲۶۷j.add(r3);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i3 = this.f۱۲۲۶۳f - 1;
        this.f۱۲۲۶۳f = i3;
        if (i3 == 0) {
            ArrayList arrayList = this.f۱۲۲۶۷j;
            if (!arrayList.isEmpty()) {
                ((y) this.f۱۲۲۵۸a.f۹۱۷۰h).f۱۲۳۳۵c.i(n.A0(arrayList));
                arrayList.clear();
            }
        }
        return this.f۱۲۲۶۳f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        this.f۱۲۲۶۳f++;
        return true;
    }

    public final void c(int i3) {
        sendKeyEvent(new KeyEvent(0, i3));
        sendKeyEvent(new KeyEvent(1, i3));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i3) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f۱۲۲۶۷j.clear();
        this.f۱۲۲۶۳f = 0;
        this.f۱۲۲۶۸k = false;
        y yVar = (y) this.f۱۲۲۵۸a.f۹۱۷۰h;
        int size = yVar.f۱۲۳۴۲j.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList = yVar.f۱۲۳۴۲j;
            if (j.a(((WeakReference) arrayList.get(i3)).get(), this)) {
                arrayList.remove(i3);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z3 = this.f۱۲۲۶۸k;
        return z3 ? this.f۱۲۲۵۹b : z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i3) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            a(new C۰۲۲۶a(String.valueOf(charSequence), i3));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i3, int i4) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        a(new C۰۲۳۲g(i3, i4));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i3, int i4) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        a(new C۰۲۳۳h(i3, i4));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        a(new k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i3) {
        H0.A a3 = this.f۱۲۲۶۴g;
        return TextUtils.getCapsMode(a3.f۲۹۱۹a.f۴۶۳a, I.e(a3.f۲۹۲۰b), i3);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i3) {
        boolean z3 = (i3 & 1) != 0;
        this.f۱۲۲۶۶i = z3;
        if (z3) {
            this.f۱۲۲۶۵h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return i.a(this.f۱۲۲۶۴g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i3) {
        if (I.b(this.f۱۲۲۶۴g.f۲۹۲۰b)) {
            return null;
        }
        return a.Y(this.f۱۲۲۶۴g).f۴۶۳a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i3, int i4) {
        return a.a0(this.f۱۲۲۶۴g, i3).f۴۶۳a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i3, int i4) {
        return a.b0(this.f۱۲۲۶۴g, i3).f۴۶۳a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i3) {
        int i4;
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            z3 = false;
            switch (i3) {
                case R.id.selectAll:
                    a(new z(0, this.f۱۲۲۶۴g.f۲۹۱۹a.f۴۶۳a.length()));
                    break;
                case R.id.cut:
                    i4 = 277;
                    c(i4);
                    break;
                case R.id.copy:
                    i4 = 278;
                    c(i4);
                    break;
                case R.id.paste:
                    i4 = 279;
                    c(i4);
                    break;
            }
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i3) {
        int i4;
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            z3 = true;
            if (i3 != 0) {
                switch (i3) {
                    case 2:
                        i4 = 2;
                        break;
                    case 3:
                        i4 = 3;
                        break;
                    case 4:
                        i4 = 4;
                        break;
                    case 5:
                        i4 = 6;
                        break;
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        i4 = 7;
                        break;
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        i4 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i3);
                        i4 = 1;
                        break;
                }
            } else {
                i4 = 1;
            }
            ((y) this.f۱۲۲۵۸a.f۹۱۷۰h).f۱۲۳۳۶d.i(new l(i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            g.f۱۲۲۹۲a.a(this.f۱۲۲۶۰c, this.f۱۲۲۶۱d, handwritingGesture, this.f۱۲۲۶۲e, executor, intConsumer, new C۰۷۶۶a(17, this));
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return g.f۱۲۲۹۲a.b(this.f۱۲۲۶۰c, this.f۱۲۲۶۱d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z3) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i3) {
        boolean z3;
        boolean z4;
        boolean z5;
        v vVar;
        boolean z6 = this.f۱۲۲۶۸k;
        if (!z6) {
            return z6;
        }
        boolean z7 = false;
        boolean z8 = (i3 & 1) != 0;
        boolean z9 = (i3 & 2) != 0;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            z4 = (i3 & 16) != 0;
            z5 = (i3 & 8) != 0;
            boolean z10 = (i3 & 4) != 0;
            if (i4 >= 34 && (i3 & 32) != 0) {
                z7 = true;
            }
            if (z4 || z5 || z10 || z7) {
                z3 = z7;
                z7 = z10;
            } else {
                if (i4 >= 34) {
                    z3 = true;
                    z7 = true;
                } else {
                    z3 = z7;
                    z7 = true;
                }
                z4 = z7;
            }
            vVar = ((y) this.f۱۲۲۵۸a.f۹۱۷۰h).f۱۲۳۴۵m;
            synchronized (vVar.f۱۲۳۱۶c) {
                try {
                    vVar.f۱۲۳۱۹f = z4;
                    vVar.f۱۲۳۲۰g = z5;
                    vVar.f۱۲۳۲۱h = z7;
                    vVar.f۱۲۳۲۲i = z3;
                    if (z8) {
                        vVar.f۱۲۳۱۸e = true;
                        if (vVar.f۱۲۳۲۳j != null) {
                            vVar.a();
                        }
                    }
                    vVar.f۱۲۳۱۷d = z9;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z3 = false;
        z4 = true;
        z5 = z4;
        vVar = ((y) this.f۱۲۲۵۸a.f۹۱۷۰h).f۱۲۳۴۵m;
        synchronized (vVar.f۱۲۳۱۶c) {
            vVar.f۱۲۳۱۹f = z4;
            vVar.f۱۲۳۲۰g = z5;
            vVar.f۱۲۳۲۱h = z7;
            vVar.f۱۲۳۲۲i = z3;
            if (z8) {
                vVar.f۱۲۳۱۸e = true;
                if (vVar.f۱۲۳۲۳j != null) {
                    vVar.a();
                }
            }
            vVar.f۱۲۳۱۷d = z9;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        ((BaseInputConnection) ((y) this.f۱۲۲۵۸a.f۹۱۷۰h).f۱۲۳۴۳k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i3, int i4) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            a(new x(i3, i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i3) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (z3) {
            a(new y(String.valueOf(charSequence), i3));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i3, int i4) {
        boolean z3 = this.f۱۲۲۶۸k;
        if (!z3) {
            return z3;
        }
        a(new z(i3, i4));
        return true;
    }
}
