package com.spire.presentation.packages;

public class sprnwc {
   private static final long spr_u2026_ = 281474976710655L;
   private static final long spr_u203C_ = 64L;
   private long spr_u201D_;
   private long spr_u2031_ = -1L;

   public void spr_u224C__uFE3B_/* $VF was: spr≌︻ */(long i) {
      if ((i & 281474976710655L) != i) {
         throw new IllegalArgumentException(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("qd3fq79b\"79qve7y1r"));
      }

      if (i <= this.spr_u2031_) {
         long j;
         if ((j = this.spr_u2031_ - i) < 64L) {
            this.spr_u201D_ |= 1L << (int)j;
            return;
         }
      } else {
         long k;
         sprnwc sprnwc;
         if ((k = i - this.spr_u2031_) >= 64L) {
            sprnwc = this;
            this.spr_u201D_ = 1L;
         } else {
            sprnwc = this;
            this.spr_u201D_ <<= (int)k;
            this.spr_u201D_ |= 1L;
         }

         sprnwc.spr_u2031_ = i;
      }
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = -1L;
      this.spr_u201D_ = 0L;
   }

   public boolean spr_u2506__uFE3B_/* $VF was: spr┆︻ */(long i) {
      if ((i & 281474976710655L) != i) {
         return true;
      }

      if (i <= this.spr_u2031_) {
         long j;
         if ((j = this.spr_u2031_ - i) >= 64L) {
            return true;
         }

         if ((this.spr_u201D_ & 1L << (int)j) != 0L) {
            return true;
         }
      }

      return false;
   }

   public sprnwc() {
      this.spr_u201D_ = 0L;
   }
}
