package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprngk;

public enum VerticalTextType {
   NONE(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001eL\u0014"), (byte)-1),
   HORIZONTAL("Horizontal", (byte)0),
   VERTICAL("Vertical", (byte)1),
   VERTICAL_270(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0014P\u0005K\u0012C\u001d}C\u0015A"), (byte)2),
   WORD_ART_VERTICAL(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&M\u0003F.c\u0003V.t\u0014P\u0005K\u0012C\u001d"), (byte)3),
   EAST_ASIAN_VERTICAL(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("4C\u0002V.c\u0002K\u0010L.t\u0014P\u0005K\u0012C\u001d"), (byte)4),
   MONGOLIAN_VERTICAL(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001eL\u0016M\u001dK\u0010L.t\u0014P\u0005K\u0012C\u001d"), (byte)5),
   WORD_ART_VERTICAL_RIGHT_TO_LEFT(
      sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&M\u0003F.c\u0003V.t\u0014P\u0005K\u0012C\u001d}#K\u0016J\u0005}%M.n\u0014D\u0005"), (byte)6
   );

   private String spr_u203C_;
   private byte spr_u201D_;

   public String getName() {
      return this.spr_u203C_;
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   public static VerticalTextType getVerticalTextTypeValue(int i) {
      VerticalTextType[] averticaltexttype = values();

      int a;
      for (int k = a = 0; k < averticaltexttype.length; k = ++a) {
         if (i == averticaltexttype[a].getValue()) {
            return averticaltexttype[a];
         }
      }

      throw new sprdmia(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001e\u0002\u0019C\u0007GQV\u0019K\u0002\u0002\u0002[\u001c@\u001eN\u001eE\bv\bR\u0014"));
   }

   static {
      VerticalTextType[] averticaltexttype = new VerticalTextType[8];
      boolean flag = true;
      averticaltexttype[0] = NONE;
      averticaltexttype[1] = HORIZONTAL;
      averticaltexttype[2] = VERTICAL;
      averticaltexttype[3] = VERTICAL_270;
      averticaltexttype[4] = WORD_ART_VERTICAL;
      averticaltexttype[5] = EAST_ASIAN_VERTICAL;
      averticaltexttype[6] = MONGOLIAN_VERTICAL;
      averticaltexttype[7] = WORD_ART_VERTICAL_RIGHT_TO_LEFT;
   }

   private VerticalTextType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
