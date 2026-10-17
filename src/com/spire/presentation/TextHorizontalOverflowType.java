package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprkxb;
import com.spire.presentation.packages.sprmfka;

public enum TextHorizontalOverflowType {
   NONE(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("tZTP"), (byte)-1),
   OVERFLOW(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("uC_G\\YUB"), (byte)0),
   CLIP(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("yYSE"), (byte)1);

   private String spr_u201D_;
   private byte spr_u2031_;

   public byte getValue() {
      return this.spr_u2031_;
   }

   static {
      TextHorizontalOverflowType[] atexthorizontaloverflowtype = new TextHorizontalOverflowType[3];
      boolean flag = true;
      atexthorizontaloverflowtype[0] = NONE;
      atexthorizontaloverflowtype[1] = OVERFLOW;
      atexthorizontaloverflowtype[2] = CLIP;
   }

   public static TextHorizontalOverflowType getTextHorizontalOverflowTypeFromValue(long i) {
      TextHorizontalOverflowType[] atexthorizontaloverflowtype = values();

      int a;
      for (int k = a = 0; k < atexthorizontaloverflowtype.length; k = ++a) {
         if (i == atexthorizontaloverflowtype[a].getValue()) {
            return atexthorizontaloverflowtype[a];
         }
      }

      throw new sprdmia(sprkxb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u9\u001b>Z ^vO>R%\u001b%B;Y9W9\\/o/K3"));
   }

   public String getName() {
      return this.spr_u201D_;
   }

   private TextHorizontalOverflowType(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
