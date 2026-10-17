package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjry;
import com.spire.presentation.packages.sprseea;

public enum ColorSchemeIndex {
   DARK_1(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0000l\nAP"), (byte)0),
   LIGHT_1(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("-w\u0006v\u0015AP"), (byte)1),
   DARK_2(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0000l\nAS"), (byte)2),
   LIGHT_2(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("-w\u0006v\u0015AS"), (byte)3),
   ACCENT_1(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AP"), (byte)4),
   ACCENT_2(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AS"), (byte)5),
   ACCENT_3(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AR"), (byte)6),
   ACCENT_4(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AU"), (byte)7),
   ACCENT_5(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AT"), (byte)8),
   ACCENT_6(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002}\u0004p\u0015AW"), (byte)9),
   HYPERLINK(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */(")g\u0011{\u0013r\bp\n"), (byte)10),
   FOLLOWED_HYPERLINK(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u000er\rq\u0016{\u0005A)g\u0011{\u0013r\bp\n"), (byte)11);

   private byte spr_u203C_;
   private String spr_u2031_;

   public byte getValue() {
      return this.spr_u203C_;
   }

   static {
      ColorSchemeIndex[] acolorschemeindex = new ColorSchemeIndex[12];
      boolean flag = true;
      acolorschemeindex[0] = DARK_1;
      acolorschemeindex[1] = LIGHT_1;
      acolorschemeindex[2] = DARK_2;
      acolorschemeindex[3] = LIGHT_2;
      acolorschemeindex[4] = ACCENT_1;
      acolorschemeindex[5] = ACCENT_2;
      acolorschemeindex[6] = ACCENT_3;
      acolorschemeindex[7] = ACCENT_4;
      acolorschemeindex[8] = ACCENT_5;
      acolorschemeindex[9] = ACCENT_6;
      acolorschemeindex[10] = HYPERLINK;
      acolorschemeindex[11] = FOLLOWED_HYPERLINK;
   }

   public String getName() {
      return this.spr_u2031_;
   }

   public static ColorSchemeIndex getColorSchemeIndexFromValue(long i) {
      ColorSchemeIndex[] acolorschemeindex = values();

      int a;
      for (int k = a = 0; k < acolorschemeindex.length; k = ++a) {
         if (i == acolorschemeindex[a].getValue()) {
            return acolorschemeindex[a];
         }
      }

      throw new sprdmia(
         sprseea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "=\u0003S\u0004\u0012\u001a\u0016L\u0007\u0004\u001a\u001fS/\u001c\u0000\u001c\u001e \u000f\u001b\t\u001e\t:\u0002\u0017\t\u000b"
         )
      );
   }

   private ColorSchemeIndex(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
