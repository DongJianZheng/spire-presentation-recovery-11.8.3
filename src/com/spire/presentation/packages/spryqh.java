package com.spire.presentation.packages;

public class spryqh extends sprqqh {
   public final sprfvh spr_u203C_;
   public final int[] spr_u201D_;
   public final int spr_u2031_;

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint1 = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      byte b0 = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2031_; j1 = ++j) {
         int k = (j ^ i) - 1 >> 31;

         int l;
         for (int i1 = l = 0; i1 < 7; i1 = l) {
            int k1 = l;
            aint[l] ^= this.spr_u201D_[b0 + l] & k;
            int l1 = aint1[l] ^ this.spr_u201D_[b0 + 7 + l] & k;
            l++;
            aint1[k1] = l1;
         }

         b0 += 14;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint1 = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int j = i * 7 * 2;

      int k;
      for (int l = k = 0; l < 7; l = k) {
         aint[k] = this.spr_u201D_[j + k];
         int k1 = j + 7;
         int i1 = k;
         int j1 = this.spr_u201D_[k1 + k];
         k++;
         aint1[i1] = j1;
      }

      return this.spr_u2587__u233B_/* $VF was: spr▇⌻ */(aint, aint1);
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }

   public spryqh(sprfvh sprfvh, int i, int[] aint) {
      this.spr_u203C_ = sprfvh;
      this.spr_u2031_ = i;
      this.spr_u201D_ = aint;
   }

   private spreuh spr_u2587__u233B_(int[] x, int[] y) {
      return this.spr_u203C_.spr_u2509__u233B_((sprlsh)new sprtph(x), (sprlsh)new sprtph(y), sprfvh.spr_u2584__u2022_());
   }

}
