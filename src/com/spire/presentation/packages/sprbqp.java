package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkkaa;
import com.spire.presentation.packages.sprmwp;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprprn;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprbqp {
   private int[] spr_u2021_;
   private int spr_u2022_;
   private String[] spr_u00AE_;
   private static String spr_u00A9_;
   private int[] spr_u2019_;
   private static final int spr_u00B6_ = -1;
   private int spr_u201C_;
   private int[] spr_u2018_;
   private int spr_u2020_;
   private static String spr_u2026_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int[] spr_u203C_;
   private int spr_u201D_;
   private static int spr_u2031_;

   public boolean spr_u2556__u2521_/* $VF was: spr╖┡ */(String s) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = ++i) {
         if (this.spr_u2021_[i] >= 0 && spr_u251F__u2529_/* $VF was: spr┟┩ */(this.spr_u00AE_[i], s)) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      if (this.spr_u2019_ != null) {
         int j;
         int k = (j = this.spr_u233C__u2522_/* $VF was: spr⌼┢ */(i)) % this.spr_u2019_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u2019_[k]; j1 >= 0; j1 = i1 = this.spr_u2018_[i1]) {
            if (this.spr_u2021_[i1] == j && this.spr_u2042__u2522_/* $VF was: spr⁂┢ */(this.spr_u203C_[i1], i)) {
               sprbqp sprbqp;
               if (l < 0) {
                  sprbqp = this;
                  this.spr_u2019_[k] = this.spr_u2018_[i1];
               } else {
                  sprbqp = this;
                  this.spr_u2018_[l] = this.spr_u2018_[i1];
               }

               sprbqp.spr_u2021_[i1] = -1;
               this.spr_u2018_[i1] = this.spr_u201D_;
               this.spr_u203C_[i1] = spr_u2031_;
               this.spr_u00AE_[i1] = spr_u00A9_;
               this.spr_u201D_ = i1;
               this.spr_u2022_++;
               this.spr_u201C_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i) >= 0;
   }

   public sprbqp() {
      this(0);
   }

   public String spr_u2534_/* $VF was: spr┴ */(int i) {
      int j;
      return (j = this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i)) >= 0 ? this.spr_u00AE_[j] : spr_u2026_;
   }

   public static boolean spr_u2440__u2529_/* $VF was: spr⑀┩ */(String s) {
      return spr_u251F__u2529_/* $VF was: spr┟┩ */(s, spr_u2026_);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2020_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2019_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2021_, 0, this.spr_u2020_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2018_, 0, this.spr_u2020_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u203C_, 0, this.spr_u2020_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u00AE_, 0, this.spr_u2020_);
         this.spr_u201D_ = -1;
         this.spr_u2020_ = 0;
         this.spr_u2022_ = 0;
         this.spr_u201C_++;
      }
   }

   public sprbqp(sprbqp sprbqp) {
      this(sprbqp != null ? sprbqp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprbqp, sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("shtu~ny`ex"));
      sprmwp sprmwpx;
      sprmwp sprmwpx__local100_14 = sprmwpx = sprbqp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprmwpx__local100_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         int i = sprmwpx__local100_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprmwpx__local100_14 = sprmwpx__local100_14;
         this.spr_u00AC__u222D_/* $VF was: spr¬∭ */(i, sprmwpx__local100_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public sprbqp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\"\\\"O*X:"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public void spr_u00AC__u222D_/* $VF was: spr¬∭ */(int i, String s) {
      this.spr_u2585__u2522_/* $VF was: spr▅┢ */(i, s, true);
   }

   public void spr_u232D__u222D_/* $VF was: spr⌭∭ */(int i, String s) {
      this.spr_u2585__u2522_/* $VF was: spr▅┢ */(i, s, false);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2020_ - this.spr_u2022_;
   }

   public sprmwp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprmwp(this);
   }

   private static String spr_u322C__u20DD__u2521_() {
      return null;
   }

   private /* synthetic */ int spr_u2529__u2522_(int arg0) {
        if (this.spr_u2019_ != null) {
            int n;
            sprbqp sprbqp2 = this;
            int n2 = sprbqp2.spr_u233C__u2522_(arg0);
            int n3 = n = sprbqp2.spr_u2019_[n2 % this.spr_u2019_.length];
            while (n3 >= 0) {
                if (this.spr_u2021_[n] == n2) {
                    sprbqp sprbqp3 = this;
                    if (sprbqp3.spr_u2042__u2522_(sprbqp3.spr_u203C_[n], arg0)) {
                        return n;
                    }
                }
                n3 = this.spr_u2018_[n];
            }
        }
        return -1;
    }

   private /* synthetic */ void spr_u2585__u2522_(int arg0, String arg1, boolean arg2) {
        int n;
        int n2;
        if (this.spr_u2019_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        sprbqp sprbqp2 = this;
        int n3 = sprbqp2.spr_u233C__u2522_(arg0);
        int n4 = n2 = sprbqp2.spr_u2019_[n3 % this.spr_u2019_.length];
        while (n4 >= 0) {
            if (this.spr_u2021_[n2] == n3) {
                sprbqp sprbqp3 = this;
                if (sprbqp3.spr_u2042__u2522_(sprbqp3.spr_u203C_[n2], arg0)) {
                    if (arg2) {
                        throw new IllegalStateException(sprkkaa.spr_u2156__u201C_((String)"mcZ\"@6Ic[*X+\f7D&\f0\\&O*J*I'\f(I:\f+M0\f\"@1I\"H:\f!I&BcM'H&Hm"));
                    }
                    sprbqp sprbqp4 = this;
                    sprbqp4.spr_u00AE_[n2] = arg1;
                    ++sprbqp4.spr_u201C_;
                    return;
                }
            }
            n4 = this.spr_u2018_[n2];
        }
        sprbqp sprbqp5 = this;
        if (this.spr_u2022_ > 0) {
            n2 = sprbqp5.spr_u201D_;
            n = n3;
            sprbqp sprbqp6 = this;
            sprbqp6.spr_u201D_ = sprbqp6.spr_u2018_[n2];
            --sprbqp6.spr_u2022_;
        } else {
            if (sprbqp5.spr_u2020_ == this.spr_u2021_.length) {
                this.spr_u2021__u251E_();
            }
            sprbqp sprbqp7 = this;
            n2 = sprbqp7.spr_u2020_++;
            n = n3;
        }
        int n5 = n % this.spr_u2019_.length;
        sprbqp sprbqp8 = this;
        sprbqp8.spr_u2021_[n2] = n3;
        sprbqp sprbqp9 = this;
        sprbqp8.spr_u2018_[n2] = sprbqp9.spr_u2019_[n5];
        sprbqp9.spr_u203C_[n2] = arg0;
        sprbqp8.spr_u00AE_[n2] = arg1;
        sprbqp8.spr_u2019_[n5] = n2;
        ++sprbqp8.spr_u201C_;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprbqp sprbqp2 = this;
        int n2 = n;
        sprbqp sprbqp3 = this;
        this.spr_u2019_ = new int[n];
        sprbqp3.spr_u251D__u2521_(sprbqp3.spr_u2019_);
        sprbqp3.spr_u2021_ = new int[n];
        this.spr_u2018_ = new int[n2];
        sprbqp2.spr_u203C_ = new int[n2];
        sprbqp2.spr_u00AE_ = new String[n];
        this.spr_u201D_ = -1;
    }

   private static /* synthetic */ boolean spr_u251F__u2529_(String arg0, String arg1) {
        return sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)arg0, (String)arg1);
    }

   private /* synthetic */ int spr_u233C__u2522_(int arg0) {
        int n = Integer.MAX_VALUE;
        return sprcwp.spr_u233C__u2522_((int)arg0) & n;
    }

   private /* synthetic */ boolean spr_u2042__u2522_(int arg0, int arg1) {
        return arg0 == arg1;
    }

   public static /* synthetic */ int spr_u2022__u2522_(sprbqp arg0) {
        return arg0.spr_u201C_;
    }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2020_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u2021_, 0, newHashes, 0, this.spr_u2020_);
      int[] newNext = new int[newCapacity];
      int[] newKeys = new int[newCapacity];
      System.arraycopy(this.spr_u203C_, 0, newKeys, 0, this.spr_u2020_);
      String[] newValues = new String[newCapacity];
      System.arraycopy(this.spr_u00AE_, 0, newValues, 0, this.spr_u2020_);
      for (int index = 0; index < this.spr_u2020_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2019_ = newBuckets;
      this.spr_u2021_ = newHashes;
      this.spr_u2018_ = newNext;
      this.spr_u203C_ = newKeys;
      this.spr_u00AE_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static int spr_u2539__u2529_(com.spire.presentation.packages.sprbqp arg0) {
      int recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }

   public static int[] spr_u253F__u2522_(com.spire.presentation.packages.sprbqp arg0) {
      int[] recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static java.lang.String[] spr_u2553__u2529_(com.spire.presentation.packages.sprbqp arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static int[] spr_u252A__u2529_(com.spire.presentation.packages.sprbqp arg0) {
      int[] recoveredValue0 = arg0.spr_u2021_;
      return recoveredValue0;
   }
}
