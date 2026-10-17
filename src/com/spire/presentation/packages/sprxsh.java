package com.spire.presentation.packages;

public class sprxsh extends sprqqh {
   public final int spr_u2020_;
   public final int[] spr_u2026_;
   public final sprgoh spr_u203C_;
   public final long[] spr_u201D_;
   public final int spr_u2031_;

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      long[] along = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(this.spr_u2031_);
      long[] along1 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(this.spr_u2031_);
      int j = i * this.spr_u2031_ * 2;

      int k;
      for (int l = k = 0; l < this.spr_u2031_; l = k) {
         along[k] = this.spr_u201D_[j + k];
         int k1 = j + this.spr_u2031_;
         int i1 = k;
         long j1 = this.spr_u201D_[k1 + k];
         k++;
         along1[i1] = j1;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   public sprxsh(sprgoh sprgoh, int i, int j, long[] along, int[] aint) {
      this.spr_u203C_ = sprgoh;
      this.spr_u2020_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = along;
      this.spr_u2026_ = aint;
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      long[] along = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(this.spr_u2031_);
      long[] along1 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(this.spr_u2031_);
      int j = 0;

      int k;
      for (int k1 = k = 0; k1 < this.spr_u2020_; k1 = k) {
         long l = (k ^ i) - 1 >> 31;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2031_; j1 = i1) {
            int l1 = i1;
            along[i1] ^= this.spr_u201D_[j + i1] & l;
            long i2 = along1[i1] ^ this.spr_u201D_[j + this.spr_u2031_ + i1] & l;
            i1++;
            along1[l1] = i2;
         }

         k++;
         j += this.spr_u2031_ * 2;
      }

      return this.spr_u2109__u233B_/* $VF was: spr℉⌻ */(along, along1);
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2020_;
   }


   private spreuh spr_u2109__u233B_(long[] arg0, long[] arg1) {
      spryyh var3 = new spryyh(sprgoh.spr_u2528__u233B_(this.spr_u203C_), this.spr_u2026_, new sprhrh(arg0));
      spryyh var4 = new spryyh(sprgoh.spr_u2528__u233B_(this.spr_u203C_), this.spr_u2026_, new sprhrh(arg1));
      return this.spr_u203C_.spr_u253B__u233B_(var3, var4);
   }
}
