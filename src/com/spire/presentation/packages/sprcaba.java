package com.spire.presentation.packages;

public final class sprcaba {
   public byte[] spr_u203C_;
   private sprjkba spr_u201D_;
   public int[] spr_u2031_;

   public sprjkba spr_u2535__u00A9_/* $VF was: spr┵© */() {
      return this.spr_u201D_;
   }

   public sprcaba(sprjkba sprjkba) {
      this.spr_u201D_ = sprjkba;
      int[] aint = new int[sprjkba.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2506__u322F__u20E0_/* $VF was: spr┆㈯⃠ */();
   }

   public void spr_u2506__u322F__u20E0_/* $VF was: spr┆㈯⃠ */() {
      if (this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() >= 1) {
         StringBuilder stringbuilder = new StringBuilder();

         int a;
         for (int l1 = a = 0; l1 < this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l1 = a) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
               stringbuilder, this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(a++).spr_u2531__u3180_/* $VF was: spr┱ㆀ */()
            );
         }

         if ((a = stringbuilder.length()) >= 1) {
            byte[] abyte2 = new byte[a];
            boolean flag1 = true;
            this.spr_u203C_ = abyte2;
            sprnqaa[] asprnqaa1 = new sprnqaa[a];
            boolean flag = true;
            sprnqaa[] asprnqaa = asprnqaa1;
            int j = 0;

            int ax;
            for (int j1 = ax = 0; j1 < this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j1 = ++ax) {
               this.spr_u2031_[ax] = j;
               int axx = this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
               int i1 = sprtyaa.spr_u257E__u25A5_/* $VF was: spr╾▥ */(this.spr_u201D_.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2522__u3181_/* $VF was: spr┢ㆁ */())
                  ? 3
                  : 0;

               for (int k1 = axx; k1 > 0; k1 = axx) {
                  asprnqaa[j] = sprtyaa.spr_u2506__u25A4_/* $VF was: spr┆▤ */(stringbuilder.charAt(j));
                  axx--;
                  this.spr_u203C_[j] = (byte)i1;
                  j++;
               }
            }

            byte[][] abyte1 = new byte[1][];
            flag = true;
            abyte1[0] = this.spr_u203C_;
            byte[][] abyte = abyte1;
            sprtyaa.spr_u2519__u25A5_/* $VF was: spr┙▥ */(asprnqaa, abyte);
            this.spr_u203C_ = abyte[0];
            abyte[0] = this.spr_u203C_;
            sprtyaa.spr_u2510__u25A5_/* $VF was: spr┐▥ */(stringbuilder.toString(), abyte);
            this.spr_u203C_ = abyte[0];
         }
      }
   }
}
