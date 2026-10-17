package com.spire.presentation.packages;

public class sprqtf extends sprecg {
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u2031_;

   @Override
   public void spr_u2509__u224C_/* $VF was: spr┉≌ */(long[] along, int i, long[] along1) {
      long j = along1[5] >>> this.spr_u201D_ ^ along1[6] << this.spr_u203C_;
      long k = along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_;
      along[i + 2] = along1[2] ^ k ^ j >>> this.spr_u2026_ ^ k << this.spr_u2031_;
      long l = along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      along[i + 3] = along1[3] ^ l ^ k >>> this.spr_u2026_ ^ l << this.spr_u2031_;
      long i1 = along1[8] >>> this.spr_u201D_;
      k = along1[4] >>> this.spr_u201D_ ^ along1[5] << this.spr_u203C_ ^ l >>> this.spr_u2018_ ^ i1 << this.spr_u2020_;
      along[i + 4] = (along1[4] ^ i1 ^ l >>> this.spr_u2026_ ^ i1 << this.spr_u2031_) & this.spr_u2031_;
      along[i] = along1[0] ^ k ^ k << this.spr_u2031_;
      along[i + 1] = along1[1] ^ j ^ j << this.spr_u2031_ ^ k >>> this.spr_u2026_;
   }

   @Override
   public void spr_u215F__u224C_/* $VF was: spr⅟≌ */(long[] along, int i, long[] along1) {
      long j = along1[5] >>> this.spr_u201D_ ^ along1[6] << this.spr_u203C_;
      long k = along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_;
      along[i + 2] = along[i + 2] ^ along1[2] ^ k ^ j >>> this.spr_u2026_ ^ k << this.spr_u2031_;
      long l = along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      along[i + 3] = along[i + 3] ^ along1[3] ^ l ^ k >>> this.spr_u2026_ ^ l << this.spr_u2031_;
      k = along1[8] >>> this.spr_u201D_;
      along[i + 4] = along[i + 4] ^ (along1[4] ^ k ^ l >>> this.spr_u2026_ ^ k << this.spr_u2031_) & this.spr_u2031_;
      l = along1[4] >>> this.spr_u201D_ ^ along1[5] << this.spr_u203C_ ^ l >>> this.spr_u2018_ ^ k << this.spr_u2020_;
      along[i] ^= along1[0] ^ l ^ l << this.spr_u2031_;
      along[i + 1] = along[i + 1] ^ along1[1] ^ j ^ j << this.spr_u2031_ ^ l >>> this.spr_u2026_;
   }

   


   public sprqtf(int arg0, int arg1, int arg2, int arg3, long arg4) {
      super();
      this.spr_u2031_ = arg0;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u201D_ = arg1;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u203C_ = arg2;
      this.spr_u2026_ = arg3;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u2031_ = arg4;
      int recoveredValue0 = (arg3 + arg1);
      this.spr_u2018_ = recoveredValue0;
      int recoveredValue1 = (arg0 - arg1);
      this.spr_u2020_ = recoveredValue1;
      return;
   }
}
