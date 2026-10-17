package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprvxba;

public enum BackgroundType {
   NONE(sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0004\u001e\u000e"), (byte)-1),
   THEMED(sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0003\u0015\u0006\u0015\u000f"), (byte)0),
   CUSTOM(sprvxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001e\u0003\u001f\u001f\u0006"), (byte)1);

   private String spr_u203C_;
   private byte spr_u2031_;

   static {
      BackgroundType[] abackgroundtype = new BackgroundType[3];
      boolean flag = true;
      abackgroundtype[0] = NONE;
      abackgroundtype[1] = THEMED;
      abackgroundtype[2] = CUSTOM;
   }

   public byte getValue() {
      return this.spr_u2031_;
   }

   public String getName() {
      return this.spr_u203C_;
   }

   private BackgroundType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
