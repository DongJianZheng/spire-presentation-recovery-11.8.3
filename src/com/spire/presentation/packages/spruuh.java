package com.spire.presentation.packages;

public class spruuh extends sprqqh {
   public final long[] spr_u203C_;
   public final int spr_u201D_;
   public final spruph spr_u2031_;

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along1 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      int j = i * 4 * 2;

      int k;
      for (int l = k = 0; l < 4; l = k) {
         int i1 = k;
         along[k] ^= this.spr_u203C_[j + k];
         long j1 = along1[k] ^ this.spr_u203C_[j + 4 + k];
         k++;
         along1[i1] = j1;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along1 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      byte b0 = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u201D_; j1 = ++j) {
         long k = (j ^ i) - 1 >> 31;

         int l;
         for (int i1 = l = 0; i1 < 4; i1 = l) {
            int k1 = l;
            along[l] ^= this.spr_u203C_[b0 + l] & k;
            long l1 = along1[l] ^ this.spr_u203C_[b0 + 4 + l] & k;
            l++;
            along1[k1] = l1;
         }

         b0 += 8;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u201D_;
   }

   public spruuh(spruph spruph, int i, long[] along) {
      this.spr_u2031_ = spruph;
      this.spr_u201D_ = i;
      this.spr_u203C_ = along;
   }


   private spreuh spr_u2109__u233B_(long[] arg0, long[] arg1) {
      return this.spr_u2031_.spr_u2509__u233B_(new sprwyh(arg0), new sprwyh(arg1), spruph.spr_u2584__u2022_());
   }
}
