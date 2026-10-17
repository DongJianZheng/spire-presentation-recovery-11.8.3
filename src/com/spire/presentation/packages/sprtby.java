package com.spire.presentation.packages;

@sprtea
public class sprtby extends sprfcy {
   private sprvrx spr_u201D_ = new sprvrx();
   @sprtea
   public static final int spr_u201D_const = 4013;
   private int spr_u2031_ = 65535;

   public int spr_u322F__u20E0__u2586_/* $VF was: spr㈯⃠▆ */() {
      return (this.spr_u2031_ & 65535) == 65535 ? this.spr_u2153__u2013_/* $VF was: spr⅓– */().size() : this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 2;

      int a;
      for (int k = a = 0; k < this.spr_u201D_.size(); k = a) {
         sprbyx sprbyx = (sprbyx)this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         a++;
         i += sprbyx.spr_u2339_/* $VF was: spr⌹ */();
      }

      return i;
   }

   @sprtea
   public sprtby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4013);
   }

   public sprvrx spr_u2153__u2013_/* $VF was: spr⅓– */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)(a = this.spr_u201D_.size()));

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         Object object = this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax);
         ax++;
         ((sprbyx)object).spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int j = 0;
      this.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_u2153__u2013_/* $VF was: spr⅓– */().clear();

      for (int a = 0; j < (this.spr_u2031_ & 65535); j = a) {
         sprbyx ax = new sprbyx();
         ax.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         a++;
         this.spr_u201D_.add(ax);
      }

      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((this.spr_u2031_ & 65535) == this.spr_u2153__u2013_/* $VF was: spr⅓– */().size());
   }
}
