package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpkaa;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprqwg;
import com.spire.presentation.packages.sprrhaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtig;
@sprtea
public class spronaa {
   private int[] spr_u2021_;
   private static int spr_u2022_;
   private int[] spr_u00AE_;
   private static int spr_u00A9_;
   private static int spr_u2019_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int[] spr_u2020_;
   private static final int spr_u2026_ = -1;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private int spr_u2031_;

   public void spr_u257D__u2020_/* $VF was: spr╽† */(int i, int j) {
      this.spr_u2327__u2522_/* $VF was: spr⌧┢ */(i, j, true);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201C_ - this.spr_u2031_;
   }

   public boolean spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      if (this.spr_u2020_ != null) {
         int a;
         int k = (a = this.spr_u233C__u2522_/* $VF was: spr⌼┢ */(i)) % this.spr_u2020_.length;
         int l = -1;

         int ax;
         for (int j1 = ax = this.spr_u2020_[k]; j1 >= 0; j1 = ax = this.spr_u00AE_[ax]) {
            if (this.spr_u2021_[ax] == a && this.spr_u2042__u2522_/* $VF was: spr⁂┢ */(this.spr_u203C_[ax], i)) {
               spronaa spronaa;
               if (l < 0) {
                  spronaa = this;
                  this.spr_u2020_[k] = this.spr_u00AE_[ax];
               } else {
                  spronaa = this;
                  this.spr_u00AE_[l] = this.spr_u00AE_[ax];
               }

               spronaa.spr_u2021_[ax] = -1;
               this.spr_u00AE_[ax] = this.spr_u2018_;
               this.spr_u203C_[ax] = spr_u2022_;
               this.spr_u201D_[ax] = spr_u00A9_;
               this.spr_u2018_ = ax;
               this.spr_u2031_++;
               this.spr_u00B6_++;
               return true;
            }

            l = ax;
         }
      }

      return false;
   }

   public boolean spr_u252B__u2529_/* $VF was: spr┫┩ */(int i) {
      return this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i) >= 0;
   }

   public boolean spr_u2587__u2521_/* $VF was: spr▇┡ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u201C_; k = ++a) {
         if (this.spr_u2021_[a] >= 0 && spr_u2444__u2529_/* $VF was: spr⑄┩ */(this.spr_u201D_[a], i)) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2339__u2521_/* $VF was: spr⌹┡ */(int i) {
      return spr_u2444__u2529_/* $VF was: spr⑄┩ */(i, spr_u2019_);
   }

   public void spr_u21C7__u2522_/* $VF was: spr⇇┢ */(int i, int j) {
      this.spr_u2327__u2522_/* $VF was: spr⌧┢ */(i, j, false);
   }

   public spronaa(int i) {
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public spronaa(spronaa spronaa) {
      this(spronaa != null ? spronaa.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(spronaa, sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("v>q#{8|6`."));
      sprpkaa a;
      sprpkaa sprpkaax = a = spronaa.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprpkaax.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         int i = a.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprpkaax = a;
         this.spr_u257D__u2020_/* $VF was: spr╽† */(i, a.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public sprpkaa spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprpkaa(this);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u201C_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u2020_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2021_, 0, this.spr_u201C_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u00AE_, 0, this.spr_u201C_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u203C_, 0, this.spr_u201C_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u201C_);
         this.spr_u2018_ = -1;
         this.spr_u201C_ = 0;
         this.spr_u2031_ = 0;
         this.spr_u00B6_++;
      }
   }

   public spronaa() {
      this(0);
   }

   public int spr_u2534_/* $VF was: spr┴ */(int i) {
      int a;
      return (a = this.spr_u2529__u2522_/* $VF was: spr┩┢ */(i)) >= 0 ? this.spr_u201D_[a] : spr_u2019_;
   }

   private static int spr_u322C__u20DD__u2521_() {
      return Integer.MIN_VALUE;
   }

   private /* synthetic */ void spr_u2327__u2522_(int key, int value, boolean add) {
        int n;
        int a;
        if (this.spr_u2020_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        spronaa spronaa2 = this;
        int a2 = spronaa2.spr_u233C__u2522_(key);
        int n2 = a = spronaa2.spr_u2020_[a2 % this.spr_u2020_.length];
        while (n2 >= 0) {
            if (this.spr_u2021_[a] == a2) {
                spronaa spronaa3 = this;
                if (spronaa3.spr_u2042__u2522_(spronaa3.spr_u203C_[a], key)) {
                    if (add) {
                        throw new IllegalStateException(sprtig.spr_u2156__u201C_((String)"\u0002%5d/p&%4l7mcq+`cv3` l%l&acn&|cm\"vcd/w&d'|cg&`-%\"a'`'+"));
                    }
                    spronaa spronaa4 = this;
                    spronaa4.spr_u201D_[a] = value;
                    ++spronaa4.spr_u00B6_;
                    return;
                }
            }
            n2 = this.spr_u00AE_[a];
        }
        spronaa spronaa5 = this;
        if (this.spr_u2031_ > 0) {
            a = spronaa5.spr_u2018_;
            n = a2;
            spronaa spronaa6 = this;
            spronaa6.spr_u2018_ = spronaa6.spr_u00AE_[a];
            --spronaa6.spr_u2031_;
        } else {
            if (spronaa5.spr_u201C_ == this.spr_u2021_.length) {
                this.spr_u2021__u251E_();
            }
            spronaa spronaa7 = this;
            a = spronaa7.spr_u201C_++;
            n = a2;
        }
        int a3 = n % this.spr_u2020_.length;
        spronaa spronaa8 = this;
        spronaa8.spr_u2021_[a] = a2;
        spronaa spronaa9 = this;
        spronaa8.spr_u00AE_[a] = spronaa9.spr_u2020_[a3];
        spronaa9.spr_u203C_[a] = key;
        spronaa8.spr_u201D_[a] = value;
        spronaa8.spr_u2020_[a3] = a;
        ++spronaa8.spr_u00B6_;
    }

   private /* synthetic */ int spr_u2529__u2522_(int key) {
        if (this.spr_u2020_ != null) {
            int a;
            spronaa spronaa2 = this;
            int a2 = spronaa2.spr_u233C__u2522_(key);
            int n = a = spronaa2.spr_u2020_[a2 % this.spr_u2020_.length];
            while (n >= 0) {
                if (this.spr_u2021_[a] == a2) {
                    spronaa spronaa3 = this;
                    if (spronaa3.spr_u2042__u2522_(spronaa3.spr_u203C_[a], key)) {
                        return a;
                    }
                }
                n = this.spr_u00AE_[a];
            }
        }
        return -1;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int capacity) {
        int a = sprrhaa.spr_u25A7__u2523_(capacity);
        spronaa spronaa2 = this;
        int n = a;
        spronaa spronaa3 = this;
        spronaa spronaa4 = this;
        spronaa4.spr_u2020_ = new int[a];
        spronaa4.spr_u251D__u2521_(spronaa4.spr_u2020_);
        spronaa3.spr_u2021_ = new int[a];
        spronaa3.spr_u00AE_ = new int[a];
        this.spr_u203C_ = new int[n];
        spronaa2.spr_u201D_ = new int[n];
        spronaa2.spr_u2018_ = -1;
    }

   private static /* synthetic */ boolean spr_u2444__u2529_(int value1, int value2) {
        return value1 == value2;
    }

   private /* synthetic */ int spr_u233C__u2522_(int key) {
        int a = Integer.MAX_VALUE;
        return key & a;
    }

   private /* synthetic */ boolean spr_u2042__u2522_(int key1, int key2) {
        return key1 == key2;
    }

   public static /* synthetic */ int spr_u2524__u25A4_(spronaa x0) {
        return x0.spr_u00B6_;
    }
   private void spr_u2021__u251E_() {
      int newCapacity = sprrhaa.spr_u25A7__u2523_(this.spr_u201C_ * 2);
      int[] newBuckets = new int[newCapacity];
      this.spr_u251D__u2521_(newBuckets);
      int[] newHashes = new int[newCapacity];
      System.arraycopy(this.spr_u2021_, 0, newHashes, 0, this.spr_u201C_);
      int[] newNext = new int[newCapacity];
      int[] newKeys = new int[newCapacity];
      System.arraycopy(this.spr_u203C_, 0, newKeys, 0, this.spr_u201C_);
      int[] newValues = new int[newCapacity];
      System.arraycopy(this.spr_u201D_, 0, newValues, 0, this.spr_u201C_);
      for (int index = 0; index < this.spr_u201C_; index++) {
         int bucketIndex = newHashes[index] % newCapacity;
         newNext[index] = newBuckets[bucketIndex];
         newBuckets[bucketIndex] = index;
      }
      this.spr_u2020_ = newBuckets;
      this.spr_u2021_ = newHashes;
      this.spr_u00AE_ = newNext;
      this.spr_u203C_ = newKeys;
      this.spr_u201D_ = newValues;
   }


   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static int[] spr_u2501__u25A4_(com.spire.presentation.packages.spronaa arg0) {
      int[] recoveredValue0 = arg0.spr_u2021_;
      return recoveredValue0;
   }

   public static int spr_u2526__u25A4_(com.spire.presentation.packages.spronaa arg0) {
      int recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }

   public static int[] spr_u257A__u25A5_(com.spire.presentation.packages.spronaa arg0) {
      int[] recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static int[] spr_u222D__u25A5_(com.spire.presentation.packages.spronaa arg0) {
      int[] recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
