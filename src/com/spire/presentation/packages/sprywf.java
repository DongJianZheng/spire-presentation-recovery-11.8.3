package com.spire.presentation.packages;

public class sprywf extends sprecg {
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u2031_;

   @Override
   public void spr_u2509__u224C_/* $VF was: spr┉≌ */(long[] along, int i, long[] along1) {
      long j = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long k = along1[11] >>> this.spr_u201D_ ^ along1[12] << this.spr_u203C_;
      long l = along1[12] >>> this.spr_u201D_ ^ along1[13] << this.spr_u203C_;
      along[i + 4] = along1[4] ^ l ^ j ^ k >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ k >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      long i1 = along1[13] >>> this.spr_u201D_ ^ along1[14] << this.spr_u203C_;
      along[i + 5] = along1[5] ^ i1 ^ k ^ l >>> this.spr_u2031_ ^ i1 << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ i1 << this.spr_u2026_;
      long j1 = along1[14] >>> this.spr_u201D_ ^ along1[15] << this.spr_u203C_;
      along[i + 6] = along1[6] ^ j1 ^ l ^ i1 >>> this.spr_u2031_ ^ j1 << this.spr_u2018_ ^ i1 >>> this.spr_u2020_ ^ j1 << this.spr_u2026_;
      l = along1[15] >>> this.spr_u201D_ ^ along1[16] << this.spr_u203C_;
      along[i + 7] = along1[7] ^ l ^ i1 ^ j1 >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ j1 >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      i1 = along1[16] >>> this.spr_u201D_;
      along[i + 8] = (along1[8] ^ i1 ^ j1 ^ l >>> this.spr_u2031_ ^ i1 << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ i1 << this.spr_u2026_) & this.spr_u2031_;
      j1 = (along1[8] ^ j1) >>> this.spr_u201D_ ^ (along1[9] ^ l) << this.spr_u203C_ ^ along1[16] >>> this.spr_u2020_;
      l = (along1[9] ^ l) >>> this.spr_u201D_ ^ (along1[10] ^ i1) << this.spr_u203C_;
      along[i] = along1[0] ^ j1 ^ j1 << this.spr_u2018_ ^ j1 << this.spr_u2026_;
      along[i + 1] = along1[1] ^ l ^ j1 >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ j1 >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      along[i + 2] = along1[2] ^ j ^ j1 ^ l >>> this.spr_u2031_ ^ j << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ j << this.spr_u2026_;
      along[i + 3] = along1[3] ^ k ^ l ^ j >>> this.spr_u2031_ ^ k << this.spr_u2018_ ^ j >>> this.spr_u2020_ ^ k << this.spr_u2026_;
   }

   

   @Override
   public void spr_u215F__u224C_/* $VF was: spr⅟≌ */(long[] along, int i, long[] along1) {
      long j = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long k = along1[11] >>> this.spr_u201D_ ^ along1[12] << this.spr_u203C_;
      long l = along1[12] >>> this.spr_u201D_ ^ along1[13] << this.spr_u203C_;
      along[i + 4] = along[i + 4] ^ along1[4] ^ l ^ j ^ k >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ k >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      long i1 = along1[13] >>> this.spr_u201D_ ^ along1[14] << this.spr_u203C_;
      along[i + 5] = along[i + 5] ^ along1[5] ^ i1 ^ k ^ l >>> this.spr_u2031_ ^ i1 << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ i1 << this.spr_u2026_;
      long j1 = along1[14] >>> this.spr_u201D_ ^ along1[15] << this.spr_u203C_;
      along[i + 6] = along[i + 6] ^ along1[6] ^ j1 ^ l ^ i1 >>> this.spr_u2031_ ^ j1 << this.spr_u2018_ ^ i1 >>> this.spr_u2020_ ^ j1 << this.spr_u2026_;
      l = along1[15] >>> this.spr_u201D_ ^ along1[16] << this.spr_u203C_;
      along[i + 7] = along[i + 7] ^ along1[7] ^ l ^ i1 ^ j1 >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ j1 >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      i1 = along1[16] >>> this.spr_u201D_;
      along[i + 8] = along[i + 8] ^ (along1[8] ^ i1 ^ j1 ^ l >>> this.spr_u2031_ ^ i1 << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ i1 << this.spr_u2026_) & this.spr_u2031_;
      j1 = (along1[8] ^ j1) >>> this.spr_u201D_ ^ (along1[9] ^ l) << this.spr_u203C_ ^ along1[16] >>> this.spr_u2020_;
      l = (along1[9] ^ l) >>> this.spr_u201D_ ^ (along1[10] ^ i1) << this.spr_u203C_;
      along[i] ^= along1[0] ^ j1 ^ j1 << this.spr_u2018_ ^ j1 << this.spr_u2026_;
      along[i + 1] = along[i + 1] ^ along1[1] ^ l ^ j1 >>> this.spr_u2031_ ^ l << this.spr_u2018_ ^ j1 >>> this.spr_u2020_ ^ l << this.spr_u2026_;
      along[i + 2] = along[i + 2] ^ along1[2] ^ j ^ j1 ^ l >>> this.spr_u2031_ ^ j << this.spr_u2018_ ^ l >>> this.spr_u2020_ ^ j << this.spr_u2026_;
      along[i + 3] = along[i + 3] ^ along1[3] ^ k ^ l ^ j >>> this.spr_u2031_ ^ k << this.spr_u2018_ ^ j >>> this.spr_u2020_ ^ k << this.spr_u2026_;
   }


   public sprywf(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
      super();
      this.spr_u2018_ = arg0;
      this.spr_u2026_ = arg1;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u201D_ = arg2;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u203C_ = arg3;
      this.spr_u2031_ = arg4;
      this.spr_u2020_ = arg5;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u2031_ = arg6;
      return;
   }
}
