/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhvca;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprtuca;
import com.spire.presentation.packages.sprwko;
import com.spire.presentation.packages.sprytca;
import java.util.ArrayList;
import java.util.List;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprnwca
extends sprytca {
    public int spr_u251D__u2018_(char[] arg0, int arg1, int arg2, boolean arg3) {
        sprhvca sprhvca2;
        int n = 0;
        sprhvca sprhvca3 = sprhvca2 = new sprhvca(arg0, arg1, arg2, arg3);
        while (sprhvca3.spr_u201D_ < sprhvca2.spr_u203C_) {
            char c = sprhvca2.spr_u2031_[sprhvca2.spr_u201D_++];
            n += this.spr_u251C__u215B_(sprhvca2, c);
            sprhvca3 = sprhvca2;
        }
        return n;
    }

    private /* synthetic */ int spr_u251C__u215B_(sprhvca arg0, char arg1) {
        int n;
        if (this.spr_u244A__u215C_(arg1)) {
            return 1;
        }
        if (this.spr_u00A9__u215C_(arg1)) {
            return 2;
        }
        if (this.spr_u2511__u215B_(arg1)) {
            return 3;
        }
        sprhvca sprhvca2 = arg0;
        if (sprhvca2.spr_u201D_ < sprhvca2.spr_u203C_) {
            char c = arg1;
            sprhvca sprhvca3 = arg0;
            n = sprhvca3.spr_u2031_[sprhvca3.spr_u201D_];
            if (sprmbka.spr_u00B6__u2447__uFEFF__u2014_((char)c, (char)n)) {
                ++arg0.spr_u201D_;
                return 4;
            }
        }
        List<Character> list = this.spr_u252B__u215B_(arg1, arg0.spr_u201D_);
        n = 0;
        for (Character c : list) {
            if (this.spr_u244A__u215C_(c.charValue())) {
                ++n;
                continue;
            }
            if (this.spr_u00A9__u215C_(c.charValue())) {
                n += 2;
                continue;
            }
            if (this.spr_u2511__u215B_(c.charValue())) {
                n += 3;
                continue;
            }
            n += 4;
        }
        return n;
    }

    private /* synthetic */ void spr_u2578__u215B_(sprtuca arg0, char arg1) {
        this.spr_u2520__u215A_(arg0, arg1);
    }

    private /* synthetic */ boolean spr_u244A__u215C_(char arg0) {
        return arg0 < '\u0080';
    }

    public sprnwca(sprwko arg0) {
        super(arg0);
    }

    public void spr_u203C__u215C_(sprtuca arg0, int arg1) {
        char c = (char)arg1;
        if (this.spr_u244A__u215C_(c)) {
            this.spr_u258F__u215B_(arg0, c);
            return;
        }
        if (this.spr_u00A9__u215C_(c)) {
            this.spr_u2533__u215B_(arg0, c);
            return;
        }
        sprnwca sprnwca2 = this;
        if (this.spr_u2511__u215B_(c)) {
            sprnwca2.spr_uFE3C__u215C_(arg0, c);
            return;
        }
        sprnwca2.spr_u2578__u215B_(arg0, c);
    }

    private /* synthetic */ List<Character> spr_u252B__u215B_(char arg0, int arg1) {
        ArrayList<Character> arrayList = new ArrayList<Character>();
        if (((sprnbda)this).spr_u2031_.spr_uFE34__u2519_(arg0, arg1)) {
            sprnwca sprnwca2 = this;
            while (((sprnbda)sprnwca2).spr_u2031_.spr_u257A__u21C6_() > 0) {
                sprnwca sprnwca3 = this;
                sprnwca2 = sprnwca3;
                arrayList.add(Character.valueOf(((sprnbda)sprnwca3).spr_u2031_.spr_u00B6__u2516_()));
            }
            ((sprnbda)this).spr_u2031_.spr_u2504_();
        }
        return arrayList;
    }

    public void spr_u250C__u215C_(sprtuca arg0, char arg1, char arg2) {
        int n = Character.toCodePoint(arg1, arg2);
        sprtuca sprtuca2 = arg0;
        sprtuca sprtuca3 = arg0;
        sprtuca3.spr_u25A0__u215B_((byte)(0xF0 | n >> 18));
        sprtuca3.spr_u25A0__u215B_((byte)(0x80 | n >> 12 & 0x3F));
        sprtuca2.spr_u25A0__u215B_((byte)(0x80 | n >> 6 & 0x3F));
        sprtuca2.spr_u25A0__u215B_((byte)(0x80 | n & 0x3F));
    }

    private /* synthetic */ boolean spr_u2511__u215B_(char arg0) {
        return !sprmbka.spr_u2109__u252A_((char)arg0);
    }

    private /* synthetic */ void spr_u258F__u215B_(sprtuca arg0, char arg1) {
        arg0.spr_u25A0__u215B_((byte)arg1);
    }

    /*
     * WARNING - void declaration
     */
    private void spr_u2533__u215B_(sprtuca output, char value) {
        output.spr_u25A0__u215B_((byte)(0xC0 | value >> 6));
        output.spr_u25A0__u215B_((byte)(0x80 | value & 0x3F));
    }

    private /* synthetic */ boolean spr_u00A9__u215C_(char arg0) {
        return arg0 < '\u0800';
    }

    public int spr_u21A1__u215B_(int arg0) {
        return (arg0 + 1) * 3;
    }

    /*
     * WARNING - void declaration
     */
    private void spr_uFE3C__u215C_(sprtuca output, char value) {
        output.spr_u25A0__u215B_((byte)(0xE0 | value >> 12));
        output.spr_u25A0__u215B_((byte)(0x80 | value >> 6 & 0x3F));
        output.spr_u25A0__u215B_((byte)(0x80 | value & 0x3F));
    }

    public void spr_u215B__u215A_(sprtuca arg0) {
        char c;
        if (this.spr_u244A__u215C_(c = arg0.spr_u2018_[arg0.spr_u2020_++])) {
            this.spr_u258F__u215B_(arg0, c);
            return;
        }
        if (this.spr_u00A9__u215C_(c)) {
            this.spr_u2533__u215B_(arg0, c);
            return;
        }
        sprnwca sprnwca2 = this;
        if (this.spr_u2511__u215B_(c)) {
            sprnwca2.spr_uFE3C__u215C_(arg0, c);
            return;
        }
        sprnwca2.spr_u2578__u215B_(arg0, c);
    }
}

