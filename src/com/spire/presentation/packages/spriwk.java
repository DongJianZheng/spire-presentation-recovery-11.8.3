package com.spire.presentation.packages;

public class spriwk {
   private long spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   private int spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_ ^ this.spr_u203C_ ^ (int)this.spr_u2026_ ^ (int)(this.spr_u2026_ >> 32) ^ (int)this.spr_u201D_ ^ (int)(this.spr_u201D_ >> 32);
   }

   public spriwk(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof spriwk)) {
         return false;
      } else {
         spriwk spriwk;
         if ((spriwk = (spriwk)object).spr_u203C_ != this.spr_u203C_) {
            return false;
         } else if (spriwk.spr_u2031_ != this.spr_u2031_) {
            return false;
         } else {
            return spriwk.spr_u201D_ != this.spr_u201D_ ? false : spriwk.spr_u2026_ == this.spr_u2026_;
         }
      }
   }

   public int spr_u2500__uFE3C_/* $VF was: spr─︼ */() {
      return this.spr_u2031_;
   }

   public long spr_u257C__uFE3B_/* $VF was: spr╼︻ */() {
      return this.spr_u201D_;
   }

   public int spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u203C_;
   }

   public long spr_u215E__uFE3B_/* $VF was: spr⅞︻ */() {
      return this.spr_u2026_;
   }

   public spriwk(long i, long j) {
      this.spr_u2026_ = i;
      this.spr_u201D_ = j;
   }
}
