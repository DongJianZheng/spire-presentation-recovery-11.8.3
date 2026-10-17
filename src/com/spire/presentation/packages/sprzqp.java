package com.spire.presentation.packages;

import java.util.Arrays;

public final class sprzqp {
   public static final int spr_uFE3C_ = 8;
   private final int[] spr_u2023_;
   public static final int spr_u2013_ = 1;
   public static final int spr_uFEFF__u2014_ = 10;
   public static final int spr_u00AC_ = 2;
   private int spr_uFE3B_;
   public static final int spr_u203B_ = 1;
   public static final int spr_u00A7_ = 5;
   public static final int spr_u2046_ = 1;
   public static final int spr_u2122_ = 2;
   public static final int spr_u2021_ = 7;
   public static final int spr_u2022_ = 4;
   public static final int spr_u00AE_ = 65536;
   public static final int spr_u00A9_ = 6;
   public static final int spr_u2019_ = 6;
   private int spr_u00B6_;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 5;
   private int spr_u2020_;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 10;
   public static final int spr_u2031_ = 1;

   public int spr_u2444__u2536_/* $VF was: spr⑄┶ */(int i) {
      return (128 & this.spr_u2020_) != 0 ? this.spr_u2023_[7] : i;
   }

   public sprzqp spr_u2122__u2536_/* $VF was: spr™┶ */(int i, int j, int k) {
      if (i >= this.spr_u2023_.length) {
         return this;
      }

      int l = 1 << i;
      this.spr_u2020_ |= l;
      int i1;
      if ((j & 1) != 0) {
         i1 = j;
         this.spr_uFE3B_ |= l;
      } else {
         this.spr_uFE3B_ &= ~l;
         i1 = j;
      }

      sprzqp sprzqp;
      if ((i1 & 2) != 0) {
         this.spr_u00B6_ |= l;
         sprzqp = this;
      } else {
         this.spr_u00B6_ &= ~l;
         sprzqp = this;
      }

      sprzqp.spr_u2023_[i] = k;
      return this;
   }

   public int spr_u2507__u2536_/* $VF was: spr┇┶ */(int i) {
      return (8 & this.spr_u2020_) != 0 ? this.spr_u2023_[3] : i;
   }

   public boolean spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(int i) {
      int j = 1 << i;
      return (this.spr_u2020_ & j) != 0;
   }

   public int spr_u222F__u2536_/* $VF was: spr∯┶ */(int i) {
      return (2 & this.spr_u2020_) != 0 ? this.spr_u2023_[1] : i;
   }

   public int spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2023_[i];
   }

   public int spr_u25D1__u2536_/* $VF was: spr◑┶ */(int i) {
      return (64 & this.spr_u2020_) != 0 ? this.spr_u2023_[6] : i;
   }

   public boolean spr_u2593__u252B_/* $VF was: spr▓┫ */() {
      int i = (1024 & this.spr_u2020_) != 0 ? this.spr_u2023_[10] : 0;
      return (i & 1) != 0;
   }

   public int spr_u250A__u2536_/* $VF was: spr┊┶ */(int i) {
      return (64 & this.spr_u2020_) != 0 ? this.spr_u2023_[6] : i;
   }

   public int spr_u2585__u2536_/* $VF was: spr▅┶ */() {
      return (2 & this.spr_u2020_) != 0 ? this.spr_u2023_[1] : -1;
   }

   public boolean spr_u21A0__u2536_/* $VF was: spr↠┶ */(int i) {
      int j = 1 << i;
      return (this.spr_uFE3B_ & j) != 0;
   }

   public boolean spr_u257D__u2536_/* $VF was: spr╽┶ */(int i) {
      int j = 1 << i;
      return (this.spr_u00B6_ & j) != 0;
   }

   public int spr_u2590__u2536_/* $VF was: spr▐┶ */(int i) {
      return (4 & this.spr_u2020_) != 0 ? this.spr_u2023_[2] : i;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return Integer.bitCount(this.spr_u2020_);
   }

   public int spr_u3180__u2536_/* $VF was: sprㆀ┶ */(int i) {
      byte b0 = 0;
      if (this.spr_u257D__u2536_/* $VF was: spr╽┶ */(i)) {
         b0 |= 2;
      }

      if (this.spr_u21A0__u2536_/* $VF was: spr↠┶ */(i)) {
         b0 |= 1;
      }

      return b0;
   }

   public int spr_u322E__u20DE__u2536_/* $VF was: spr㈮⃞┶ */(int i) {
      return (32 & this.spr_u2020_) != 0 ? this.spr_u2023_[5] : i;
   }

   public void spr_u232E__u2536_/* $VF was: spr⌮┶ */(sprzqp sprzqp) {
      int i;
      for (int j = i = 0; j < 10; j = ++i) {
         if (sprzqp.spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(i)) {
            this.spr_u2122__u2536_/* $VF was: spr™┶ */(i, sprzqp.spr_u3180__u2536_/* $VF was: sprㆀ┶ */(i), sprzqp.spr_u2534_/* $VF was: spr┴ */(i));
         }
      }
   }

   public boolean spr_u251E__u2536_/* $VF was: spr┞┶ */(boolean i) {
      return ((4 & this.spr_u2020_) != 0 ? this.spr_u2023_[2] : (i ? 1 : 0)) == 1;
   }

   public sprzqp() {
      int[] aint = new int[10];
      boolean flag = true;
      this.spr_u2023_ = aint;
   }

   public int spr_u2506__u2536_/* $VF was: spr┆┶ */(int i) {
      return (256 & this.spr_u2020_) != 0 ? this.spr_u2023_[8] : i;
   }

   public int spr_u2505__u2536_/* $VF was: spr┅┶ */(int i) {
      return (32 & this.spr_u2020_) != 0 ? this.spr_u2023_[5] : i;
   }

   public int spr_u2556__u2536_/* $VF was: spr╖┶ */(int i) {
      return (16 & this.spr_u2020_) != 0 ? this.spr_u2023_[4] : i;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2020_ = this.spr_uFE3B_ = this.spr_u00B6_ = 0;
      Arrays.fill(this.spr_u2023_, 0);
   }
}
