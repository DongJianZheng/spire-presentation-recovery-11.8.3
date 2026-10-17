package com.spire.presentation.packages;

public final class sprdwp {
   public sprdwp spr_u00B6_;
   public int spr_u201C_;
   public sprdwp spr_u2018_;
   public int spr_u2020_;
   public final byte[] spr_u2026_;
   public static final int spr_u203C_ = 2048;
   public boolean spr_u201D_;
   public boolean spr_u2031_;

   public sprdwp() {
      byte[] abyte = new byte[2048];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      this.spr_u2031_ = true;
      this.spr_u201D_ = false;
   }

   public sprdwp spr_u257C__u252B_/* $VF was: spr╼┫ */(sprdwp sprdwp) {
      sprdwp.spr_u2018_ = (sprdwp.spr_u00B6_ = this).spr_u2018_;
      this.spr_u2018_.spr_u00B6_ = sprdwp;
      this.spr_u2018_ = sprdwp;
      return sprdwp;
   }

   public sprdwp(sprdwp sprdwp) {
      this(sprdwp.spr_u2026_, sprdwp.spr_u2020_, sprdwp.spr_u201C_);
      sprdwp.spr_u201D_ = true;
   }

   public sprdwp spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      sprdwp sprdwp = this.spr_u2018_ != this ? this.spr_u2018_ : null;
      this.spr_u00B6_.spr_u2018_ = this.spr_u2018_;
      this.spr_u2018_.spr_u00B6_ = this.spr_u00B6_;
      this.spr_u2018_ = null;
      this.spr_u00B6_ = null;
      return sprdwp;
   }

   public void spr_u2585__u252B_/* $VF was: spr▅┫ */(sprdwp sprdwp, int i) {
      if (!sprdwp.spr_u2031_) {
         throw new IllegalArgumentException();
      }

      if (sprdwp.spr_u201C_ + i > 2048) {
         if (sprdwp.spr_u201D_) {
            throw new IllegalArgumentException();
         }

         if (sprdwp.spr_u201C_ + i - sprdwp.spr_u2020_ > 2048) {
            throw new IllegalArgumentException();
         }

         System.arraycopy(sprdwp.spr_u2026_, sprdwp.spr_u2020_, sprdwp.spr_u2026_, 0, sprdwp.spr_u201C_ - sprdwp.spr_u2020_);
         sprdwp.spr_u201C_ = sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         sprdwp.spr_u2020_ = 0;
      }

      System.arraycopy(this.spr_u2026_, this.spr_u2020_, sprdwp.spr_u2026_, sprdwp.spr_u201C_, i);
      sprdwp.spr_u201C_ += i;
      this.spr_u2020_ += i;
   }

   public sprdwp spr_u2018__u2536_/* $VF was: spr‘┶ */(int i) {
      if (i > 0 && i <= this.spr_u201C_ - this.spr_u2020_) {
         sprdwp sprdwp = new sprdwp(this);
         sprdwp.spr_u201C_ = sprdwp.spr_u2020_ + i;
         this.spr_u2020_ += i;
         this.spr_u00B6_.spr_u257C__u252B_/* $VF was: spr╼┫ */(sprdwp);
         return sprdwp;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void spr_u322B__u20E1__u252B_/* $VF was: spr㈫⃡┫ */() {
      if (this.spr_u00B6_ == this) {
         throw new IllegalStateException();
      }

      if (this.spr_u00B6_.spr_u2031_) {
         int i = this.spr_u201C_ - this.spr_u2020_;
         int j = 2048 - this.spr_u00B6_.spr_u201C_ + (this.spr_u00B6_.spr_u201D_ ? 0 : this.spr_u00B6_.spr_u2020_);
         if (i <= j) {
            this.spr_u2585__u252B_/* $VF was: spr▅┫ */(this.spr_u00B6_, i);
            this.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(this);
         }
      }
   }

   public sprdwp(byte[] abyte, int i, int j) {
      this.spr_u2026_ = abyte;
      this.spr_u2020_ = i;
      this.spr_u201C_ = j;
      this.spr_u2031_ = false;
      this.spr_u201D_ = true;
   }
}
