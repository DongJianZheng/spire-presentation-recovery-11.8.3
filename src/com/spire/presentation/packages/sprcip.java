package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkip;
import com.spire.presentation.packages.sprmfp;
import com.spire.presentation.packages.sprogp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprqlfa;
import com.spire.presentation.packages.sprtck;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
import com.spire.presentation.packages.sprznp;
@sprtea
public class sprcip {
   private int[] spr_u00A7_;
   private sprogp spr_u2046_;
   private static String spr_u2122_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private static String spr_u2021_;
   private sprkip spr_u2022_;
   private int[] spr_u00AE_;
   private static final int spr_u00A9_ = -1;
   private int spr_u2019_;
   private int spr_u00B6_;
   private static String spr_u201C_;
   private String[] spr_u2018_;
   private int spr_u2020_;
   private String[] spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private int[] spr_u2031_;

   public Iterable spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u2046_ == null) {
         this.spr_u2046_ = new sprogp(this);
      }

      return this.spr_u2046_;
   }

   public boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      spr_u2519__u2521_/* $VF was: spr┙┡ */(s);
      if (this.spr_u2031_ != null) {
         int i;
         int j = (i = this.spr_u215E__u2521_/* $VF was: spr⅞┡ */(s)) % this.spr_u2031_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u2031_[j]; i1 >= 0; i1 = l = this.spr_u00AE_[l]) {
            if (this.spr_u00A7_[l] == i && this.spr_u25CF__u2521_/* $VF was: spr●┡ */(this.spr_u2018_[l], s)) {
               sprcip sprcip;
               if (k < 0) {
                  sprcip = this;
                  this.spr_u2031_[j] = this.spr_u00AE_[l];
               } else {
                  sprcip = this;
                  this.spr_u00AE_[k] = this.spr_u00AE_[l];
               }

               sprcip.spr_u00A7_[l] = -1;
               this.spr_u00AE_[l] = this.spr_u2019_;
               this.spr_u2018_[l] = spr_u2021_;
               this.spr_u2026_[l] = spr_u201C_;
               this.spr_u2019_ = l;
               this.spr_u00B6_++;
               this.spr_u203C_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2020_ - this.spr_u00B6_;
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      this.spr_u25A9__u2521_/* $VF was: spr▩┡ */(s, s1, true);
   }

   public Iterable spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u2022_ == null) {
         this.spr_u2022_ = new sprkip(this);
      }

      return this.spr_u2022_;
   }

   public void spr_u2530__u2444_/* $VF was: spr┰⑄ */(String s, String s1) {
      this.spr_u25A9__u2521_/* $VF was: spr▩┡ */(s, s1, false);
   }

   public static boolean spr_u2440__u2529_/* $VF was: spr⑀┩ */(String s) {
      return spr_u251F__u2529_/* $VF was: spr┟┩ */(s, spr_u2122_);
   }

   public sprmfp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprmfp(this);
   }

   public sprcip(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("4u'u4}#m"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public boolean spr_u2556__u2521_/* $VF was: spr╖┡ */(String s) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = ++i) {
         if (this.spr_u00A7_[i] >= 0 && spr_u251F__u2529_/* $VF was: spr┟┩ */(this.spr_u2026_[i], s)) {
            return true;
         }
      }

      return false;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2020_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2031_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00A7_, 0, this.spr_u2020_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u2020_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2018_, 0, this.spr_u2020_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2020_);
         this.spr_u2019_ = -1;
         this.spr_u2020_ = 0;
         this.spr_u00B6_ = 0;
         this.spr_u203C_++;
      }
   }

   public String spr_u251A_/* $VF was: spr┚ */(String s) {
      int i;
      return (i = this.spr_u2590__u2521_/* $VF was: spr▐┡ */(s)) >= 0 ? this.spr_u2026_[i] : spr_u2122_;
   }

   public sprcip(sprcip sprcip, boolean i) {
      this(sprcip);
      this.spr_u201D_ = !i;
   }

   public sprcip(sprcip sprcip) {
      this(sprcip != null ? sprcip.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprcip, sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("3}4`>{9u%m"));
      sprmfp sprmfpx;
      sprmfp sprmfpx__local140_14 = sprmfpx = sprcip.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprmfpx__local140_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         String s = sprmfpx__local140_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprmfpx__local140_14 = sprmfpx__local140_14;
         this.spr_u2533__u2444_/* $VF was: spr┳⑄ */(s, sprmfpx__local140_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public sprcip(boolean i) {
      this();
      this.spr_u201D_ = !i;
   }

   public sprcip(int i, boolean j) {
      this(i);
      this.spr_u201D_ = !j;
   }

   public sprcip() {
      this(0);
   }

   public boolean spr_u252E__u233A_/* $VF was: spr┮⌺ */(String s) {
      return this.spr_u2590__u2521_/* $VF was: spr▐┡ */(s) >= 0;
   }

   private static String spr_u322C__u20DD__u2521_() {
      return null;
   }

   private static boolean spr_u251F__u2529_(String arg0, String arg1) {
      if (arg0 == null) {
         return arg1 == null;
      } else {
         return arg0.equals(arg1);
      }
   }

   public static int spr_u251A__u2529_(sprcip arg0) {
      return arg0.spr_u203C_;
   }

   private void spr_u25A9__u2521_(String arg0, String arg1, boolean arg2) {
      spr_u2519__u2521_(arg0);
      if (this.spr_u2031_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var4 = this.spr_u215E__u2521_(arg0);

      int var5;
      for(int var10000 = var5 = this.spr_u2031_[var4 % this.spr_u2031_.length]; var10000 >= 0; var10000 = var5 = this.spr_u00AE_[var5]) {
         if (this.spr_u00A7_[var5] == var4 && this.spr_u25CF__u2521_(this.spr_u2018_[var5], arg0)) {
            if (arg2) {
               throw new IllegalStateException(sprqlfa.spr_u2156__u201C_("u?B~XjQ?Cv@w\u0014k\\z\u0014lDzWvRvQ{\u0014tQf\u0014wUl\u0014~XmQ~Pf\u0014}QzZ?U{PzP1"));
            }

            this.spr_u2026_[var5] = arg1;
            ++this.spr_u203C_;
            return;
         }
      }

      int var8;
      if (this.spr_u00B6_ > 0) {
         var5 = this.spr_u2019_;
         var8 = var4;
         this.spr_u2019_ = this.spr_u00AE_[var5];
         --this.spr_u00B6_;
      } else {
         if (this.spr_u2020_ == this.spr_u00A7_.length) {
            this.spr_u2021__u251E_();
         }

         var5 = this.spr_u2020_++;
         var8 = var4;
      }

      int var6 = var8 % this.spr_u2031_.length;
      this.spr_u00A7_[var5] = var4;
      this.spr_u00AE_[var5] = this.spr_u2031_[var6];
      this.spr_u2018_[var5] = arg0;
      this.spr_u2026_[var5] = arg1;
      this.spr_u2031_[var6] = var5;
      ++this.spr_u203C_;
   }

   private int spr_u2590__u2521_(String arg0) {
      spr_u2519__u2521_(arg0);
      if (this.spr_u2031_ != null) {
         int var2 = this.spr_u215E__u2521_(arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u2031_[var2 % this.spr_u2031_.length]; var10000 >= 0; var10000 = var3 = this.spr_u00AE_[var3]) {
            if (this.spr_u00A7_[var3] == var2 && this.spr_u25CF__u2521_(this.spr_u2018_[var3], arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private int spr_u215E__u2521_(String arg0) {
      int var2 = Integer.MAX_VALUE;
      return this.spr_u201D_ ? sprcwp.spr_u2546__u2522_(arg0) & var2 : arg0.hashCode() & var2;
   }

   private boolean spr_u25CF__u2521_(String arg0, String arg1) {
      return this.spr_u201D_ ? sprznp.spr_u2121__u2522_(arg0, arg1) : arg0.equals(arg1);
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2;
      int var10001 = var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10009 = new int[var2];
      boolean var10011 = true;
      this.spr_u2031_ = var10009;
      this.spr_u251D__u2521_(this.spr_u2031_);
      int[] var10005 = new int[var2];
      boolean var10007 = true;
      this.spr_u00A7_ = var10005;
      int[] var10003 = new int[var2];
      boolean var7 = true;
      this.spr_u00AE_ = var10003;
      String[] var3 = new String[var10001];
      boolean var5 = true;
      this.spr_u2018_ = var3;
      var3 = new String[var2];
      var5 = true;
      this.spr_u2026_ = var3;
      this.spr_u2019_ = -1;
   }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2020_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u00A7_, 0, newHashes, 0, this.spr_u2020_);
      int[] newNext = new int[newCapacity];
      String[] newKeys = new String[newCapacity];
      System.arraycopy(this.spr_u2018_, 0, newKeys, 0, this.spr_u2020_);
      String[] newValues = new String[newCapacity];
      System.arraycopy(this.spr_u2026_, 0, newValues, 0, this.spr_u2020_);
      for (int index = 0; index < this.spr_u2020_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2031_ = newBuckets;
      this.spr_u00A7_ = newHashes;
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

   private static /* synthetic */ void spr_u2519__u2521_(String arg0) {
        if (arg0 == null) {
            throw new NullPointerException("key");
        }
    }

   public static int spr_u2031__u2529_(com.spire.presentation.packages.sprcip arg0) {
      int recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }

   public static java.lang.String[] spr_u2502__u2529_(com.spire.presentation.packages.sprcip arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static java.lang.String[] spr_u2102__u2521_(com.spire.presentation.packages.sprcip arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int[] spr_u2523__u2521_(com.spire.presentation.packages.sprcip arg0) {
      int[] recoveredValue0 = arg0.spr_u00A7_;
      return recoveredValue0;
   }
}
