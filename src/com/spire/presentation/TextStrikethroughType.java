package com.spire.presentation;

import com.spire.presentation.packages.sprbxba;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprxyy;

public enum TextStrikethroughType {
   NONE(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("^c~i"), (byte)0),
   SINGLE(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ce~k|i"), (byte)1),
   DOUBLE(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tcen|i"), (byte)2),
   UN_DEFINED(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("EbOHujybuh"), (byte)-1);

   private byte spr_u201D_;
   private String spr_u2031_;

   public byte getValue() {
      return this.spr_u201D_;
   }

   static {
      TextStrikethroughType[] atextstrikethroughtype = new TextStrikethroughType[4];
      boolean flag = true;
      atextstrikethroughtype[0] = NONE;
      atextstrikethroughtype[1] = SINGLE;
      atextstrikethroughtype[2] = DOUBLE;
      atextstrikethroughtype[3] = UN_DEFINED;
   }

   public String getName() {
      return this.spr_u2031_;
   }

   public static TextStrikethroughType getTextStrikethroughTypeFromValue(long i) {
      TextStrikethroughType[] atextstrikethroughtype = values();

      int a;
      for (int k = a = 0; k < atextstrikethroughtype.length; k = ++a) {
         if (i == atextstrikethroughtype[a].getValue()) {
            return atextstrikethroughtype[a];
         }
      }

      throw new sprdmia(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("m_\u0003XBFF\u0010WXJC\u0003CWBJ^DqOYD^NUMD"));
   }

   private TextStrikethroughType(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
