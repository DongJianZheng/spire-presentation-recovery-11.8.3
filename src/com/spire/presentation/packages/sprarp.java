package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprefs;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprnvc;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprurp;
import com.spire.presentation.packages.sprxnp;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprarp {
   private int[] spr_u2122_;
   private int[] spr_u2021_;
   private int spr_u2022_;
   private static long spr_u00AE_;
   private sprxnp spr_u00A9_;
   private static final int spr_u2019_ = -1;
   private int[] spr_u00B6_;
   private Object[] spr_u201C_;
   private int spr_u2018_;
   private static Object spr_u2020_;
   private int spr_u2026_;
   private static Object spr_u203C_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int spr_u201D_;
   private long[] spr_u2031_;

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = ++i) {
         if (this.spr_u00B6_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u201C_[i], object)) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_uFE34__u2521_/* $VF was: spr︴┡ */(long i) {
      if (this.spr_u2021_ != null) {
         int j;
         int k = (j = this.spr_u257B__u2521_/* $VF was: spr╻┡ */(i)) % this.spr_u2021_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u2021_[k]; j1 >= 0; j1 = i1 = this.spr_u2122_[i1]) {
            if (this.spr_u00B6_[i1] == j && this.spr_u2326__u2521_/* $VF was: spr⌦┡ */(this.spr_u2031_[i1], i)) {
               sprarp sprarp;
               if (l < 0) {
                  sprarp = this;
                  this.spr_u2021_[k] = this.spr_u2122_[i1];
               } else {
                  sprarp = this;
                  this.spr_u2122_[l] = this.spr_u2122_[i1];
               }

               sprarp.spr_u00B6_[i1] = -1;
               this.spr_u2122_[i1] = this.spr_u2022_;
               this.spr_u2031_[i1] = spr_u00AE_;
               this.spr_u201C_[i1] = spr_u2020_;
               this.spr_u2022_ = i1;
               this.spr_u2018_++;
               this.spr_u2026_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u203C_);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u201D_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2021_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00B6_, 0, this.spr_u201D_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2122_, 0, this.spr_u201D_);
         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2031_, 0, this.spr_u201D_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u201C_, 0, this.spr_u201D_);
         this.spr_u2022_ = -1;
         this.spr_u201D_ = 0;
         this.spr_u2018_ = 0;
         this.spr_u2026_++;
      }
   }

   public sprurp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprurp(this);
   }

   public void spr_u2584__u2522_/* $VF was: spr▄┢ */(long i, Object object) {
      this.spr_u2159__u2529_/* $VF was: spr⅙┩ */(i, object, false);
   }

   public sprarp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("A?R?A7V'"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u2528__u2522_/* $VF was: spr┨┢ */(long i, Object object) {
      this.spr_u2159__u2529_/* $VF was: spr⅙┩ */(i, object, true);
   }

   public Iterable spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u00A9_ == null) {
         this.spr_u00A9_ = new sprxnp(this);
      }

      return this.spr_u00A9_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_ - this.spr_u2018_;
   }

   public Object spr_u251D__u251E_/* $VF was: spr┝┞ */(long i) {
      int j;
      return (j = this.spr_u2023__u2529_/* $VF was: spr‣┩ */(i)) >= 0 ? this.spr_u201C_[j] : spr_u203C_;
   }

   public boolean spr_u222F__u2521_/* $VF was: spr∯┡ */(long i) {
      return this.spr_u2023__u2529_/* $VF was: spr‣┩ */(i) >= 0;
   }

   public sprarp() {
      this(0);
   }

   public sprarp(sprarp sprarp) {
      this(sprarp != null ? sprarp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprarp, sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */(">g9z3a4o(w"));
      sprurp sprurpx;
      sprurp sprurpx__local132_14 = sprurpx = sprarp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprurpx__local132_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         sprurpx__local132_14 = sprurpx__local132_14;
         this.spr_u2528__u2522_/* $VF was: spr┨┢ */(sprurpx__local132_14.spr_u2594__u2521_/* $VF was: spr▔┡ */(), sprurpx__local132_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   private static Object spr_u322C__u20DD__u2521_() {
      return null;
   }

   private static boolean spr_u2584__u2521_(Object arg0, Object arg1) {
      if (arg0 == null) {
         return arg1 == null;
      } else {
         return arg0.equals(arg1);
      }
   }

   public static int spr_u2551__u2522_(sprarp arg0) {
      return arg0.spr_u2026_;
   }

   private /* synthetic */ void spr_u2159__u2529_(long arg0, Object arg1, boolean arg2) {
        int n;
        int n2;
        if (this.spr_u2021_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        sprarp sprarp2 = this;
        int n3 = sprarp2.spr_u257B__u2521_(arg0);
        int n4 = n2 = sprarp2.spr_u2021_[n3 % this.spr_u2021_.length];
        while (n4 >= 0) {
            if (this.spr_u00B6_[n2] == n3) {
                sprarp sprarp3 = this;
                if (sprarp3.spr_u2326__u2521_(sprarp3.spr_u2031_[n2], arg0)) {
                    if (arg2) {
                        throw new IllegalStateException(sprefs.spr_u2156__u201C_((String)"\u001b.,o6{?.-g.fzz2kz}*k9g<g?jze?wzf;}zo6|?o>wzl?k4.;j>k> "));
                    }
                    sprarp sprarp4 = this;
                    sprarp4.spr_u201C_[n2] = arg1;
                    ++sprarp4.spr_u2026_;
                    return;
                }
            }
            n4 = this.spr_u2122_[n2];
        }
        sprarp sprarp5 = this;
        if (this.spr_u2018_ > 0) {
            n2 = sprarp5.spr_u2022_;
            n = n3;
            sprarp sprarp6 = this;
            sprarp6.spr_u2022_ = sprarp6.spr_u2122_[n2];
            --sprarp6.spr_u2018_;
        } else {
            if (sprarp5.spr_u201D_ == this.spr_u00B6_.length) {
                this.spr_u2021__u251E_();
            }
            sprarp sprarp7 = this;
            n2 = sprarp7.spr_u201D_++;
            n = n3;
        }
        int n5 = n % this.spr_u2021_.length;
        sprarp sprarp8 = this;
        sprarp8.spr_u00B6_[n2] = n3;
        sprarp sprarp9 = this;
        sprarp8.spr_u2122_[n2] = sprarp9.spr_u2021_[n5];
        sprarp9.spr_u2031_[n2] = arg0;
        sprarp8.spr_u201C_[n2] = arg1;
        sprarp8.spr_u2021_[n5] = n2;
        ++sprarp8.spr_u2026_;
    }

   private /* synthetic */ int spr_u2023__u2529_(long arg0) {
        if (this.spr_u2021_ != null) {
            int n;
            sprarp sprarp2 = this;
            int n2 = sprarp2.spr_u257B__u2521_(arg0);
            int n3 = n = sprarp2.spr_u2021_[n2 % this.spr_u2021_.length];
            while (n3 >= 0) {
                if (this.spr_u00B6_[n] == n2) {
                    sprarp sprarp3 = this;
                    if (sprarp3.spr_u2326__u2521_(sprarp3.spr_u2031_[n], arg0)) {
                        return n;
                    }
                }
                n3 = this.spr_u2122_[n];
            }
        }
        return -1;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprarp sprarp2 = this;
        int n2 = n;
        sprarp sprarp3 = this;
        this.spr_u2021_ = new int[n];
        sprarp3.spr_u251D__u2521_(sprarp3.spr_u2021_);
        sprarp3.spr_u00B6_ = new int[n];
        this.spr_u2122_ = new int[n2];
        sprarp2.spr_u2031_ = new long[n2];
        sprarp2.spr_u201C_ = new Object[n];
        this.spr_u2022_ = -1;
    }

   private /* synthetic */ int spr_u257B__u2521_(long arg0) {
        int n = Integer.MAX_VALUE;
        return sprcwp.spr_u257B__u2521_((long)arg0) & n;
    }

   private /* synthetic */ boolean spr_u2326__u2521_(long arg0, long arg1) {
        return arg0 == arg1;
    }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u201D_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u00B6_, 0, newHashes, 0, this.spr_u201D_);
      int[] newNext = new int[newCapacity];
      long[] newKeys = new long[newCapacity];
      System.arraycopy(this.spr_u2031_, 0, newKeys, 0, this.spr_u201D_);
      Object[] newValues = new Object[newCapacity];
      System.arraycopy(this.spr_u201C_, 0, newValues, 0, this.spr_u201D_);
      for (int index = 0; index < this.spr_u201D_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2021_ = newBuckets;
      this.spr_u00B6_ = newHashes;
      this.spr_u2122_ = newNext;
      this.spr_u2031_ = newKeys;
      this.spr_u201C_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static java.lang.Object[] spr_uFE34__u2522_(com.spire.presentation.packages.sprarp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }

   public static int[] spr_u2502__u2522_(com.spire.presentation.packages.sprarp arg0) {
      int[] recoveredValue0 = arg0.spr_u00B6_;
      return recoveredValue0;
   }

   public static long[] spr_u2514__u2522_(com.spire.presentation.packages.sprarp arg0) {
      long[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_u252D__u2522_(com.spire.presentation.packages.sprarp arg0) {
      int recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
