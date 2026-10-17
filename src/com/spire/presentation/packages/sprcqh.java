package com.spire.presentation.packages;

public class sprcqh extends sprqqh {
   public final int spr_u203C_;
   public final sprith spr_u201D_;
   public final int[] spr_u2031_;

   public sprcqh(sprith sprith, int i, int[] aint) {
      this.spr_u201D_ = sprith;
      this.spr_u203C_ = i;
      this.spr_u2031_ = aint;
   }

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      int[] aint = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      int[] aint1 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      int j = i * 12 * 2;

      int k;
      for (int l = k = 0; l < 12; l = k) {
         aint[k] = this.spr_u2031_[j + k];
         int k1 = j + 12;
         int i1 = k;
         int j1 = this.spr_u2031_[k1 + k];
         k++;
         aint1[i1] = j1;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      int[] aint = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      int[] aint1 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      byte b0 = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u203C_; j1 = ++j) {
         int k = (j ^ i) - 1 >> 31;

         int l;
         for (int i1 = l = 0; i1 < 12; i1 = l) {
            int k1 = l;
            aint[l] ^= this.spr_u2031_[b0 + l] & k;
            int l1 = aint1[l] ^ this.spr_u2031_[b0 + 12 + l] & k;
            l++;
            aint1[k1] = l1;
         }

         b0 += 24;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u203C_;
   }

   private spreuh spr_u2587__u233B_(int[] x, int[] y) {
      return this.spr_u201D_.spr_u2509__u233B_((sprlsh)new sprvyh(x), (sprlsh)new sprvyh(y), sprith.spr_u2584__u2022_());
   }

}
