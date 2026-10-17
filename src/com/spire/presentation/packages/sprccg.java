package com.spire.presentation.packages;

public class sprccg extends sprecg {
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u2031_;

   @Override
   public void spr_u2509__u224C_/* $VF was: spr┉≌ */(long[] along, int i, long[] along1) {
      long j = along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      long k = along1[8] >>> this.spr_u201D_ ^ along1[9] << this.spr_u203C_;
      long l = along1[9] >>> this.spr_u201D_ ^ along1[10] << this.spr_u203C_;
      long i1 = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long j1 = along1[5] >>> this.spr_u201D_ ^ along1[6] << this.spr_u203C_ ^ k >>> this.spr_u2018_ ^ l << this.spr_u2031_;
      long k1 = along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_ ^ l >>> this.spr_u2018_ ^ i1 << this.spr_u2031_;
      along[i] = along1[0] ^ j1;
      along[i + 1] = along1[1] ^ k1 ^ j1 << this.spr_u2020_;
      along[i + 2] = along1[2] ^ j ^ j1 >>> this.spr_u2026_ ^ k1 << this.spr_u2020_;
      along[i + 3] = along1[3] ^ k ^ k1 >>> this.spr_u2026_ ^ j << this.spr_u2020_;
      along[i + 4] = along1[4] ^ l ^ j >>> this.spr_u2026_ ^ k << this.spr_u2020_;
      along[i + 5] = (along1[5] ^ i1 ^ k >>> this.spr_u2026_) & this.spr_u2031_;
   }

   @Override
   public void spr_u215F__u224C_/* $VF was: spr⅟≌ */(long[] along, int i, long[] along1) {
      long j = along1[7] >>> this.spr_u201D_ ^ along1[8] << this.spr_u203C_;
      long k = along1[8] >>> this.spr_u201D_ ^ along1[9] << this.spr_u203C_;
      long l = along1[9] >>> this.spr_u201D_ ^ along1[10] << this.spr_u203C_;
      long i1 = along1[10] >>> this.spr_u201D_ ^ along1[11] << this.spr_u203C_;
      long j1 = along1[5] >>> this.spr_u201D_ ^ along1[6] << this.spr_u203C_ ^ k >>> this.spr_u2018_ ^ l << this.spr_u2031_;
      long k1 = along1[6] >>> this.spr_u201D_ ^ along1[7] << this.spr_u203C_ ^ l >>> this.spr_u2018_ ^ i1 << this.spr_u2031_;
      along[i] ^= along1[0] ^ j1;
      along[i + 1] = along[i + 1] ^ along1[1] ^ k1 ^ j1 << this.spr_u2020_;
      along[i + 2] = along[i + 2] ^ along1[2] ^ j ^ j1 >>> this.spr_u2026_ ^ k1 << this.spr_u2020_;
      along[i + 3] = along[i + 3] ^ along1[3] ^ k ^ k1 >>> this.spr_u2026_ ^ j << this.spr_u2020_;
      along[i + 4] = along[i + 4] ^ along1[4] ^ l ^ j >>> this.spr_u2026_ ^ k << this.spr_u2020_;
      along[i + 5] = along[i + 5] ^ (along1[5] ^ i1 ^ k >>> this.spr_u2026_) & this.spr_u2031_;
   }

   


   public sprccg(int arg0, int arg1, int arg2, int arg3, long arg4) {
      super();
      this.spr_u2020_ = arg0;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u201D_ = arg1;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u203C_ = arg2;
      this.spr_u2026_ = arg3;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u2031_ = arg4;
      int recoveredValue0 = (arg3 + arg1);
      this.spr_u2018_ = recoveredValue0;
      int recoveredValue1 = (arg0 - arg1);
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
