package D0;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p۰۳۶k0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BreakIterator f۸۲۸j;

    public d(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f۸۲۸j = characterInstance;
    }

    @Override // p۰۳۶k0.c
    public final int n0(int i3) {
        return this.f۸۲۸j.following(i3);
    }

    @Override // p۰۳۶k0.c
    public final int w0(int i3) {
        return this.f۸۲۸j.preceding(i3);
    }
}
