package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprxmf;
import com.spire.presentation.packages.spryxp;
import com.spire.presentation.packages.sprzrp;
@sprtea
public class sprzup {
   private int[] spr_u2021_;
   private int spr_u2022_;
   private int[] spr_u00AE_;
   private static int spr_u00A9_;
   private char[] spr_u2019_;
   private static char spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int[] spr_u2020_;
   private static final int spr_u2026_ = -1;
   private static char spr_u203C_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int spr_u201D_;
   private int[] spr_u2031_;

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2018_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2031_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u2018_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2020_, 0, this.spr_u2018_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2021_, 0, this.spr_u2018_);
         sprjgga.spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(this.spr_u2019_, 0, this.spr_u2018_);
         this.spr_u201C_ = -1;
         this.spr_u2018_ = 0;
         this.spr_u201D_ = 0;
         this.spr_u2022_++;
      }
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i) >= 0;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2018_ - this.spr_u201D_;
   }

   public void spr_u25A1__u2529_/* $VF was: spr□┩ */(int i, char j) {
      this.spr_u00AE__u2522_/* $VF was: spr®┢ */(i, (char)j, false);
   }

   public sprzrp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprzrp(this);
   }

   public sprzup() {
      this(0);
   }

   public char spr_u2534_/* $VF was: spr┴ */(int i) {
      int j;
      return (j = this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i)) >= 0 ? this.spr_u2019_[j] : spr_u203C_;
   }

   public static boolean spr_u2447__u2529_/* $VF was: spr⑇┩ */(char i) {
      return spr_u2447__u2521_/* $VF was: spr⑇┡ */((char)i, spr_u203C_);
   }

   public boolean spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      if (this.spr_u2031_ != null) {
         int j;
         int k = (j = this.spr_u233C__u2522_/* $VF was: spr⌼┢ */(i)) % this.spr_u2031_.length;
         int l = -1;

         int i1;
         for (int j1 = i1 = this.spr_u2031_[k]; j1 >= 0; j1 = i1 = this.spr_u2020_[i1]) {
            if (this.spr_u00AE_[i1] == j && this.spr_u2042__u2522_/* $VF was: spr⁂┢ */(this.spr_u2021_[i1], i)) {
               sprzup sprzup;
               if (l < 0) {
                  sprzup = this;
                  this.spr_u2031_[k] = this.spr_u2020_[i1];
               } else {
                  sprzup = this;
                  this.spr_u2020_[l] = this.spr_u2020_[i1];
               }

               sprzup.spr_u00AE_[i1] = -1;
               this.spr_u2020_[i1] = this.spr_u201C_;
               this.spr_u2021_[i1] = spr_u00A9_;
               this.spr_u2019_[i1] = spr_u00B6_;
               this.spr_u201C_ = i1;
               this.spr_u201D_++;
               this.spr_u2022_++;
               return true;
            }

            l = i1;
         }
      }

      return false;
   }

   public sprzup(sprzup sprzup) {
      this(sprzup != null ? sprzup.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprzup, sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("!8&%,>+07("));
      sprzrp sprzrpx;
      sprzrp sprzrpx__local101_14 = sprzrpx = sprzup.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprzrpx__local101_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         int i = sprzrpx__local101_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprzrpx__local101_14 = sprzrpx__local101_14;
         this.spr_u2538__u2522_/* $VF was: spr┸┢ */(i, sprzrpx__local101_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public boolean spr_u2122__u2521_/* $VF was: spr™┡ */(char i) {
      int j;
      for (int k = j = 0; k < this.spr_u2018_; k = ++j) {
         if (this.spr_u00AE_[j] >= 0 && spr_u2447__u2521_/* $VF was: spr⑇┡ */(this.spr_u2019_[j], (char)i)) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2538__u2522_/* $VF was: spr┸┢ */(int i, char j) {
      this.spr_u00AE__u2522_/* $VF was: spr®┢ */(i, (char)j, true);
   }

   public sprzup(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("nt}tn|yl"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   private static char spr_u322C__u20DD__u2521_() {
      return '\uffff';
   }

   private /* synthetic */ int spr_u2529__u2522_(int arg0) {
        if (this.spr_u2031_ != null) {
            int n;
            sprzup sprzup2 = this;
            int n2 = sprzup2.spr_u233C__u2522_(arg0);
            int n3 = n = sprzup2.spr_u2031_[n2 % this.spr_u2031_.length];
            while (n3 >= 0) {
                if (this.spr_u00AE_[n] == n2) {
                    sprzup sprzup3 = this;
                    if (sprzup3.spr_u2042__u2522_(sprzup3.spr_u2021_[n], arg0)) {
                        return n;
                    }
                }
                n3 = this.spr_u2020_[n];
            }
        }
        return -1;
    }

   private /* synthetic */ void spr_u00AE__u2522_(int arg0, char arg1, boolean arg2) {
        int n;
        int n2;
        if (this.spr_u2031_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        sprzup sprzup2 = this;
        int n3 = sprzup2.spr_u233C__u2522_(arg0);
        int n4 = n2 = sprzup2.spr_u2031_[n3 % this.spr_u2031_.length];
        while (n4 >= 0) {
            if (this.spr_u00AE_[n2] == n3) {
                sprzup sprzup3 = this;
                if (sprzup3.spr_u2042__u2522_(sprzup3.spr_u2021_[n2], arg0)) {
                    if (arg2) {
                        throw new IllegalStateException(sprxmf.spr_u2156__u201C_((String)"L5{ta`h5z|y}-aep-f}pn|k|hq-~hl-}lf-taghtil-whpc5lqipi;"));
                    }
                    sprzup sprzup4 = this;
                    sprzup4.spr_u2019_[n2] = arg1;
                    ++sprzup4.spr_u2022_;
                    return;
                }
            }
            n4 = this.spr_u2020_[n2];
        }
        sprzup sprzup5 = this;
        if (this.spr_u201D_ > 0) {
            n2 = sprzup5.spr_u201C_;
            n = n3;
            sprzup sprzup6 = this;
            sprzup6.spr_u201C_ = sprzup6.spr_u2020_[n2];
            --sprzup6.spr_u201D_;
        } else {
            if (sprzup5.spr_u2018_ == this.spr_u00AE_.length) {
                this.spr_u2021__u251E_();
            }
            sprzup sprzup7 = this;
            n2 = sprzup7.spr_u2018_++;
            n = n3;
        }
        int n5 = n % this.spr_u2031_.length;
        sprzup sprzup8 = this;
        sprzup8.spr_u00AE_[n2] = n3;
        sprzup sprzup9 = this;
        sprzup8.spr_u2020_[n2] = sprzup9.spr_u2031_[n5];
        sprzup9.spr_u2021_[n2] = arg0;
        sprzup8.spr_u2019_[n2] = arg1;
        sprzup8.spr_u2031_[n5] = n2;
        ++sprzup8.spr_u2022_;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprzup sprzup2 = this;
        int n2 = n;
        sprzup sprzup3 = this;
        sprzup sprzup4 = this;
        sprzup4.spr_u2031_ = new int[n];
        sprzup4.spr_u251D__u2521_(sprzup4.spr_u2031_);
        sprzup3.spr_u00AE_ = new int[n];
        sprzup3.spr_u2020_ = new int[n];
        this.spr_u2021_ = new int[n2];
        sprzup2.spr_u2019_ = new char[n2];
        sprzup2.spr_u201C_ = -1;
    }

   private static /* synthetic */ boolean spr_u2447__u2521_(char arg0, char arg1) {
        return arg0 == arg1;
    }

   private /* synthetic */ int spr_u233C__u2522_(int arg0) {
        int n = Integer.MAX_VALUE;
        return sprcwp.spr_u233C__u2522_((int)arg0) & n;
    }

   private /* synthetic */ boolean spr_u2042__u2522_(int arg0, int arg1) {
        return arg0 == arg1;
    }

   public static /* synthetic */ int spr_u2557__u2522_(sprzup arg0) {
        return arg0.spr_u2022_;
    }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2018_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u00AE_, 0, newHashes, 0, this.spr_u2018_);
      int[] newNext = new int[newCapacity];
      int[] newKeys = new int[newCapacity];
      System.arraycopy(this.spr_u2021_, 0, newKeys, 0, this.spr_u2018_);
      char[] newValues = new char[newCapacity];
      System.arraycopy(this.spr_u2019_, 0, newValues, 0, this.spr_u2018_);
      for (int index = 0; index < this.spr_u2018_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2031_ = newBuckets;
      this.spr_u00AE_ = newHashes;
      this.spr_u2020_ = newNext;
      this.spr_u2021_ = newKeys;
      this.spr_u2019_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static int[] spr_u251E__u2522_(com.spire.presentation.packages.sprzup arg0) {
      int[] recoveredValue0 = arg0.spr_u2021_;
      return recoveredValue0;
   }

   public static char[] spr_u2513__u2522_(com.spire.presentation.packages.sprzup arg0) {
      char[] recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }

   public static int[] spr_u2520__u2522_(com.spire.presentation.packages.sprzup arg0) {
      int[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static int spr_uFEFF__u2014__u2522_(com.spire.presentation.packages.sprzup arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprzup)(arg0)).spr_u2018_;
      return (int)(recoveredValue0);
   }
}
