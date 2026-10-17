package com.spire.presentation.drawing;

import com.spire.presentation.packages.spravo;
import com.spire.presentation.packages.sprdmia;

public enum PenAlignmentType {
   NONE(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007.'$"), (byte)-1),
   CENTER(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n$'5,3"), (byte)0),
   INSET(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b'2,5"), (byte)1);

   private String spr_u203C_;
   private byte spr_u201D_;

   private PenAlignmentType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = value;
   }

   public String getName() {
      return this.spr_u203C_;
   }

   public static PenAlignmentType getPenAlignmentTypeFromValue(long i) {
      PenAlignmentType[] apenalignmenttype = values();

      int a;
      for (int k = a = 0; k < apenalignmenttype.length; k = ++a) {
         if (i == apenalignmenttype[a].getValue()) {
            return apenalignmenttype[a];
         }
      }

      throw new sprdmia(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007.i)(7,a=) 2i2=3 /.\u0000%(./$$'5"));
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   static {
      PenAlignmentType[] apenalignmenttype = new PenAlignmentType[3];
      boolean flag = true;
      apenalignmenttype[0] = NONE;
      apenalignmenttype[1] = CENTER;
      apenalignmenttype[2] = INSET;
   }
}
