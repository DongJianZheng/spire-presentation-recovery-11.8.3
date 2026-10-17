package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprlob;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprzgn;
@sprtea
public class sprhwp {
   private static int spr_u2020_;
   private int[] spr_u2026_;
   private static int[] spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 4;

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u201D_ < i) {
         int[] aint1 = new int[this.spr_u201D_];
         boolean flag = true;
         int[] aint = aint1;
         System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u201D_);
         this.spr_u2026_ = aint;
      }
   }

   public void spr_u00B6__u2522_/* $VF was: spr¶┢ */(int i) {
      if (this.spr_u201D_ == this.spr_u2026_.length) {
         int j = this.spr_u2026_.length == 0 ? 4 : this.spr_u2026_.length * 2;
         int[] aint1 = new int[j];
         boolean flag = true;
         int[] aint = aint1;
         System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u201D_);
         this.spr_u2026_ = aint1;
      }

      this.spr_u2026_[this.spr_u201D_++] = i;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2102__u2529_/* $VF was: sprℂ┩ */(int[] aint, int i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aint, "array");
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("^yMjFBQoZs"));
      if (i + this.spr_u201D_ > aint.length) {
         throw new IllegalArgumentException(
            sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("[Qj\u0019hPy\\a\u0019nK}Xv\u0019fWk\\w\u0019|IjZf_f\\|\u0019nW/PaOnUf]/Vi_|\\{\u0019c\\a^{Q!")
         );
      }

      int j;
      for (int k = j = 0; k < this.spr_u201D_; k = j) {
         int l = j + i;
         int i1 = this.spr_u2026_[this.spr_u201D_ - j - 1];
         j++;
         aint[l] = i1;
      }
   }

   public boolean spr_u2534__u2522_/* $VF was: spr┴┢ */(int i) {
      return this.spr_u201D_ == 0 ? false : sprjgga.spr_u2153__u2042__uFEFF__u2014_/* $VF was: spr⅓⁂﻿— */(this.spr_u2026_, i, this.spr_u201D_ - 1, this.spr_u201D_) >= 0;
   }

   public int spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      int i = this.spr_u2026_[--this.spr_u201D_];
      this.spr_u2026_[this.spr_u201D_] = spr_u2020_;
      return i;
   }

   public sprhwp(int[] aint) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aint, "array");
      this.spr_u201D_ = aint.length;
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2026_ = aint1;
      System.arraycopy(aint, 0, this.spr_u2026_, 0, aint.length);
   }

   public sprhwp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\jOj\\bKr"));
      int[] aint = new int[i];
      boolean flag = true;
      this.spr_u2026_ = aint;
   }

   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      return this.spr_u2026_[this.spr_u201D_ - 1];
   }

   public int[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      int[] aint = aint1;
      this.spr_u2102__u2529_/* $VF was: sprℂ┩ */(aint1, 0);
      return aint;
   }

   static {
      int[] aint = new int[0];
      boolean flag = true;
      spr_u203C_ = aint;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2026_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public sprhwp(sprhwp sprhwp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprhwp, sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("xKj\\`"));
      this.spr_u201D_ = sprhwp.spr_u201D_;
      int[] aint = new int[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      System.arraycopy(sprhwp.spr_u2026_, 0, this.spr_u2026_, 0, this.spr_u201D_);
   }

   public sprhwp() {
      this.spr_u2026_ = spr_u203C_;
   }

   private /* synthetic */ void spr_u06E9__u2522_() {
        if (this.spr_u201D_ == 0) {
            throw new IllegalStateException(sprzgn.spr_u2156__u201C_((String)"[Qj\u0019|MnZd\u0019fJ/\\bI{@!"));
        }
    }
}
