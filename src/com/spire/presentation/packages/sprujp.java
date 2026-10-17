package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprdtq;
import com.spire.presentation.packages.spresy;
import com.spire.presentation.packages.sprgip;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprujp {
   private int spr_u2021_;
   private int spr_u2022_;
   private int[] spr_u00AE_;
   private static byte spr_u00A9_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private static byte spr_u2019_;
   private int spr_u00B6_;
   private static long spr_u201C_;
   private long[] spr_u2018_;
   private int[] spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private static final int spr_u2031_ = -1;

   public sprgip spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprgip(this);
   }

   public static boolean spr_u250C__u2521_/* $VF was: spr┌┡ */(byte i) {
      return spr_uFE3B__u2521_/* $VF was: spr︻┡ */((byte)i, spr_u00A9_);
   }

   public sprujp() {
      this(0);
   }

   public void spr_u2328__u2529_/* $VF was: spr⌨┩ */(long i, byte j) {
      this.spr_u232D__u2521_/* $VF was: spr⌭┡ */(i, (byte)j, false);
   }

   public void spr_u2545__u2521_/* $VF was: spr╅┡ */(long i, byte j) {
      this.spr_u232D__u2521_/* $VF was: spr⌭┡ */(i, (byte)j, true);
   }

   public boolean spr_u2521__u2529_/* $VF was: spr┡┩ */(byte i) {
      int j;
      for (int k = j = 0; k < this.spr_u203C_; k = ++j) {
         if (this.spr_u201D_[j] >= 0 && spr_uFE3B__u2521_/* $VF was: spr︻┡ */(this.spr_u2026_[j], (byte)i)) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_uFE34__u2521_/* $VF was: spr︴┡ */(long i) {
      if (this.spr_u2020_ != null) {
         int j;
         int k = (j = this.spr_u257B__u2521_/* $VF was: spr╻┡ */(i)) % this.spr_u2020_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u2020_[k]; j1 >= 0; j1 = i1 = this.spr_u00AE_[i1]) {
            if (this.spr_u201D_[i1] == j && this.spr_u2326__u2521_/* $VF was: spr⌦┡ */(this.spr_u2018_[i1], i)) {
               sprujp sprujp;
               if (l < 0) {
                  sprujp = this;
                  this.spr_u2020_[k] = this.spr_u00AE_[i1];
               } else {
                  sprujp = this;
                  this.spr_u00AE_[l] = this.spr_u00AE_[i1];
               }

               sprujp.spr_u201D_[i1] = -1;
               this.spr_u00AE_[i1] = this.spr_u00B6_;
               this.spr_u2018_[i1] = spr_u201C_;
               this.spr_u2026_[i1] = spr_u2019_;
               this.spr_u00B6_ = i1;
               this.spr_u2022_++;
               this.spr_u2021_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public sprujp(sprujp sprujp) {
      this(sprujp != null ? sprujp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprujp, sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+X,E&^!P=H"));
      sprgip sprgipx;
      sprgip sprgipx__local89_14 = sprgipx = sprujp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprgipx__local89_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         sprgipx__local89_14 = sprgipx__local89_14;
         this.spr_u2545__u2521_/* $VF was: spr╅┡ */(sprgipx__local89_14.spr_u2594__u2521_/* $VF was: spr▔┡ */(), sprgipx__local89_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public byte spr_u251D__u251E_/* $VF was: spr┝┞ */(long i) {
      int j;
      return (j = this.spr_u2023__u2529_/* $VF was: spr‣┩ */(i)) >= 0 ? this.spr_u2026_[j] : spr_u00A9_;
   }

   public sprujp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, spresy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[@H@[HLX"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u203C_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2020_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u203C_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u203C_);
         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2018_, 0, this.spr_u203C_);
         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2026_, 0, this.spr_u203C_);
         this.spr_u00B6_ = -1;
         this.spr_u203C_ = 0;
         this.spr_u2022_ = 0;
         this.spr_u2021_++;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ - this.spr_u2022_;
   }

   public boolean spr_u222F__u2521_/* $VF was: spr∯┡ */(long i) {
      return this.spr_u2023__u2529_/* $VF was: spr‣┩ */(i) >= 0;
   }

   private static byte spr_u322C__u20DD__u2521_() {
      return -128;
   }

   private static boolean spr_uFE3B__u2521_(byte arg0, byte arg1) {
      return arg0 == arg1;
   }

   public static int spr_u203C__u2521_(sprujp arg0) {
      return arg0.spr_u2021_;
   }

   private void spr_u232D__u2521_(long arg0, byte arg1, boolean arg2) {
      if (this.spr_u2020_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var5 = this.spr_u257B__u2521_(arg0);

      int var6;
      for(int var10000 = var6 = this.spr_u2020_[var5 % this.spr_u2020_.length]; var10000 >= 0; var10000 = var6 = this.spr_u00AE_[var6]) {
         if (this.spr_u201D_[var6] == var5 && this.spr_u2326__u2521_(this.spr_u2018_[var6], arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprdtq.spr_u2156__u201C_("\u000e\u00119P#D*\u00118X;YoE'ToB?T,X)X*UoZ*HoY.BoP#C*P+HoS*T!\u0011.U+T+\u001f"));
            }

            this.spr_u2026_[var6] = (byte)arg1;
            ++this.spr_u2021_;
            return;
         }
      }

      int var9;
      if (this.spr_u2022_ > 0) {
         var6 = this.spr_u00B6_;
         var9 = var5;
         this.spr_u00B6_ = this.spr_u00AE_[var6];
         --this.spr_u2022_;
      } else {
         if (this.spr_u203C_ == this.spr_u201D_.length) {
            this.spr_u2021__u251E_();
         }

         var6 = this.spr_u203C_++;
         var9 = var5;
      }

      int var7 = var9 % this.spr_u2020_.length;
      this.spr_u201D_[var6] = var5;
      this.spr_u00AE_[var6] = this.spr_u2020_[var7];
      this.spr_u2018_[var6] = arg0;
      this.spr_u2026_[var6] = (byte)arg1;
      this.spr_u2020_[var7] = var6;
      ++this.spr_u2021_;
   }

   private int spr_u2023__u2529_(long arg0) {
      if (this.spr_u2020_ != null) {
         int var3 = this.spr_u257B__u2521_(arg0);

         int var4;
         for(int var10000 = var4 = this.spr_u2020_[var3 % this.spr_u2020_.length]; var10000 >= 0; var10000 = var4 = this.spr_u00AE_[var4]) {
            if (this.spr_u201D_[var4] == var3 && this.spr_u2326__u2521_(this.spr_u2018_[var4], arg0)) {
               return var4;
            }
         }
      }

      return -1;
   }

   private int spr_u257B__u2521_(long arg0) {
      int var3 = Integer.MAX_VALUE;
      return sprcwp.spr_u257B__u2521_(arg0 & 4294967295L) & var3;
   }

   private boolean spr_u2326__u2521_(long arg0, long arg1) {
      return arg0 == arg1;
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10013 = new int[var2];
      boolean var10015 = true;
      this.spr_u2020_ = var10013;
      this.spr_u251D__u2521_(this.spr_u2020_);
      int[] var10009 = new int[var2];
      boolean var10011 = true;
      this.spr_u201D_ = var10009;
      int[] var10007 = new int[var2];
      boolean var5 = true;
      this.spr_u00AE_ = var10007;
      long[] var10005 = new long[var2];
      boolean var4 = true;
      this.spr_u2018_ = var10005;
      byte[] var10003 = new byte[var2];
      boolean var3 = true;
      this.spr_u2026_ = var10003;
      this.spr_u00B6_ = -1;
   }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u203C_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u201D_, 0, newHashes, 0, this.spr_u203C_);
      int[] newNext = new int[newCapacity];
      long[] newKeys = new long[newCapacity];
      System.arraycopy(this.spr_u2018_, 0, newKeys, 0, this.spr_u203C_);
      byte[] newValues = new byte[newCapacity];
      System.arraycopy(this.spr_u2026_, 0, newValues, 0, this.spr_u203C_);
      for (int index = 0; index < this.spr_u203C_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2020_ = newBuckets;
      this.spr_u201D_ = newHashes;
      this.spr_u00AE_ = newNext;
      this.spr_u2018_ = newKeys;
      this.spr_u2026_ = newValues;
   }


   private /* synthetic */ void spr_u251D__u2521_(int[] arg0) {
        int n;
        int n2 = arg0.length;
        int n3 = n = 0;
        while (n3 < n2) {
            arg0[n++] = -1;
            n3 = n;
        }
    }

   public static long[] spr_u253E__u2521_(com.spire.presentation.packages.sprujp arg0) {
      long[] recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static byte[] spr_u251E__u2521_(com.spire.presentation.packages.sprujp arg0) {
      byte[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int spr_u258A__u2521_(com.spire.presentation.packages.sprujp arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static int[] spr_u2328__u2521_(com.spire.presentation.packages.sprujp arg0) {
      int[] recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
