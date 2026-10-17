/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbpo;
import com.spire.presentation.packages.sprlwba;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprrgja;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprxt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprdqha
implements sprxt {
    private boolean spr_u201D_;
    private sprrgja spr_u2031_;

    public void spr_u2327__u2512_() {
        if (!sprdqha.spr_u2042__u222D__uFEFF__u2014_()) {
            sprdqha.spr_u203C__u222C__uFEFF__u2014_(this.spr_u2031_);
            throw new SecurityException(sprbpo.spr_u2156__u201C_((String)"\u0004_2\\#^`DgC0Y3S/\u0010%Q$[gD(\u0010(B.W.^&\\gD([\"^i"));
        }
        sprdqha.spr_u203C__u222C__uFEFF__u2014_(this.spr_u2031_);
        this.spr_u201D_ = true;
        sprxcja.spr_u2526__u232C__uFEFF__u2014_((Object)this);
    }

    private static /* synthetic */ boolean spr_u203C__u222C__uFEFF__u2014_(sprrgja arg0) {
        throw new sprrdia();
    }

    public void dispose() {
        if (!this.spr_u201D_) {
            this.spr_u2327__u2512_();
        }
    }

    private static /* synthetic */ boolean spr_u233A__u222C__uFEFF__u2014_(sprrgja arg0) {
        throw new sprrdia();
    }

    private static /* synthetic */ boolean spr_u2042__u222D__uFEFF__u2014_() {
        throw new sprrdia();
    }

    public sprdqha(sprrgja arg0) {
        sprrgja sprrgja2 = arg0;
        this.spr_u2031_ = sprdqha.spr_u2023__u222C__uFEFF__u2014_(sprrgja2);
        if (!sprdqha.spr_u233A__u222C__uFEFF__u2014_(sprrgja2)) {
            throw new SecurityException(sprlwba.spr_u2156__u201C_((String)"\u001b -#<!\u007f;x&5?==+ 6.,*x;7$=!v"));
        }
        this.spr_u201D_ = false;
    }

    private static /* synthetic */ sprrgja spr_u2023__u222C__uFEFF__u2014_(sprrgja arg0) {
        throw new sprrdia();
    }

    public void spr_u257A__u2502_(boolean arg0) {
        if (!this.spr_u201D_) {
            this.spr_u2327__u2512_();
        }
        if (arg0) {
            sprxcja.spr_u2526__u232C__uFEFF__u2014_((Object)this);
        }
    }
}

