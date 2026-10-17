package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprrfi;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvvp;
import com.spire.presentation.packages.sprxwg;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprbwp {
   private static long spr_u2021_;
   private int[] spr_u2022_;
   private long[] spr_u00AE_;
   private int[] spr_u00A9_;
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private static final int spr_u2020_ = -1;
   private int spr_u2026_;
   private static byte spr_u203C_;
   private int[] spr_u201D_;
   private static long spr_u2031_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();

   public void spr_u2530__u2522_/* $VF was: spr┰┢ */(byte i, long j) {
      this.spr_u25A0__u2529_/* $VF was: spr■┩ */((byte)i, j, true);
   }

   public sprbwp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("vsesv{ak"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public boolean spr_u2553__u2522_/* $VF was: spr╓┢ */(byte i) {
      return this.spr_u25CF__u2522_/* $VF was: spr●┢ */((byte)i) >= 0;
   }

   public static boolean spr_u2511__u2522_/* $VF was: spr┑┢ */(long i) {
      return spr_u244A__u2522_/* $VF was: spr⑊┢ */(i, spr_u2031_);
   }

   public long spr_u322D__u20DF__u2522_/* $VF was: spr㈭⃟┢ */(byte i) {
      int j;
      return (j = this.spr_u25CF__u2522_/* $VF was: spr●┢ */((byte)i)) >= 0 ? this.spr_u00AE_[j] : spr_u2031_;
   }

   public sprvvp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprvvp(this);
   }

   public sprbwp(sprbwp sprbwp) {
      this(sprbwp != null ? sprbwp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprbwp, sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("zq}lwwpyla"));
      sprvvp sprvvpx;
      sprvvp sprvvpx__local51_14 = sprvvpx = sprbwp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprvvpx__local51_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         byte b0 = sprvvpx__local51_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprvvpx__local51_14 = sprvvpx__local51_14;
         this.spr_u2530__u2522_/* $VF was: spr┰┢ */(b0, sprvvpx__local51_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public boolean spr_u21A0__u2522_/* $VF was: spr↠┢ */(long i) {
      int j;
      for (int k = j = 0; k < this.spr_u2026_; k = ++j) {
         if (this.spr_u2022_[j] >= 0 && spr_u244A__u2522_/* $VF was: spr⑊┢ */(this.spr_u00AE_[j], i)) {
            return true;
         }
      }

      return false;
   }

   public sprbwp() {
      this(0);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2026_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u00A9_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2022_, 0, this.spr_u2026_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u2026_);
         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2019_, 0, this.spr_u2026_);
         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u00AE_, 0, this.spr_u2026_);
         this.spr_u201C_ = -1;
         this.spr_u2026_ = 0;
         this.spr_u2018_ = 0;
         this.spr_u00B6_++;
      }
   }

   public boolean spr_u2532__u2522_/* $VF was: spr┲┢ */(byte i) {
      if (this.spr_u00A9_ != null) {
         int j;
         int k = (j = this.spr_u2551__u2529_/* $VF was: spr║┩ */((byte)i)) % this.spr_u00A9_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u00A9_[k]; j1 >= 0; j1 = i1 = this.spr_u201D_[i1]) {
            if (this.spr_u2022_[i1] == j && this.spr_u2554__u2522_/* $VF was: spr╔┢ */(this.spr_u2019_[i1], (byte)i)) {
               sprbwp sprbwp;
               if (l < 0) {
                  sprbwp = this;
                  this.spr_u00A9_[k] = this.spr_u201D_[i1];
               } else {
                  sprbwp = this;
                  this.spr_u201D_[l] = this.spr_u201D_[i1];
               }

               sprbwp.spr_u2022_[i1] = -1;
               this.spr_u201D_[i1] = this.spr_u201C_;
               this.spr_u2019_[i1] = spr_u203C_;
               this.spr_u00AE_[i1] = spr_u2021_;
               this.spr_u201C_ = i1;
               this.spr_u2018_++;
               this.spr_u00B6_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public void spr_u25A7__u2522_/* $VF was: spr▧┢ */(byte i, long j) {
      this.spr_u25A0__u2529_/* $VF was: spr■┩ */((byte)i, j, false);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_ - this.spr_u2018_;
   }

   private static long spr_u322C__u20DD__u2521_() {
      return 0L;
   }

   private static boolean spr_u244A__u2522_(long arg0, long arg1) {
      return arg0 == arg1;
   }

   public static int spr_u257B__u2522_(sprbwp arg0) {
      return arg0.spr_u00B6_;
   }

   private void spr_u25A0__u2529_(byte arg0, long arg1, boolean arg2) {
      if (this.spr_u00A9_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var5 = this.spr_u2551__u2529_((byte)arg0);

      int var6;
      for(int var10000 = var6 = this.spr_u00A9_[var5 % this.spr_u00A9_.length]; var10000 >= 0; var10000 = var6 = this.spr_u201D_[var6]) {
         if (this.spr_u2022_[var6] == var5 && this.spr_u2554__u2522_(this.spr_u2019_[var6], (byte)arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprxwg.spr_u2156__u201C_("_8hyrm{8iqjp>lv}>kn}}qxq{|>s{a>p\u007fk>yrj{yza>z{}p8\u007f|z}z6"));
            }

            this.spr_u00AE_[var6] = arg1;
            ++this.spr_u00B6_;
            return;
         }
      }

      int var9;
      if (this.spr_u2018_ > 0) {
         var6 = this.spr_u201C_;
         var9 = var5;
         this.spr_u201C_ = this.spr_u201D_[var6];
         --this.spr_u2018_;
      } else {
         if (this.spr_u2026_ == this.spr_u2022_.length) {
            this.spr_u2021__u251E_();
         }

         var6 = this.spr_u2026_++;
         var9 = var5;
      }

      int var7 = var9 % this.spr_u00A9_.length;
      this.spr_u2022_[var6] = var5;
      this.spr_u201D_[var6] = this.spr_u00A9_[var7];
      this.spr_u2019_[var6] = (byte)arg0;
      this.spr_u00AE_[var6] = arg1;
      this.spr_u00A9_[var7] = var6;
      ++this.spr_u00B6_;
   }

   private int spr_u25CF__u2522_(byte arg0) {
      if (this.spr_u00A9_ != null) {
         int var2 = this.spr_u2551__u2529_((byte)arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u00A9_[var2 % this.spr_u00A9_.length]; var10000 >= 0; var10000 = var3 = this.spr_u201D_[var3]) {
            if (this.spr_u2022_[var3] == var2 && this.spr_u2554__u2522_(this.spr_u2019_[var3], (byte)arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private int spr_u2551__u2529_(byte arg0) {
      int var2 = Integer.MAX_VALUE;
      return sprcwp.spr_u2551__u2529_((byte)arg0) & var2;
   }

   private boolean spr_u2554__u2522_(byte arg0, byte arg1) {
      return arg0 == arg1;
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10013 = new int[var2];
      boolean var10015 = true;
      this.spr_u00A9_ = var10013;
      this.spr_u251D__u2521_(this.spr_u00A9_);
      int[] var10009 = new int[var2];
      boolean var10011 = true;
      this.spr_u2022_ = var10009;
      int[] var10007 = new int[var2];
      boolean var5 = true;
      this.spr_u201D_ = var10007;
      byte[] var10005 = new byte[var2];
      boolean var4 = true;
      this.spr_u2019_ = var10005;
      long[] var10003 = new long[var2];
      boolean var3 = true;
      this.spr_u00AE_ = var10003;
      this.spr_u201C_ = -1;
   }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2026_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u2022_, 0, newHashes, 0, this.spr_u2026_);
      int[] newNext = new int[newCapacity];
      byte[] newKeys = new byte[newCapacity];
      System.arraycopy(this.spr_u2019_, 0, newKeys, 0, this.spr_u2026_);
      long[] newValues = new long[newCapacity];
      System.arraycopy(this.spr_u00AE_, 0, newValues, 0, this.spr_u2026_);
      for (int index = 0; index < this.spr_u2026_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u00A9_ = newBuckets;
      this.spr_u2022_ = newHashes;
      this.spr_u201D_ = newNext;
      this.spr_u2019_ = newKeys;
      this.spr_u00AE_ = newValues;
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

   public static long[] spr_u215D__u2529_(com.spire.presentation.packages.sprbwp arg0) {
      long[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static byte[] spr_u00A7__u2522_(com.spire.presentation.packages.sprbwp arg0) {
      byte[] recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }

   public static int spr_u2583__u2522_(com.spire.presentation.packages.sprbwp arg0) {
      int recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int[] spr_u2506__u2522_(com.spire.presentation.packages.sprbwp arg0) {
      int[] recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }
}
