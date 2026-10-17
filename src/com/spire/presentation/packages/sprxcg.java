package com.spire.presentation.packages;

public class sprxcg extends sprecg {
   private final int spr_u2026_;
   private final int spr_u2031_;

   

   @Override
   public void spr_u2509__u224C_/* $VF was: spr┉≌ */(long[] along, int i, long[] along1) {
      long j = along1[9] >>> this.spr_u201D_ ^ along1[10] << this.spr_u203C_;
      long k = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long l = along1[11] >>> this.spr_u201D_ ^ along1[12] << this.spr_u203C_;
      long i1 = along1[12] >>> this.spr_u201D_;
      long j1 = j >>> 39 ^ k << 25 ^ along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_;
      long k1 = k >>> 39 ^ l << 25 ^ along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      long l1 = l >>> 39 ^ i1 << 25 ^ along1[8] >>> this.spr_u201D_ ^ along1[9] << this.spr_u203C_;
      along[i] = along1[0] ^ j1;
      along[i + 1] = along1[1] ^ k1;
      along[i + 2] = along1[2] ^ l1 ^ j1 << this.spr_u2031_;
      along[i + 3] = along1[3] ^ j ^ j1 >>> this.spr_u2026_ ^ k1 << this.spr_u2031_;
      along[i + 4] = along1[4] ^ k ^ k1 >>> this.spr_u2026_ ^ l1 << this.spr_u2031_;
      along[i + 5] = along1[5] ^ l ^ l1 >>> this.spr_u2026_ ^ j << this.spr_u2031_;
      along[i + 6] = (along1[6] ^ i1 ^ j >>> this.spr_u2026_) & this.spr_u2031_;
   }

   @Override
   public void spr_u215F__u224C_/* $VF was: spr⅟≌ */(long[] along, int i, long[] along1) {
      long j = along1[9] >>> this.spr_u201D_ ^ along1[10] << this.spr_u203C_;
      long k = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long l = along1[11] >>> this.spr_u201D_ ^ along1[12] << this.spr_u203C_;
      long i1 = along1[12] >>> this.spr_u201D_;
      long j1 = j >>> 39 ^ k << 25 ^ along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_;
      long k1 = k >>> 39 ^ l << 25 ^ along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      long l1 = l >>> 39 ^ i1 << 25 ^ along1[8] >>> this.spr_u201D_ ^ along1[9] << this.spr_u203C_;
      along[i] ^= along1[0] ^ j1;
      along[i + 1] = along[i + 1] ^ along1[1] ^ k1;
      along[i + 2] = along[i + 2] ^ along1[2] ^ l1 ^ j1 << this.spr_u2031_;
      along[i + 3] = along[i + 3] ^ along1[3] ^ j ^ j1 >>> this.spr_u2026_ ^ k1 << this.spr_u2031_;
      along[i + 4] = along[i + 4] ^ along1[4] ^ k ^ k1 >>> this.spr_u2026_ ^ l1 << this.spr_u2031_;
      along[i + 5] = along[i + 5] ^ along1[5] ^ l ^ l1 >>> this.spr_u2026_ ^ j << this.spr_u2031_;
      along[i + 6] = along[i + 6] ^ (along1[6] ^ i1 ^ j >>> this.spr_u2026_) & this.spr_u2031_;
   }


   public sprxcg(int arg0, int arg1, int arg2, int arg3, long arg4) {
      super();
      this.spr_u2031_ = arg0;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u201D_ = arg1;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u203C_ = arg2;
      this.spr_u2026_ = arg3;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u2031_ = arg4;
      return;
   }
}
