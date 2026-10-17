package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprklp extends sprqep {
   private String spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   @Override
   public sprwvn spr_u2022__u250D_/* $VF was: spr•┍ */() {
      try {
         if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(this.spr_u201D_)) {
            return new sprwvn();
         }

         sprwvn sprwvn = new sprwvn();
         Iterator iterator;
         Iterator iterator1 = iterator = sprpro.spr_u2444__u251A_/* $VF was: spr⑄┚ */(this.spr_u201D_, this.spr_u2031_).iterator();

         while (iterator1.hasNext()) {
            String s = (String)iterator.next();
            iterator1 = iterator;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprxgp(s));
         }

         return sprwvn;
      } catch (Exception exception) {
         return new sprwvn();
      }
   }

   public sprklp(String s, boolean i) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = (boolean)i;
   }

   public sprklp(String s, boolean i, int j) {
      super(j);
      this.spr_u201D_ = s;
      this.spr_u2031_ = (boolean)i;
   }

   public String spr_u25A2__u251F_/* $VF was: spr▢┟ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2528__u251F_/* $VF was: spr┨┟ */() {
      return this.spr_u2031_;
   }
}
