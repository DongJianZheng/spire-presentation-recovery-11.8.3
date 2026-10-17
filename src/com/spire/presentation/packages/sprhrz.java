package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprhrz extends sprxyz {
   private sprnvz spr_u2020_;
   private static final float spr_u2026_ = 0.75F;
   private boolean spr_u203C_;
   private sprnvz spr_u2031_;

   @sprtea
   @Override
   public void spr_uFE3C__u25D0_/* $VF was: spr︼◐ */() {
      Iterator a;
      Iterator iterator1 = a = this.spr_u2031_.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator1.hasNext()) {
         sprnvz ax = (sprnvz)a.next();
         iterator1 = a;
         ax.spr_u2157__u25A1_/* $VF was: spr⅗□ */();
         ax.spr_u2539__u2520_/* $VF was: spr┹┠ */(0.75F, 0.75F);
      }

      super.spr_uFE3C__u25D0_/* $VF was: spr︼◐ */();
      this.spr_u2156__u25A1_/* $VF was: spr⅖□ */(
         this.spr_u203C_
            ? this.spr_u2020_.spr_u25A7__u25D1_/* $VF was: spr▧◑ */()
            : this.spr_u2031_.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u2020_.spr_u25A7__u25D1_/* $VF was: spr▧◑ */()
      );
   }

   @sprtea
   public sprhrz(spridaa spridaa, boolean i) {
      super(spridaa);
      this.spr_u203C_ = (boolean)i;
      this.spr_u2020_ = new sprnvz(spridaa);
      this.spr_u2031_ = new sprnvz(spridaa);
      if (i) {
         super.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(this.spr_u2020_);
         super.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(this.spr_u2031_);
      } else {
         super.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(this.spr_u2031_);
         super.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(this.spr_u2020_);
      }
   }

   @sprtea
   public void spr_u2020__u25D1_/* $VF was: spr†◑ */(sprnvz sprnvz) {
      this.spr_u2020_.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz);
   }

   @sprtea
   public void spr_u2327__u25D1_/* $VF was: spr⌧◑ */(sprnvz sprnvz) {
      this.spr_u2031_.spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz);
   }

   @sprtea
   @Override
   public void spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz sprnvz) {
      switch (sprnvz.spr_u201C__u25D0_/* $VF was: spr“◐ */().spr_u21AE__u25A9_/* $VF was: spr↮▩ */().spr_u3181__u25D0_/* $VF was: sprㆁ◐ */()) {
         case 8:

            this.spr_u2020__u25D1_/* $VF was: spr†◑ */(sprnvz);
            return;
         case 16:
            this.spr_u2327__u25D1_/* $VF was: spr⌧◑ */(sprnvz);
            return;
         default:
            throw new IllegalArgumentException(
               sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "@\u0006m\tl\u0013#\u0006g\u0003#\u0004k\u000eo\u0003#\beGw\u000fj\u0014#\u0013z\u0017fGw\b#\u0013k\u0002#2s\u0017f\u0015O\u000en\u000ewHO\bt\u0002q+j\nj\u0013#\u0002o\u0002n\u0002m\u0013-GL\to\u001e#&q\u0000v\nf\twGb\tgGO\u000en\u000ewGs\u0006q\u0013pGb\u0015fGb\u000bo\bt\u0002gI"
               )
            );
      }
   }
}
