package com.spire.presentation.packages;

public class sprhxh extends sprqqh {
   public final int[] spr_u203C_;
   public final sprtwh spr_u201D_;
   public final int spr_u2031_;

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      int[] aint = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      int[] aint1 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      int j = i * 17 * 2;

      int k;
      for (int l = k = 0; l < 17; l = k) {
         int i1 = k;
         aint[k] ^= this.spr_u203C_[j + k];
         int j1 = aint1[k] ^ this.spr_u203C_[j + 17 + k];
         k++;
         aint1[i1] = j1;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   public sprhxh(sprtwh sprtwh, int i, int[] aint) {
      this.spr_u201D_ = sprtwh;
      this.spr_u2031_ = i;
      this.spr_u203C_ = aint;
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      int[] aint = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      int[] aint1 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      byte b0 = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2031_; j1 = ++j) {
         int k = (j ^ i) - 1 >> 31;

         int l;
         for (int i1 = l = 0; i1 < 17; i1 = l) {
            int k1 = l;
            aint[l] ^= this.spr_u203C_[b0 + l] & k;
            int l1 = aint1[l] ^ this.spr_u203C_[b0 + 17 + l] & k;
            l++;
            aint1[k1] = l1;
         }

         b0 += 34;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   private spreuh spr_u2587__u233B_(int[] x, int[] y) {
      return this.spr_u201D_.spr_u2509__u233B_((sprlsh)new sprwph(x), (sprlsh)new sprwph(y), sprtwh.spr_u2584__u2022_());
   }

}
