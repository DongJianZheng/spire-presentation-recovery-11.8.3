package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spreqy;

public enum AnimationCommandType {
   NONE(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("tCTI"), (byte)-1),
   EVENT(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("iLITX"), (byte)0),
   CALL(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMV@"), (byte)1),
   VERB(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("lIHN"), (byte)2);

   private String spr_u203C_;
   private byte spr_u201D_;

   public static AnimationCommandType getAnimationCommandTypeFromValue(long i) {
      AnimationCommandType[] aanimationcommandtype = values();

      int a;
      for (int k = a = 0; k < aanimationcommandtype.length; k = ++a) {
         if (i == aanimationcommandtype[a].getValue()) {
            return aanimationcommandtype[a];
         }
      }

      throw new sprdmia(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("tC\u001aD[Z_\fNDS_\u001a_CAXCVC]UnUJI"));
   }

   public String getName() {
      return this.spr_u203C_;
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   static {
      AnimationCommandType[] aanimationcommandtype = new AnimationCommandType[4];
      boolean flag = true;
      aanimationcommandtype[0] = NONE;
      aanimationcommandtype[1] = EVENT;
      aanimationcommandtype[2] = CALL;
      aanimationcommandtype[3] = VERB;
   }

   private AnimationCommandType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
