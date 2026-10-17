package com.spire.presentation.packages;

/** @deprecated */
public class sprgjm {
   private StringBuffer spr_u2026_ = new StringBuffer();
   private int spr_u203C_;
   private char spr_u201D_;
   private String spr_u2031_;

   public boolean spr_u2031__u21AE_/* $VF was: spr‱↮ */() {
      return this.spr_u203C_ != this.spr_u2031_.length();
   }

   public sprgjm(String s) {
      this(s, ',');
   }

   public sprgjm(String s, char i) {
      this.spr_u2031_ = s;
      this.spr_u203C_ = -1;
      this.spr_u201D_ = (char)i;
   }

   public String spr_u3028__u21AE_/* $VF was: spr〨↮ */() {
      if (this.spr_u203C_ == this.spr_u2031_.length()) {
         return null;
      }

      int i = this.spr_u203C_ + 1;
      boolean flag = false;
      boolean flag1 = false;
      this.spr_u2026_.setLength(0);
      int j = i;

      while (true) {
         if (j == this.spr_u2031_.length()) {
            break;
         }

         char c0;
         if ((c0 = this.spr_u2031_.charAt(i)) == '"') {
            if (!flag1) {
               flag = !flag;
            }

            this.spr_u2026_.append(c0);
            flag1 = false;
         } else if (flag1 || flag) {
            this.spr_u2026_.append(c0);
            flag1 = false;
         } else if (c0 == '\\') {
            this.spr_u2026_.append(c0);
            flag1 = true;
         } else {
            if (c0 == this.spr_u201D_) {
               break;
            }

            this.spr_u2026_.append(c0);
         }

         j = ++i;
      }

      this.spr_u203C_ = i;
      return this.spr_u2026_.toString();
   }
}
