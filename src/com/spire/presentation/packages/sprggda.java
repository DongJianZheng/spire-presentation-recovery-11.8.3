package com.spire.presentation.packages;

public class sprggda extends sprplda {
   private byte[] spr_u2031_;

   @Override
   public String toString() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprghha sprghha = new sprghha();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = ++i) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
            sprlyja.spr_u2026__u222E__uFEFF__u2014_/* $VF was: spr…∮﻿— */(this.spr_u2031_[i], sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0011"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         );
         if (i % 2 == 1) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(" ");
         }
      }

      return sprghha.toString();
   }

   @Override
   public void spr_u258C__u215D_/* $VF was: spr▌⅝ */() {
      sprosda sprosda;
      if ((sprosda = new sprosda(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */())).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 4) {
         throw new sprquha(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ">\u001c\u0001\u0013\u001b\u001b\u0013R$\u0007\u0015\u0018\u0012\u0011\u00039\u0012\u000b>\u0016\u0012\u001c\u0003\u001b\u0011\u001b\u0012\u0000W\u0017\u000f\u0006\u0012\u001c\u0004\u001b\u0018\u001c"
            )
         );
      }

      this.spr_u2031_ = sprosda.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprggda(sprplda sprplda) {
      super(sprplda);
   }

   public byte[] spr_u2503__u21AE_/* $VF was: spr┃↮ */() {
      return this.spr_u2031_ == null ? null : (byte[])this.spr_u2031_.clone();
   }

   public sprggda() {
      this.spr_u203C_ = "2.5.29.14";
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "Subject Key Identifier";
   }

   public sprggda(sprosda sprosda) {
      super(sprosda);
   }
}
