package com.spire.presentation.packages;

import java.util.Iterator;

public class sprupr extends spryqr {
   private double spr_u2031_;

   public sprvrx<sprhor> spr_u2525__u253D_/* $VF was: spr┥┽ */(sprhor sprhor) {
      return sprhor.spr_u2449__u253E_/* $VF was: spr⑉┾ */(
         this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u00B6_, this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u2020_, this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u2018_
      );
   }

   public double spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "";
   }

   public sprupr(sprebr sprebr) {
      this.spr_u2031_ = sprebr.spr_u2019_;
      if (!Double.isNaN(this.spr_u2031_) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(this.spr_u2031_) && sprebr.spr_u2026_ != sprrjr.spr_u2444_ && sprebr.spr_u2026_ != sprrjr.spr_u222E_) {
         this.spr_u2031_ = sprdqr.spr_u253F__u253D_/* $VF was: spr┿┽ */(this.spr_u2031_);
      }
   }

   public sprrjr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u2026_;
   }

   public double spr_u252C__u233B_/* $VF was: spr┬⌻ */() {
      return this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u203C_;
   }

   public sprtmr spr_u2523__u253C_/* $VF was: spr┣┼ */() {
      return this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u00B6_;
   }

   public sprwvn spr_u252E__u253C_/* $VF was: spr┮┼ */(sprhor sprhor) {
      sprwvn sprwvn = new sprwvn();
      if (this.spr_u2523__u253C_/* $VF was: spr┣┼ */() != sprtmr.spr_u201C_ && (this.spr_u2583_/* $VF was: spr▃ */() == sprrjr.spr_u2026_ || this.spr_u2583_/* $VF was: spr▃ */() == sprrjr.spr_u2505_)) {
         Iterator iterator = this.spr_u2525__u253D_/* $VF was: spr┥┽ */(sprhor).iterator();

         while (iterator.hasNext()) {
            sprhor sprhorx;
            if ((sprhorx = (sprhor)iterator.next()).spr_u250F_/* $VF was: spr┏ */() instanceof sprrrr) {
               sprwvn.add(sprhorx);
            }
         }

         sprvrx sprvrx = new sprvrx();
         Iterator iterator2 = sprwvn.iterator();

         while (iterator2.hasNext()) {
            Iterator iterator1 = ((sprhor)iterator2.next()).spr_u2103__u253D_/* $VF was: spr℃┽ */().iterator();

            while (iterator1.hasNext()) {
               for (sprmpr sprmpr : ((sprmpr)iterator1.next()).spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2541__u253C_/* $VF was: spr╁┼ */()) {
                  if (!sprvrx.contains(sprmpr)) {
                     sprvrx.add(sprmpr);
                  }
               }
            }
         }

         for (Object __recoveredObject69 : sprvrx) { sprmpr sprmpr = (sprmpr)__recoveredObject69;
            sprhor sprhorx;
            if ((sprhorx = sprhor.spr_u2042__u253E_/* $VF was: spr⁂┾ */(sprmpr.spr_u2557__u253D_/* $VF was: spr╗┽ */())) != null
               && sprhorx.spr_u250F_/* $VF was: spr┏ */() instanceof sprrrr
               && !sprwvn.contains(sprhorx)) {
               sprwvn.add(sprhorx);
            }
         }
      }

      return sprwvn;
   }

   public String spr_u2540__u253C_/* $VF was: spr╀┼ */() {
      return this.spr_u21C7__u253D_/* $VF was: spr⇇┽ */().spr_u2020_;
   }

   private sprebr spr_u21C7__u253D_() {
      return (sprebr)this.spr_u2026_;
   }
}
