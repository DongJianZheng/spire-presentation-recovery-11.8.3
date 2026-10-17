/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbki
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprxxd
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprbki;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprxxd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TileFlipMode
extends recovery.build.EnumBase<TileFlipMode> {
    public static final /* enum */ TileFlipMode UN_DEFINED = new TileFlipMode(sprxxd.spr_u2156__u201C_("2$8.\",.$\"."), 0, sprbki.spr_u2156__u201C_("V(\\\u0002f j(f\""), -1);
    public static final /* enum */ TileFlipMode VERTICAL;
    public static final /* enum */ TileFlipMode HORIZONTAL_AND_VERTICAL;
    private String spr_u203C_;
    public static final /* enum */ TileFlipMode HORIZONTAL;
    public static final /* enum */ TileFlipMode NONE;
    private static final /* synthetic */ TileFlipMode[] spr_u201D_;
    private int spr_u2031_;

    public String getName() {
        return this.spr_u203C_;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    static {
        NONE = new TileFlipMode(sprxxd.spr_u2156__u201C_(")%)/"), 1, sprbki.spr_u2156__u201C_("M)m#"), 0);
        HORIZONTAL = new TileFlipMode(sprxxd.spr_u2156__u201C_("/%5#=%)>&&"), 2, "Horizontal", 1);
        VERTICAL = new TileFlipMode(sprbki.spr_u2156__u201C_("U\u0003Q\u0012J\u0005B\n"), 3, "Vertical", 2);
        HORIZONTAL_AND_VERTICAL = new TileFlipMode(sprxxd.spr_u2156__u201C_("\"(8.0($3++5&$#51/5>.)&&"), 4, sprbki.spr_u2156__u201C_("\u000el4j<l(w'o\u0019B(g\u0019U#q2j%b*"), 3);
        TileFlipMode[] tileFlipModeArray = new TileFlipMode[5];
        tileFlipModeArray[0] = UN_DEFINED;
        tileFlipModeArray[1] = NONE;
        tileFlipModeArray[2] = HORIZONTAL;
        tileFlipModeArray[3] = VERTICAL;
        tileFlipModeArray[4] = HORIZONTAL_AND_VERTICAL;
        spr_u201D_ = tileFlipModeArray;
    }

    public static TileFlipMode getTileFlipModeFromValue(long value) {
        int a;
        TileFlipMode[] a2 = TileFlipMode.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprxxd.spr_u2156__u201C_(")\u0005G\u0002\u0006\u001c\u0002J\u0013\u0002\u000e\u0019G\u0019\u001e\u0007\u0005\u0005\u000b\u0005\u0000\u00133\u0013\u0017\u000f"));
    }

    public static TileFlipMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TileFlipMode.class, name);
    }

    private TileFlipMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static TileFlipMode[] values() {
        return (TileFlipMode[])spr_u201D_.clone();
    }
}

