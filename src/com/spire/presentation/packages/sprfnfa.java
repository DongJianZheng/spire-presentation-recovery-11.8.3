package com.spire.presentation.packages;

public final class sprfnfa {
   public sprzwfa spr_u2020_;
   public int spr_u2026_;
   public int[] spr_u203C_;
   public static final sprfnfa spr_u201D_ = new sprfnfa();
   public int spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprfnfa) {
         sprfnfa sprfnfa = (sprfnfa)object;
         if (this.spr_u2026_ == sprfnfa.spr_u2026_ && this.spr_u2031_ == sprfnfa.spr_u2031_) {
            if (this.spr_u203C_ != sprfnfa.spr_u203C_) {
               if (this.spr_u203C_ == null || sprfnfa.spr_u203C_ == null || this.spr_u203C_.length != sprfnfa.spr_u203C_.length) {
                  return false;
               }

               int i;
               for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
                  if (this.spr_u203C_[i] != sprfnfa.spr_u203C_[i]) {
                     return false;
                  }
               }
            }

            if (this.spr_u2020_ == sprfnfa.spr_u2020_) {
               return true;
            } else {
               return this.spr_u2020_ != null && sprfnfa.spr_u2020_ != null ? this.spr_u2020_.equals(sprfnfa.spr_u2020_) : false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      spr_u201D_.spr_u2020_ = sprzwfa.spr_u2018_;
      spr_u201D_.spr_u2026_ = 5;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2026_;
      i = this.spr_u2026_ * 11 + this.spr_u2031_ * 17;
      int j;
      if (this.spr_u203C_ != null) {
         for (int k = j = 0; k < this.spr_u203C_.length; k = j) {
            i = i * 31 + this.spr_u203C_[j++];
         }
      }

      if (this.spr_u2020_ != null) {
         i = i * 47 + this.spr_u2020_.hashCode();
      }

      return i;
   }
}
