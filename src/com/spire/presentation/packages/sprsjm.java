package com.spire.presentation.packages;

public class sprsjm {
   private int spr_u2026_;
   private char spr_u203C_;
   private String spr_u201D_;
   private StringBuffer spr_u2031_ = new StringBuffer();

   public String spr_u3028__u21AE_/* $VF was: spr〨↮ */() {
      if (this.spr_u2026_ == this.spr_u201D_.length()) {
         return null;
      }

      int i = this.spr_u2026_ + 1;
      boolean flag = false;
      boolean flag1 = false;
      this.spr_u2031_.setLength(0);
      int j = i;

      while (true) {
         if (j == this.spr_u201D_.length()) {
            break;
         }

         char c0;
         if ((c0 = this.spr_u201D_.charAt(i)) == '"') {
            if (!flag1) {
               flag = !flag;
            }

            this.spr_u2031_.append(c0);
            flag1 = false;
         } else if (flag1 || flag) {
            this.spr_u2031_.append(c0);
            flag1 = false;
         } else if (c0 == '\\') {
            this.spr_u2031_.append(c0);
            flag1 = true;
         } else {
            if (c0 == this.spr_u203C_) {
               break;
            }

            this.spr_u2031_.append(c0);
         }

         j = ++i;
      }

      this.spr_u2026_ = i;
      return this.spr_u2031_.toString();
   }

   public sprsjm(String s, char i) {
      this.spr_u201D_ = s;
      this.spr_u2026_ = -1;
      this.spr_u203C_ = (char)i;
   }

   public boolean spr_u2031__u21AE_/* $VF was: spr‱↮ */() {
      return this.spr_u2026_ != this.spr_u201D_.length();
   }

   public sprsjm(String s) {
      this(s, ',');
   }
}
