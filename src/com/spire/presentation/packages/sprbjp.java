package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

@sprtea
public class sprbjp extends sprlep {
   private sprlfp[] spr_u203C_;
   private static sprlfp[] spr_u201D_;
   private sprqep[] spr_u2031_;

   @sprtea
   public sprbjp(sprqep[] asprqep) {
      this.spr_u203C_ = spr_u201D_;
      this.spr_u2031_ = asprqep;
   }

   static {
      sprlfp[] asprlfp = new sprlfp[0];
      boolean flag = true;
      spr_u201D_ = asprlfp;
   }

   @Override
   public void spr_u2122__u251F_/* $VF was: spr™┟ */() {
      this.spr_u203C_ = spr_u2046__u251F_/* $VF was: spr⁆┟ */(this.spr_u2031_);
   }

   @sprtea
   public sprlfp[] spr_u21A1__u251F_/* $VF was: spr↡┟ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public static sprlfp[] spr_u2046__u251F_/* $VF was: spr⁆┟ */(sprqep[] asprqep) {
      try {
         sprwvn sprwvn = new sprwvn();
         sprjzo sprjzo = new sprjzo();
         sprqep[] asprqep1 = asprqep;
         int i = asprqep.length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            sprqep sprqep;
            Iterator iterator;
            Iterator iterator1 = iterator = (sprqep = asprqep1[j]).spr_u2022__u250D_/* $VF was: spr•┍ */().iterator();

            while (iterator1.hasNext()) {
               spriep spriep = (spriep)iterator.next();
               iterator1 = iterator;
               sprjzo.spr_uFE3C__u2524_/* $VF was: spr︼┤ */(sprwvn, spriep, sprqep);
            }
         }

         return (sprlfp[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprlfp.class);
      } catch (Exception exception) {
         return spr_u201D_;
      }
   }
}
