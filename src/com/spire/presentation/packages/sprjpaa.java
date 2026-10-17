/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprsly
 *  com.spire.presentation.packages.sprtkc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprsly;
import com.spire.presentation.packages.sprtkc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjpaa
extends recovery.build.EnumBase<sprjpaa> {
    public static final /* enum */ sprjpaa spr_u00A9_;
    public static final /* enum */ sprjpaa spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprjpaa spr_u201C_;
    public static final /* enum */ sprjpaa spr_u2018_;
    public static final /* enum */ sprjpaa spr_u2020_;
    public static final /* enum */ sprjpaa spr_u2026_;
    private int spr_u203C_;
    private static final /* synthetic */ sprjpaa[] spr_u201D_;
    public static final /* enum */ sprjpaa spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    private sprjpaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprjpaa[] values() {
        return (sprjpaa[])spr_u201D_.clone();
    }

    static {
        spr_u2020_ = new sprjpaa(sprsly.spr_u2156__u201C_("9=97"), 0, sprtkc.spr_u2156__u201C_("\u0015T5^"), 0);
        spr_u2026_ = new sprjpaa(sprsly.spr_u2156__u201C_("39;:3#7(0.-6>;-;7!7;!"), 1, sprtkc.spr_u2156__u201C_("z5R6Z/^\u0004y\"d\u001aW7d\u0017^-^7H"), 1);
        spr_u2019_ = new sprjpaa(sprsly.spr_u2156__u201C_("6<>?6&2-5+(4> $&(>2$2>"), 2, sprtkc.spr_u2156__u201C_("\u001aU2V:O>d\u0019B\u0004}2I(O\u0004w>M>W"), 2);
        spr_u201C_ = new sprjpaa(sprsly.spr_u2156__u201C_("39;:3#7(0.-$74=96(>2$2>"), 3, sprtkc.spr_u2156__u201C_("z5R6Z/^\u0004y\"d\b^8T5_\u0004w>M>W"), 3);
        spr_u2018_ = new sprjpaa(sprsly.spr_u2156__u201C_("6<>?6&2-5+(&?;%6(>2$2>"), 4, sprtkc.spr_u2156__u201C_("\u001aU2V:O>d\u0019B\u0004o3R)_\u0004w>M>W"), 4);
        spr_u2031_ = new sprjpaa(sprsly.spr_u2156__u201C_("39;:3#7(0.-1=\" #:(>2$2>"), 5, sprtkc.spr_u2156__u201C_("z5R6Z/^\u0004y\"d\u001dT.I/S\u0004w>M>W"), 5);
        spr_u00A9_ = new sprjpaa(sprsly.spr_u2156__u201C_("6<>?6&2-5+(4>4#:(>2$2>"), 6, sprtkc.spr_u2156__u201C_("\u001aU2V:O>d\u0019B\u0004}2]/S\u0004w>M>W"), 6);
        sprjpaa[] sprjpaaArray = new sprjpaa[7];
        sprjpaaArray[0] = spr_u2020_;
        sprjpaaArray[1] = spr_u2026_;
        sprjpaaArray[2] = spr_u2019_;
        sprjpaaArray[3] = spr_u201C_;
        sprjpaaArray[4] = spr_u2018_;
        sprjpaaArray[5] = spr_u2031_;
        sprjpaaArray[6] = spr_u00A9_;
        spr_u201D_ = sprjpaaArray;
    }

    public static sprjpaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjpaa.class, name);
    }

    public static sprjpaa spr_u2503__u3180_(long value) {
        int a;
        sprjpaa[] a2 = sprjpaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsly.spr_u2156__u201C_("9\u001dW\u001a\u0016\u0004\u0012R\u0003\u001a\u001e\u0001W\u0001\u0003\u0000\u001e\u001c\u00103\u001b\u001b\u0010\u001c\u001a\u0017\u0019\u0006"));
    }
}

