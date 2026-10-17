package com.spire.presentation.packages;

public class sprzrh extends sprqqh {
   public final long[] spr_u203C_;
   public final sprysh spr_u201D_;
   public final int spr_u2031_;

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      long[] along = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along1 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      int j = i * 9 * 2;

      int k;
      for (int l = k = 0; l < 9; l = k) {
         along[k] = this.spr_u203C_[j + k];
         int k1 = j + 9;
         int i1 = k;
         long j1 = this.spr_u203C_[k1 + k];
         k++;
         along1[i1] = j1;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      long[] along = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along1 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      byte b0 = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2031_; j1 = ++j) {
         long k = (j ^ i) - 1 >> 31;

         int l;
         for (int i1 = l = 0; i1 < 9; i1 = l) {
            int k1 = l;
            along[l] ^= this.spr_u203C_[b0 + l] & k;
            long l1 = along1[l] ^ this.spr_u203C_[b0 + 9 + l] & k;
            l++;
            along1[k1] = l1;
         }

         b0 += 18;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   public sprzrh(sprysh sprysh, int i, long[] along) {
      this.spr_u201D_ = sprysh;
      this.spr_u2031_ = i;
      this.spr_u203C_ = along;
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }


   private spreuh spr_u2109__u233B_(long[] arg0, long[] arg1) {
      return this.spr_u201D_.spr_u2509__u233B_(new sprqxh(arg0), new sprqxh(arg1), sprysh.spr_u2584__u2022_());
   }
}
