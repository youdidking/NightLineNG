package p۰۴۰l1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.InterfaceC۰۴۹۲e;
import androidx.lifecycle.InterfaceC۰۵۰۶t;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC۰۴۹۲e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۵۰۸v f۸۸۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f۸۸۸۷i;

    public j(EmojiCompatInitializer emojiCompatInitializer, C۰۵۰۸v r3) {
        this.f۸۸۸۷i = emojiCompatInitializer;
        this.f۸۸۸۶h = r3;
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۲e
    public final void b(InterfaceC۰۵۰۶t r4) {
        this.f۸۸۸۷i.getClass();
        (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new l(), 500L);
        this.f۸۸۸۶h.f(this);
    }
}
