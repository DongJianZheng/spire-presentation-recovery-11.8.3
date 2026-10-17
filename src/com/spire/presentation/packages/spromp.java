package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfdf;
import com.spire.presentation.packages.sprfop;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpmp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprsod;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
@sprtea
public class spromp {
   private int spr_u2122_;
   private static int spr_u2021_;
   private int[] spr_u2022_;
   private int[] spr_u00AE_;
   private int spr_u00A9_;
   private static final int spr_u2019_ = -1;
   private sprfop spr_u00B6_;
   private static int spr_u201C_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int spr_u2018_;
   private int spr_u2020_;
   private int[] spr_u2026_;
   private Object[] spr_u203C_;
   private static Object spr_u201D_;
   private int[] spr_u2031_;

   public spromp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("a;r;a3v#"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2018_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2022_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u2018_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2026_, 0, this.spr_u2018_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u203C_, 0, this.spr_u2018_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2031_, 0, this.spr_u2018_);
         this.spr_u00A9_ = -1;
         this.spr_u2018_ = 0;
         this.spr_u2020_ = 0;
         this.spr_u2122_++;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2018_ - this.spr_u2020_;
   }

   public spromp(spromp spromp) {
      this(spromp != null ? spromp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(spromp, sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3a.k5l;p#"));
      sprpmp sprpmpx;
      sprpmp sprpmpx__local49_14 = sprpmpx = spromp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprpmpx__local49_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         Object object = sprpmpx__local49_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprpmpx__local49_14 = sprpmpx__local49_14;
         this.spr_u257C__u2529_/* $VF was: spr╼┩ */(object, sprpmpx__local49_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Object object) {
      return this.spr_u25A4__u2521_/* $VF was: spr▤┡ */(object) >= 0;
   }

   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(Object object) {
      spr_u258D__u2522_/* $VF was: spr▍┢ */(object);
      if (this.spr_u2022_ != null) {
         int i;
         int j = (i = this.spr_u252B__u2018_/* $VF was: spr┫‘ */(object)) % this.spr_u2022_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u2022_[j]; i1 >= 0; i1 = l = this.spr_u2026_[l]) {
            if (this.spr_u00AE_[l] == i && this.spr_u2525__u2521_/* $VF was: spr┥┡ */(this.spr_u203C_[l], object)) {
               spromp spromp;
               if (k < 0) {
                  spromp = this;
                  this.spr_u2022_[j] = this.spr_u2026_[l];
               } else {
                  spromp = this;
                  this.spr_u2026_[k] = this.spr_u2026_[l];
               }

               spromp.spr_u00AE_[l] = -1;
               this.spr_u2026_[l] = this.spr_u00A9_;
               this.spr_u203C_[l] = spr_u201D_;
               this.spr_u2031_[l] = spr_u2021_;
               this.spr_u00A9_ = l;
               this.spr_u2020_++;
               this.spr_u2122_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public void spr_u257C__u2529_/* $VF was: spr╼┩ */(Object object, int i) {
      this.spr_u253F__u2529_/* $VF was: spr┿┩ */(object, i, true);
   }

   public static boolean spr_u2339__u2521_/* $VF was: spr⌹┡ */(int i) {
      return spr_u2444__u2529_/* $VF was: spr⑄┩ */(i, spr_u201C_);
   }

   public void spr_u222C__u2522_/* $VF was: spr∬┢ */(Object object, int i) {
      this.spr_u253F__u2529_/* $VF was: spr┿┩ */(object, i, false);
   }

   public sprpmp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprpmp(this);
   }

   public Iterable spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = new sprfop(this);
      }

      return this.spr_u00B6_;
   }

   public boolean spr_u2587__u2521_/* $VF was: spr▇┡ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2018_; k = ++j) {
         if (this.spr_u00AE_[j] >= 0 && spr_u2444__u2529_/* $VF was: spr⑄┩ */(this.spr_u2031_[j], i)) {
            return true;
         }
      }

      return false;
   }

   public spromp() {
      this(0);
   }

   public int spr_u2580__u2521_/* $VF was: spr▀┡ */(Object object) {
      int i;
      return (i = this.spr_u25A4__u2521_/* $VF was: spr▤┡ */(object)) >= 0 ? this.spr_u2031_[i] : spr_u201C_;
   }

   private static int spr_u322C__u20DD__u2521_() {
      return Integer.MIN_VALUE;
   }

   private static boolean spr_u2444__u2529_(int arg0, int arg1) {
      return arg0 == arg1;
   }

   public static int spr_u2540__u2522_(spromp arg0) {
      return arg0.spr_u2122_;
   }

   private int spr_u25A4__u2521_(Object arg0) {
      spr_u258D__u2522_(arg0);
      if (this.spr_u2022_ != null) {
         int var2 = this.spr_u252B__u2018_(arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u2022_[var2 % this.spr_u2022_.length]; var10000 >= 0; var10000 = var3 = this.spr_u2026_[var3]) {
            if (this.spr_u00AE_[var3] == var2 && this.spr_u2525__u2521_(this.spr_u203C_[var3], arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private void spr_u253F__u2529_(Object arg0, int arg1, boolean arg2) {
      spr_u258D__u2522_(arg0);
      if (this.spr_u2022_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var4 = this.spr_u252B__u2018_(arg0);

      int var5;
      for(int var10000 = var5 = this.spr_u2022_[var4 % this.spr_u2022_.length]; var10000 >= 0; var10000 = var5 = this.spr_u2026_[var5]) {
         if (this.spr_u00AE_[var5] == var4 && this.spr_u2525__u2521_(this.spr_u203C_[var5], arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprfdf.spr_u2156__u201C_("csT2N&GsU:V;\u0002'J6\u0002 R6A:D:G7\u00028G*\u0002;C \u00022N!G2F*\u00021G6LsC7F6F}"));
            }

            this.spr_u2031_[var5] = arg1;
            ++this.spr_u2122_;
            return;
         }
      }

      int var8;
      if (this.spr_u2020_ > 0) {
         var5 = this.spr_u00A9_;
         var8 = var4;
         this.spr_u00A9_ = this.spr_u2026_[var5];
         --this.spr_u2020_;
      } else {
         if (this.spr_u2018_ == this.spr_u00AE_.length) {
            this.spr_u2021__u251E_();
         }

         var5 = this.spr_u2018_++;
         var8 = var4;
      }

      int var6 = var8 % this.spr_u2022_.length;
      this.spr_u00AE_[var5] = var4;
      this.spr_u2026_[var5] = this.spr_u2022_[var6];
      this.spr_u203C_[var5] = arg0;
      this.spr_u2031_[var5] = arg1;
      this.spr_u2022_[var6] = var5;
      ++this.spr_u2122_;
   }

      private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2018_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u00AE_, 0, newHashes, 0, this.spr_u2018_);
      int[] newNext = new int[newCapacity];
      Object[] newKeys = new Object[newCapacity];
      System.arraycopy(this.spr_u203C_, 0, newKeys, 0, this.spr_u2018_);
      int[] newValues = new int[newCapacity];
      System.arraycopy(this.spr_u2031_, 0, newValues, 0, this.spr_u2018_);
      for (int index = 0; index < this.spr_u2018_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2022_ = newBuckets;
      this.spr_u00AE_ = newHashes;
      this.spr_u2026_ = newNext;
      this.spr_u203C_ = newKeys;
      this.spr_u2031_ = newValues;
   }

   private int spr_u252B__u2018_(Object arg0) {
      int var2 = Integer.MAX_VALUE;
      return arg0.hashCode() & var2;
   }

   private boolean spr_u2525__u2521_(Object arg0, Object arg1) {
      return arg0.equals(arg1);
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2;
      int var10001 = var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10009 = new int[var2];
      boolean var10011 = true;
      this.spr_u2022_ = var10009;
      this.spr_u251D__u2521_(this.spr_u2022_);
      int[] var10005 = new int[var2];
      boolean var10007 = true;
      this.spr_u00AE_ = var10005;
      int[] var10003 = new int[var2];
      boolean var6 = true;
      this.spr_u2026_ = var10003;
      Object[] var3 = new Object[var10001];
      boolean var4 = true;
      this.spr_u203C_ = var3;
      int[] var5 = new int[var2];
      var6 = true;
      this.spr_u2031_ = var5;
      this.spr_u00A9_ = -1;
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

   private static /* synthetic */ void spr_u258D__u2522_(Object arg0) {
        if (arg0 == null) {
            throw new NullPointerException("key");
        }
    }

   public static java.lang.Object[] spr_u2243__u2522_(com.spire.presentation.packages.spromp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static int[] spr_u2518__u2522_(com.spire.presentation.packages.spromp arg0) {
      int[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int[] spr_u2556__u2522_(com.spire.presentation.packages.spromp arg0) {
      int[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static int spr_u2019__u2522_(com.spire.presentation.packages.spromp arg0) {
      int recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }
}
