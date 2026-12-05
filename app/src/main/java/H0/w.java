package H0;

import B.X;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f۳۰۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۳۰۰۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۳۰۰۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public A f۳۰۰۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۳۰۰۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۳۰۰۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f۳۰۰۷g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۳۰۰۸h = true;

    public w(A a3, X x3, boolean z3) {
        this.f۳۰۰۱a = x3;
        this.f۳۰۰۲b = z3;
        this.f۳۰۰۴d = a3;
    }

    public final void a(InterfaceC۰۲۳۴i r3) {
        this.f۳۰۰۳c++;
        try {
            this.f۳۰۰۷g.add(r3);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i3 = this.f۳۰۰۳c - 1;
        this.f۳۰۰۳c = i3;
        if (i3 == 0) {
            ArrayList arrayList = this.f۳۰۰۷g;
            if (!arrayList.isEmpty()) {
                ((D) this.f۳۰۰۱a.f۲۳۱h).f۲۹۳۳e.i(Z1.n.A0(arrayList));
                arrayList.clear();
            }
        }
        return this.f۳۰۰۳c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z3 = this.f۳۰۰۸h;
        if (!z3) {
            return z3;
        }
        this.f۳۰۰۳c++;
        return true;
    }

    public final void c(int i3) {
        sendKeyEvent(new KeyEvent(0, i3));
        sendKeyEvent(new KeyEvent(1, i3));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i3) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f۳۰۰۷g.clear();
        this.f۳۰۰۳c = 0;
        this.f۳۰۰۸h = false;
        D d3 = (D) this.f۳۰۰۱a.f۲۳۱h;
        int size = d3.f۲۹۳۷i.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList = d3.f۲۹۳۷i;
            if (p۰۴۵m2.j.a(((WeakReference) arrayList.get(i3)).get(), this)) {
                arrayList.remove(i3);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z3 = this.f۳۰۰۸h;
        return z3 ? this.f۳۰۰۲b : z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i3) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            a(new C۰۲۲۶a(String.valueOf(charSequence), i3));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i3, int i4) {
        boolean z3 = this.f۳۰۰۸h;
        if (!z3) {
            return z3;
        }
        a(new C۰۲۳۲g(i3, i4));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i3, int i4) {
        boolean z3 = this.f۳۰۰۸h;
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
        boolean z3 = this.f۳۰۰۸h;
        if (!z3) {
            return z3;
        }
        a(new k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i3) {
        A a3 = this.f۳۰۰۴d;
        return TextUtils.getCapsMode(a3.f۲۹۱۹a.f۴۶۳a, B0.I.e(a3.f۲۹۲۰b), i3);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i3) {
        boolean z3 = (i3 & 1) != 0;
        this.f۳۰۰۶f = z3;
        if (z3) {
            this.f۳۰۰۵e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return p۰۳۶k0.c.A0(this.f۳۰۰۴d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i3) {
        if (B0.I.b(this.f۳۰۰۴d.f۲۹۲۰b)) {
            return null;
        }
        return p۰۵۳o2.a.Y(this.f۳۰۰۴d).f۴۶۳a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i3, int i4) {
        return p۰۵۳o2.a.a0(this.f۳۰۰۴d, i3).f۴۶۳a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i3, int i4) {
        return p۰۵۳o2.a.b0(this.f۳۰۰۴d, i3).f۴۶۳a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i3) {
        int i4;
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            z3 = false;
            switch (i3) {
                case R.id.selectAll:
                    a(new z(0, this.f۳۰۰۴d.f۲۹۱۹a.f۴۶۳a.length()));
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
        boolean z3 = this.f۳۰۰۸h;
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
            ((D) this.f۳۰۰۱a.f۲۳۱h).f۲۹۳۴f.i(new l(i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            return true;
        }
        return z3;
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
        C۰۲۳۰e r4;
        boolean z6 = this.f۳۰۰۸h;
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
            r4 = ((D) this.f۳۰۰۱a.f۲۳۱h).f۲۹۴۰l;
            synchronized (r4.f۲۹۶۲c) {
                try {
                    r4.f۲۹۶۵f = z4;
                    r4.f۲۹۶۶g = z5;
                    r4.f۲۹۶۷h = z7;
                    r4.f۲۹۶۸i = z3;
                    if (z8) {
                        r4.f۲۹۶۴e = true;
                        if (r4.f۲۹۶۹j != null) {
                            r4.a();
                        }
                    }
                    r4.f۲۹۶۳d = z9;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z3 = false;
        z4 = true;
        z5 = z4;
        r4 = ((D) this.f۳۰۰۱a.f۲۳۱h).f۲۹۴۰l;
        synchronized (r4.f۲۹۶۲c) {
            r4.f۲۹۶۵f = z4;
            r4.f۲۹۶۶g = z5;
            r4.f۲۹۶۷h = z7;
            r4.f۲۹۶۸i = z3;
            if (z8) {
                r4.f۲۹۶۴e = true;
                if (r4.f۲۹۶۹j != null) {
                    r4.a();
                }
            }
            r4.f۲۹۶۳d = z9;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f۳۰۰۸h;
        if (!z3) {
            return z3;
        }
        ((BaseInputConnection) ((D) this.f۳۰۰۱a.f۲۳۱h).f۲۹۳۸j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i3, int i4) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            a(new x(i3, i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i3) {
        boolean z3 = this.f۳۰۰۸h;
        if (z3) {
            a(new y(String.valueOf(charSequence), i3));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i3, int i4) {
        boolean z3 = this.f۳۰۰۸h;
        if (!z3) {
            return z3;
        }
        a(new z(i3, i4));
        return true;
    }
}
