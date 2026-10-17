package com.spire.presentation.packages;

public final class sprakja implements sprxt {
   private final sprdrja spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = -1;

   public int spr_u2591__u2515_/* $VF was: spr░┕ */(byte[] abyte, int[] aint, int[] aint1) {
      boolean flag;
      sprakja sprakja;
      if (this.spr_u201D_ >= this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1) {
         flag = true;
         sprakja = this;
      } else {
         flag = false;
         sprakja = this;
      }

      if (flag | sprakja.spr_u201D_ < 0) {
         abyte[aint1[aint[0] = 0] = 0] = this.spr_u201D_ < 0 ? 0 : this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1];
         return 0;
      }

      if ((this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u201D_ + 1] & 32) != 0) {
         aint1[aint[0] = 0] = 0;
         abyte[0] = this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u201D_];
         return 0;
      }

      aint[0] = this.spr_u201D_++;
      aint1[0] = aint[0];
      sprakja sprakjax = this;

      for (abyte[0] = (byte)(this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[aint[0] + 1] & 7);
         sprakjax.spr_u201D_ < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() && (this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u201D_] & 7) == (abyte[0] & 255);
         this.spr_u201D_++
      ) {
         sprakjax = this;
      }

      aint1[0] = this.spr_u201D_ < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() ? --this.spr_u201D_ : this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1;
      return aint1[0] - aint[0] + 1;
   }

   public boolean spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */() {
      byte[] abyte = this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */();

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if ((abyte[i] & 255 & 7) == 3) {
            return true;
         }
      }

      return false;
   }

   public int spr_u250A__u233E__uFEFF__u2014_/* $VF was: spr┊⌾﻿— */(int[] aint, int[] aint1) {
      if (this.spr_u2031_ >= this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */()) {
         return aint1[aint[0] = 0] = 0;
      }

      aint[0] = ++this.spr_u2031_;

      for (sprakja sprakja = this;
         sprakja.spr_u2031_ < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() && (this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u2031_] & 32) == 0;
         this.spr_u2031_++
      ) {
         sprakja = this;
      }

      aint1[0] = this.spr_u2031_ < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() ? this.spr_u2031_ : this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1;
      return aint1[0] - aint[0] + 1;
   }

   public sprakja(sprdrja sprdrja) {
      this.spr_u201D_ = -1;
      this.spr_u203C_ = sprdrja;
   }

   public int spr_u244A__u233E__uFEFF__u2014_/* $VF was: spr⑊⌾﻿— */(sprsuja[][] asprsuja, byte[][] abyte, int i, int j) {
      if (asprsuja[0].length != abyte[0].length) {
         throw new sprquha(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("crzsgn=Qvsti{=2 3ijmvn=Qvsti{"));
      }

      int k = 0;

      int l;
      for (int i1 = l = i; i1 <= j && l < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */(); i1 = l) {
         asprsuja[0][k] = this.spr_u203C_.spr_u258D__u2515_/* $VF was: spr▍┕ */()[l];
         byte[] abyte1 = abyte[0];
         int j1 = k;
         byte[] abyte2 = this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */();
         k++;
         byte b0 = abyte2[l];
         l++;
         abyte1[j1] = b0;
      }

      return k;
   }

   public int spr_u251C__u233E__uFEFF__u2014_/* $VF was: spr├⌾﻿— */(sprsuja[][] asprsuja, byte[][] abyte) {
      return this.spr_u244A__u233E__uFEFF__u2014_/* $VF was: spr⑊⌾﻿— */(asprsuja, abyte, 0, this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */());
   }

   public int spr_u203C__u233E__uFEFF__u2014_/* $VF was: spr‼⌾﻿— */() {
      int i = 0;
      byte b0 = 0;
      byte b1 = 0;
      boolean flag = false;
      int[] aint2 = new int[1];
      boolean flag1 = true;
      aint2[0] = b0;
      int[] aint = aint2;
      aint2 = new int[1];
      flag1 = true;
      aint2[0] = b1;
      int[] aint1 = aint2;
      boolean[] aboolean1 = new boolean[1];
      flag1 = true;
      aboolean1[0] = flag;
      boolean[] aboolean = aboolean1;

      for (sprakja sprakja = this; sprakja.spr_u2584__u2519_/* $VF was: spr▄┙ */(aint, aint1, aboolean) != 0; i++) {
         sprakja = this;
      }

      return i;
   }

   @Override
   public void dispose() {
   }

   public int spr_u2579__u233C__uFEFF__u2014_/* $VF was: spr╹⌼﻿— */(sprdrja sprdrja, boolean[] aboolean) {
      int i = 0;
      int j = 0;
      int[] aint2 = new int[1];
      boolean flag1 = true;
      aint2[0] = i;
      int[] aint = aint2;
      aint2 = new int[1];
      flag1 = true;
      aint2[0] = j;
      int[] aint1 = aint2;
      int k = this.spr_u2584__u2519_/* $VF was: spr▄┙ */(aint, aint1, aboolean);
      i = aint[0];
      j = aint1[0];
      if (sprdrja == null) {
         boolean flag = false;
         aboolean[0] = true;
         return 0;
      }

      if (k != 0) {
         this.spr_u322D__u20DF__u233C__uFEFF__u2014_/* $VF was: spr㈭⃟⌼﻿— */(this.spr_u203C_, i, k, sprdrja);
      }

      return k;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2528__u2519_/* $VF was: spr┨┙ */() : 0;
   }

   public int spr_u2528__u233E__uFEFF__u2014_/* $VF was: spr┨⌾﻿— */(sprdrja sprdrja) {
      if (sprdrja == null) {
         return 0;
      }

      int i = 0;
      int j = 0;
      int[] aint2 = new int[1];
      boolean flag = true;
      aint2[0] = i;
      int[] aint = aint2;
      aint2 = new int[1];
      flag = true;
      aint2[0] = j;
      int[] aint1 = aint2;
      int k = this.spr_u250A__u233E__uFEFF__u2014_/* $VF was: spr┊⌾﻿— */(aint, aint1);
      i = aint[0];
      j = aint2[0];
      if (k != 0) {
         this.spr_u322D__u20DF__u233C__uFEFF__u2014_/* $VF was: spr㈭⃟⌼﻿— */(this.spr_u203C_, i, k, sprdrja);
      }

      return k;
   }

   public void spr_u257F__u233C__uFEFF__u2014_/* $VF was: spr╿⌼﻿— */() {
      this.spr_u2031_ = -1;
      this.spr_u201D_ = -1;
   }

   public int spr_u2584__u2519_/* $VF was: spr▄┙ */(int[] aint, int[] aint1, boolean[] aboolean) {
      if (this.spr_u201D_ < 0) {
         this.spr_u201D_++;
      }

      for (sprakja sprakja = this; sprakja.spr_u201D_ < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() && this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u201D_] != 0; this.spr_u201D_++) {
         sprakja = this;
      }

      if (this.spr_u201D_ >= this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1) {
         aint1[aint[0] = 0] = 0;
         aboolean[0] = true;
         return 0;
      }

      aint[0] = this.spr_u201D_;
      int i = 1;

      for (sprakja sprakjax = this; sprakjax.spr_u201D_ + i < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() && this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[this.spr_u201D_ + i] != 0; i++) {
         sprakjax = this;
      }

      aint1[0] = this.spr_u201D_ + i < this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() ? this.spr_u201D_ + i - 1 : this.spr_u203C_.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1;
      aboolean[0] = (this.spr_u203C_.spr_u203B__u2516_/* $VF was: spr※┖ */()[aint1[0]] & 128) != 0;
      return aint1[0] - aint[0] + 1;
   }

   private void spr_u322D__u20DF__u233C__uFEFF__u2014_(sprdrja arg0, int arg1, int arg2, sprdrja arg3) {
      sprsuja[] var5 = (sprsuja[])sprjgga.spr_u215A__u2042__uFEFF__u2014_(sprsuja.class, arg2);
      byte[] var10000 = new byte[arg2];
      byte var10002 = 1;
      byte[] var6 = var10000;
      sprsuja[] var7 = this.spr_u203C_.spr_u258D__u2515_();
      byte[] var8 = this.spr_u203C_.spr_u203B__u2516_();

      int var9;
      for(int var10 = var9 = 0; var10 < arg2; var10 = var9) {
         int var10001 = var9;
         var7[arg1 + var9].spr_u251F__u232E__uFEFF__u2014_(var5[var9]);
         var10002 = var8[arg1 + var9];
         ++var9;
         var6[var10001] = var10002;
      }

      arg3.spr_u2546__u233C__uFEFF__u2014_(var5, var6);
   }
}
