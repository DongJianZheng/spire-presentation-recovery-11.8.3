package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprdfj;
import com.spire.presentation.packages.sprgtp;
import com.spire.presentation.packages.sprhsp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprljg;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprrpp {
   private int[] spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private int[] spr_u00AE_;
   private int spr_u00A9_;
   private static Object spr_u2019_;
   private static Object spr_u00B6_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private static final int spr_u201C_ = -1;
   private int spr_u2018_;
   private static int spr_u2020_;
   private Object[] spr_u2026_;
   private sprgtp spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2022_ - this.spr_u2021_;
   }

   public Object spr_u2534_/* $VF was: spr┴ */(int i) {
      int j;
      return (j = this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i)) >= 0 ? this.spr_u2026_[j] : spr_u00B6_;
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, Object object) {
      this.spr_u203C__u2522_/* $VF was: spr‼┢ */(i, object, false);
   }

   public sprrpp() {
      this(0);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2022_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u00AE_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2031_, 0, this.spr_u2022_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u2022_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2122_, 0, this.spr_u2022_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2022_);
         this.spr_u00A9_ = -1;
         this.spr_u2022_ = 0;
         this.spr_u2021_ = 0;
         this.spr_u2018_++;
      }
   }

   public boolean spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      if (this.spr_u00AE_ != null) {
         int j;
         int k = (j = this.spr_u233C__u2522_/* $VF was: spr⌼┢ */(i)) % this.spr_u00AE_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u00AE_[k]; j1 >= 0; j1 = i1 = this.spr_u201D_[i1]) {
            if (this.spr_u2031_[i1] == j && this.spr_u2042__u2522_/* $VF was: spr⁂┢ */(this.spr_u2122_[i1], i)) {
               sprrpp sprrpp;
               if (l < 0) {
                  sprrpp = this;
                  this.spr_u00AE_[k] = this.spr_u201D_[i1];
               } else {
                  sprrpp = this;
                  this.spr_u201D_[l] = this.spr_u201D_[i1];
               }

               sprrpp.spr_u2031_[i1] = -1;
               this.spr_u201D_[i1] = this.spr_u00A9_;
               this.spr_u2122_[i1] = spr_u2020_;
               this.spr_u2026_[i1] = spr_u2019_;
               this.spr_u00A9_ = i1;
               this.spr_u2021_++;
               this.spr_u2018_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public void spr_u222B__u2514_/* $VF was: spr∫└ */(int i, Object object) {
      this.spr_u203C__u2522_/* $VF was: spr‼┢ */(i, object, true);
   }

   public Iterable spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprgtp(this);
      }

      return this.spr_u203C_;
   }

   public sprhsp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprhsp(this);
   }

   public sprrpp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("_yLy_qHa"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public sprrpp(sprrpp sprrpp) {
      this(sprrpp != null ? sprrpp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprrpp, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("~:y's<t2h*"));
      sprhsp sprhspx;
      sprhsp sprhspx__local113_14 = sprhspx = sprrpp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprhspx__local113_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         int i = sprhspx__local113_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprhspx__local113_14 = sprhspx__local113_14;
         this.spr_u222B__u2514_/* $VF was: spr∫└ */(i, sprhspx__local113_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      int i;
      for (int j = i = 0; j < this.spr_u2022_; j = ++i) {
         if (this.spr_u2031_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u2026_[i], object)) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u00B6_);
   }

   public int[] spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      int i;
      int[] aint1 = new int[i = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag = true;
      int[] aint = aint1;
      System.arraycopy(this.spr_u2122_, 0, aint, 0, i);
      return aint;
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i) >= 0;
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

   public static int spr_u21A1__u2522_(sprrpp arg0) {
      return arg0.spr_u2018_;
   }

   private int spr_u2529__u2522_(int arg0) {
      if (this.spr_u00AE_ != null) {
         int var2 = this.spr_u233C__u2522_(arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u00AE_[var2 % this.spr_u00AE_.length]; var10000 >= 0; var10000 = var3 = this.spr_u201D_[var3]) {
            if (this.spr_u2031_[var3] == var2 && this.spr_u2042__u2522_(this.spr_u2122_[var3], arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private void spr_u203C__u2522_(int arg0, Object arg1, boolean arg2) {
      if (this.spr_u00AE_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var4 = this.spr_u233C__u2522_(arg0);

      int var5;
      for(int var10000 = var5 = this.spr_u00AE_[var4 % this.spr_u00AE_.length]; var10000 >= 0; var10000 = var5 = this.spr_u201D_[var5]) {
         if (this.spr_u2031_[var5] == var4 && this.spr_u2042__u2522_(this.spr_u2122_[var5], arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprdfj.spr_u2156__u201C_("[sl2v&\u007fsm:n;:'r6: j6y:|:\u007f7:8\u007f*:;{ :2v!\u007f2~*:1\u007f6ts{7~6~}"));
            }

            this.spr_u2026_[var5] = arg1;
            ++this.spr_u2018_;
            return;
         }
      }

      int var8;
      if (this.spr_u2021_ > 0) {
         var5 = this.spr_u00A9_;
         var8 = var4;
         this.spr_u00A9_ = this.spr_u201D_[var5];
         --this.spr_u2021_;
      } else {
         if (this.spr_u2022_ == this.spr_u2031_.length) {
            this.spr_u2021__u251E_();
         }

         var5 = this.spr_u2022_++;
         var8 = var4;
      }

      int var6 = var8 % this.spr_u00AE_.length;
      this.spr_u2031_[var5] = var4;
      this.spr_u201D_[var5] = this.spr_u00AE_[var6];
      this.spr_u2122_[var5] = arg0;
      this.spr_u2026_[var5] = arg1;
      this.spr_u00AE_[var6] = var5;
      ++this.spr_u2018_;
   }

   private int spr_u233C__u2522_(int arg0) {
      int var2 = Integer.MAX_VALUE;
      return sprcwp.spr_u233C__u2522_(arg0) & var2;
   }

   private boolean spr_u2042__u2522_(int arg0, int arg1) {
      return arg0 == arg1;
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2;
      int var10001 = var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10011 = new int[var2];
      boolean var10013 = true;
      this.spr_u00AE_ = var10011;
      this.spr_u251D__u2521_(this.spr_u00AE_);
      int[] var10007 = new int[var2];
      boolean var10009 = true;
      this.spr_u2031_ = var10007;
      int[] var10005 = new int[var2];
      boolean var6 = true;
      this.spr_u201D_ = var10005;
      int[] var10003 = new int[var2];
      boolean var5 = true;
      this.spr_u2122_ = var10003;
      Object[] var3 = new Object[var10001];
      boolean var4 = true;
      this.spr_u2026_ = var3;
      this.spr_u00A9_ = -1;
   }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2022_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u2031_, 0, newHashes, 0, this.spr_u2022_);
      int[] newNext = new int[newCapacity];
      int[] newKeys = new int[newCapacity];
      System.arraycopy(this.spr_u2122_, 0, newKeys, 0, this.spr_u2022_);
      Object[] newValues = new Object[newCapacity];
      System.arraycopy(this.spr_u2026_, 0, newValues, 0, this.spr_u2022_);
      for (int index = 0; index < this.spr_u2022_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u00AE_ = newBuckets;
      this.spr_u2031_ = newHashes;
      this.spr_u201D_ = newNext;
      this.spr_u2122_ = newKeys;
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

   public static int spr_u2578__u2522_(com.spire.presentation.packages.sprrpp arg0) {
      int recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u2122__u2529_(com.spire.presentation.packages.sprrpp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int[] spr_u322D__u20DF__u2529_(com.spire.presentation.packages.sprrpp arg0) {
      int[] recoveredValue0 = arg0.spr_u2122_;
      return recoveredValue0;
   }

   public static int[] spr_u215C__u2529_(com.spire.presentation.packages.sprrpp arg0) {
      int[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
