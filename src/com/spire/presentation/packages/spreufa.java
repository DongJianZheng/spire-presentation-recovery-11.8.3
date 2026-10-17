package com.spire.presentation.packages;

public final class spreufa {
   public sproxfa spr_u203C_;
   public short spr_u201D_;
   public short spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof spreufa) {
         spreufa spreufa = (spreufa)object;
         if (this.spr_u201D_ != spreufa.spr_u201D_ || this.spr_u2031_ != spreufa.spr_u2031_) {
            return false;
         } else if (this.spr_u203C_ == spreufa.spr_u203C_) {
            return true;
         } else {
            return this.spr_u203C_ != null && spreufa.spr_u203C_ != null ? this.spr_u203C_.equals(spreufa.spr_u203C_) : false;
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_ * 13 + this.spr_u2031_ * 1023 + this.spr_u203C_.hashCode();
   }

   public spreufa(short i, short j, sproxfa sproxfa) {
      this.spr_u201D_ = (short)i;
      this.spr_u2031_ = (short)j;
      this.spr_u203C_ = sproxfa;
   }
}
