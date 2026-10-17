/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprdxba
 *  com.spire.presentation.packages.spryzha
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdxba;
import com.spire.presentation.packages.spryzha;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartShapeType
extends recovery.build.EnumBase<ChartShapeType> {
    public static final /* enum */ ChartShapeType CONE;
    public static final /* enum */ ChartShapeType PYRAMID;
    public static final /* enum */ ChartShapeType BOX;
    public static final /* enum */ ChartShapeType PYRAMID_TO_MAXIMUM;
    private int spr_u203C_;
    public static final /* enum */ ChartShapeType CYLINDER;
    public static final /* enum */ ChartShapeType CONE_TO_MAX;
    private static final /* synthetic */ ChartShapeType[] spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ ChartShapeType NONE;

    static {
        NONE = new ChartShapeType(spryzha.spr_u2156__u201C_("Q#Q)"), 0, sprdxba.spr_u2156__u201C_("~\u0002^\b"), -1);
        BOX = new ChartShapeType(spryzha.spr_u2156__u201C_(".P4"), 1, sprdxba.spr_u2156__u201C_("/_\u0015"), 0);
        CONE = new ChartShapeType(spryzha.spr_u2156__u201C_("\\#Q)"), 2, sprdxba.spr_u2156__u201C_("s\u0002^\b"), 1);
        CONE_TO_MAX = new ChartShapeType(spryzha.spr_u2156__u201C_("/P\"Z3K#@!^4"), 3, sprdxba.spr_u2156__u201C_("._\u0003U2d\u0002o Q\u0015"), 2);
        CYLINDER = new ChartShapeType(spryzha.spr_u2156__u201C_("\\5S%Q(Z>"), 4, sprdxba.spr_u2156__u201C_("s\u0014\\\u0004^\tU\u001f"), 3);
        PYRAMID = new ChartShapeType(spryzha.spr_u2156__u201C_("<F>^!V("), 5, sprdxba.spr_u2156__u201C_("=I\u001fQ\u0000Y\t"), 4);
        PYRAMID_TO_MAXIMUM = new ChartShapeType(spryzha.spr_u2156__u201C_("O5M-R%[3K#@!^4V!J!"), 6, sprdxba.spr_u2156__u201C_("`\u0014B\f]\u0004T2d\u0002o Q\u0015Y\u0000E\u0000"), 5);
        ChartShapeType[] chartShapeTypeArray = new ChartShapeType[7];
        chartShapeTypeArray[0] = NONE;
        chartShapeTypeArray[1] = BOX;
        chartShapeTypeArray[2] = CONE;
        chartShapeTypeArray[3] = CONE_TO_MAX;
        chartShapeTypeArray[4] = CYLINDER;
        chartShapeTypeArray[5] = PYRAMID;
        chartShapeTypeArray[6] = PYRAMID_TO_MAXIMUM;
        spr_u201D_ = chartShapeTypeArray;
    }

    public static ChartShapeType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartShapeType.class, name);
    }

    private ChartShapeType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static ChartShapeType[] values() {
        return (ChartShapeType[])spr_u201D_.clone();
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static ChartShapeType getChartShapeTypeFromValue(long value) {
        int a;
        ChartShapeType[] a2 = ChartShapeType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spryzha.spr_u2156__u201C_("Q\u0003?\u0004~\u001azLk\u0004v\u001f?\u001fk\u001ev\u0002x-s\u0005x\u0002r\tq\u0018"));
    }
}

