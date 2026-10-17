package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabl;
import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtcp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtgp;
import com.spire.presentation.packages.spruna;
import com.spire.presentation.packages.sprwjp;
import com.spire.presentation.packages.spryxp;
import com.spire.presentation.packages.sprznp;
@sprtea
public class sprmjp {
   private boolean spr_u00A7_;
   private static Object spr_u2046_;
   private static final int spr_u2122_ = -1;
   private static Object spr_u2021_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private sprtgp spr_u2022_;
   private int spr_u00AE_;
   private String[] spr_u00A9_;
   private static String spr_u2019_;
   private int spr_u00B6_;
   private Object[] spr_u201C_;
   private int[] spr_u2018_;
   private int[] spr_u2020_;
   private int spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;
   private sprwjp spr_u2031_;

   public sprmjp(int i, boolean j) {
      this(i);
      this.spr_u00A7_ = !j;
   }

   public sprmjp() {
      this(0);
   }

   public boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      spr_u2519__u2521_/* $VF was: spr┙┡ */(s);
      if (this.spr_u2018_ != null) {
         int i;
         int j = (i = this.spr_u215E__u2521_/* $VF was: spr⅞┡ */(s)) % this.spr_u2018_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u2018_[j]; i1 >= 0; i1 = l = this.spr_u2020_[l]) {
            if (this.spr_u203C_[l] == i && this.spr_u25CF__u2521_/* $VF was: spr●┡ */(this.spr_u00A9_[l], s)) {
               sprmjp sprmjp;
               if (k < 0) {
                  sprmjp = this;
                  this.spr_u2018_[j] = this.spr_u2020_[l];
               } else {
                  sprmjp = this;
                  this.spr_u2020_[k] = this.spr_u2020_[l];
               }

               sprmjp.spr_u203C_[l] = -1;
               this.spr_u2020_[l] = this.spr_u201D_;
               this.spr_u00A9_[l] = spr_u2019_;
               this.spr_u201C_[l] = spr_u2046_;
               this.spr_u201D_ = l;
               this.spr_u00AE_++;
               this.spr_u00B6_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public void spr_u203C__u2529_/* $VF was: spr‼┩ */(String s, Object object) {
      this.spr_u2522__u2521_/* $VF was: spr┢┡ */(s, object, false);
   }

   public sprmjp(boolean i) {
      this();
      this.spr_u00A7_ = !i;
   }

   public Object spr_u251A_/* $VF was: spr┚ */(String s) {
      int i;
      return (i = this.spr_u2590__u2521_/* $VF was: spr▐┡ */(s)) >= 0 ? this.spr_u201C_[i] : spr_u2021_;
   }

   public Iterable spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwjp(this);
      }

      return this.spr_u2031_;
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      int i;
      for (int j = i = 0; j < this.spr_u2026_; j = ++i) {
         if (this.spr_u203C_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u201C_[i], object)) {
            return true;
         }
      }

      return false;
   }

   public sprtcp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprtcp(this);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_ - this.spr_u00AE_;
   }

   public sprmjp(sprmjp sprmjp, boolean i) {
      this(sprmjp);
      this.spr_u00A7_ = !i;
   }

   public void spr_u258F__u2521_/* $VF was: spr▏┡ */(String s, Object object) {
      this.spr_u2522__u2521_/* $VF was: spr┢┡ */(s, object, true);
   }

   public sprmjp(sprmjp sprmjp) {
      this(sprmjp != null ? sprmjp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprmjp, sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("8B?_5D2J.R"));
      sprtcp sprtcpx;
      sprtcp sprtcpx__local121_14 = sprtcpx = sprmjp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprtcpx__local121_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         String s = sprtcpx__local121_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprtcpx__local121_14 = sprtcpx__local121_14;
         this.spr_u258F__u2521_/* $VF was: spr▏┡ */(s, sprtcpx__local121_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u2021_);
   }

   public Iterable spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u2022_ == null) {
         this.spr_u2022_ = new sprtgp(this);
      }

      return this.spr_u2022_;
   }

   public boolean spr_u252E__u233A_/* $VF was: spr┮⌺ */(String s) {
      return this.spr_u2590__u2521_/* $VF was: spr▐┡ */(s) >= 0;
   }

   public sprmjp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u000ev\u000ee\u0006r\u0016"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2026_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2018_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u203C_, 0, this.spr_u2026_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2020_, 0, this.spr_u2026_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u00A9_, 0, this.spr_u2026_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u201C_, 0, this.spr_u2026_);
         this.spr_u201D_ = -1;
         this.spr_u2026_ = 0;
         this.spr_u00AE_ = 0;
         this.spr_u00B6_++;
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

   public static int spr_u232C__u2529_(sprmjp arg0) {
      return arg0.spr_u00B6_;
   }

   private void spr_u2522__u2521_(String arg0, Object arg1, boolean arg2) {
      spr_u2519__u2521_(arg0);
      if (this.spr_u2018_ == null) {
         this.spr_u25A5__u222E_(0);
      }

      int var4 = this.spr_u215E__u2521_(arg0);

      int var5;
      for(int var10000 = var5 = this.spr_u2018_[var4 % this.spr_u2018_.length]; var10000 >= 0; var10000 = var5 = this.spr_u2020_[var5]) {
         if (this.spr_u203C_[var5] == var4 && this.spr_u25CF__u2521_(this.spr_u00A9_[var5], arg0)) {
            if (arg2) {
               throw new IllegalStateException(spruna.spr_u2156__u201C_("GOp\u000ej\u001acOq\u0006r\u0007&\u001bn\n&\u001cv\ne\u0006`\u0006c\u000b&\u0004c\u0016&\u0007g\u001c&\u000ej\u001dc\u000eb\u0016&\rc\nhOg\u000bb\nbA"));
            }

            this.spr_u201C_[var5] = arg1;
            ++this.spr_u00B6_;
            return;
         }
      }

      int var8;
      if (this.spr_u00AE_ > 0) {
         var5 = this.spr_u201D_;
         var8 = var4;
         this.spr_u201D_ = this.spr_u2020_[var5];
         --this.spr_u00AE_;
      } else {
         if (this.spr_u2026_ == this.spr_u203C_.length) {
            this.spr_u2021__u251E_();
         }

         var5 = this.spr_u2026_++;
         var8 = var4;
      }

      int var6 = var8 % this.spr_u2018_.length;
      this.spr_u203C_[var5] = var4;
      this.spr_u2020_[var5] = this.spr_u2018_[var6];
      this.spr_u00A9_[var5] = arg0;
      this.spr_u201C_[var5] = arg1;
      this.spr_u2018_[var6] = var5;
      ++this.spr_u00B6_;
   }

   private int spr_u2590__u2521_(String arg0) {
      spr_u2519__u2521_(arg0);
      if (this.spr_u2018_ != null) {
         int var2 = this.spr_u215E__u2521_(arg0);

         int var3;
         for(int var10000 = var3 = this.spr_u2018_[var2 % this.spr_u2018_.length]; var10000 >= 0; var10000 = var3 = this.spr_u2020_[var3]) {
            if (this.spr_u203C_[var3] == var2 && this.spr_u25CF__u2521_(this.spr_u00A9_[var3], arg0)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private int spr_u215E__u2521_(String arg0) {
      int var2 = Integer.MAX_VALUE;
      return this.spr_u00A7_ ? sprcwp.spr_u2546__u2522_(arg0) & var2 : arg0.hashCode() & var2;
   }

   private boolean spr_u25CF__u2521_(String arg0, String arg1) {
      return this.spr_u00A7_ ? sprznp.spr_u2121__u2522_(arg0, arg1) : arg0.equals(arg1);
   }

   private void spr_u25A5__u222E_(int arg0) {
      int var2;
      int var10001 = var2 = spryxp.spr_u25A7__u2523_(arg0);
      int[] var10009 = new int[var2];
      boolean var10011 = true;
      this.spr_u2018_ = var10009;
      this.spr_u251D__u2521_(this.spr_u2018_);
      int[] var10005 = new int[var2];
      boolean var10007 = true;
      this.spr_u203C_ = var10005;
      int[] var10003 = new int[var2];
      boolean var7 = true;
      this.spr_u2020_ = var10003;
      String[] var3 = new String[var10001];
      boolean var5 = true;
      this.spr_u00A9_ = var3;
      Object[] var4 = new Object[var2];
      var5 = true;
      this.spr_u201C_ = var4;
      this.spr_u201D_ = -1;
   }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2026_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u203C_, 0, newHashes, 0, this.spr_u2026_);
      int[] newNext = new int[newCapacity];
      String[] newKeys = new String[newCapacity];
      System.arraycopy(this.spr_u00A9_, 0, newKeys, 0, this.spr_u2026_);
      Object[] newValues = new Object[newCapacity];
      System.arraycopy(this.spr_u201C_, 0, newValues, 0, this.spr_u2026_);
      for (int index = 0; index < this.spr_u2026_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2018_ = newBuckets;
      this.spr_u203C_ = newHashes;
      this.spr_u2020_ = newNext;
      this.spr_u00A9_ = newKeys;
      this.spr_u201C_ = newValues;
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

   public static java.lang.String[] spr_u2514__u2521_(com.spire.presentation.packages.sprmjp arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u00A9_;
      return recoveredValue0;
   }

   public static int spr_u2476__u2521_(com.spire.presentation.packages.sprmjp arg0) {
      int recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int[] spr_u00AC__u2529_(com.spire.presentation.packages.sprmjp arg0) {
      int[] recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static java.lang.Object[] spr_u2518__u2529_(com.spire.presentation.packages.sprmjp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }
}
