package com.thinkup.basead.ui.specialnote;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class SimpleSpecialNoteView extends BaseSpecialNoteView {
    public SimpleSpecialNoteView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.specialnote.BaseSpecialNoteView
    public final void m() {
        setOrientation(0);
        int iO = o0o.o(getContext(), 5.0f);
        setPadding(iO, 0, iO, 0);
        setGravity(16);
        setBackgroundColor(Color.parseColor("#80000000"));
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_special_note_simple", "layout"), (ViewGroup) this, true);
        this.n0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_special_countdown_text", "id"));
        this.no = (TextView) findViewById(o0o.o(getContext(), "myoffer_special_cancel_text", "id"));
    }

    @Override // com.thinkup.basead.ui.specialnote.BaseSpecialNoteView
    public final void n() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, getMeasuredHeight(), 0.0f);
        translateAnimation.setDuration(500L);
        startAnimation(translateAnimation);
        super.n();
    }

    @Override // com.thinkup.basead.ui.specialnote.BaseSpecialNoteView
    public final void o() {
        this.nm = getContext().getString(o0o.o(o0n.m().on(), "myoffer_special_note_delay_click_simple", "string"));
    }

    @Override // com.thinkup.basead.ui.specialnote.BaseSpecialNoteView
    public final boolean o0() {
        return true;
    }

    public SimpleSpecialNoteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
