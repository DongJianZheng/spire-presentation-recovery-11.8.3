package com.spire.presentation;

import com.spire.presentation.packages.sprqsia;
import com.spire.presentation.packages.sprzyd;

public enum TextBulletType {
   UN_DEFINED(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("278\u001d\u0002?\u000e7\u0002="), (byte)-1),
   NONE(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */(")6\t<"), (byte)0),
   SYMBOL("Symbol", (byte)1),
   NUMBERED(sprqsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bJ8]0M0["), (byte)2),
   PICTURE(sprqsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("o<\\!J'Z"), (byte)3);

   private String spr_u203C_;
   private byte spr_u201D_;

   private TextBulletType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = value;
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   static {
      TextBulletType[] atextbullettype = new TextBulletType[5];
      boolean flag = true;
      atextbullettype[0] = UN_DEFINED;
      atextbullettype[1] = NONE;
      atextbullettype[2] = SYMBOL;
      atextbullettype[3] = NUMBERED;
      atextbullettype[4] = PICTURE;
   }

   public String getName() {
      return this.spr_u203C_;
   }
}
