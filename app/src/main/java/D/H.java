package D;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class H extends RippleDrawable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۷۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۰۱a0.u f۷۳۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f۷۳۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۷۳۶k;

    public H(boolean z3) {
        super(ColorStateList.valueOf(-16777216), null, z3 ? new ColorDrawable(-1) : null);
        this.f۷۳۳h = z3;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f۷۳۳h) {
            this.f۷۳۶k = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f۷۳۶k = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f۷۳۶k;
    }
}
