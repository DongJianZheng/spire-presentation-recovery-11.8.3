package com.spire.presentation.packages;


import com.spire.presentation.packages.sprewp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtck;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprugg;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprtnp {
   private sprlzia[] spr_u2021_;
   private int spr_u2022_;
   private static int spr_u00AE_;
   private int[] spr_u00A9_;
   private int spr_u2019_;
   private static int spr_u00B6_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int[] spr_u201C_;
   private int spr_u2018_;
   private static final int spr_u2020_ = -1;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private static sprlzia spr_u2031_;

   public boolean spr_u2587__u2521_/* $VF was: spr▇┡ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2022_; k = ++j) {
         if (this.spr_u201C_[j] >= 0 && spr_u2444__u2529_/* $VF was: spr⑄┩ */(this.spr_u2026_[j], i)) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2510__u2522_/* $VF was: spr┐┢ */(sprlzia sprlzia, int i) {
      this.spr_u2154__u2529_/* $VF was: spr⅔┩ */(sprlzia, i, false);
   }

   public static boolean spr_u2339__u2521_/* $VF was: spr⌹┡ */(int i) {
      return spr_u2444__u2529_/* $VF was: spr⑄┩ */(i, spr_u00B6_);
   }

   public int spr_u2155__u2529_/* $VF was: spr⅕┩ */(sprlzia sprlzia) {
      int i;
      return (i = this.spr_u2328__u2522_/* $VF was: spr⌨┢ */(sprlzia)) >= 0 ? this.spr_u2026_[i] : spr_u00B6_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2022_ - this.spr_u203C_;
   }

   public sprtnp() {
      this(0);
   }

   public sprtnp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("f}u}fuqe"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public boolean spr_u232B__u2522_/* $VF was: spr⌫┢ */(sprlzia sprlzia) {
      if (this.spr_u201D_ != null) {
         int i;
         int j = (i = this.spr_u2550__u2522_/* $VF was: spr═┢ */(sprlzia)) % this.spr_u201D_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u201D_[j]; i1 >= 0; i1 = l = this.spr_u00A9_[l]) {
            if (this.spr_u201C_[l] == i && this.spr_u25CD__u2522_/* $VF was: spr◍┢ */(this.spr_u2021_[l], sprlzia)) {
               sprtnp sprtnp;
               if (k < 0) {
                  sprtnp = this;
                  this.spr_u201D_[j] = this.spr_u00A9_[l];
               } else {
                  sprtnp = this;
                  this.spr_u00A9_[k] = this.spr_u00A9_[l];
               }

               sprtnp.spr_u201C_[l] = -1;
               this.spr_u00A9_[l] = this.spr_u2019_;
               this.spr_u2021_[l] = spr_u2031_;
               this.spr_u2026_[l] = spr_u00AE_;
               this.spr_u2019_ = l;
               this.spr_u203C_++;
               this.spr_u2018_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public sprewp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprewp(this);
   }

   public sprtnp(sprtnp sprtnp) {
      this(sprtnp != null ? sprtnp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprtnp, sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("aufhlsk}we"));
      sprewp sprewpx;
      sprewp sprewpx__local101_14 = sprewpx = sprtnp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprewpx__local101_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         sprlzia sprlzia = sprewpx__local101_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprewpx__local101_14 = sprewpx__local101_14;
         this.spr_u2121__u2529_/* $VF was: spr℡┩ */(sprlzia, sprewpx__local101_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2022_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u201D_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201C_, 0, this.spr_u2022_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00A9_, 0, this.spr_u2022_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2021_, 0, this.spr_u2022_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2026_, 0, this.spr_u2022_);
         this.spr_u2019_ = -1;
         this.spr_u2022_ = 0;
         this.spr_u203C_ = 0;
         this.spr_u2018_++;
      }
   }

   public boolean spr_u233E__u2522_/* $VF was: spr⌾┢ */(sprlzia sprlzia) {
      return this.spr_u2328__u2522_/* $VF was: spr⌨┢ */(sprlzia) >= 0;
   }

   public void spr_u2121__u2529_/* $VF was: spr℡┩ */(sprlzia sprlzia, int i) {
      this.spr_u2154__u2529_/* $VF was: spr⅔┩ */(sprlzia, i, true);
   }

   private static int spr_u322C__u20DD__u2521_() {
      return Integer.MIN_VALUE;
   }

   private /* synthetic */ void spr_u2154__u2529_(sprlzia arg0, int arg1, boolean arg2) {
        int n;
        int n2;
        if (this.spr_u201D_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        sprtnp sprtnp2 = this;
        int n3 = sprtnp2.spr_u2550__u2522_(arg0);
        int n4 = n2 = sprtnp2.spr_u201D_[n3 % this.spr_u201D_.length];
        while (n4 >= 0) {
            if (this.spr_u201C_[n2] == n3) {
                sprtnp sprtnp3 = this;
                if (sprtnp3.spr_u25CD__u2522_(sprtnp3.spr_u2021_[n2], arg0)) {
                    if (arg2) {
                        throw new IllegalStateException(sprtck.spr_u2156__u201C_((String)"\u00164!u;a24 }#|w`?qwg'q4}1}2pw\u007f2mw|6gwu;f2u3mwv2q946p3q3:"));
                    }
                    sprtnp sprtnp4 = this;
                    sprtnp4.spr_u2026_[n2] = arg1;
                    ++sprtnp4.spr_u2018_;
                    return;
                }
            }
            n4 = this.spr_u00A9_[n2];
        }
        sprtnp sprtnp5 = this;
        if (this.spr_u203C_ > 0) {
            n2 = sprtnp5.spr_u2019_;
            n = n3;
            sprtnp sprtnp6 = this;
            sprtnp6.spr_u2019_ = sprtnp6.spr_u00A9_[n2];
            --sprtnp6.spr_u203C_;
        } else {
            if (sprtnp5.spr_u2022_ == this.spr_u201C_.length) {
                this.spr_u2021__u251E_();
            }
            sprtnp sprtnp7 = this;
            n2 = sprtnp7.spr_u2022_++;
            n = n3;
        }
        int n5 = n % this.spr_u201D_.length;
        sprtnp sprtnp8 = this;
        sprtnp8.spr_u201C_[n2] = n3;
        sprtnp sprtnp9 = this;
        sprtnp8.spr_u00A9_[n2] = sprtnp9.spr_u201D_[n5];
        sprtnp9.spr_u2021_[n2] = arg0;
        sprtnp8.spr_u2026_[n2] = arg1;
        sprtnp8.spr_u201D_[n5] = n2;
        ++sprtnp8.spr_u2018_;
    }

   private /* synthetic */ int spr_u2328__u2522_(sprlzia arg0) {
        if (this.spr_u201D_ != null) {
            int n;
            sprtnp sprtnp2 = this;
            int n2 = sprtnp2.spr_u2550__u2522_(arg0);
            int n3 = n = sprtnp2.spr_u201D_[n2 % this.spr_u201D_.length];
            while (n3 >= 0) {
                if (this.spr_u201C_[n] == n2) {
                    sprtnp sprtnp3 = this;
                    if (sprtnp3.spr_u25CD__u2522_(sprtnp3.spr_u2021_[n], arg0)) {
                        return n;
                    }
                }
                n3 = this.spr_u00A9_[n];
            }
        }
        return -1;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprtnp sprtnp2 = this;
        int n2 = n;
        sprtnp sprtnp3 = this;
        sprtnp3.spr_u201D_ = new int[n];
        sprtnp3.spr_u251D__u2521_(sprtnp3.spr_u201D_);
        this.spr_u201C_ = new int[n2];
        sprtnp2.spr_u00A9_ = new int[n2];
        sprtnp2.spr_u2021_ = new sprlzia[n];
        sprtnp sprtnp4 = this;
        sprtnp4.spr_u2026_ = new int[n];
        sprtnp4.spr_u2019_ = -1;
    }

   public static /* synthetic */ int spr_u25A9__u2522_(sprtnp arg0) {
        return arg0.spr_u2018_;
    }

   private static /* synthetic */ boolean spr_u2444__u2529_(int arg0, int arg1) {
        return arg0 == arg1;
    }

   private /* synthetic */ int spr_u2550__u2522_(sprlzia arg0) {
        int n = Integer.MAX_VALUE;
        return arg0.hashCode() & n;
    }

   private /* synthetic */ boolean spr_u25CD__u2522_(sprlzia arg0, sprlzia arg1) {
        return arg0.equals((Object)arg1);
    }
   private void spr_u2021__u251E_() {
      int newCapacity = spryxp.spr_u25A7__u2523_(this.spr_u2022_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u201C_, 0, newHashes, 0, this.spr_u2022_);
      int[] newNext = new int[newCapacity];
      sprlzia[] newKeys = new sprlzia[newCapacity];
      System.arraycopy(this.spr_u2021_, 0, newKeys, 0, this.spr_u2022_);
      int[] newValues = new int[newCapacity];
      System.arraycopy(this.spr_u2026_, 0, newValues, 0, this.spr_u2022_);
      for (int index = 0; index < this.spr_u2022_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u201D_ = newBuckets;
      this.spr_u201C_ = newHashes;
      this.spr_u00A9_ = newNext;
      this.spr_u2021_ = newKeys;
      this.spr_u2026_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static int spr_u215F__u2529_(com.spire.presentation.packages.sprtnp arg0) {
      int recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprlzia[] spr_u251F__u2522_(com.spire.presentation.packages.sprtnp arg0) {
      com.spire.presentation.packages.sprlzia[] recoveredValue0 = arg0.spr_u2021_;
      return recoveredValue0;
   }

   public static int[] spr_u257E__u2529_(com.spire.presentation.packages.sprtnp arg0) {
      int[] recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }

   public static int[] spr_u257E__u2522_(com.spire.presentation.packages.sprtnp arg0) {
      int[] recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
