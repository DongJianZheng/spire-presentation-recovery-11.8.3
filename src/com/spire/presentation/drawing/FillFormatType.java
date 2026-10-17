package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqpp;

public enum FillFormatType {
   UN_DEFINED(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7:=\u0010\u00072\u000b:\u00070"), (byte)-1),
   NONE(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",;\f1"), (byte)0),
   SOLID(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\r8\u000b0"), (byte)1),
   GRADIENT(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%&\u00030\u000b1\f "), (byte)2),
   PATTERN(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0003 \u00161\u0010:"), (byte)3),
   PICTURE(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000b7\u0016!\u00101"), (byte)4),
   GROUP(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0010;\u0017$"), (byte)5);

   private byte spr_u203C_;
   private String spr_u201D_;

   public String getName() {
      return this.spr_u201D_;
   }

   public static FillFormatType getFillFormatTypeFromValue(long i) {
      FillFormatType[] afillformattype = values();

      int a;
      for (int k = a = 0; k < afillformattype.length; k = ++a) {
         if (i == afillformattype[a].getValue()) {
            return afillformattype[a];
         }
      }

      throw new sprdmia(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",;B<\u0003\"\u0007t\u0016<\u000b'B'\u0016&\u000b:\u0005\u0015\u000e=\u0005:\u000f1\f "));
   }

   static {
      FillFormatType[] afillformattype = new FillFormatType[7];
      boolean flag = true;
      afillformattype[0] = UN_DEFINED;
      afillformattype[1] = NONE;
      afillformattype[2] = SOLID;
      afillformattype[3] = GRADIENT;
      afillformattype[4] = PATTERN;
      afillformattype[5] = PICTURE;
      afillformattype[6] = GROUP;
   }

   public byte getValue() {
      return this.spr_u203C_;
   }

   private FillFormatType(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
