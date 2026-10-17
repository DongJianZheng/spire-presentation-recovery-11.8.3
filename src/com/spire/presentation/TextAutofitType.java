package com.spire.presentation;

import com.spire.presentation.packages.sprjnn;
import com.spire.presentation.packages.spruyda;

public enum TextAutofitType {
   UN_DEFINED(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0014\u0000>:\u001c6\u0014:\u001e"), (byte)-1),
   NONE(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u00151\u001f"), (byte)0),
   NORMAL("Normal", (byte)1),
   SHAPE(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[Gi_m"), (byte)2);

   private String spr_u203C_;
   private byte spr_u2031_;

   static {
      TextAutofitType[] atextautofittype = new TextAutofitType[4];
      boolean flag = true;
      atextautofittype[0] = UN_DEFINED;
      atextautofittype[1] = NONE;
      atextautofittype[2] = NORMAL;
      atextautofittype[3] = SHAPE;
   }

   public byte getValue() {
      return this.spr_u2031_;
   }

   public String getName() {
      return this.spr_u203C_;
   }

   private TextAutofitType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
