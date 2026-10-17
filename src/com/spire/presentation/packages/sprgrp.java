package com.spire.presentation.packages;

@sprtea
public class sprgrp {
   private static long[] spr_u2020_;
   private long[] spr_u2026_;
   private static final int spr_u203C_ = 4;
   private int spr_u201D_;
   private static long spr_u2031_;

   public void spr_u2535__u2522_/* $VF was: spr┵┢ */(int i, long[] along, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u2026_, i, along, j, k);
   }

   public sprgrp() {
      this.spr_u2026_ = spr_u2020_;
   }

   public long[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      long[] along1 = new long[this.spr_u201D_];
      boolean flag = true;
      long[] along = along1;
      System.arraycopy(this.spr_u2026_, 0, along, 0, this.spr_u201D_);
      return along;
   }

   public void spr_u2594__u2522_/* $VF was: spr▔┢ */(long[] along) {
      this.spr_u2581__u2522_/* $VF was: spr▁┢ */(this.spr_u201D_, along);
   }

   public sprgrp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprukz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7L$L7D T"));
      long[] along = new long[i];
      boolean flag = true;
      this.spr_u2026_ = along;
   }

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u257E__u2449__uFEFF__u2014_/* $VF was: spr╾⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, j);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2026_.length;
   }

   public int spr_u2595__u2529_/* $VF was: spr▕┩ */(long i, int j) {
      return this.spr_u2500__u2522_/* $VF was: spr─┢ */(i, j, this.spr_u201D_ - j);
   }

   public int spr_u2500__u2522_/* $VF was: spr─┢ */(long i, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(j, k);
      return sprvvja.spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, j, k);
   }

   public void spr_u258A__u233B_/* $VF was: spr▊⌻ */(long[] along, int i) {
      System.arraycopy(this.spr_u2026_, 0, along, i, this.spr_u201D_);
   }

   public void spr_u2581__u2522_/* $VF was: spr▁┢ */(int i, long[] along) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(along, "array");
      this.spr_u25D0__u2529_/* $VF was: spr◐┩ */(i, along, along.length);
   }

   public sprgrp(long[] along, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(along, "array");
      this.spr_u201D_ = along.length;
      if (i) {
         long[] along1 = new long[this.spr_u201D_];
         boolean flag = true;
         this.spr_u2026_ = along1;
         System.arraycopy(along, 0, this.spr_u2026_, 0, along.length);
      } else {
         this.spr_u2026_ = along;
      }
   }

   public boolean spr_u2507__u232B_/* $VF was: spr┇⌫ */(long i) {
      return this.spr_u201D_ == 0 ? false : this.spr_u21C6__u2522_/* $VF was: spr⇆┢ */(i) >= 0;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2026_, i + 1, this.spr_u2026_, i, this.spr_u201D_ - i);
      }

      this.spr_u2026_[this.spr_u201D_] = spr_u2031_;
   }

   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u2026_[i];
   }

   public void spr_u2158__u2529_/* $VF was: spr⅘┩ */(sprgrp sprgrp) {
      this.spr_u3181__u2529_/* $VF was: sprㆁ┩ */(this.spr_u201D_, sprgrp);
   }

   public sprgrp(sprgrp sprgrp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprgrp, "list");
      this.spr_u2026_ = sprgrp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprgrp.spr_u201D_;
   }

   public int spr_u215B__u2529_/* $VF was: spr⅛┩ */(int i, int j, long k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u250C__u2523_/* $VF was: spr┌┣ */(this.spr_u2026_, i, j, k);
   }

   public int spr_u253E__u2522_/* $VF was: spr┾┢ */(long i, int j, int k) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(j);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - j, k);
      return sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, j, k);
   }

   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2026_[i] = j;
   }

   public int spr_u25A8__u2522_/* $VF was: spr▨┢ */(long i) {
      return this.spr_u215B__u2529_/* $VF was: spr⅛┩ */(0, this.spr_u201D_, i);
   }

   static {
      long[] along = new long[0];
      boolean flag = true;
      spr_u2020_ = along;
   }

   public int spr_u232C__u2522_/* $VF was: spr⌬┢ */(long i, int j) {
      return this.spr_u253E__u2522_/* $VF was: spr┾┢ */(i, j, j + 1);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u2026_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               sprukz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000E1\r']1N=K=H0\r7L$L7D TtD'\r8H'^tY<L:\r E1\r7X&_1C \r'D.Hz ^}5_5@1Y1_tC5@1\u0017t[5A!H")
            );
         }

         if (i > 0) {
            long[] along1 = new long[i];
            boolean flag = true;
            long[] along = along1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u2026_, 0, along, 0, this.spr_u201D_);
            }

            this.spr_u2026_ = along;
         } else {
            this.spr_u2026_ = spr_u2020_;
         }
      }
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprvvja.spr_u232B__u244A__uFEFF__u2014_/* $VF was: spr⌫⑊﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), i, j);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public boolean spr_uFE34__u2521_/* $VF was: spr︴┡ */(long i) {
      int j;
      if ((j = this.spr_u21C6__u2522_/* $VF was: spr⇆┢ */(i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
         return true;
      } else {
         return false;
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

         stringbuilder.append(this.spr_u2026_[i++]);
      }

      return stringbuilder.toString();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u201D_);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u2026_, i + j, this.spr_u2026_, i, this.spr_u201D_ - i);
         }

         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2026_, this.spr_u201D_, j);
      }
   }

   public void spr_u2579__u2529_/* $VF was: spr╹┩ */(long[] along) {
      this.spr_u258A__u233B_/* $VF was: spr▊⌻ */(along, 0);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2026_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public void spr_u257A__u2522_/* $VF was: spr╺┢ */(int i, long j) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u2026_, i, this.spr_u2026_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u2026_[i] = j;
      this.spr_u201D_++;
   }

   public void spr_u3181__u2529_/* $VF was: sprㆁ┩ */(int i, sprgrp sprgrp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprgrp, "list");
      this.spr_u25D0__u2529_/* $VF was: spr◐┩ */(i, sprgrp.spr_u2026_, sprgrp.spr_u201D_);
   }

   public static sprgrp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprgrp(16);
   }

   public sprgrp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprgrp sprgrp = new sprgrp(j);
      System.arraycopy(this.spr_u2026_, i, sprgrp.spr_u2026_, 0, j);
      sprgrp.spr_u201D_ = j;
      return sprgrp;
   }

   public sprgrp(long[] along) {
      this(along, true);
   }

   public int spr_u2444__u2522_/* $VF was: spr⑄┢ */(long i) {
      return this.spr_u232C__u2522_/* $VF was: spr⌬┢ */(i, this.spr_u201D_ - 1);
   }

   public int spr_u21C6__u2522_/* $VF was: spr⇆┢ */(long i) {
      return this.spr_u2595__u2529_/* $VF was: spr▕┩ */(i, 0);
   }

   public void spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(long i) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u2026_[this.spr_u201D_++] = i;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprxik.spr_u2156__u201C_((String)"h\u0015Y][\u0014J\u0018R]U\u0013X\u0018D]S\u000f\u0013\u001cR\u0019\u001c\u001eS\bR\t\u001c\u000eL\u0018_\u0014Z\u0004\u001c\u001cR]U\u0013J\u001cP\u0014X]S\u001bZ\u000eY\t\u001c\u0011Y\u0013[\tTS"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }

   private void spr_u25D0__u2529_(int arg0, long[] arg1, int arg2) {
      this.spr_u25A0__u2521_(arg0);
      if (arg2 != 0) {
         this.spr_u2031__u2510_(this.spr_u201D_ + arg2);
         if (arg0 < this.spr_u201D_) {
            System.arraycopy(this.spr_u2026_, arg0, this.spr_u2026_, arg0 + arg2, this.spr_u201D_ - arg0);
         }

         sprgrp var10000;
         if (this.spr_u2026_ == arg1) {
            System.arraycopy(this.spr_u2026_, 0, this.spr_u2026_, arg0, arg0);
            int var10002 = arg0 + arg2;
            var10000 = this;
            System.arraycopy(this.spr_u2026_, var10002, this.spr_u2026_, arg0 * 2, this.spr_u201D_ - arg0);
         } else {
            System.arraycopy(arg1, 0, this.spr_u2026_, arg0, arg2);
            var10000 = this;
         }

         var10000.spr_u201D_ += arg2;
      }
   }

   private void spr_u2031__u2510_(int arg0) {
      if (this.spr_u2026_.length < arg0) {
         int var2 = this.spr_u2026_.length == 0 ? 4 : this.spr_u2026_.length * 2;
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
