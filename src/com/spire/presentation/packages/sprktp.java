package com.spire.presentation.packages;

@sprtea
public class sprktp {
   private static final int spr_u2020_ = 4;
   private static sprsuja spr_u2026_;
   private sprsuja[] spr_u203C_;
   private int spr_u201D_;
   private static sprsuja[] spr_u2031_;

   public void spr_u2540__u2529_/* $VF was: spr╀┩ */(int i, sprsuja[] asprsuja) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprsuja, "array");
      this.spr_u250D__u2521_/* $VF was: spr┍┡ */(i, asprsuja, asprsuja.length);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u203C_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public void spr_u250A__u2522_/* $VF was: spr┊┢ */(sprsuja sprsuja) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u203C_[this.spr_u201D_++] = sprsuja;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u203C_, i + j, this.spr_u203C_, i, this.spr_u201D_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u203C_, this.spr_u201D_, j);
      }
   }

   public void spr_u2592__u2522_/* $VF was: spr▒┢ */(int i, sprktp sprktp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprktp, "list");
      this.spr_u250D__u2521_/* $VF was: spr┍┡ */(i, sprktp.spr_u203C_, sprktp.spr_u201D_);
   }

   public int spr_u201C__u2522_/* $VF was: spr“┢ */(sprsuja sprsuja) {
      return this.spr_u232E__u2529_/* $VF was: spr⌮┩ */(sprsuja, this.spr_u201D_ - 1);
   }

   public void spr_u258D__u2529_/* $VF was: spr▍┩ */(int i, sprsuja sprsuja) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u203C_, i, this.spr_u203C_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u203C_[i] = sprsuja;
      this.spr_u201D_++;
   }

   public sprktp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("t>g>t6c&"));
      sprsuja[] asprsuja = new sprsuja[i];
      boolean flag = true;
      this.spr_u203C_ = asprsuja;
   }

   public int spr_u252C__u2522_/* $VF was: spr┬┢ */(sprsuja sprsuja, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u203C_, sprsuja, i, j);
   }

   static {
      sprsuja[] asprsuja = new sprsuja[0];
      boolean flag = true;
      spr_u2031_ = asprsuja;
   }

   public int spr_u232E__u2529_/* $VF was: spr⌮┩ */(sprsuja sprsuja, int i) {
      return this.spr_u2526__u2529_/* $VF was: spr┦┩ */(sprsuja, i, i + 1);
   }

   public sprktp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprktp sprktp = new sprktp(j);
      System.arraycopy(this.spr_u203C_, i, sprktp.spr_u203C_, 0, j);
      sprktp.spr_u201D_ = j;
      return sprktp;
   }

   public void spr_u2528__u2529_/* $VF was: spr┨┩ */(int i, sprsuja[] asprsuja, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u203C_, i, asprsuja, j, k);
   }

   public int spr_u21AE__u2521_/* $VF was: spr↮┡ */(sprsuja sprsuja) {
      return this.spr_u2540__u2521_/* $VF was: spr╀┡ */(sprsuja, 0);
   }

   public void spr_u222D__u2529_/* $VF was: spr∭┩ */(sprktp sprktp) {
      this.spr_u2592__u2522_/* $VF was: spr▒┢ */(this.spr_u201D_, sprktp);
   }

   public int spr_u2526__u2529_/* $VF was: spr┦┩ */(sprsuja sprsuja, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u203C_, sprsuja, i, j);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u203C_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public sprktp(sprsuja[] asprsuja) {
      this(asprsuja, true);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u203C_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "5F\u0004\u000e\u0012^\u0004M\bH\bK\u0005\u000e\u0002O\u0011O\u0002G\u0015WAG\u0012\u000e\rK\u0012]AZ\tO\u000f\u000e\u0015F\u0004\u000e\u0002[\u0013\\\u0004@\u0015\u000e\u0012G\u001bKO#k~\u0000\\\u0000C\u0004Z\u0004\\A@\u0000C\u0004\u0014AX\u0000B\u0014K"
               )
            );
         }

         if (i > 0) {
            sprsuja[] asprsuja1 = new sprsuja[i];
            boolean flag = true;
            sprsuja[] asprsuja = asprsuja1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u203C_, 0, asprsuja, 0, this.spr_u201D_);
            }

            this.spr_u203C_ = asprsuja;
         } else {
            this.spr_u203C_ = spr_u2031_;
         }
      }
   }

   public void spr_u2513__u2521_/* $VF was: spr┓┡ */(int i, sprsuja sprsuja) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u203C_[i] = sprsuja;
   }

   public void spr_u2446__u2521_/* $VF was: spr⑆┡ */(sprsuja[] asprsuja) {
      this.spr_u2540__u2529_/* $VF was: spr╀┩ */(this.spr_u201D_, asprsuja);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u203C_, i, j);
   }

   public sprsuja[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      sprsuja[] asprsuja1 = new sprsuja[this.spr_u201D_];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;
      System.arraycopy(this.spr_u203C_, 0, asprsuja, 0, this.spr_u201D_);
      return asprsuja;
   }

   public boolean spr_u252A__u2521_/* $VF was: spr┪┡ */(sprsuja sprsuja) {
      int i;
      if ((i = this.spr_u21AE__u2521_/* $VF was: spr↮┡ */(sprsuja)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public static sprktp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprktp(16);
   }

   public sprsuja spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u203C_[i];
   }

   public sprktp() {
      this.spr_u203C_ = spr_u2031_;
   }

   public int spr_u2540__u2521_/* $VF was: spr╀┡ */(sprsuja sprsuja, int i) {
      return this.spr_u252C__u2522_/* $VF was: spr┬┢ */(sprsuja, i, this.spr_u201D_ - i);
   }

   public void spr_u2509__u2521_/* $VF was: spr┉┡ */(sprsuja[] asprsuja) {
      this.spr_u222C__u2521_/* $VF was: spr∬┡ */(asprsuja, 0);
   }

   public sprktp(sprsuja[] asprsuja, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprsuja, "array");
      this.spr_u201D_ = asprsuja.length;
      if (i) {
         sprsuja[] asprsuja1 = new sprsuja[this.spr_u201D_];
         boolean flag = true;
         this.spr_u203C_ = asprsuja1;
         System.arraycopy(asprsuja, 0, this.spr_u203C_, 0, asprsuja.length);
      } else {
         this.spr_u203C_ = asprsuja;
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(stringbuilder, this.spr_u203C_[i++]);
      }

      return stringbuilder.toString();
   }

   public sprktp(sprktp sprktp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprktp, "list");
      this.spr_u203C_ = sprktp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprktp.spr_u201D_;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u203C_.length;
   }

   public boolean spr_u250F__u2521_/* $VF was: spr┏┡ */(sprsuja sprsuja) {
      return this.spr_u201D_ == 0 ? false : this.spr_u21AE__u2521_/* $VF was: spr↮┡ */(sprsuja) >= 0;
   }

   public void spr_u222C__u2521_/* $VF was: spr∬┡ */(sprsuja[] asprsuja, int i) {
      System.arraycopy(this.spr_u203C_, 0, asprsuja, i, this.spr_u201D_);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u203C_, i + 1, this.spr_u203C_, i, this.spr_u201D_ - i);
      }

      this.spr_u203C_[this.spr_u201D_] = spr_u2026_;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprwcq.spr_u2156__u201C_((String)"C7r\u007fp6a:y\u007f~1s:o\u007fx-8>y;7<x*y+7,g:t6q&7>y\u007f~1a>{6s\u007fx9q,r+73r1p+\u007fq"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }

   private void spr_u250D__u2521_(int arg0, sprsuja[] arg1, int arg2) {
      this.spr_u25A0__u2521_(arg0);
      if (arg2 != 0) {
         this.spr_u2031__u2510_(this.spr_u201D_ + arg2);
         if (arg0 < this.spr_u201D_) {
            System.arraycopy(this.spr_u203C_, arg0, this.spr_u203C_, arg0 + arg2, this.spr_u201D_ - arg0);
         }

         sprktp var10000;
         if (this.spr_u203C_ == arg1) {
            System.arraycopy(this.spr_u203C_, 0, this.spr_u203C_, arg0, arg0);
            int var10002 = arg0 + arg2;
            var10000 = this;
            System.arraycopy(this.spr_u203C_, var10002, this.spr_u203C_, arg0 * 2, this.spr_u201D_ - arg0);
         } else {
            System.arraycopy(arg1, 0, this.spr_u203C_, arg0, arg2);
            var10000 = this;
         }

         var10000.spr_u201D_ += arg2;
      }
   }

   private void spr_u2031__u2510_(int arg0) {
      if (this.spr_u203C_.length < arg0) {
         int var2 = this.spr_u203C_.length == 0 ? 4 : this.spr_u203C_.length * 2;
         if (var2 < arg0) {
            var2 = arg0;
         }

         this.spr_u233E__u2507_(var2);
      }
   }

   private void spr_u25A0__u2521_(int arg0) {
      sprpop.spr_u232B__u252B_(arg0, 0, this.spr_u201D_, "index");
   }
}
