package com.spire.presentation.packages;

public class spribe {
   private char spr_u2026_;
   private int spr_u203C_;
   private StringBuffer spr_u201D_ = new StringBuffer();
   private String spr_u2031_;

   public spribe(String s) {
      this(s, ',');
   }

   public String spr_u3028__u21AE_/* $VF was: spr〨↮ */() {
      if (this.spr_u203C_ == this.spr_u2031_.length()) {
         return null;
      }

      int i = this.spr_u203C_ + 1;
      boolean flag = false;
      boolean flag1 = false;
      this.spr_u201D_.setLength(0);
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

            this.spr_u201D_.append(c0);
            flag1 = false;
         } else if (flag1 || flag) {
            this.spr_u201D_.append(c0);
            flag1 = false;
         } else if (c0 == '\\') {
            this.spr_u201D_.append(c0);
            flag1 = true;
         } else {
            if (c0 == this.spr_u2026_) {
               break;
            }

            this.spr_u201D_.append(c0);
         }

         j = ++i;
      }

      this.spr_u203C_ = i;
      return this.spr_u201D_.toString();
   }

   public boolean spr_u2031__u21AE_/* $VF was: spr‱↮ */() {
      return this.spr_u203C_ != this.spr_u2031_.length();
   }

   public spribe(String s, char i) {
      this.spr_u2031_ = s;
      this.spr_u203C_ = -1;
      this.spr_u2026_ = (char)i;
   }
}
