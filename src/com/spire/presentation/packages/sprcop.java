package com.spire.presentation.packages;

@sprtea
public class sprcop implements sprqq, sprmba {
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_ = -1;
   private String spr_u2031_;

   @Override
   public Object next() {
      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(
            sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!\t\u0011\n\u0001\u0015\u0005\u0013\u000b\u0015D\u000f\u0005\u0014D\t\u000b\u0013D\u0005\u0001\u0002\nG\u0017\u0013\u0005\u0015\u0010\u0002\u0000I"
            )
         );
      } else {
         return this.spr_u2020_;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public int spr_u222E__u252A_/* $VF was: spr∮┪ */() {
      this.spr_u2026_ = this.spr_u203C_;
      sprcop sprcop;
      if (this.spr_u203C_ >= this.spr_u2031_.length()) {
         sprcop = this;
         this.spr_u201D_ = -1;
      } else if (sprxsp.spr_u06E9__u2523_/* $VF was: spr۩┣ */(this.spr_u2031_, this.spr_u203C_)) {
         sprcop = this;
         this.spr_u201D_ = sprxsp.spr_u2525__u252A_/* $VF was: spr┥┪ */(this.spr_u2031_, this.spr_u203C_);
         this.spr_u203C_ += 2;
      } else {
         sprcop = this;
         this.spr_u201D_ = this.spr_u2031_.charAt(this.spr_u203C_);
         this.spr_u203C_++;
      }

      return sprcop.spr_u201D_;
   }

   public sprcop(String s) {
      this.spr_u2511__u00A7_/* $VF was: spr┑§ */(s);
   }

   public static int spr_u21C6__u2523_/* $VF was: spr⇆┣ */(String s) {
      int i = 0;

      sprcop sprcopx;
      for (sprcop sprcopx__local56_19 = sprcopx = new sprcop(s); sprcopx__local56_19.hasNext(); i++) {
         sprcopx__local56_19 = sprcopx__local56_19;
      }

      return i;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2031_ = s == null ? "" : s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void dispose() {
      this.spr_u2031_ = null;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 0;
   }

   @Override
   public sprmba spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this;
   }

   public int spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u222E__u252A_/* $VF was: spr∮┪ */();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u201D_ > 0) {
         this.spr_u2020_ = this.spr_u201D_;
         this.spr_u201D_ = -1;
         return true;
      } else {
         this.spr_u2026_ = this.spr_u203C_;
         if (this.spr_u203C_ >= this.spr_u2031_.length()) {
            return false;
         } else if (sprxsp.spr_u06E9__u2523_/* $VF was: spr۩┣ */(this.spr_u2031_, this.spr_u203C_)) {
            this.spr_u2020_ = sprxsp.spr_u2525__u252A_/* $VF was: spr┥┪ */(this.spr_u2031_, this.spr_u203C_);
            this.spr_u203C_ += 2;
            return true;
         } else {
            this.spr_u2020_ = this.spr_u2031_.charAt(this.spr_u203C_);
            this.spr_u203C_++;
            return true;
         }
      }
   }

   public int spr_u233B__u2523_/* $VF was: spr⌻┣ */() {
      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(
            sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8$\b'\u00188\u001c>\u00128]\"\u001c9]$\u0012>](\u0018/\u0013j\u000e>\u001c8\t/\u0019d")
         );
      } else {
         return this.spr_u2020_;
      }
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2026_;
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }
}
