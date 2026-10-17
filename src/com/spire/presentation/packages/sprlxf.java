package com.spire.presentation.packages;

public class sprlxf extends sprecg {
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u2031_;

   @Override
   public void spr_u215F__u224C_/* $VF was: spr⅟≌ */(long[] along, int i, long[] along1) {
      long j = along1[2] >>> this.spr_u201D_ ^ along1[3] << this.spr_u203C_;
      long k = along1[3] >>> this.spr_u201D_ ^ along1[4] << this.spr_u203C_;
      long l = along1[4] >>> this.spr_u201D_ ^ along1[5] << this.spr_u203C_;
      along[i + 1] = along[i + 1] ^ along1[1] ^ k ^ j >>> this.spr_u2020_ ^ k << this.spr_u2026_;
      along[i + 2] = along[i + 2] ^ (along1[2] ^ l ^ k >>> this.spr_u2020_ ^ l << this.spr_u2026_) & this.spr_u2031_;
      j ^= l >>> this.spr_u2031_;
      along[i] ^= along1[0] ^ j ^ j << this.spr_u2026_;
   }

   @Override
   public void spr_u2509__u224C_/* $VF was: spr┉≌ */(long[] along, int i, long[] along1) {
      long j = along1[2] >>> this.spr_u201D_ ^ along1[3] << this.spr_u203C_;
      long k = along1[3] >>> this.spr_u201D_ ^ along1[4] << this.spr_u203C_;
      long l = along1[4] >>> this.spr_u201D_ ^ along1[5] << this.spr_u203C_;
      along[i + 1] = along1[1] ^ k ^ j >>> this.spr_u2020_ ^ k << this.spr_u2026_;
      along[i + 2] = (along1[2] ^ l ^ k >>> this.spr_u2020_ ^ l << this.spr_u2026_) & this.spr_u2031_;
      j ^= l >>> this.spr_u2031_;
      along[i] = along1[0] ^ j ^ j << this.spr_u2026_;
   }

   


   public sprlxf(int arg0, int arg1, int arg2, int arg3, long arg4) {
      super();
      this.spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u201D_ = arg1;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u203C_ = arg2;
      this.spr_u2020_ = arg3;
      ((com.spire.presentation.packages.sprecg)(this)).spr_u2031_ = arg4;
      int recoveredValue0 = (arg1 - arg0);
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
