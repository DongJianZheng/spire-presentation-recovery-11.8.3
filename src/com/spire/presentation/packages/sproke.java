package com.spire.presentation.packages;

/** @deprecated */
public class sproke {
   private String spr_u2026_;
   private StringBuffer spr_u203C_ = new StringBuffer();
   private char spr_u201D_;
   private int spr_u2031_;

   public boolean spr_u2031__u21AE_/* $VF was: spr‱↮ */() {
      return this.spr_u2031_ != this.spr_u2026_.length();
   }

   public sproke(String s) {
      this(s, ',');
   }

   public String spr_u3028__u21AE_/* $VF was: spr〨↮ */() {
      if (this.spr_u2031_ == this.spr_u2026_.length()) {
         return null;
      }

      int i = this.spr_u2031_ + 1;
      boolean flag = false;
      boolean flag1 = false;
      this.spr_u203C_.setLength(0);
      int j = i;

      while (true) {
         if (j == this.spr_u2026_.length()) {
            break;
         }

         char c0;
         if ((c0 = this.spr_u2026_.charAt(i)) == '"') {
            if (!flag1) {
               flag = !flag;
            }

            this.spr_u203C_.append(c0);
            flag1 = false;
         } else if (flag1 || flag) {
            this.spr_u203C_.append(c0);
            flag1 = false;
         } else if (c0 == '\\') {
            this.spr_u203C_.append(c0);
            flag1 = true;
         } else {
            if (c0 == this.spr_u201D_) {
               break;
            }

            this.spr_u203C_.append(c0);
         }

         j = ++i;
      }

      this.spr_u2031_ = i;
      return this.spr_u203C_.toString();
   }

   public sproke(String s, char i) {
      this.spr_u2026_ = s;
      this.spr_u2031_ = -1;
      this.spr_u201D_ = (char)i;
   }
}
