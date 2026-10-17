package com.spire.presentation.packages;


import com.spire.presentation.packages.sprijp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpjo;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spruua;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprybp<TKey, TValue> {
   private static Object spr_u2021_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int[] spr_u2022_;
   private Object[] spr_u00AE_;
   private int spr_u00A9_;
   private static Object spr_u2019_;
   private int[] spr_u00B6_;
   private static Object spr_u201C_;
   private static final int spr_u2018_ = -1;
   private Object[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private int spr_u2031_;

   public static boolean spr_u252F__u2521_/* $VF was: spr┯┡ */(Object object) {
      return spr_u2584__u2521_/* $VF was: spr▄┡ */(object, spr_u2021_);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2031_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u00B6_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2022_, 0, this.spr_u2031_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u201D_, 0, this.spr_u2031_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2020_, 0, this.spr_u2031_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u00AE_, 0, this.spr_u2031_);
         this.spr_u00A9_ = -1;
         this.spr_u2031_ = 0;
         this.spr_u203C_ = 0;
         this.spr_u2026_++;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_ - this.spr_u203C_;
   }

   public sprybp() {
      this(0);
   }

   public void spr_u252E__u2521_/* $VF was: spr┮┡ */(TKey object, TValue object1) {
      this.spr_u2513__u2529_/* $VF was: spr┓┩ */((TKey)object, (TValue)object1, false);
   }

   public TValue spr_u2580__u2521_/* $VF was: spr▀┡ */(TKey object) {
      int i;
      return (TValue)((i = this.spr_u25A4__u2521_/* $VF was: spr▤┡ */((TKey)object)) >= 0 ? this.spr_u00AE_[i] : spr_u2021_);
   }

   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(TKey object) {
      return this.spr_u25A4__u2521_/* $VF was: spr▤┡ */((TKey)object) >= 0;
   }

   public sprybp(sprybp sprybp) {
      this(sprybp != null ? sprybp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprybp, spruua.spr_u2156__u201C_/* $VF was: spr⅖“ */("-z*g |'r;j"));
      sprijp sprijpx;
      sprijp sprijpx__local62_14 = sprijpx = sprybp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprijpx__local62_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         Object object = sprijpx__local62_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprijpx__local62_14 = sprijpx__local62_14;
         this.spr_u2504__u2521_/* $VF was: spr┄┡ */((TKey)object, (TValue)sprijpx__local62_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public void spr_u2504__u2521_/* $VF was: spr┄┡ */(TKey object, TValue object1) {
      this.spr_u2513__u2529_/* $VF was: spr┓┩ */((TKey)object, (TValue)object1, true);
   }

   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(TKey object) {
      if (this.spr_u00B6_ != null) {
         int i;
         int j = (i = this.spr_u252B__u2018_/* $VF was: spr┫‘ */((TKey)object)) % this.spr_u00B6_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u00B6_[j]; i1 >= 0; i1 = l = this.spr_u201D_[l]) {
            if (this.spr_u2022_[l] == i && this.spr_u2525__u2521_/* $VF was: spr┥┡ */((TKey)this.spr_u2020_[l], (TKey)object)) {
               sprybp sprybp;
               if (k < 0) {
                  sprybp = this;
                  this.spr_u00B6_[j] = this.spr_u201D_[l];
               } else {
                  sprybp = this;
                  this.spr_u201D_[k] = this.spr_u201D_[l];
               }

               sprybp.spr_u2022_[l] = -1;
               this.spr_u201D_[l] = this.spr_u00A9_;
               this.spr_u2020_[l] = spr_u201C_;
               this.spr_u00AE_[l] = spr_u2019_;
               this.spr_u00A9_ = l;
               this.spr_u203C_++;
               this.spr_u2026_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public sprybp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_)L)_!H1"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public sprijp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprijp(this);
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(TValue object) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = ++i) {
         if (this.spr_u2022_[i] >= 0 && spr_u2584__u2521_/* $VF was: spr▄┡ */(this.spr_u00AE_[i], object)) {
            return true;
         }
      }

      return false;
   }

   private static Object spr_u322C__u20DD__u2521_() {
      throw new UnsupportedOperationException(sprpjo.spr_u2156__u201C_("{-H\u0006I$P\u001bI*O<U<I<Y\u0018P)_-T'P,Y:"));
   }

   // $FF: synthetic method
   public static int spr_u257D__u2521_(sprybp arg0) {
      return arg0.spr_u2031_;
   }

   // $FF: synthetic method
   public static Object[] spr_u2500__u2529_(sprybp arg0) {
      return arg0.spr_u2020_;
   }

   // $FF: synthetic method
   private boolean spr_u2525__u2521_(TKey arg0, TKey arg1) {
      return arg0.equals(arg1);
   }




   // $FF: synthetic method
   private int spr_u252B__u2018_(java.lang.Object bridgeArgument0) {
      TKey arg0 = (TKey) bridgeArgument0;

      int var2 = Integer.MAX_VALUE;
      return arg0.hashCode() & var2;
   }




   // $FF: synthetic method
   private int spr_u25A4__u2521_(TKey arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprybp)(this)).spr_u00B6_;
      if (recoveredValue0 == null) {
         return (int)(-1);
      } else {
         int recoveredValue1 = this.spr_u252B__u2018_((TKey)(arg0));
         int recoveredValue2 = recoveredValue1;
         int[] recoveredValue3 = ((com.spire.presentation.packages.sprybp)(this)).spr_u00B6_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprybp)(this)).spr_u00B6_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue2 % recoveredValue5);
         int recoveredValue7 = recoveredValue3[recoveredValue6];
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(recoveredValue7);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 < 0) {
               return (int)(-1);
            } else {
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprybp)(this)).spr_u2022_;
               int recoveredValue13 = recoveredValue12[recoveredValue9];
               if (recoveredValue13 != recoveredValue2) {
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprybp)(this)).spr_u201D_;
                  int recoveredValue15 = recoveredValue14[recoveredValue9];
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue9 = recoveredValue17;
                  recoveredValue10 = recoveredValue18;
                  continue looprecoveredValue11;
               } else {
                  java.lang.Object[] recoveredValue19 = ((com.spire.presentation.packages.sprybp)(this)).spr_u2020_;
                  java.lang.Object recoveredValue20 = recoveredValue19[recoveredValue9];
                  boolean recoveredValue21 = this.spr_u2525__u2521_((TKey)(recoveredValue20), (TKey)(arg0));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     int[] recoveredValue22 = ((com.spire.presentation.packages.sprybp)(this)).spr_u201D_;
                     int recoveredValue23 = recoveredValue22[recoveredValue9];
                     int recoveredValue24 = recoveredValue23;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue23);
                     recoveredValue9 = recoveredValue25;
                     recoveredValue10 = recoveredValue26;
                     continue looprecoveredValue11;
                  } else {
                     return (int)(recoveredValue9);
                  }
               }
            }
         }
      }
   }

   // $FF: synthetic method
   private void spr_u2021__u251E_() {
      int var1;
      int[] var10002 = new int[var1 = spryxp.spr_u25A7__u2523_(this.spr_u2031_ * 2)];
      boolean var10004 = true;
      int[] var2 = var10002;
      this.spr_u251D__u2521_(var10002);
      int[] var10001 = new int[var1];
      boolean var10003 = true;
      int[] var3 = var10001;
      System.arraycopy(this.spr_u2022_, 0, var3, 0, this.spr_u2031_);
      int[] var10000 = new int[var1];
      boolean var12 = true;
      int[] var4 = var10000;
      Object[] var9 = new Object[var1];
      var12 = true;
      Object[] var5 = var9;
      System.arraycopy(this.spr_u2020_, 0, var5, 0, this.spr_u2031_);
      var9 = new Object[var1];
      var12 = true;
      Object[] var6 = var9;
      int var11 = 0;
      System.arraycopy(this.spr_u00AE_, 0, var6, 0, this.spr_u2031_);

      for(int var7 = 0; var11 < this.spr_u2031_; var11 = var7) {
         int var8 = var3[var7] % var1;
         var4[var7] = var2[var8];
         var2[var8] = var7++;
      }

      this.spr_u00B6_ = var2;
      this.spr_u2022_ = var3;
      this.spr_u201D_ = var4;
      this.spr_u2020_ = var5;
      this.spr_u00AE_ = var6;
   }

   // $FF: synthetic method
   private static boolean spr_u2584__u2521_(Object arg0, Object arg1) {
      return arg0.equals(arg1);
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

   private /* synthetic */ void spr_u2513__u2529_(TKey arg0, TValue arg1, boolean arg2) {
        int n;
        int n2;
        if (this.spr_u00B6_ == null) {
            this.spr_u25A5__u222E_(0);
        }
        sprybp sprybp2 = this;
        int n3 = sprybp2.spr_u252B__u2018_(arg0);
        int n4 = n2 = sprybp2.spr_u00B6_[n3 % this.spr_u00B6_.length];
        while (n4 >= 0) {
            if (this.spr_u2022_[n2] == n3) {
                sprybp sprybp3 = this;
                if (sprybp3.spr_u2525__u2521_(sprybp3.spr_u2020_[n2], arg0)) {
                    if (arg2) {
                        throw new IllegalStateException(spruua.spr_u2156__u201C_((String)"\b3?r%f,3>z={ig!vi`9v*z/z,wix,ji{(`ir%a,r-jiq,v'3(w-v-="));
                    }
                    sprybp sprybp4 = this;
                    sprybp4.spr_u00AE_[n2] = arg1;
                    ++sprybp4.spr_u2026_;
                    return;
                }
            }
            n4 = this.spr_u201D_[n2];
        }
        sprybp sprybp5 = this;
        if (this.spr_u203C_ > 0) {
            n2 = sprybp5.spr_u00A9_;
            n = n3;
            sprybp sprybp6 = this;
            sprybp6.spr_u00A9_ = sprybp6.spr_u201D_[n2];
            --sprybp6.spr_u203C_;
        } else {
            if (sprybp5.spr_u2031_ == this.spr_u2022_.length) {
                this.spr_u2021__u251E_();
            }
            sprybp sprybp7 = this;
            n2 = sprybp7.spr_u2031_++;
            n = n3;
        }
        int n5 = n % this.spr_u00B6_.length;
        sprybp sprybp8 = this;
        sprybp8.spr_u2022_[n2] = n3;
        sprybp sprybp9 = this;
        sprybp8.spr_u201D_[n2] = sprybp9.spr_u00B6_[n5];
        sprybp9.spr_u2020_[n2] = arg0;
        sprybp8.spr_u00AE_[n2] = arg1;
        sprybp8.spr_u00B6_[n5] = n2;
        ++sprybp8.spr_u2026_;
    }

   private /* synthetic */ void spr_u25A5__u222E_(int arg0) {
        int n = spryxp.spr_u25A7__u2523_((int)arg0);
        sprybp sprybp2 = this;
        int n2 = n;
        sprybp sprybp3 = this;
        sprybp3.spr_u00B6_ = new int[n];
        sprybp3.spr_u251D__u2521_(sprybp3.spr_u00B6_);
        this.spr_u2022_ = new int[n2];
        sprybp2.spr_u201D_ = new int[n2];
        sprybp2.spr_u2020_ = new Object[n];
        this.spr_u00AE_ = new Object[n];
        this.spr_u00A9_ = -1;
    }

   public static /* synthetic */ int spr_u2503__u2529_(sprybp arg0) {
        return arg0.spr_u2026_;
    }

   public static java.lang.Object[] spr_u224C__u2529_(com.spire.presentation.packages.sprybp arg0) {
      java.lang.Object[] recoveredValue0 = arg0.spr_u00AE_;
      return recoveredValue0;
   }

   public static int[] spr_u2516__u2529_(com.spire.presentation.packages.sprybp arg0) {
      int[] recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }
}
