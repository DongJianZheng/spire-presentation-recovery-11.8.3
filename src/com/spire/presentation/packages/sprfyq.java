package com.spire.presentation.packages;

public enum sprfyq {
   spr_u2020_(sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";61\u001c\u000b>\u00076\u000b<"), (byte)-1),
   spr_u2026_(sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 7\u0000="), (byte)0),
   spr_u203C_(sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("==\u000b3"), (byte)1);

   private byte spr_u2018_;
   private String spr_u201D_;

   static {
      sprfyq[] asprfyq = new sprfyq[3];
      boolean flag = true;
      asprfyq[0] = spr_u2020_;
      asprfyq[1] = spr_u2026_;
      asprfyq[2] = spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static sprfyq spr_u3181__u2539_/* $VF was: sprㆁ┹ */(long i) {
      sprfyq[] asprfyq = values();

      int a;
      for (int k = a = 0; k < asprfyq.length; k = ++a) {
         if (i == asprfyq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfyq[a];
         }
      }

      throw new sprdmia(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rjcm\"s&%7m*vcv:h!j/j$|\u0017|3`"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   private sprfyq(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
