package com.spire.presentation.packages;

public final class sprudq<K, V> {
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprkbq<K, V> spr_u2031_;

   public void spr_u232C__u2532_/* $VF was: spr⌬┲ */(sprkbq<K, V> sprkbq) {
      sprkbq.spr_u2020_ = sprkbq.spr_u2018_ = sprkbq.spr_u203C_ = null;
      sprkbq.spr_u00B6_ = 1;
      if (this.spr_u203C_ > 0 && (this.spr_u2026_ & 1) == 0) {
         this.spr_u2026_++;
         this.spr_u203C_--;
         this.spr_u201D_++;
      }

      sprkbq.spr_u2018_ = this.spr_u2031_;
      this.spr_u2031_ = sprkbq;
      this.spr_u2026_++;
      if (this.spr_u203C_ > 0 && (this.spr_u2026_ & 1) == 0) {
         this.spr_u2026_++;
         this.spr_u203C_--;
         this.spr_u201D_++;
      }

      int i = 4;

      for (sprudq sprudq = this; (sprudq.spr_u2026_ & i - 1) == i - 1; sprudq = this) {
         int j;
         if (this.spr_u201D_ == 0) {
            sprkbq sprkbqx = this.spr_u2031_;
            sprkbq sprkbqxx = this.spr_u2031_.spr_u2018_;
            sprkbq sprkbqxxx = this.spr_u2031_.spr_u2018_;
            sprkbq sprkbqxxxx = this.spr_u2031_.spr_u2018_.spr_u2018_;
            this.spr_u2031_.spr_u2018_.spr_u2018_ = this.spr_u2031_.spr_u2018_.spr_u2018_.spr_u2018_;
            this.spr_u2031_ = sprkbqxxx;
            j = i;
            sprkbqxx.spr_u2020_ = sprkbqxxxx;
            sprkbqxx.spr_u203C_ = sprkbqx;
            sprkbqxx.spr_u00B6_ = sprkbqx.spr_u00B6_ + 1;
            sprkbqxxxx.spr_u2018_ = sprkbqxx;
            sprkbqx.spr_u2018_ = sprkbqxx;
         } else if (this.spr_u201D_ == 1) {
            sprkbq sprkbqx = this.spr_u2031_;
            sprkbq sprkbqxx = this.spr_u2031_.spr_u2018_;
            this.spr_u2031_ = this.spr_u2031_.spr_u2018_;
            sprkbqxx.spr_u203C_ = sprkbqx;
            sprkbqxx.spr_u00B6_ = sprkbqx.spr_u00B6_ + 1;
            sprkbqx.spr_u2018_ = sprkbqxx;
            this.spr_u201D_ = 0;
            j = i;
         } else {
            if (this.spr_u201D_ == 2) {
               this.spr_u201D_ = 0;
            }

            j = i;
         }

         i = j * 2;
      }
   }

   public void spr_u2594__u06E9_/* $VF was: spr▔۩ */(int i) {
      int j = Integer.highestOneBit(i) * 2 - 1;
      this.spr_u203C_ = j - i;
      this.spr_u2026_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = null;
   }

   public sprkbq<K, V> spr_u2156__u2533_/* $VF was: spr⅖┳ */() {
      sprkbq sprkbq = this.spr_u2031_;
      if (this.spr_u2031_.spr_u2018_ != null) {
         throw new IllegalStateException();
      } else {
         return sprkbq;
      }
   }
}
