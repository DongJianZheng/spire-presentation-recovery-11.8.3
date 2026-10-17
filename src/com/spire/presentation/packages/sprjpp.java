package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprgop;
import com.spire.presentation.packages.sprhvp;
import com.spire.presentation.packages.sprjej;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprseca;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprjpp {
   private static final int spr_u2122_ = -1;
   private int[] spr_u2021_;
   private char[] spr_u2022_;
   private sprhvp spr_u00AE_;
   private static Object spr_u00A9_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int spr_u2019_;
   private static Object spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private static char spr_u2026_;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private Object[] spr_u2031_;

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u00A9_);
   }

   public void spr_u257B__u2529_/* $VF was: spr╻┩ */(char i, Object object) {
      this.spr_u2554__u2529_/* $VF was: spr╔┩ */((char)i, object, false);
   }

   public boolean spr_u2587__u2529_/* $VF was: spr▇┩ */(char i) {
      if (this.spr_u203C_ != null) {
         int j;
         int k = (j = this.spr_u322E__u20DE__u2529_/* $VF was: spr㈮⃞┩ */((char)i)) % this.spr_u203C_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u203C_[k]; j1 >= 0; j1 = i1 = this.spr_u201D_[i1]) {
            if (this.spr_u2021_[i1] == j && this.spr_u258E__u2529_/* $VF was: spr▎┩ */(this.spr_u2022_[i1], (char)i)) {
               sprjpp sprjpp;
               if (l < 0) {
                  sprjpp = this;
                  this.spr_u203C_[k] = this.spr_u201D_[i1];
               } else {
                  sprjpp = this;
                  this.spr_u201D_[l] = this.spr_u201D_[i1];
               }

               sprjpp.spr_u2021_[i1] = -1;
               this.spr_u201D_[i1] = this.spr_u2020_;
               this.spr_u2022_[i1] = spr_u2026_;
               this.spr_u2031_[i1] = spr_u00B6_;
               this.spr_u2020_ = i1;
               this.spr_u2018_++;
               this.spr_u201C_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2019_ - this.spr_u2018_;
   }

   public sprjpp() {
      this(0);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2019_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u203C_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2021_, 0, this.spr_u2019_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u2019_);
         sprjgga.spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(this.spr_u2022_, 0, this.spr_u2019_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2031_, 0, this.spr_u2019_);
         this.spr_u2020_ = -1;
         this.spr_u2019_ = 0;
         this.spr_u2018_ = 0;
         this.spr_u201C_++;
      }
   }

   public sprjpp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0017d\u0017w\u001f`\u000f"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public Object spr_u2525__u2522_/* $VF was: spr┥┢ */(char i) {
      int j;
      return (j = this.spr_u2543__u2529_/* $VF was: spr╃┩ */((char)i)) >= 0 ? this.spr_u2031_[j] : spr_u00A9_;
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      int i;
      for (int j = i = 0; j < this.spr_u2019_; j = ++i) {
         if (this.spr_u2021_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u2031_[i], object)) {
            return true;
         }
      }

      return false;
   }

   public sprgop spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprgop(this);
   }

   public boolean spr_u252E__u2529_/* $VF was: spr┮┩ */(char i) {
      return this.spr_u2543__u2529_/* $VF was: spr╃┩ */((char)i) >= 0;
   }

   public sprjpp(sprjpp sprjpp) {
      this(sprjpp != null ? sprjpp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprjpp, sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */(";r<o6t1z-b"));
      sprgop sprgopx;
      sprgop sprgopx__local120_14 = sprgopx = sprjpp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprgopx__local120_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         char c0 = sprgopx__local120_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprgopx__local120_14 = sprgopx__local120_14;
         this.spr_u2578__u2529_/* $VF was: spr╸┩ */(c0, sprgopx__local120_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public Iterable spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = new sprhvp(this);
      }

      return this.spr_u00AE_;
   }

   public void spr_u2578__u2529_/* $VF was: spr╸┩ */(char i, Object object) {
      this.spr_u2554__u2529_/* $VF was: spr╔┩ */((char)i, object, true);
   }

   private static Object spr_u322C__u20DD__u2521_() {
      return null;
   }

   public static int spr_u21AE__u2522_(sprjpp arg0) {
      return arg0.spr_u201C_;
   }

   private static boolean spr_u2584__u2521_(Object arg0, Object arg1) {
      if (arg0 == null) {
         return arg1 == null;
      } else {
         return arg0.equals(arg1);
      }
   }

   private void spr_u2554__u2529_(char arg0, Object arg1, boolean arg2) {
      if (this.spr_u203C_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var4 = this.spr_u322E__u20DE__u2529_((char)arg0);

      int var5;
      for(int var10000 = var5 = this.spr_u203C_[var4 % this.spr_u203C_.length]; var10000 >= 0; var10000 = var5 = this.spr_u201D_[var5]) {
         if (this.spr_u2021_[var5] == var4 && this.spr_u258E__u2529_(this.spr_u2022_[var5], (char)arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprseca.spr_u2156__u201C_("UVb\u0017x\u0003qVc\u001f`\u001e4\u0002|\u00134\u0005d\u0013w\u001fr\u001fq\u00124\u001dq\u000f4\u001eu\u00054\u0017x\u0004q\u0017p\u000f4\u0014q\u0013zVu\u0012p\u0013pX"));
            }

            this.spr_u2031_[var5] = arg1;
            ++this.spr_u201C_;
            return;
         }
      }

      int var8;
      if (this.spr_u2018_ > 0) {
         var5 = this.spr_u2020_;
         var8 = var4;
         this.spr_u2020_ = this.spr_u201D_[var5];
         --this.spr_u2018_;
      } else {
         if (this.spr_u2019_ == this.spr_u2021_.length) {
            this.spr_u2021__u251E_();
         }

         var5 = this.spr_u2019_++;
         var8 = var4;
      }

      int var6 = var8 % this.spr_u203C_.length;
      this.spr_u2021_[var5] = var4;
      this.spr_u201D_[var5] = this.spr_u203C_[var6];
      this.spr_u2022_[var5] = (char)arg0;
      this.spr_u2031_[var5] = arg1;
      this.spr_u203C_[var6] = var5;
      ++this.spr_u201C_;
   }

   private int spr_u2543__u2529_(char arg0) {
      if (this.spr_u203C_ != null) {
         int var2 = this.spr_u322E__u20DE__u2529_((char)arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u203C_[var2 % this.spr_u203C_.length]; var10000 >= 0; var10000 = var3 = this.spr_u201D_[var3]) {
            if (this.spr_u2021_[var3] == var2 && this.spr_u258E__u2529_(this.spr_u2022_[var3], (char)arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private /* synthetic */ int spr_u322E__u20DE__u2529_(char arg0) {
        int n = Integer.MAX_VALUE;
        return sprcwp.spr_u322E__u20DE__u2529_((char)arg0) & n;
    }



   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprjpp sprjpp2 = this;
        int n2 = n;
        sprjpp sprjpp3 = this;
        this.spr_u203C_ = new int[n];
        sprjpp3.spr_u251D__u2521_(sprjpp3.spr_u203C_);
        sprjpp3.spr_u2021_ = new int[n];
        this.spr_u201D_ = new int[n2];
        sprjpp2.spr_u2022_ = new char[n2];
        sprjpp2.spr_u2031_ = new Object[n];
        this.spr_u2020_ = -1;
    }

   private /* synthetic */ boolean spr_u258E__u2529_(char arg0, char arg1) {
        return arg0 == arg1;
    }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2019_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u2021_, 0, newHashes, 0, this.spr_u2019_);
      int[] newNext = new int[newCapacity];
      char[] newKeys = new char[newCapacity];
      System.arraycopy(this.spr_u2022_, 0, newKeys, 0, this.spr_u2019_);
      Object[] newValues = new Object[newCapacity];
      System.arraycopy(this.spr_u2031_, 0, newValues, 0, this.spr_u2019_);
      for (int index = 0; index < this.spr_u2019_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u203C_ = newBuckets;
      this.spr_u2021_ = newHashes;
      this.spr_u201D_ = newNext;
      this.spr_u2022_ = newKeys;
      this.spr_u2031_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static char[] spr_u322C__u20DD__u2529_(com.spire.presentation.packages.sprjpp arg0) {
      char[] recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }

   public static int[] spr_u2590__u2522_(com.spire.presentation.packages.sprjpp arg0) {
      int[] recoveredValue0 = arg0.spr_u2021_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u3180__u2529_(com.spire.presentation.packages.sprjpp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_u2523__u2522_(com.spire.presentation.packages.sprjpp arg0) {
      int recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }
}
