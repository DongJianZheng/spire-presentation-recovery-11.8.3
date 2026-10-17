package com.spire.presentation.packages;

public final class sprphea implements spruja {
   public final int spr_u201D_;
   public final sprndea spr_u2031_;

   public sprphea(sprndea sprndea, int i) {
      this.spr_u2031_ = sprndea;
      this.spr_u201D_ = i;
   }

   @Override
   public boolean spr_u252A__u2018_/* $VF was: spr┪‘ */(sprwkea sprwkea) {
      if (sprwkea.spr_u2026_) {
         if (sprwkea.spr_u2020_.equals("PLTE")) {
            if (this.spr_u2031_.spr_u201C_ && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 1)) {
               return true;
            }

            if (!this.spr_u2031_.spr_u201D_ && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 8)) {
               return true;
            }
         }
      } else {
         boolean flag = sprwkea instanceof sprdeea;
         boolean flag1 = sprwkea.spr_u2018_;
         if (sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 8)) {
            return true;
         }

         if (flag1 && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 4)) {
            return true;
         }

         if (sprwkea.spr_u2020_.equals("tRNS") && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 64)) {
            return true;
         }

         if (sprwkea.spr_u2020_.equals("pHYs") && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 16)) {
            return true;
         }

         if (flag && sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 32)) {
            return true;
         }

         if (sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 256)
            && !sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▌﻿—﻿— */(sprwkea)
            && !flag
            && !sprwkea.spr_u2020_.equals("hIST")
            && !sprwkea.spr_u2020_.equals("tIME")) {
            return true;
         }

         if (sprceea.spr_u2526__u233B_/* $VF was: spr┦⌻ */(this.spr_u201D_, 128) && sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▌﻿—﻿— */(sprwkea)) {
            return true;
         }
      }

      return false;
   }
}
