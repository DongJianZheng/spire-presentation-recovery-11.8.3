package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcwp;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprjup;
import com.spire.presentation.packages.sproah;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprqwl;
import com.spire.presentation.packages.sprrwp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.spryxp;
import com.spire.presentation.packages.sprznp;
@sprtea
public class sprlqp {
   private static final int spr_u2046_ = -1;
   private int spr_u2122_;
   private static double spr_u2021_;
   private String[] spr_u2022_;
   private boolean spr_u00AE_;
   private double[] spr_u00A9_;
   private int[] spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int[] spr_u2018_;
   private static String spr_u2020_;
   private sprjup spr_u2026_;
   private static double spr_u203C_ = spr_u322C__u20DD__u2521_/* $VF was: spr㈬⃝┡ */();
   private int[] spr_u201D_;
   private int spr_u2031_;

   public sprlqp(boolean i) {
      this();
      this.spr_u00AE_ = !i;
   }

   public double spr_u251A_(java.lang.String arg0) {
      int recoveredValue0 = this.spr_u2590__u2521_((java.lang.String)(arg0));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 < 0) {
         double recoveredValue2 = com.spire.presentation.packages.sprlqp.spr_u203C_;
         return (double)(recoveredValue2);
      } else {
         double[] recoveredValue3 = this.spr_u00A9_;
         double recoveredValue4 = recoveredValue3[recoveredValue1];
         return (double)(recoveredValue4);
      }
   }

   public sprlqp() {
      this(0);
   }

   public sprlqp(sprlqp sprlqp, boolean i) {
      this(sprlqp);
      this.spr_u00AE_ = !i;
   }

   public sprlqp(int i, boolean j) {
      this(i);
      this.spr_u00AE_ = !j;
   }

   public Iterable spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprjup(this);
      }

      return this.spr_u2026_;
   }

   public void spr_u2582__u00A9_(java.lang.String arg0, double arg1) {
      this.spr_u2530__u2521_((java.lang.String)(arg0), (double)(arg1), (boolean)(((1 & 1) != 0)));
      return;
   }

   public boolean spr_u2587__u2521_/* $VF was: spr▇┡ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2031_; k = ++j) {
         if (this.spr_u2019_[j] >= 0 && spr_u2023__u2521_/* $VF was: spr‣┡ */(this.spr_u00A9_[j], i)) {
            return true;
         }
      }

      return false;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2031_ != 0) {
         this.spr_u251D__u2521_/* $VF was: spr┝┡ */(this.spr_u201D_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2019_, 0, this.spr_u2031_);
         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u2018_, 0, this.spr_u2031_);
         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2022_, 0, this.spr_u2031_);
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), 0, this.spr_u2031_);
         this.spr_u2122_ = -1;
         this.spr_u2031_ = 0;
         this.spr_u201C_ = 0;
         this.spr_u00B6_++;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_ - this.spr_u201C_;
   }

   public boolean spr_u252E__u233A_(java.lang.String arg0) {
      int recoveredValue0 = this.spr_u2590__u2521_((java.lang.String)(arg0));
      if (recoveredValue0 < 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   public boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      spr_u2519__u2521_/* $VF was: spr┙┡ */(s);
      if (this.spr_u201D_ != null) {
         int i;
         int j = (i = this.spr_u215E__u2521_/* $VF was: spr⅞┡ */(s)) % this.spr_u201D_.length;
         int k = -1;

         int l;
         for (int i1 = l = this.spr_u201D_[j]; i1 >= 0; i1 = l = this.spr_u2018_[l]) {
            if (this.spr_u2019_[l] == i && this.spr_u25CF__u2521_/* $VF was: spr●┡ */(this.spr_u2022_[l], s)) {
               sprlqp sprlqp;
               if (k < 0) {
                  sprlqp = this;
                  this.spr_u201D_[j] = this.spr_u2018_[l];
               } else {
                  sprlqp = this;
                  this.spr_u2018_[k] = this.spr_u2018_[l];
               }

               sprlqp.spr_u2019_[l] = -1;
               this.spr_u2018_[l] = this.spr_u2122_;
               this.spr_u2022_[l] = spr_u2020_;
               this.spr_u00A9_[l] = spr_u2021_;
               this.spr_u2122_ = l;
               this.spr_u201C_++;
               this.spr_u00B6_++;
               return true;
            }

            k = l;
         }
      }

      return false;
   }

   public sprlqp(sprlqp sprlqp) {
      this(sprlqp != null ? sprlqp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() : 0);
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprlqp, sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004z\u0003g\t|\u000er\u0012j"));
      sprrwp sprrwpx;
      sprrwp sprrwpx__local130_14 = sprrwpx = sprlqp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (sprrwpx__local130_14.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         String s = sprrwpx__local130_14.spr_u2594__u2521_/* $VF was: spr▔┡ */();
         sprrwpx__local130_14 = sprrwpx__local130_14;
         this.spr_u2582__u00A9_/* $VF was: spr▂© */(s, sprrwpx__local130_14.spr_u2327__u2521_/* $VF was: spr⌧┡ */());
      }
   }

   public sprlqp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0004,\u0004?\f(\u001c"));
      if (i > 0) {
         this.spr_u25A5__u222E_/* $VF was: spr▥∮ */(i);
      }
   }

   public sprrwp spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprrwp(this);
   }

   public void spr_u258E__u00AE_(java.lang.String arg0, double arg1) {
      this.spr_u2530__u2521_((java.lang.String)(arg0), (double)(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   public static boolean spr_u250E__u2529_/* $VF was: spr┎┩ */(double d0) {
      return spr_u2023__u2521_/* $VF was: spr‣┡ */(d0, spr_u203C_);
   }

   private static double spr_u322C__u20DD__u2521_() {
      return -Double.MAX_VALUE;
   }

   private static /* synthetic */ boolean spr_u2023__u2521_(double arg0, double arg1) {
        return arg0 == arg1;
    }

   public static /* synthetic */ int spr_u232C__u2521_(sprlqp arg0) {
        return arg0.spr_u00B6_;
    }

   private void spr_u251D__u2521_(int[] buckets) {
      int length = buckets.length;
      int index = 0;
      while (index < length) {
         buckets[index++] = -1;
      }
   }


   public static java.lang.String[] spr_u2514__u2529_(com.spire.presentation.packages.sprlqp arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u2022_;
      return recoveredValue0;
   }

   public static double[] spr_u2588__u2521_(com.spire.presentation.packages.sprlqp arg0) {
      double[] recoveredValue0 = arg0.spr_u00A9_;
      return recoveredValue0;
   }

   public static int spr_u232B__u2521_(com.spire.presentation.packages.sprlqp arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int[] spr_u233C__u2529_(com.spire.presentation.packages.sprlqp arg0) {
      int[] recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }

   private boolean spr_u25CF__u2521_(java.lang.String arg0, java.lang.String arg1) {
      boolean recoveredValue0 = this.spr_u00AE_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.String)(arg0)).equals((java.lang.Object)(arg1));
         return recoveredValue1;
      } else {
         boolean recoveredValue2 = com.spire.presentation.packages.sprznp.spr_u2121__u2522_((java.lang.String)(arg0), (java.lang.String)(arg1));
         return recoveredValue2;
      }
   }

   private int spr_u215E__u2521_(java.lang.String arg0) {
      int recoveredValue0 = 2147483647;
      boolean recoveredValue1 = this.spr_u00AE_;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         int recoveredValue2 = ((java.lang.String)(arg0)).hashCode();
         int recoveredValue3 = (recoveredValue2 & recoveredValue0);
         return (int)(recoveredValue3);
      } else {
         int recoveredValue4 = com.spire.presentation.packages.sprcwp.spr_u2546__u2522_((java.lang.String)(arg0));
         int recoveredValue5 = (recoveredValue4 & recoveredValue0);
         return (int)(recoveredValue5);
      }
   }

   private void spr_u25A5__u222E_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u25A7__u2523_((int)(arg0));
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[recoveredValue1];
      this.spr_u201D_ = recoveredValue2;
      int[] recoveredValue3 = this.spr_u201D_;
      this.spr_u251D__u2521_((int[])(recoveredValue3));
      int[] recoveredValue4 = new int[recoveredValue1];
      this.spr_u2019_ = recoveredValue4;
      int[] recoveredValue5 = new int[recoveredValue1];
      this.spr_u2018_ = recoveredValue5;
      java.lang.String[] recoveredValue6 = new java.lang.String[recoveredValue0];
      this.spr_u2022_ = recoveredValue6;
      double[] recoveredValue7 = new double[recoveredValue1];
      this.spr_u00A9_ = recoveredValue7;
      this.spr_u2122_ = -1;
      return;
   }

   private static void spr_u2519__u2521_(java.lang.String arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("key")));
         throw recoveredValue2;
      }
      return;
   }

   private int spr_u2590__u2521_(java.lang.String arg0) {
      com.spire.presentation.packages.sprlqp.spr_u2519__u2521_((java.lang.String)(arg0));
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
      if (recoveredValue0 == null) {
         return (int)(-1);
      } else {
         int recoveredValue1 = this.spr_u215E__u2521_((java.lang.String)(arg0));
         int recoveredValue2 = recoveredValue1;
         int[] recoveredValue3 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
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
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
               int recoveredValue13 = recoveredValue12[recoveredValue9];
               if (recoveredValue13 != recoveredValue2) {
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue15 = recoveredValue14[recoveredValue9];
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue9 = recoveredValue17;
                  recoveredValue10 = recoveredValue18;
                  continue looprecoveredValue11;
               } else {
                  java.lang.String[] recoveredValue19 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                  java.lang.String recoveredValue20 = recoveredValue19[recoveredValue9];
                  boolean recoveredValue21 = this.spr_u25CF__u2521_((java.lang.String)(recoveredValue20), (java.lang.String)(arg0));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     int[] recoveredValue22 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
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

   private void spr_u2530__u2521_(java.lang.String arg0, double arg1, boolean arg2) {
      com.spire.presentation.packages.sprlqp.spr_u2519__u2521_((java.lang.String)(arg0));
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
      if (recoveredValue0 != null) {
         int recoveredValue1 = this.spr_u215E__u2521_((java.lang.String)(arg0));
         int recoveredValue2 = recoveredValue1;
         int[] recoveredValue3 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue2 % recoveredValue5);
         int recoveredValue7 = recoveredValue3[recoveredValue6];
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(recoveredValue7);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 < 0) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_;
               if (recoveredValue12 <= 0) {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                  int recoveredValue15 = recoveredValue14.length;
                  if (recoveredValue13 != recoveredValue15) {
                     int recoveredValue16 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue17 = recoveredValue16;
                     int recoveredValue18 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue19 = (recoveredValue18 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_ = recoveredValue19;
                     int[] recoveredValue20 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue21 = recoveredValue20.length;
                     int recoveredValue22 = (recoveredValue2 % recoveredValue21);
                     int recoveredValue23 = recoveredValue22;
                     int[] recoveredValue24 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                     recoveredValue24[recoveredValue17] = recoveredValue2;
                     int[] recoveredValue25 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                     int[] recoveredValue26 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue27 = recoveredValue26[recoveredValue23];
                     recoveredValue25[recoveredValue17] = recoveredValue27;
                     java.lang.String[] recoveredValue28 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue28))[recoveredValue17] = arg0;
                     double[] recoveredValue29 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue29[recoveredValue17] = arg1;
                     int[] recoveredValue30 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     recoveredValue30[recoveredValue23] = recoveredValue17;
                     int recoveredValue31 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue32 = (recoveredValue31 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue32;
                     return;
                  } else {
                     this.spr_u2021__u251E_();
                     int recoveredValue33 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue34 = recoveredValue33;
                     int recoveredValue35 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue36 = (recoveredValue35 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_ = recoveredValue36;
                     int[] recoveredValue37 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue38 = recoveredValue37.length;
                     int recoveredValue39 = (recoveredValue2 % recoveredValue38);
                     int recoveredValue40 = recoveredValue39;
                     int[] recoveredValue41 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                     recoveredValue41[recoveredValue34] = recoveredValue2;
                     int[] recoveredValue42 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                     int[] recoveredValue43 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue44 = recoveredValue43[recoveredValue40];
                     recoveredValue42[recoveredValue34] = recoveredValue44;
                     java.lang.String[] recoveredValue45 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue45))[recoveredValue34] = arg0;
                     double[] recoveredValue46 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue46[recoveredValue34] = arg1;
                     int[] recoveredValue47 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     recoveredValue47[recoveredValue40] = recoveredValue34;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue49 = (recoveredValue48 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue49;
                     return;
                  }
               } else {
                  int recoveredValue50 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2122_;
                  int recoveredValue51 = recoveredValue50;
                  int[] recoveredValue52 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue53 = recoveredValue52[recoveredValue51];
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u2122_ = recoveredValue53;
                  int recoveredValue54 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_;
                  int recoveredValue55 = (recoveredValue54 - 1);
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_ = recoveredValue55;
                  int[] recoveredValue56 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  int recoveredValue57 = recoveredValue56.length;
                  int recoveredValue58 = (recoveredValue2 % recoveredValue57);
                  int recoveredValue59 = recoveredValue58;
                  int[] recoveredValue60 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                  recoveredValue60[recoveredValue51] = recoveredValue2;
                  int[] recoveredValue61 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int[] recoveredValue62 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  int recoveredValue63 = recoveredValue62[recoveredValue59];
                  recoveredValue61[recoveredValue51] = recoveredValue63;
                  java.lang.String[] recoveredValue64 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                  ((java.lang.Object[])(recoveredValue64))[recoveredValue51] = arg0;
                  double[] recoveredValue65 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                  recoveredValue65[recoveredValue51] = arg1;
                  int[] recoveredValue66 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  recoveredValue66[recoveredValue59] = recoveredValue51;
                  int recoveredValue67 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue68;
                  return;
               }
            } else {
               int[] recoveredValue69 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
               int recoveredValue70 = recoveredValue69[recoveredValue9];
               if (recoveredValue70 != recoveredValue2) {
                  int[] recoveredValue71 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue72 = recoveredValue71[recoveredValue9];
                  int recoveredValue73 = recoveredValue72;
                  int recoveredValue74 = (int)(recoveredValue73);
                  int recoveredValue75 = (int)(recoveredValue72);
                  recoveredValue9 = recoveredValue74;
                  recoveredValue10 = recoveredValue75;
                  continue looprecoveredValue11;
               } else {
                  java.lang.String[] recoveredValue76 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                  java.lang.String recoveredValue77 = recoveredValue76[recoveredValue9];
                  boolean recoveredValue78 = this.spr_u25CF__u2521_((java.lang.String)(recoveredValue77), (java.lang.String)(arg0));
                  if (!((recoveredValue78 ? 1 : 0) == 0)) {
                     if (!((arg2 ? 1 : 0) == 0)) {
                        java.lang.IllegalStateException recoveredValue82 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sproah.spr_u2156__u201C_((java.lang.String)(("\u001dE*\u00040\u00109E+\f(\r|\u00114\u0000|\u0016,\u0000?\f:\f9\u0001|\u000e9\u001c|\r=\u0016|\u00040\u00179\u00048\u001c|\u00079\u00002E=\u00018\u00008K"))))));
                        throw recoveredValue82;
                     }
                     double[] recoveredValue83 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue83[recoveredValue9] = arg1;
                     int recoveredValue84 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue85 = (recoveredValue84 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue85;
                     return;
                  }
                  int[] recoveredValue86 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue87 = recoveredValue86[recoveredValue9];
                  int recoveredValue88 = recoveredValue87;
                  int recoveredValue89 = (int)(recoveredValue88);
                  int recoveredValue90 = (int)(recoveredValue87);
                  recoveredValue9 = recoveredValue89;
                  recoveredValue10 = recoveredValue90;
                  continue looprecoveredValue11;
               }
            }
         }
      } else {
         this.spr_u25A5__u222E_((int)(0));
         int recoveredValue91 = this.spr_u215E__u2521_((java.lang.String)(arg0));
         int recoveredValue92 = recoveredValue91;
         int[] recoveredValue93 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
         int[] recoveredValue94 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
         int recoveredValue95 = recoveredValue94.length;
         int recoveredValue96 = (recoveredValue92 % recoveredValue95);
         int recoveredValue97 = recoveredValue93[recoveredValue96];
         int recoveredValue98 = recoveredValue97;
         int recoveredValue99 = (int)(recoveredValue98);
         int recoveredValue100 = (int)(recoveredValue97);
         looprecoveredValue101: while (true) {
            if (recoveredValue100 < 0) {
               int recoveredValue102 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_;
               if (recoveredValue102 <= 0) {
                  int recoveredValue103 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                  int[] recoveredValue104 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                  int recoveredValue105 = recoveredValue104.length;
                  if (recoveredValue103 != recoveredValue105) {
                     int recoveredValue106 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue109 = (recoveredValue108 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_ = recoveredValue109;
                     int[] recoveredValue110 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue111 = recoveredValue110.length;
                     int recoveredValue112 = (recoveredValue92 % recoveredValue111);
                     int recoveredValue113 = recoveredValue112;
                     int[] recoveredValue114 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                     recoveredValue114[recoveredValue107] = recoveredValue92;
                     int[] recoveredValue115 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                     int[] recoveredValue116 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue117 = recoveredValue116[recoveredValue113];
                     recoveredValue115[recoveredValue107] = recoveredValue117;
                     java.lang.String[] recoveredValue118 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue118))[recoveredValue107] = arg0;
                     double[] recoveredValue119 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue119[recoveredValue107] = arg1;
                     int[] recoveredValue120 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     recoveredValue120[recoveredValue113] = recoveredValue107;
                     int recoveredValue121 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue122 = (recoveredValue121 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue122;
                     return;
                  } else {
                     this.spr_u2021__u251E_();
                     int recoveredValue123 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue124 = recoveredValue123;
                     int recoveredValue125 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
                     int recoveredValue126 = (recoveredValue125 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_ = recoveredValue126;
                     int[] recoveredValue127 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue128 = recoveredValue127.length;
                     int recoveredValue129 = (recoveredValue92 % recoveredValue128);
                     int recoveredValue130 = recoveredValue129;
                     int[] recoveredValue131 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                     recoveredValue131[recoveredValue124] = recoveredValue92;
                     int[] recoveredValue132 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                     int[] recoveredValue133 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     int recoveredValue134 = recoveredValue133[recoveredValue130];
                     recoveredValue132[recoveredValue124] = recoveredValue134;
                     java.lang.String[] recoveredValue135 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                     ((java.lang.Object[])(recoveredValue135))[recoveredValue124] = arg0;
                     double[] recoveredValue136 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue136[recoveredValue124] = arg1;
                     int[] recoveredValue137 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                     recoveredValue137[recoveredValue130] = recoveredValue124;
                     int recoveredValue138 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue139 = (recoveredValue138 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue139;
                     return;
                  }
               } else {
                  int recoveredValue140 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2122_;
                  int recoveredValue141 = recoveredValue140;
                  int[] recoveredValue142 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue143 = recoveredValue142[recoveredValue141];
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u2122_ = recoveredValue143;
                  int recoveredValue144 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_;
                  int recoveredValue145 = (recoveredValue144 - 1);
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u201C_ = recoveredValue145;
                  int[] recoveredValue146 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  int recoveredValue147 = recoveredValue146.length;
                  int recoveredValue148 = (recoveredValue92 % recoveredValue147);
                  int recoveredValue149 = recoveredValue148;
                  int[] recoveredValue150 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
                  recoveredValue150[recoveredValue141] = recoveredValue92;
                  int[] recoveredValue151 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int[] recoveredValue152 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  int recoveredValue153 = recoveredValue152[recoveredValue149];
                  recoveredValue151[recoveredValue141] = recoveredValue153;
                  java.lang.String[] recoveredValue154 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                  ((java.lang.Object[])(recoveredValue154))[recoveredValue141] = arg0;
                  double[] recoveredValue155 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                  recoveredValue155[recoveredValue141] = arg1;
                  int[] recoveredValue156 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_;
                  recoveredValue156[recoveredValue149] = recoveredValue141;
                  int recoveredValue157 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                  int recoveredValue158 = (recoveredValue157 + 1);
                  ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue158;
                  return;
               }
            } else {
               int[] recoveredValue159 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
               int recoveredValue160 = recoveredValue159[recoveredValue99];
               if (recoveredValue160 != recoveredValue92) {
                  int[] recoveredValue161 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue162 = recoveredValue161[recoveredValue99];
                  int recoveredValue163 = recoveredValue162;
                  int recoveredValue164 = (int)(recoveredValue163);
                  int recoveredValue165 = (int)(recoveredValue162);
                  recoveredValue99 = recoveredValue164;
                  recoveredValue100 = recoveredValue165;
                  continue looprecoveredValue101;
               } else {
                  java.lang.String[] recoveredValue166 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
                  java.lang.String recoveredValue167 = recoveredValue166[recoveredValue99];
                  boolean recoveredValue168 = this.spr_u25CF__u2521_((java.lang.String)(recoveredValue167), (java.lang.String)(arg0));
                  if (!((recoveredValue168 ? 1 : 0) == 0)) {
                     if (!((arg2 ? 1 : 0) == 0)) {
                        java.lang.IllegalStateException recoveredValue172 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sproah.spr_u2156__u201C_((java.lang.String)(("\u001dE*\u00040\u00109E+\f(\r|\u00114\u0000|\u0016,\u0000?\f:\f9\u0001|\u000e9\u001c|\r=\u0016|\u00040\u00179\u00048\u001c|\u00079\u00002E=\u00018\u00008K"))))));
                        throw recoveredValue172;
                     }
                     double[] recoveredValue173 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
                     recoveredValue173[recoveredValue99] = arg1;
                     int recoveredValue174 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_;
                     int recoveredValue175 = (recoveredValue174 + 1);
                     ((com.spire.presentation.packages.sprlqp)(this)).spr_u00B6_ = recoveredValue175;
                     return;
                  }
                  int[] recoveredValue176 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_;
                  int recoveredValue177 = recoveredValue176[recoveredValue99];
                  int recoveredValue178 = recoveredValue177;
                  int recoveredValue179 = (int)(recoveredValue178);
                  int recoveredValue180 = (int)(recoveredValue177);
                  recoveredValue99 = recoveredValue179;
                  recoveredValue100 = recoveredValue180;
                  continue looprecoveredValue101;
               }
            }
         }
      }
   }

   private void spr_u2021__u251E_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 * 2);
      int recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u25A7__u2523_((int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[recoveredValue2];
      int[] recoveredValue5 = recoveredValue4;
      this.spr_u251D__u2521_((int[])(recoveredValue4));
      int[] recoveredValue6 = new int[recoveredValue3];
      int[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue7), (int)(0), (int)(recoveredValue9));
      int[] recoveredValue10 = new int[recoveredValue3];
      int[] recoveredValue11 = recoveredValue10;
      java.lang.String[] recoveredValue12 = new java.lang.String[recoveredValue3];
      java.lang.String[] recoveredValue13 = recoveredValue12;
      java.lang.String[] recoveredValue14 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue13), (int)(0), (int)(recoveredValue15));
      double[] recoveredValue16 = new double[recoveredValue3];
      double[] recoveredValue17 = recoveredValue16;
      double[] recoveredValue18 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue17), (int)(0), (int)(recoveredValue19));
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         int recoveredValue24 = ((com.spire.presentation.packages.sprlqp)(this)).spr_u2031_;
         if (recoveredValue22 >= recoveredValue24) {
            ((com.spire.presentation.packages.sprlqp)(this)).spr_u201D_ = recoveredValue5;
            ((com.spire.presentation.packages.sprlqp)(this)).spr_u2019_ = recoveredValue7;
            ((com.spire.presentation.packages.sprlqp)(this)).spr_u2018_ = recoveredValue11;
            ((com.spire.presentation.packages.sprlqp)(this)).spr_u2022_ = recoveredValue13;
            ((com.spire.presentation.packages.sprlqp)(this)).spr_u00A9_ = recoveredValue17;
            return;
         } else {
            int recoveredValue25 = recoveredValue7[recoveredValue21];
            int recoveredValue26 = (recoveredValue25 % recoveredValue3);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = recoveredValue5[recoveredValue27];
            recoveredValue11[recoveredValue21] = recoveredValue28;
            int recoveredValue29 = recoveredValue21 + (1);
            recoveredValue5[recoveredValue27] = recoveredValue21;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue29);
            recoveredValue21 = recoveredValue30;
            recoveredValue22 = recoveredValue31;
            continue looprecoveredValue23;
         }
      }
   }
}
