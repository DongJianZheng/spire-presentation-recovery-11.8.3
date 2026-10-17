package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprkpe extends InputStream implements sprfl {
   public char spr_u244A_;
   private static final int spr_u222F_ = 3;
   private InputStream spr_u2242_;
   public int spr_u21C7_;
   public int spr_u21AE_;
   public int spr_u2247_;
   public int spr_u222D_;
   public int spr_u21A1_;
   private char[] spr_u2328_;
   public int spr_u232E_;
   private char[] spr_u222B_;
   private int spr_u21C6_;
   private int[] spr_u06E9_;
   private char[] spr_u233A_;
   private int spr_u222C_;
   private static final int spr_u2326_ = 2;
   public int spr_u2243_;
   private static final int spr_u2327_ = 7;
   private static final int spr_u232B_ = 4;
   private sprtte spr_u2339_ = new sprtte();
   private static final int spr_u21A0_ = 5;
   private int spr_u233B_;
   public int spr_u224C_;
   private int spr_u232D_;
   private int spr_u222E_;
   private boolean spr_u232C_;
   private int[][] spr_u224B_;
   private int[][] spr_uFE34_;
   private int spr_u2042_;
   private char[] spr_u2030_;
   private int spr_uFE3C_;
   private int spr_u2023_;
   private int[][] spr_u2013_;
   private boolean spr_uFEFF__u2014_;
   public int spr_u00AC_;
   private int spr_uFE3B_;
   private int spr_u203B_;
   private int[] spr_u00A7_;
   private int[] spr_u2046_;
   private static final int spr_u2122_ = 1;
   private static final int spr_u2021_ = 6;
   private int spr_u2022_;
   private char[] spr_u2020_;
   private boolean[] spr_u2026_;
   private int spr_u203C_;

   public sprkpe(InputStream inputstream) throws IOException {
      boolean[] aboolean = new boolean[256];
      boolean flag5 = true;
      this.spr_u2026_ = aboolean;
      char[] achar3 = new char[256];
      boolean flag4 = true;
      this.spr_u233A_ = achar3;
      char[] achar2 = new char[256];
      boolean flag3 = true;
      this.spr_u2020_ = achar2;
      char[] achar1 = new char[18002];
      boolean flag2 = true;
      this.spr_u2328_ = achar1;
      char[] achar = new char[18002];
      boolean flag1 = true;
      this.spr_u2030_ = achar;
      int[] aint = new int[256];
      boolean flag = true;
      this.spr_u00A7_ = aint;
      this.spr_u224B_ = new int[6][258];
      this.spr_u2013_ = new int[6][258];
      this.spr_uFE34_ = new int[6][258];
      int[] aint1 = new int[6];
      boolean flag6 = true;
      this.spr_u06E9_ = aint1;
      this.spr_uFEFF__u2014_ = false;
      this.spr_u222E_ = -1;
      this.spr_u232D_ = 1;
      this.spr_u2247_ = 0;
      this.spr_u232E_ = 0;
      this.spr_u222B_ = null;
      this.spr_u2046_ = null;
      this.spr_u253F__u222B_/* $VF was: spr┿∫ */(inputstream);
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2326__u222B_/* $VF was: spr⌦∫ */();
      this.spr_u2545__u222B_/* $VF was: spr╅∫ */();
   }

   @Override
   public int read() {
      if (this.spr_uFEFF__u2014_) {
         return -1;
      }

      int i = this.spr_u222E_;
      switch (this.spr_u232D_) {
         case 1:
         case 2:
         case 5:
         default:
            return i;
         case 3:

            this.spr_u251C__u222B_/* $VF was: spr├∫ */();
            return i;
         case 4:
            this.spr_u2531__u222B_/* $VF was: spr┱∫ */();
            return i;
         case 6:
            this.spr_u203B__u222B_/* $VF was: spr※∫ */();
            return i;
         case 7:
            this.spr_u2018__u222B_/* $VF was: spr‘∫ */();
            return i;
      }
   }

   private void spr_u253F__u222B_(java.io.InputStream arg0) {
      this.spr_u2242_ = arg0;
      this.spr_u203B_ = 0;
      this.spr_u222C_ = 0;
      return;
   }

   private void spr_u2531__u222B_() {
      int recoveredValue0 = this.spr_u222D_;
      char recoveredValue1 = this.spr_u244A_;
      if (recoveredValue0 >= recoveredValue1) {
         this.spr_u232D_ = 2;
         int recoveredValue2 = this.spr_u21A1_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u21A1_ = recoveredValue3;
         this.spr_u224C_ = 0;
         this.spr_u25A2__u222B_();
         return;
      } else {
         int recoveredValue4 = this.spr_u21C7_;
         this.spr_u222E_ = recoveredValue4;
         com.spire.presentation.packages.sprtte recoveredValue5 = this.spr_u2339_;
         int recoveredValue6 = this.spr_u21C7_;
         ((com.spire.presentation.packages.sprtte)(recoveredValue5)).spr_uFEFF__u2014__u222B_((int)(recoveredValue6));
         int recoveredValue7 = this.spr_u222D_;
         int recoveredValue8 = (recoveredValue7 + 1);
         this.spr_u222D_ = recoveredValue8;
         return;
      }
   }

   private void spr_u203B__u222B_() {
      int recoveredValue0 = this.spr_u21C7_;
      int recoveredValue1 = this.spr_u21AE_;
      if (recoveredValue0 == recoveredValue1) {
         int recoveredValue2 = this.spr_u224C_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u224C_ = recoveredValue3;
         int recoveredValue4 = this.spr_u224C_;
         if (recoveredValue4 < 4) {
            this.spr_u232D_ = 5;
            this.spr_u2109__u222B_();
            return;
         } else {
            char[] recoveredValue5 = this.spr_u222B_;
            int recoveredValue6 = this.spr_u00AC_;
            char recoveredValue7 = recoveredValue5[recoveredValue6];
            this.spr_u244A_ = recoveredValue7;
            int[] recoveredValue8 = this.spr_u2046_;
            int recoveredValue9 = this.spr_u00AC_;
            int recoveredValue10 = recoveredValue8[recoveredValue9];
            this.spr_u00AC_ = recoveredValue10;
            this.spr_u232D_ = 7;
            this.spr_u222D_ = 0;
            this.spr_u2018__u222B_();
            return;
         }
      } else {
         this.spr_u232D_ = 5;
         this.spr_u224C_ = 1;
         this.spr_u2109__u222B_();
         return;
      }
   }

   private void spr_u2018__u222B_() {
      int recoveredValue0 = this.spr_u222D_;
      char recoveredValue1 = this.spr_u244A_;
      if (recoveredValue0 >= recoveredValue1) {
         this.spr_u232D_ = 5;
         int recoveredValue2 = this.spr_u21A1_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u21A1_ = recoveredValue3;
         this.spr_u224C_ = 0;
         this.spr_u2109__u222B_();
         return;
      } else {
         int recoveredValue4 = this.spr_u21C7_;
         this.spr_u222E_ = recoveredValue4;
         com.spire.presentation.packages.sprtte recoveredValue5 = this.spr_u2339_;
         int recoveredValue6 = this.spr_u21C7_;
         ((com.spire.presentation.packages.sprtte)(recoveredValue5)).spr_uFEFF__u2014__u222B_((int)(recoveredValue6));
         int recoveredValue7 = this.spr_u222D_;
         int recoveredValue8 = (recoveredValue7 + 1);
         this.spr_u222D_ = recoveredValue8;
         return;
      }
   }

   private void spr_u2109__u222B_() {
      int recoveredValue0 = this.spr_u21A1_;
      int recoveredValue1 = this.spr_u203C_;
      if (recoveredValue0 > recoveredValue1) {
         this.spr_u2120__u222B_();
         this.spr_u2326__u222B_();
         this.spr_u2545__u222B_();
         return;
      } else {
         int recoveredValue2 = this.spr_u21C7_;
         this.spr_u21AE_ = recoveredValue2;
         char[] recoveredValue3 = this.spr_u222B_;
         int recoveredValue4 = this.spr_u00AC_;
         char recoveredValue5 = recoveredValue3[recoveredValue4];
         this.spr_u21C7_ = recoveredValue5;
         int[] recoveredValue6 = this.spr_u2046_;
         int recoveredValue7 = this.spr_u00AC_;
         int recoveredValue8 = recoveredValue6[recoveredValue7];
         this.spr_u00AC_ = recoveredValue8;
         int recoveredValue9 = this.spr_u21A1_;
         int recoveredValue10 = (recoveredValue9 + 1);
         this.spr_u21A1_ = recoveredValue10;
         int recoveredValue11 = this.spr_u21C7_;
         this.spr_u222E_ = recoveredValue11;
         this.spr_u232D_ = 6;
         com.spire.presentation.packages.sprtte recoveredValue12 = this.spr_u2339_;
         int recoveredValue13 = this.spr_u21C7_;
         ((com.spire.presentation.packages.sprtte)(recoveredValue12)).spr_uFEFF__u2014__u222B_((int)(recoveredValue13));
         return;
      }
   }

   private void spr_u250A__u2018_() throws java.io.IOException {
      char recoveredValue0 = this.spr_u215E__u222B_();
      char recoveredValue1 = recoveredValue0;
      char recoveredValue2 = this.spr_u215E__u222B_();
      char recoveredValue3 = recoveredValue2;
      if (recoveredValue1 == 66) {
         char recoveredValue4 = this.spr_u215E__u222B_();
         char recoveredValue5 = recoveredValue4;
         char recoveredValue6 = this.spr_u215E__u222B_();
         char recoveredValue7 = recoveredValue6;
         if (recoveredValue5 != 104) {
            this.spr_u232B__u222B_();
            ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
            return;
         } else {
            if (recoveredValue7 < 49) {
               this.spr_u232B__u222B_();
               ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
               return;
            } else {
               if (!(recoveredValue7 <= 57)) {
                  this.spr_u232B__u222B_();
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                  return;
               }
               int recoveredValue8 = (recoveredValue7 - 48);
               this.spr_u2594__u222B_((int)(recoveredValue8));
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2042_ = 0;
               return;
            }
         }
      } else {
         if (!(recoveredValue3 == 90)) {
            java.io.IOException recoveredValue12 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("=\u001c\u0007S\u0012S1):#AS\u001e\u0012\u0001\u0018\u0016\u0017S\u0000\u0007\u0001\u0016\u0012\u001e"))))));
            throw recoveredValue12;
         }
         char recoveredValue13 = this.spr_u215E__u222B_();
         char recoveredValue14 = recoveredValue13;
         char recoveredValue15 = this.spr_u215E__u222B_();
         char recoveredValue16 = recoveredValue15;
         if (recoveredValue14 != 104) {
            this.spr_u232B__u222B_();
            ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
            return;
         } else {
            if (recoveredValue16 < 49) {
               this.spr_u232B__u222B_();
               ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
               return;
            } else {
               if (!(recoveredValue16 <= 57)) {
                  this.spr_u232B__u222B_();
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                  return;
               }
               int recoveredValue17 = (recoveredValue16 - 48);
               this.spr_u2594__u222B_((int)(recoveredValue17));
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2042_ = 0;
               return;
            }
         }
      }
   }

   private void spr_u2594__u222B_(int arg0) {
      if (0 > arg0) {
         this.spr_uFE3B_ = arg0;
         if (arg0 != 0) {
            int recoveredValue0 = (100000 * arg0);
            int recoveredValue1 = recoveredValue0;
            char[] recoveredValue2 = new char[recoveredValue1];
            this.spr_u222B_ = recoveredValue2;
            int[] recoveredValue3 = new int[recoveredValue0];
            this.spr_u2046_ = recoveredValue3;
            return;
         } else {
            return;
         }
      } else {
         if (arg0 > 9) {
            this.spr_uFE3B_ = arg0;
            if (arg0 != 0) {
               int recoveredValue4 = (100000 * arg0);
               int recoveredValue5 = recoveredValue4;
               char[] recoveredValue6 = new char[recoveredValue5];
               this.spr_u222B_ = recoveredValue6;
               int[] recoveredValue7 = new int[recoveredValue4];
               this.spr_u2046_ = recoveredValue7;
               return;
            } else {
               return;
            }
         } else {
            int recoveredValue8 = this.spr_uFE3B_;
            if (0 > recoveredValue8) {
               this.spr_uFE3B_ = arg0;
               if (arg0 != 0) {
                  int recoveredValue9 = (100000 * arg0);
                  int recoveredValue10 = recoveredValue9;
                  char[] recoveredValue11 = new char[recoveredValue10];
                  this.spr_u222B_ = recoveredValue11;
                  int[] recoveredValue12 = new int[recoveredValue9];
                  this.spr_u2046_ = recoveredValue12;
                  return;
               } else {
                  return;
               }
            } else {
               int recoveredValue13 = this.spr_uFE3B_;
               if (recoveredValue13 <= 9) {
                  this.spr_uFE3B_ = arg0;
                  if (arg0 != 0) {
                     int recoveredValue14 = (100000 * arg0);
                     int recoveredValue15 = recoveredValue14;
                     char[] recoveredValue16 = new char[recoveredValue15];
                     this.spr_u222B_ = recoveredValue16;
                     int[] recoveredValue17 = new int[recoveredValue14];
                     this.spr_u2046_ = recoveredValue17;
                     return;
                  } else {
                     return;
                  }
               } else {
                  this.spr_uFE3B_ = arg0;
                  if (arg0 != 0) {
                     int recoveredValue18 = (100000 * arg0);
                     int recoveredValue19 = recoveredValue18;
                     char[] recoveredValue20 = new char[recoveredValue19];
                     this.spr_u222B_ = recoveredValue20;
                     int[] recoveredValue21 = new int[recoveredValue18];
                     this.spr_u2046_ = recoveredValue21;
                     return;
                  } else {
                     return;
                  }
               }
            }
         }
      }
   }

   private char spr_u215E__u222B_() {
      int recoveredValue0 = this.spr_u251D__u222B_((int)(8));
      char recoveredValue1 = (char)(recoveredValue0);
      return (char)(recoveredValue1);
   }

   private void spr_u2120__u222B_() {
      com.spire.presentation.packages.sprtte recoveredValue0 = this.spr_u2339_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtte)(recoveredValue0)).spr_u250E__u222B_();
      this.spr_u2022_ = recoveredValue1;
      int recoveredValue2 = this.spr_uFE3C_;
      int recoveredValue3 = this.spr_u2022_;
      if (recoveredValue2 == recoveredValue3) {
         int recoveredValue4 = this.spr_u2042_;
         int recoveredValue5 = (recoveredValue4 << 1);
         int recoveredValue6 = this.spr_u2042_;
         int recoveredValue7 = (recoveredValue6 >>> 31);
         int recoveredValue8 = (recoveredValue5 | recoveredValue7);
         this.spr_u2042_ = recoveredValue8;
         int recoveredValue9 = this.spr_u2042_;
         int recoveredValue10 = this.spr_u2022_;
         int recoveredValue11 = (recoveredValue9 ^ recoveredValue10);
         this.spr_u2042_ = recoveredValue11;
         return;
      } else {
         com.spire.presentation.packages.sprkpe.spr_u258A__u21C6_();
         int recoveredValue12 = this.spr_u2042_;
         int recoveredValue13 = (recoveredValue12 << 1);
         int recoveredValue14 = this.spr_u2042_;
         int recoveredValue15 = (recoveredValue14 >>> 31);
         int recoveredValue16 = (recoveredValue13 | recoveredValue15);
         this.spr_u2042_ = recoveredValue16;
         int recoveredValue17 = this.spr_u2042_;
         int recoveredValue18 = this.spr_u2022_;
         int recoveredValue19 = (recoveredValue17 ^ recoveredValue18);
         this.spr_u2042_ = recoveredValue19;
         return;
      }
   }

   private void spr_u25A2__u222B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
      if (recoveredValue0 > recoveredValue1) {
         this.spr_u2120__u222B_();
         this.spr_u2326__u222B_();
         this.spr_u2545__u222B_();
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u21AE_ = recoveredValue2;
         char[] recoveredValue3 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_;
         char recoveredValue5 = recoveredValue3[recoveredValue4];
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue5;
         int[] recoveredValue6 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2046_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_;
         int recoveredValue8 = recoveredValue6[recoveredValue7];
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
         if (recoveredValue9 != 0) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
            int recoveredValue11 = (recoveredValue10 - 1);
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue11;
            int recoveredValue12 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
            if (recoveredValue13 != 1) {
               int recoveredValue14 = (recoveredValue12 ^ 0);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue14;
               int recoveredValue15 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
               int recoveredValue16 = (recoveredValue15 + 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue16;
               int recoveredValue17 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue17;
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
               com.spire.presentation.packages.sprtte recoveredValue18 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
               int recoveredValue19 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               ((com.spire.presentation.packages.sprtte)(recoveredValue18)).spr_uFEFF__u2014__u222B_((int)(recoveredValue19));
               return;
            } else {
               int recoveredValue20 = (recoveredValue12 ^ 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue20;
               int recoveredValue21 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
               int recoveredValue22 = (recoveredValue21 + 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue22;
               int recoveredValue23 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue23;
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
               com.spire.presentation.packages.sprtte recoveredValue24 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
               int recoveredValue25 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               ((com.spire.presentation.packages.sprtte)(recoveredValue24)).spr_uFEFF__u2014__u222B_((int)(recoveredValue25));
               return;
            }
         } else {
            int[] recoveredValue26 = com.spire.presentation.packages.sprfl.spr_u203C_;
            int recoveredValue27 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
            int recoveredValue28 = recoveredValue26[recoveredValue27];
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue28;
            int recoveredValue29 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
            int recoveredValue30 = (recoveredValue29 + 1);
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_ = recoveredValue30;
            int recoveredValue31 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
            if (recoveredValue31 != 512) {
               int recoveredValue32 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               int recoveredValue33 = (recoveredValue32 - 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue33;
               int recoveredValue34 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               int recoveredValue35 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               if (recoveredValue35 != 1) {
                  int recoveredValue36 = (recoveredValue34 ^ 0);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue36;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
                  int recoveredValue38 = (recoveredValue37 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue38;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue39;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
                  com.spire.presentation.packages.sprtte recoveredValue40 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                  int recoveredValue41 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprtte)(recoveredValue40)).spr_uFEFF__u2014__u222B_((int)(recoveredValue41));
                  return;
               } else {
                  int recoveredValue42 = (recoveredValue34 ^ 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue42;
                  int recoveredValue43 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
                  int recoveredValue44 = (recoveredValue43 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue44;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue45;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
                  com.spire.presentation.packages.sprtte recoveredValue46 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                  int recoveredValue47 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprtte)(recoveredValue46)).spr_uFEFF__u2014__u222B_((int)(recoveredValue47));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_ = 0;
               int recoveredValue48 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               int recoveredValue49 = (recoveredValue48 - 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue49;
               int recoveredValue50 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
               int recoveredValue51 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               if (recoveredValue51 != 1) {
                  int recoveredValue52 = (recoveredValue50 ^ 0);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue52;
                  int recoveredValue53 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
                  int recoveredValue54 = (recoveredValue53 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue54;
                  int recoveredValue55 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue55;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
                  com.spire.presentation.packages.sprtte recoveredValue56 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                  int recoveredValue57 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprtte)(recoveredValue56)).spr_uFEFF__u2014__u222B_((int)(recoveredValue57));
                  return;
               } else {
                  int recoveredValue58 = (recoveredValue50 ^ 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = recoveredValue58;
                  int recoveredValue59 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_;
                  int recoveredValue60 = (recoveredValue59 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = recoveredValue60;
                  int recoveredValue61 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222E_ = recoveredValue61;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 3;
                  com.spire.presentation.packages.sprtte recoveredValue62 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                  int recoveredValue63 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
                  ((com.spire.presentation.packages.sprtte)(recoveredValue62)).spr_uFEFF__u2014__u222B_((int)(recoveredValue63));
                  return;
               }
            }
         }
      }
   }

   private static void spr_u258A__u21C6_() {
      com.spire.presentation.packages.sprkpe.spr_u25A4__u21C6_();
      return;
   }

   private void spr_u251C__u222B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21AE_;
      if (recoveredValue0 == recoveredValue1) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224C_;
         int recoveredValue3 = (recoveredValue2 + 1);
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u224C_ = recoveredValue3;
         int recoveredValue4 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224C_;
         if (recoveredValue4 < 4) {
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 2;
            this.spr_u25A2__u222B_();
            return;
         } else {
            char[] recoveredValue5 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_;
            char recoveredValue7 = recoveredValue5[recoveredValue6];
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue7;
            int[] recoveredValue8 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2046_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_;
            int recoveredValue10 = recoveredValue8[recoveredValue9];
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_ = recoveredValue10;
            int recoveredValue11 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
            if (recoveredValue11 != 0) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               int recoveredValue13 = (recoveredValue12 - 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue13;
               char recoveredValue14 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
               if (recoveredValue15 != 1) {
                  int recoveredValue16 = (recoveredValue14 ^ 0);
                  char recoveredValue17 = (char)(recoveredValue16);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue17;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                  this.spr_u2531__u222B_();
                  return;
               } else {
                  int recoveredValue18 = (recoveredValue14 ^ 1);
                  char recoveredValue19 = (char)(recoveredValue18);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue19;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                  this.spr_u2531__u222B_();
                  return;
               }
            } else {
               int[] recoveredValue20 = com.spire.presentation.packages.sprfl.spr_u203C_;
               int recoveredValue21 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
               int recoveredValue22 = recoveredValue20[recoveredValue21];
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue22;
               int recoveredValue23 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
               int recoveredValue24 = (recoveredValue23 + 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_ = recoveredValue24;
               int recoveredValue25 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_;
               if (recoveredValue25 != 512) {
                  int recoveredValue26 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
                  int recoveredValue27 = (recoveredValue26 - 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue27;
                  char recoveredValue28 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_;
                  int recoveredValue29 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
                  if (recoveredValue29 != 1) {
                     int recoveredValue30 = (recoveredValue28 ^ 0);
                     char recoveredValue31 = (char)(recoveredValue30);
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue31;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                     this.spr_u2531__u222B_();
                     return;
                  } else {
                     int recoveredValue32 = (recoveredValue28 ^ 1);
                     char recoveredValue33 = (char)(recoveredValue32);
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue33;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                     this.spr_u2531__u222B_();
                     return;
                  }
               } else {
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_ = 0;
                  int recoveredValue34 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
                  int recoveredValue35 = (recoveredValue34 - 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = recoveredValue35;
                  char recoveredValue36 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_;
                  if (recoveredValue37 != 1) {
                     int recoveredValue38 = (recoveredValue36 ^ 0);
                     char recoveredValue39 = (char)(recoveredValue38);
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue39;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                     this.spr_u2531__u222B_();
                     return;
                  } else {
                     int recoveredValue40 = (recoveredValue36 ^ 1);
                     char recoveredValue41 = (char)(recoveredValue40);
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u244A_ = recoveredValue41;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u222D_ = 0;
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 4;
                     this.spr_u2531__u222B_();
                     return;
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 2;
         ((com.spire.presentation.packages.sprkpe)(this)).spr_u224C_ = 1;
         this.spr_u25A2__u222B_();
         return;
      }
   }

   private static void spr_u25A4__u21C6_() {
      java.io.PrintStream recoveredValue0 = java.lang.System.out;
      java.lang.String recoveredValue1 = "\u0002:\u0002H\u0004\u001a3\u00073";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprgkz.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      ((java.io.PrintStream)(recoveredValue0)).println((java.lang.String)(recoveredValue2));
      return;
   }

   private void spr_u2545__u222B_() {
      int[] recoveredValue0 = new int[257];
      int[] recoveredValue1 = recoveredValue0;
      recoveredValue1[0] = 0;
      ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = 1;
      com.spire.presentation.packages.sprkpe recoveredValue2 = (com.spire.presentation.packages.sprkpe)(this);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprkpe)(recoveredValue2)).spr_u2243_;
         if (recoveredValue4 > 256) {
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = 1;
            com.spire.presentation.packages.sprkpe recoveredValue5 = (com.spire.presentation.packages.sprkpe)(this);
            looprecoveredValue6: while (true) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprkpe)(recoveredValue5)).spr_u2243_;
               if (recoveredValue7 > 256) {
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = 0;
                  com.spire.presentation.packages.sprkpe recoveredValue8 = (com.spire.presentation.packages.sprkpe)(this);
                  looprecoveredValue9: while (true) {
                     int recoveredValue10 = ((com.spire.presentation.packages.sprkpe)(recoveredValue8)).spr_u2243_;
                     int recoveredValue11 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                     if (recoveredValue10 > recoveredValue11) {
                        java.lang.Object recoveredValue12 = null;
                        int[] recoveredValue13 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2046_;
                        int recoveredValue14 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C6_;
                        int recoveredValue15 = recoveredValue13[recoveredValue14];
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u00AC_ = recoveredValue15;
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u224C_ = 0;
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u21A1_ = 0;
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C7_ = 256;
                        boolean recoveredValue16 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_;
                        if ((recoveredValue16 ? 1 : 0) == 0) {
                           this.spr_u2109__u222B_();
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_u2247_ = 0;
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_u232E_ = 0;
                           this.spr_u25A2__u222B_();
                           return;
                        }
                     } else {
                        char[] recoveredValue17 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
                        int recoveredValue18 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                        char recoveredValue19 = recoveredValue17[recoveredValue18];
                        char recoveredValue20 = recoveredValue19;
                        int[] recoveredValue21 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2046_;
                        int recoveredValue22 = recoveredValue1[recoveredValue20];
                        int recoveredValue23 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                        recoveredValue21[recoveredValue22] = recoveredValue23;
                        int recoveredValue24 = recoveredValue1[recoveredValue20];
                        int recoveredValue25 = (recoveredValue24 + 1);
                        recoveredValue1[recoveredValue20] = recoveredValue25;
                        int recoveredValue26 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                        int recoveredValue27 = (recoveredValue26 + 1);
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = recoveredValue27;
                        com.spire.presentation.packages.sprkpe recoveredValue28 = (com.spire.presentation.packages.sprkpe)(this);
                        recoveredValue8 = recoveredValue28;
                        continue looprecoveredValue9;
                     }
                  }
               } else {
                  int recoveredValue29 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                  int recoveredValue30 = recoveredValue1[recoveredValue29];
                  int recoveredValue31 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                  int recoveredValue32 = (recoveredValue31 - 1);
                  int recoveredValue33 = recoveredValue1[recoveredValue32];
                  int recoveredValue34 = (recoveredValue30 + recoveredValue33);
                  recoveredValue1[recoveredValue29] = recoveredValue34;
                  int recoveredValue35 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
                  int recoveredValue36 = (recoveredValue35 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = recoveredValue36;
                  com.spire.presentation.packages.sprkpe recoveredValue37 = (com.spire.presentation.packages.sprkpe)(this);
                  recoveredValue5 = recoveredValue37;
                  continue looprecoveredValue6;
               }
            }
         } else {
            int recoveredValue38 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
            int[] recoveredValue39 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00A7_;
            int recoveredValue40 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
            int recoveredValue41 = (recoveredValue40 - 1);
            int recoveredValue42 = recoveredValue39[recoveredValue41];
            recoveredValue1[recoveredValue38] = recoveredValue42;
            int recoveredValue43 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_;
            int recoveredValue44 = (recoveredValue43 + 1);
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u2243_ = recoveredValue44;
            com.spire.presentation.packages.sprkpe recoveredValue45 = (com.spire.presentation.packages.sprkpe)(this);
            recoveredValue2 = recoveredValue45;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u232B__u222B_() {
      try {
         java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
         if (recoveredValue0 == null) {
            return;
         } else {
            java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
            java.io.InputStream recoveredValue2 = java.lang.System.in;
            if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue2))) {
               return;
            } else {
               java.io.InputStream recoveredValue3 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
               ((java.io.InputStream)(recoveredValue3)).close();
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_ = null;
               return;
            }
         }
      } catch (java.io.IOException recoveredValue4) {
         return;
      }
   }

   private void spr_u2326__u222B_() {
      char recoveredValue0 = this.spr_u215E__u222B_();
      char recoveredValue1 = recoveredValue0;
      char recoveredValue2 = this.spr_u215E__u222B_();
      char recoveredValue3 = recoveredValue2;
      char recoveredValue4 = this.spr_u215E__u222B_();
      char recoveredValue5 = recoveredValue4;
      char recoveredValue6 = this.spr_u215E__u222B_();
      char recoveredValue7 = recoveredValue6;
      char recoveredValue8 = this.spr_u215E__u222B_();
      char recoveredValue9 = recoveredValue8;
      char recoveredValue10 = this.spr_u215E__u222B_();
      char recoveredValue11 = recoveredValue10;
      if (recoveredValue1 != 23) {
         if (recoveredValue1 != 49) {
            com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
            ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
            return;
         } else {
            if (recoveredValue3 != 65) {
               com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
               ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
               return;
            } else {
               if (recoveredValue5 != 89) {
                  com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                  return;
               } else {
                  if (recoveredValue7 != 38) {
                     com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue9 != 83) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (!(recoveredValue11 == 89)) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        }
                        int recoveredValue12 = this.spr_u2102__u21C6_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue12;
                        int recoveredValue13 = this.spr_u251D__u222B_((int)(1));
                        joinrecoveredValue14: {
                  if (recoveredValue13 != 1) {
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue14;
                        } else {
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                           
                           break joinrecoveredValue14;
                        }
                        }
                        this.spr_u322F__u20E0__u222B_();
                        com.spire.presentation.packages.sprtte recoveredValue17 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                        ((com.spire.presentation.packages.sprtte)(recoveredValue17)).spr_u2328__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                        return;
                     }
                  }
               }
            }
         }
      } else {
         if (recoveredValue3 != 114) {
            if (recoveredValue1 != 49) {
               com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
               ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
               return;
            } else {
               if (recoveredValue3 != 65) {
                  com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                  return;
               } else {
                  if (recoveredValue5 != 89) {
                     com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue7 != 38) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue9 != 83) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        } else {
                           if (!(recoveredValue11 == 89)) {
                              com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                              return;
                           }
                           int recoveredValue18 = this.spr_u2102__u21C6_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue18;
                           int recoveredValue19 = this.spr_u251D__u222B_((int)(1));
                           joinrecoveredValue20: {
                     if (recoveredValue19 != 1) {
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue20;
                           } else {
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                              
                              break joinrecoveredValue20;
                           }
                           }
                           this.spr_u322F__u20E0__u222B_();
                           com.spire.presentation.packages.sprtte recoveredValue23 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                           ((com.spire.presentation.packages.sprtte)(recoveredValue23)).spr_u2328__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            if (recoveredValue5 != 69) {
               if (recoveredValue1 != 49) {
                  com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                  return;
               } else {
                  if (recoveredValue3 != 65) {
                     com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue5 != 89) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue7 != 38) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue9 != 83) {
                              com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                              return;
                           } else {
                              if (!(recoveredValue11 == 89)) {
                                 com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                 return;
                              }
                              int recoveredValue24 = this.spr_u2102__u21C6_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue24;
                              int recoveredValue25 = this.spr_u251D__u222B_((int)(1));
                              joinrecoveredValue26: {
                        if (recoveredValue25 != 1) {
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                                 
                                 break joinrecoveredValue26;
                              } else {
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                                 
                                 break joinrecoveredValue26;
                              }
                              }
                              this.spr_u322F__u20E0__u222B_();
                              com.spire.presentation.packages.sprtte recoveredValue29 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                              ((com.spire.presentation.packages.sprtte)(recoveredValue29)).spr_u2328__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               if (recoveredValue7 != 56) {
                  if (recoveredValue1 != 49) {
                     com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                     ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue3 != 65) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue5 != 89) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue7 != 38) {
                              com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                              return;
                           } else {
                              if (recoveredValue9 != 83) {
                                 com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                 return;
                              } else {
                                 if (!(recoveredValue11 == 89)) {
                                    com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                    return;
                                 }
                                 int recoveredValue30 = this.spr_u2102__u21C6_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue30;
                                 int recoveredValue31 = this.spr_u251D__u222B_((int)(1));
                                 joinrecoveredValue32: {
                           if (recoveredValue31 != 1) {
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                                    
                                    break joinrecoveredValue32;
                                 } else {
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                                    
                                    break joinrecoveredValue32;
                                 }
                                 }
                                 this.spr_u322F__u20E0__u222B_();
                                 com.spire.presentation.packages.sprtte recoveredValue35 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                                 ((com.spire.presentation.packages.sprtte)(recoveredValue35)).spr_u2328__u222B_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                                 return;
                              }
                           }
                        }
                     }
                  }
               } else {
                  if (recoveredValue9 != 80) {
                     if (recoveredValue1 != 49) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue3 != 65) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue5 != 89) {
                              com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                              return;
                           } else {
                              if (recoveredValue7 != 38) {
                                 com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                 return;
                              } else {
                                 if (recoveredValue9 != 83) {
                                    com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                    return;
                                 } else {
                                    if (!(recoveredValue11 == 89)) {
                                       com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                       return;
                                    }
                                    int recoveredValue36 = this.spr_u2102__u21C6_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue36;
                                    int recoveredValue37 = this.spr_u251D__u222B_((int)(1));
                                    joinrecoveredValue38: {
                              if (recoveredValue37 != 1) {
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                                       
                                       break joinrecoveredValue38;
                                    } else {
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                                       
                                       break joinrecoveredValue38;
                                    }
                                    }
                                    this.spr_u322F__u20E0__u222B_();
                                    com.spire.presentation.packages.sprtte recoveredValue41 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                                    ((com.spire.presentation.packages.sprtte)(recoveredValue41)).spr_u2328__u222B_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                                    return;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     if (!(recoveredValue11 != 144)) {
                        this.spr_u21A0__u222B_();
                        return;
                     }
                     if (recoveredValue1 != 49) {
                        com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue3 != 65) {
                           com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                           ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue5 != 89) {
                              com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                              return;
                           } else {
                              if (recoveredValue7 != 38) {
                                 com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                 return;
                              } else {
                                 if (recoveredValue9 != 83) {
                                    com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                    return;
                                 } else {
                                    if (!(recoveredValue11 == 89)) {
                                       com.spire.presentation.packages.sprkpe.spr_u2156__u222B_();
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
                                       return;
                                    }
                                    int recoveredValue42 = this.spr_u2102__u21C6_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3C_ = recoveredValue42;
                                    int recoveredValue43 = this.spr_u251D__u222B_((int)(1));
                                    joinrecoveredValue44: {
                              if (recoveredValue43 != 1) {
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((0 & 1) != 0);
                                       
                                       break joinrecoveredValue44;
                                    } else {
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_u232C_ = ((1 & 1) != 0);
                                       
                                       break joinrecoveredValue44;
                                    }
                                    }
                                    this.spr_u322F__u20E0__u222B_();
                                    com.spire.presentation.packages.sprtte recoveredValue47 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2339_;
                                    ((com.spire.presentation.packages.sprtte)(recoveredValue47)).spr_u2328__u222B_();
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_u232D_ = 1;
                                    return;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2156__u222B_() {
      com.spire.presentation.packages.sprkpe.spr_u25A4__u21C6_();
      return;
   }

   private void spr_u21A0__u222B_() {
      int recoveredValue0 = this.spr_u2102__u21C6_();
      ((com.spire.presentation.packages.sprkpe)(this)).spr_u2023_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2023_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2042_;
      if (recoveredValue1 == recoveredValue2) {
         this.spr_u232B__u222B_();
         ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
         return;
      } else {
         com.spire.presentation.packages.sprkpe.spr_u258A__u21C6_();
         this.spr_u232B__u222B_();
         ((com.spire.presentation.packages.sprkpe)(this)).spr_uFEFF__u2014_ = ((1 & 1) != 0);
         return;
      }
   }

   private int spr_u2102__u21C6_() {
      int recoveredValue0 = this.spr_u2156__u21C6_();
      return (int)(recoveredValue0);
   }

   private int spr_u2156__u21C6_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (0 << 8);
      int recoveredValue2 = this.spr_u251D__u222B_((int)(8));
      int recoveredValue3 = (recoveredValue1 | recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 << 8);
      int recoveredValue6 = this.spr_u251D__u222B_((int)(8));
      int recoveredValue7 = (recoveredValue5 | recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue7 << 8);
      int recoveredValue10 = this.spr_u251D__u222B_((int)(8));
      int recoveredValue11 = (recoveredValue9 | recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue11 << 8);
      int recoveredValue14 = this.spr_u251D__u222B_((int)(8));
      int recoveredValue15 = (recoveredValue13 | recoveredValue14);
      int recoveredValue16 = recoveredValue15;
      return (int)(recoveredValue15);
   }

   private int spr_u251D__u222B_(int arg0) {
      com.spire.presentation.packages.sprkpe recoveredValue0 = (com.spire.presentation.packages.sprkpe)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprkpe)(recoveredValue0)).spr_u203B_;
         if (recoveredValue2 >= arg0) {
            int recoveredValue3 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
            int recoveredValue4 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
            int recoveredValue5 = (recoveredValue4 - arg0);
            int recoveredValue6 = (recoveredValue3 >> recoveredValue5);
            int recoveredValue7 = (1 << arg0);
            int recoveredValue8 = (recoveredValue7 - 1);
            int recoveredValue9 = (recoveredValue6 & recoveredValue8);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
            int recoveredValue12 = (recoveredValue11 - arg0);
            ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue12;
            return (int)(recoveredValue10);
         } else {
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue39;
            tryExitrecoveredValue15: {
      try {
               java.io.InputStream recoveredValue16 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
               int recoveredValue17 = ((java.io.InputStream)(recoveredValue16)).read();
               char recoveredValue18 = (char)(recoveredValue17);
               char recoveredValue19 = recoveredValue18;
               recoveredValue14 = (int)(recoveredValue19);
               recoveredValue39 = (int)(recoveredValue19);
               break tryExitrecoveredValue15;
            } catch (java.io.IOException recoveredValue21) {
               int recoveredValue22 = recoveredValue14;
               com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
               if (recoveredValue22 != -1) {
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                  int recoveredValue25 = (recoveredValue24 << 8);
                  int recoveredValue26 = (recoveredValue23 & 255);
                  int recoveredValue27 = (recoveredValue25 | recoveredValue26);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue27;
                  int recoveredValue28 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                  int recoveredValue29 = (recoveredValue28 + 8);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue29;
                  com.spire.presentation.packages.sprkpe recoveredValue30 = (com.spire.presentation.packages.sprkpe)(this);
                  recoveredValue0 = recoveredValue30;
                  continue looprecoveredValue1;
               } else {
                  com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                  int recoveredValue31 = recoveredValue22;
                  int recoveredValue32 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                  int recoveredValue33 = (recoveredValue32 << 8);
                  int recoveredValue34 = (recoveredValue31 & 255);
                  int recoveredValue35 = (recoveredValue33 | recoveredValue34);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue35;
                  int recoveredValue36 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                  int recoveredValue37 = (recoveredValue36 + 8);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue37;
                  com.spire.presentation.packages.sprkpe recoveredValue38 = (com.spire.presentation.packages.sprkpe)(this);
                  recoveredValue0 = recoveredValue38;
                  continue looprecoveredValue1;
               }
            }
            }
            if (recoveredValue39 != -1) {
               int recoveredValue40 = recoveredValue39;
               int recoveredValue41 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
               int recoveredValue42 = (recoveredValue41 << 8);
               int recoveredValue43 = (recoveredValue40 & 255);
               int recoveredValue44 = (recoveredValue42 | recoveredValue43);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue44;
               int recoveredValue45 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
               int recoveredValue46 = (recoveredValue45 + 8);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue46;
               com.spire.presentation.packages.sprkpe recoveredValue47 = (com.spire.presentation.packages.sprkpe)(this);
               recoveredValue0 = recoveredValue47;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
               int recoveredValue48 = recoveredValue39;
               int recoveredValue49 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
               int recoveredValue50 = (recoveredValue49 << 8);
               int recoveredValue51 = (recoveredValue48 & 255);
               int recoveredValue52 = (recoveredValue50 | recoveredValue51);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue52;
               int recoveredValue53 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
               int recoveredValue54 = (recoveredValue53 + 8);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue54;
               com.spire.presentation.packages.sprkpe recoveredValue55 = (com.spire.presentation.packages.sprkpe)(this);
               recoveredValue0 = recoveredValue55;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private static void spr_u2517__u222B_() {
      com.spire.presentation.packages.sprkpe.spr_u25A4__u21C6_();
      return;
   }

   private void spr_u322F__u20E0__u222B_() {
      char[] recoveredValue0 = new char[256];
      char[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE3B_;
      int recoveredValue3 = (100000 * recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = this.spr_u2505__u222B_((int)(24));
      ((com.spire.presentation.packages.sprkpe)(this)).spr_u21C6_ = recoveredValue5;
      this.spr_u232D__u222B_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_;
      int recoveredValue7 = (recoveredValue6 + 1);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = -1;
      int recoveredValue10 = 0;
      int recoveredValue11 = 0;
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      int recoveredValue21;
      loopExitrecoveredValue12: {
looprecoveredValue15: while (true) {
         if (recoveredValue14 > 255) {
            recoveredValue21 = (int)(recoveredValue13);
            break loopExitrecoveredValue12;
         } else {
            int[] recoveredValue17 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00A7_;
            int recoveredValue18 = recoveredValue13 + (1);
            recoveredValue17[recoveredValue13] = 0;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue18);
            recoveredValue13 = recoveredValue19;
            recoveredValue14 = recoveredValue20;
            continue looprecoveredValue15;
         }
      }
      }
      int recoveredValue22 = 0;
      int recoveredValue24 = (int)(recoveredValue22);
      int recoveredValue25 = (int)(0);
      int recoveredValue32;
      loopExitrecoveredValue23: {
looprecoveredValue26: while (true) {
         if (recoveredValue25 > 255) {
            recoveredValue32 = (int)(recoveredValue24);
            break loopExitrecoveredValue23;
         } else {
            char recoveredValue28 = (char)(recoveredValue24);
            int recoveredValue29 = recoveredValue24 + (1);
            recoveredValue1[recoveredValue24] = recoveredValue28;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue29);
            recoveredValue24 = recoveredValue30;
            recoveredValue25 = recoveredValue31;
            continue looprecoveredValue26;
         }
      }
      }
      ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_ = -1;
      int recoveredValue38;
      int recoveredValue39;
      joinrecoveredValue33: {
if (recoveredValue10 != 0) {
         recoveredValue38 = (int)(recoveredValue9);
recoveredValue39 = (int)(recoveredValue10);
         break joinrecoveredValue33;
      } else {
         int recoveredValue35 = 50;
         int recoveredValue36 = recoveredValue9 + (1);
         recoveredValue38 = (int)(recoveredValue36);
recoveredValue39 = (int)(recoveredValue35);
         break joinrecoveredValue33;
      }
      }
      int recoveredValue40 = recoveredValue39 + (-1);
      char[] recoveredValue41 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2328_;
      char recoveredValue42 = recoveredValue41[recoveredValue38];
      char recoveredValue43 = recoveredValue42;
      int[] recoveredValue44 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u06E9_;
      int recoveredValue45 = recoveredValue44[recoveredValue43];
      int recoveredValue46 = recoveredValue45;
      int recoveredValue47 = this.spr_u251D__u222B_((int)(recoveredValue45));
      int recoveredValue48 = recoveredValue47;
      int recoveredValue50 = (int)(recoveredValue46);
      int recoveredValue51 = (int)(recoveredValue48);
      int recoveredValue52 = (int)(recoveredValue47);
      int recoveredValue100;
      int recoveredValue101;
      loopExitrecoveredValue49: {
looprecoveredValue53: while (true) {
         int[][] recoveredValue54 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224B_;
         int[] recoveredValue55 = recoveredValue54[recoveredValue43];
         int recoveredValue56 = recoveredValue55[recoveredValue50];
         if (recoveredValue52 <= recoveredValue56) {
            recoveredValue100 = (int)(recoveredValue50);
recoveredValue101 = (int)(recoveredValue51);
            break loopExitrecoveredValue49;
         } else {
            int recoveredValue58 = recoveredValue50 + (1);
            com.spire.presentation.packages.sprkpe recoveredValue59 = (com.spire.presentation.packages.sprkpe)(this);
            looprecoveredValue60: while (true) {
               int recoveredValue61 = ((com.spire.presentation.packages.sprkpe)(recoveredValue59)).spr_u203B_;
               if (recoveredValue61 >= 1) {
                  int recoveredValue62 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                  int recoveredValue63 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                  int recoveredValue64 = (recoveredValue63 - 1);
                  int recoveredValue65 = (recoveredValue62 >> recoveredValue64);
                  int recoveredValue66 = (recoveredValue65 & 1);
                  int recoveredValue67 = recoveredValue66;
                  int recoveredValue68 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                  int recoveredValue69 = (recoveredValue68 - 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue69;
                  int recoveredValue70 = (recoveredValue51 << 1);
                  int recoveredValue71 = (recoveredValue70 | recoveredValue67);
                  int recoveredValue72 = recoveredValue71;
                  int recoveredValue73 = (int)(recoveredValue58);
                  int recoveredValue74 = (int)(recoveredValue72);
                  int recoveredValue75 = (int)(recoveredValue71);
                  recoveredValue50 = recoveredValue73;
                  recoveredValue51 = recoveredValue74;
                  recoveredValue52 = recoveredValue75;
                  continue looprecoveredValue53;
               } else {
                  int recoveredValue76 = 0;
                  int recoveredValue77 = (int)(recoveredValue76);
                  int recoveredValue87;
                  int recoveredValue88;
                  tryExitrecoveredValue78: {
            try {
                     java.io.InputStream recoveredValue79 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
                     int recoveredValue80 = ((java.io.InputStream)(recoveredValue79)).read();
                     char recoveredValue81 = (char)(recoveredValue80);
                     char recoveredValue82 = recoveredValue81;
                     recoveredValue77 = (int)(recoveredValue82);
                     recoveredValue87 = (int)(recoveredValue82);
            recoveredValue88 = (int)(recoveredValue82);
                     break tryExitrecoveredValue78;
                  } catch (java.io.IOException recoveredValue84) {
                     int recoveredValue85 = recoveredValue77;
                     com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                     recoveredValue87 = (int)(recoveredValue85);
            recoveredValue88 = (int)(recoveredValue85);
                     break tryExitrecoveredValue78;
                  }
                  }
                  joinrecoveredValue89: {
            if (recoveredValue88 != -1) {
                     
                     break joinrecoveredValue89;
                  } else {
                     com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                     
                     break joinrecoveredValue89;
                  }
                  }
                  int recoveredValue92 = recoveredValue87;
                  int recoveredValue93 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                  int recoveredValue94 = (recoveredValue93 << 8);
                  int recoveredValue95 = (recoveredValue92 & 255);
                  int recoveredValue96 = (recoveredValue94 | recoveredValue95);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue96;
                  int recoveredValue97 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                  int recoveredValue98 = (recoveredValue97 + 8);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue98;
                  com.spire.presentation.packages.sprkpe recoveredValue99 = (com.spire.presentation.packages.sprkpe)(this);
                  recoveredValue59 = recoveredValue99;
                  continue looprecoveredValue60;
               }
            }
         }
      }
      }
      int[][] recoveredValue102 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE34_;
      int[] recoveredValue103 = recoveredValue102[recoveredValue43];
      int[][] recoveredValue104 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2013_;
      int[] recoveredValue105 = recoveredValue104[recoveredValue43];
      int recoveredValue106 = recoveredValue105[recoveredValue100];
      int recoveredValue107 = (recoveredValue101 - recoveredValue106);
      int recoveredValue108 = recoveredValue103[recoveredValue107];
      int recoveredValue109 = recoveredValue108;
      int recoveredValue110 = (int)(recoveredValue109);
      int recoveredValue111 = (int)(recoveredValue38);
      int recoveredValue112 = (int)(recoveredValue40);
      int recoveredValue113 = (int)(recoveredValue43);
      int recoveredValue114 = (int)(recoveredValue100);
      int recoveredValue115 = (int)(recoveredValue101);
      looprecoveredValue116: while (true) {
         int recoveredValue117 = (int)(recoveredValue110);
         int recoveredValue118 = (int)(recoveredValue111);
         int recoveredValue119 = (int)(recoveredValue112);
         int recoveredValue120 = (int)(recoveredValue113);
         int recoveredValue121 = (int)(recoveredValue114);
         int recoveredValue122 = (int)(recoveredValue115);
         int recoveredValue123 = (int)(recoveredValue110);
         looprecoveredValue124: while (true) {
            if (!(recoveredValue123 != recoveredValue8)) {
               return;
            }
            if (recoveredValue117 == 0) {
               int recoveredValue125 = -1;
               int recoveredValue126 = 1;
               int recoveredValue127 = (int)(recoveredValue117);
               int recoveredValue128 = (int)(recoveredValue118);
               int recoveredValue129 = (int)(recoveredValue119);
               int recoveredValue130 = (int)(recoveredValue125);
               int recoveredValue131 = (int)(recoveredValue126);
               looprecoveredValue132: while (true) {
                  int recoveredValue146;
                  joinrecoveredValue133: {
            if (recoveredValue127 != 0) {
                     int recoveredValue140;
                     joinrecoveredValue134: {
               if (recoveredValue127 != 1) {
                        recoveredValue140 = (int)(recoveredValue130);
                        break joinrecoveredValue134;
                     } else {
                        int recoveredValue136 = (2 * recoveredValue131);
                        int recoveredValue137 = (recoveredValue130 + recoveredValue136);
                        int recoveredValue138 = recoveredValue137;
                        recoveredValue140 = (int)(recoveredValue138);
                        break joinrecoveredValue134;
                     }
                     }
                     recoveredValue146 = (int)(recoveredValue140);
                     break joinrecoveredValue133;
                  } else {
                     int recoveredValue142 = (1 * recoveredValue131);
                     int recoveredValue143 = (recoveredValue130 + recoveredValue142);
                     int recoveredValue144 = recoveredValue143;
                     recoveredValue146 = (int)(recoveredValue144);
                     break joinrecoveredValue133;
                  }
                  }
                  int recoveredValue147 = (recoveredValue131 * 2);
                  int recoveredValue148 = recoveredValue147;
                  int recoveredValue154;
                  int recoveredValue155;
                  joinrecoveredValue149: {
            if (recoveredValue129 != 0) {
                     recoveredValue154 = (int)(recoveredValue128);
            recoveredValue155 = (int)(recoveredValue129);
                     break joinrecoveredValue149;
                  } else {
                     int recoveredValue151 = 50;
                     int recoveredValue152 = recoveredValue128 + (1);
                     recoveredValue154 = (int)(recoveredValue152);
            recoveredValue155 = (int)(recoveredValue151);
                     break joinrecoveredValue149;
                  }
                  }
                  int recoveredValue156 = recoveredValue155 + (-1);
                  char[] recoveredValue157 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2328_;
                  char recoveredValue158 = recoveredValue157[recoveredValue154];
                  char recoveredValue159 = recoveredValue158;
                  int[] recoveredValue160 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u06E9_;
                  int recoveredValue161 = recoveredValue160[recoveredValue159];
                  int recoveredValue162 = recoveredValue161;
                  int recoveredValue163 = this.spr_u251D__u222B_((int)(recoveredValue161));
                  int recoveredValue164 = recoveredValue163;
                  int recoveredValue165 = (int)(recoveredValue162);
                  int recoveredValue166 = (int)(recoveredValue164);
                  int recoveredValue167 = (int)(recoveredValue163);
                  looprecoveredValue168: while (true) {
                     int[][] recoveredValue169 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224B_;
                     int[] recoveredValue170 = recoveredValue169[recoveredValue159];
                     int recoveredValue171 = recoveredValue170[recoveredValue165];
                     if (recoveredValue167 <= recoveredValue171) {
                        int[][] recoveredValue172 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE34_;
                        int[] recoveredValue173 = recoveredValue172[recoveredValue159];
                        int[][] recoveredValue174 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2013_;
                        int[] recoveredValue175 = recoveredValue174[recoveredValue159];
                        int recoveredValue176 = recoveredValue175[recoveredValue165];
                        int recoveredValue177 = (recoveredValue166 - recoveredValue176);
                        int recoveredValue178 = recoveredValue173[recoveredValue177];
                        int recoveredValue179 = recoveredValue178;
                        if (recoveredValue178 == 0) {
                           int recoveredValue180 = (int)(recoveredValue179);
                           int recoveredValue181 = (int)(recoveredValue154);
                           int recoveredValue182 = (int)(recoveredValue156);
                           int recoveredValue183 = (int)(recoveredValue146);
                           int recoveredValue184 = (int)(recoveredValue148);
                           recoveredValue127 = recoveredValue180;
                           recoveredValue128 = recoveredValue181;
                           recoveredValue129 = recoveredValue182;
                           recoveredValue130 = recoveredValue183;
                           recoveredValue131 = recoveredValue184;
                           continue looprecoveredValue132;
                        } else {
                           if (recoveredValue179 == 1) {
                              int recoveredValue185 = (int)(recoveredValue179);
                              int recoveredValue186 = (int)(recoveredValue154);
                              int recoveredValue187 = (int)(recoveredValue156);
                              int recoveredValue188 = (int)(recoveredValue146);
                              int recoveredValue189 = (int)(recoveredValue148);
                              recoveredValue127 = recoveredValue185;
                              recoveredValue128 = recoveredValue186;
                              recoveredValue129 = recoveredValue187;
                              recoveredValue130 = recoveredValue188;
                              recoveredValue131 = recoveredValue189;
                              continue looprecoveredValue132;
                           } else {
                              char[] recoveredValue190 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233A_;
                              int recoveredValue191 = recoveredValue146 + (1);
                              char recoveredValue192 = recoveredValue1[0];
                              char recoveredValue193 = recoveredValue190[recoveredValue192];
                              char recoveredValue194 = recoveredValue193;
                              int[] recoveredValue195 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00A7_;
                              int recoveredValue196 = recoveredValue195[recoveredValue194];
                              int recoveredValue197 = (recoveredValue196 + recoveredValue191);
                              recoveredValue195[recoveredValue194] = recoveredValue197;
                              int recoveredValue198 = (int)(recoveredValue191);
                              int recoveredValue199 = (int)(recoveredValue191);
                              looprecoveredValue200: while (true) {
                                 if (recoveredValue199 <= 0) {
                                    int recoveredValue201 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                    if (recoveredValue201 < recoveredValue4) {
                                       int recoveredValue202 = (int)(recoveredValue179);
                                       int recoveredValue203 = (int)(recoveredValue154);
                                       int recoveredValue204 = (int)(recoveredValue156);
                                       int recoveredValue205 = (int)(recoveredValue194);
                                       int recoveredValue206 = (int)(recoveredValue198);
                                       int recoveredValue207 = (int)(recoveredValue148);
                                       recoveredValue110 = recoveredValue202;
                                       recoveredValue111 = recoveredValue203;
                                       recoveredValue112 = recoveredValue204;
                                       recoveredValue113 = recoveredValue205;
                                       recoveredValue114 = recoveredValue206;
                                       recoveredValue115 = recoveredValue207;
                                       continue looprecoveredValue116;
                                    } else {
                                       com.spire.presentation.packages.sprkpe.spr_u2547__u222B_();
                                       int recoveredValue208 = (int)(recoveredValue179);
                                       int recoveredValue209 = (int)(recoveredValue154);
                                       int recoveredValue210 = (int)(recoveredValue156);
                                       int recoveredValue211 = (int)(recoveredValue194);
                                       int recoveredValue212 = (int)(recoveredValue198);
                                       int recoveredValue213 = (int)(recoveredValue148);
                                       int recoveredValue214 = (int)(recoveredValue179);
                                       recoveredValue117 = recoveredValue208;
                                       recoveredValue118 = recoveredValue209;
                                       recoveredValue119 = recoveredValue210;
                                       recoveredValue120 = recoveredValue211;
                                       recoveredValue121 = recoveredValue212;
                                       recoveredValue122 = recoveredValue213;
                                       recoveredValue123 = recoveredValue214;
                                       continue looprecoveredValue124;
                                    }
                                 } else {
                                    int recoveredValue215 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                    int recoveredValue216 = (recoveredValue215 + 1);
                                    ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_ = recoveredValue216;
                                    char[] recoveredValue217 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
                                    int recoveredValue218 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                    int recoveredValue219 = recoveredValue198 + (-1);
                                    recoveredValue217[recoveredValue218] = recoveredValue194;
                                    int recoveredValue220 = (int)(recoveredValue219);
                                    int recoveredValue221 = (int)(recoveredValue219);
                                    recoveredValue198 = recoveredValue220;
                                    recoveredValue199 = recoveredValue221;
                                    continue looprecoveredValue200;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue222 = recoveredValue165 + (1);
                        com.spire.presentation.packages.sprkpe recoveredValue223 = (com.spire.presentation.packages.sprkpe)(this);
                        looprecoveredValue224: while (true) {
                           int recoveredValue225 = ((com.spire.presentation.packages.sprkpe)(recoveredValue223)).spr_u203B_;
                           if (recoveredValue225 >= 1) {
                              int recoveredValue226 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                              int recoveredValue227 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                              int recoveredValue228 = (recoveredValue227 - 1);
                              int recoveredValue229 = (recoveredValue226 >> recoveredValue228);
                              int recoveredValue230 = (recoveredValue229 & 1);
                              int recoveredValue231 = recoveredValue230;
                              int recoveredValue232 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                              int recoveredValue233 = (recoveredValue232 - 1);
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue233;
                              int recoveredValue234 = (recoveredValue166 << 1);
                              int recoveredValue235 = (recoveredValue234 | recoveredValue231);
                              int recoveredValue236 = recoveredValue235;
                              int recoveredValue237 = (int)(recoveredValue222);
                              int recoveredValue238 = (int)(recoveredValue236);
                              int recoveredValue239 = (int)(recoveredValue235);
                              recoveredValue165 = recoveredValue237;
                              recoveredValue166 = recoveredValue238;
                              recoveredValue167 = recoveredValue239;
                              continue looprecoveredValue168;
                           } else {
                              int recoveredValue240 = 0;
                              int recoveredValue241 = (int)(recoveredValue240);
                              int recoveredValue251;
                              int recoveredValue252;
                              tryExitrecoveredValue242: {
                        try {
                                 java.io.InputStream recoveredValue243 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
                                 int recoveredValue244 = ((java.io.InputStream)(recoveredValue243)).read();
                                 char recoveredValue245 = (char)(recoveredValue244);
                                 char recoveredValue246 = recoveredValue245;
                                 recoveredValue241 = (int)(recoveredValue246);
                                 recoveredValue251 = (int)(recoveredValue246);
                        recoveredValue252 = (int)(recoveredValue246);
                                 break tryExitrecoveredValue242;
                              } catch (java.io.IOException recoveredValue248) {
                                 int recoveredValue249 = recoveredValue241;
                                 com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                                 recoveredValue251 = (int)(recoveredValue249);
                        recoveredValue252 = (int)(recoveredValue249);
                                 break tryExitrecoveredValue242;
                              }
                              }
                              joinrecoveredValue253: {
                        if (recoveredValue252 != -1) {
                                 
                                 break joinrecoveredValue253;
                              } else {
                                 com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                                 
                                 break joinrecoveredValue253;
                              }
                              }
                              int recoveredValue256 = recoveredValue251;
                              int recoveredValue257 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                              int recoveredValue258 = (recoveredValue257 << 8);
                              int recoveredValue259 = (recoveredValue256 & 255);
                              int recoveredValue260 = (recoveredValue258 | recoveredValue259);
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue260;
                              int recoveredValue261 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                              int recoveredValue262 = (recoveredValue261 + 8);
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue262;
                              com.spire.presentation.packages.sprkpe recoveredValue263 = (com.spire.presentation.packages.sprkpe)(this);
                              recoveredValue223 = recoveredValue263;
                              continue looprecoveredValue224;
                           }
                        }
                     }
                  }
               }
            } else {
               if (recoveredValue117 != 1) {
                  int recoveredValue264 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                  int recoveredValue265 = (recoveredValue264 + 1);
                  ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_ = recoveredValue265;
                  int recoveredValue266 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                  joinrecoveredValue267: {
            if (recoveredValue266 < recoveredValue4) {
                     
                     break joinrecoveredValue267;
                  } else {
                     com.spire.presentation.packages.sprkpe.spr_u2547__u222B_();
                     
                     break joinrecoveredValue267;
                  }
                  }
                  int recoveredValue270 = (recoveredValue117 - 1);
                  char recoveredValue271 = recoveredValue1[recoveredValue270];
                  char recoveredValue272 = recoveredValue271;
                  int[] recoveredValue273 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00A7_;
                  char[] recoveredValue274 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233A_;
                  char recoveredValue275 = recoveredValue274[recoveredValue272];
                  int recoveredValue276 = recoveredValue273[recoveredValue275];
                  int recoveredValue277 = (recoveredValue276 + 1);
                  recoveredValue273[recoveredValue275] = recoveredValue277;
                  char[] recoveredValue278 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
                  int recoveredValue279 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                  char[] recoveredValue280 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233A_;
                  char recoveredValue281 = recoveredValue280[recoveredValue272];
                  recoveredValue278[recoveredValue279] = recoveredValue281;
                  int recoveredValue282 = (recoveredValue117 - 1);
                  int recoveredValue283 = recoveredValue282;
                  int recoveredValue285 = (int)(recoveredValue283);
                  int recoveredValue286 = (int)(recoveredValue282);
                  int recoveredValue303;
                  loopExitrecoveredValue284: {
            looprecoveredValue287: while (true) {
                     if (recoveredValue286 <= 3) {
                        recoveredValue303 = (int)(recoveredValue285);
                        break loopExitrecoveredValue284;
                     } else {
                        int recoveredValue289 = (recoveredValue285 - 1);
                        char recoveredValue290 = recoveredValue1[recoveredValue289];
                        recoveredValue1[recoveredValue285] = recoveredValue290;
                        int recoveredValue291 = (recoveredValue285 - 1);
                        int recoveredValue292 = (recoveredValue285 - 2);
                        char recoveredValue293 = recoveredValue1[recoveredValue292];
                        recoveredValue1[recoveredValue291] = recoveredValue293;
                        int recoveredValue294 = (recoveredValue285 - 2);
                        int recoveredValue295 = (recoveredValue285 - 3);
                        char recoveredValue296 = recoveredValue1[recoveredValue295];
                        recoveredValue1[recoveredValue294] = recoveredValue296;
                        int recoveredValue297 = (recoveredValue285 - 3);
                        int recoveredValue298 = (recoveredValue285 - 4);
                        char recoveredValue299 = recoveredValue1[recoveredValue298];
                        int recoveredValue300 = recoveredValue285 + (-4);
                        recoveredValue1[recoveredValue297] = recoveredValue299;
                        int recoveredValue301 = (int)(recoveredValue300);
                        int recoveredValue302 = (int)(recoveredValue300);
                        recoveredValue285 = recoveredValue301;
                        recoveredValue286 = recoveredValue302;
                        continue looprecoveredValue287;
                     }
                  }
                  }
                  int recoveredValue305 = (int)(recoveredValue303);
                  int recoveredValue306 = (int)(recoveredValue303);
                  int recoveredValue314;
                  loopExitrecoveredValue304: {
            looprecoveredValue307: while (true) {
                     if (recoveredValue306 <= 0) {
                        recoveredValue314 = (int)(recoveredValue305);
                        break loopExitrecoveredValue304;
                     } else {
                        int recoveredValue309 = (recoveredValue305 - 1);
                        char recoveredValue310 = recoveredValue1[recoveredValue309];
                        int recoveredValue311 = recoveredValue305 + (-1);
                        recoveredValue1[recoveredValue305] = recoveredValue310;
                        int recoveredValue312 = (int)(recoveredValue311);
                        int recoveredValue313 = (int)(recoveredValue311);
                        recoveredValue305 = recoveredValue312;
                        recoveredValue306 = recoveredValue313;
                        continue looprecoveredValue307;
                     }
                  }
                  }
                  recoveredValue1[0] = recoveredValue272;
                  int recoveredValue320;
                  int recoveredValue321;
                  joinrecoveredValue315: {
            if (recoveredValue119 != 0) {
                     recoveredValue320 = (int)(recoveredValue118);
            recoveredValue321 = (int)(recoveredValue119);
                     break joinrecoveredValue315;
                  } else {
                     int recoveredValue317 = 50;
                     int recoveredValue318 = recoveredValue118 + (1);
                     recoveredValue320 = (int)(recoveredValue318);
            recoveredValue321 = (int)(recoveredValue317);
                     break joinrecoveredValue315;
                  }
                  }
                  int recoveredValue322 = recoveredValue321 + (-1);
                  char[] recoveredValue323 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2328_;
                  char recoveredValue324 = recoveredValue323[recoveredValue320];
                  char recoveredValue325 = recoveredValue324;
                  int[] recoveredValue326 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u06E9_;
                  int recoveredValue327 = recoveredValue326[recoveredValue325];
                  int recoveredValue328 = recoveredValue327;
                  int recoveredValue329 = this.spr_u251D__u222B_((int)(recoveredValue327));
                  int recoveredValue330 = recoveredValue329;
                  int recoveredValue332 = (int)(recoveredValue328);
                  int recoveredValue333 = (int)(recoveredValue330);
                  int recoveredValue334 = (int)(recoveredValue329);
                  int recoveredValue381;
                  int recoveredValue382;
                  loopExitrecoveredValue331: {
            looprecoveredValue335: while (true) {
                     int[][] recoveredValue336 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224B_;
                     int[] recoveredValue337 = recoveredValue336[recoveredValue325];
                     int recoveredValue338 = recoveredValue337[recoveredValue332];
                     if (recoveredValue334 <= recoveredValue338) {
                        recoveredValue381 = (int)(recoveredValue332);
            recoveredValue382 = (int)(recoveredValue333);
                        break loopExitrecoveredValue331;
                     } else {
                        int recoveredValue340 = recoveredValue332 + (1);
                        com.spire.presentation.packages.sprkpe recoveredValue342 = (com.spire.presentation.packages.sprkpe)(this);
                        loopExitrecoveredValue341: {
                  looprecoveredValue343: while (true) {
                           int recoveredValue344 = ((com.spire.presentation.packages.sprkpe)(recoveredValue342)).spr_u203B_;
                           if (recoveredValue344 >= 1) {
                              
                              break loopExitrecoveredValue341;
                           } else {
                              int recoveredValue346 = 0;
                              int recoveredValue347 = (int)(recoveredValue346);
                              int recoveredValue357;
                              int recoveredValue358;
                              tryExitrecoveredValue348: {
                        try {
                                 java.io.InputStream recoveredValue349 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
                                 int recoveredValue350 = ((java.io.InputStream)(recoveredValue349)).read();
                                 char recoveredValue351 = (char)(recoveredValue350);
                                 char recoveredValue352 = recoveredValue351;
                                 recoveredValue347 = (int)(recoveredValue352);
                                 recoveredValue357 = (int)(recoveredValue352);
                        recoveredValue358 = (int)(recoveredValue352);
                                 break tryExitrecoveredValue348;
                              } catch (java.io.IOException recoveredValue354) {
                                 int recoveredValue355 = recoveredValue347;
                                 com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                                 recoveredValue357 = (int)(recoveredValue355);
                        recoveredValue358 = (int)(recoveredValue355);
                                 break tryExitrecoveredValue348;
                              }
                              }
                              int recoveredValue359 = recoveredValue358;
                              int recoveredValue360 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                              int recoveredValue361 = (recoveredValue360 << 8);
                              int recoveredValue362 = (recoveredValue359 & 255);
                              int recoveredValue363 = (recoveredValue361 | recoveredValue362);
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue363;
                              int recoveredValue364 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                              int recoveredValue365 = (recoveredValue364 + 8);
                              ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue365;
                              com.spire.presentation.packages.sprkpe recoveredValue366 = (com.spire.presentation.packages.sprkpe)(this);
                              recoveredValue342 = recoveredValue366;
                              continue looprecoveredValue343;
                           }
                        }
                        }
                        int recoveredValue367 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                        int recoveredValue368 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                        int recoveredValue369 = (recoveredValue368 - 1);
                        int recoveredValue370 = (recoveredValue367 >> recoveredValue369);
                        int recoveredValue371 = (recoveredValue370 & 1);
                        int recoveredValue372 = recoveredValue371;
                        int recoveredValue373 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                        int recoveredValue374 = (recoveredValue373 - 1);
                        ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue374;
                        int recoveredValue375 = (recoveredValue333 << 1);
                        int recoveredValue376 = (recoveredValue375 | recoveredValue372);
                        int recoveredValue377 = recoveredValue376;
                        int recoveredValue378 = (int)(recoveredValue340);
                        int recoveredValue379 = (int)(recoveredValue377);
                        int recoveredValue380 = (int)(recoveredValue376);
                        recoveredValue332 = recoveredValue378;
                        recoveredValue333 = recoveredValue379;
                        recoveredValue334 = recoveredValue380;
                        continue looprecoveredValue335;
                     }
                  }
                  }
                  int[][] recoveredValue383 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE34_;
                  int[] recoveredValue384 = recoveredValue383[recoveredValue325];
                  int[][] recoveredValue385 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2013_;
                  int[] recoveredValue386 = recoveredValue385[recoveredValue325];
                  int recoveredValue387 = recoveredValue386[recoveredValue381];
                  int recoveredValue388 = (recoveredValue382 - recoveredValue387);
                  int recoveredValue389 = recoveredValue384[recoveredValue388];
                  int recoveredValue390 = recoveredValue389;
                  int recoveredValue391 = (int)(recoveredValue390);
                  int recoveredValue392 = (int)(recoveredValue320);
                  int recoveredValue393 = (int)(recoveredValue322);
                  int recoveredValue394 = (int)(recoveredValue272);
                  int recoveredValue395 = (int)(recoveredValue325);
                  int recoveredValue396 = (int)(recoveredValue381);
                  int recoveredValue397 = (int)(recoveredValue389);
                  recoveredValue117 = recoveredValue391;
                  recoveredValue118 = recoveredValue392;
                  recoveredValue119 = recoveredValue393;
                  recoveredValue120 = recoveredValue394;
                  recoveredValue121 = recoveredValue395;
                  recoveredValue122 = recoveredValue396;
                  recoveredValue123 = recoveredValue397;
                  continue looprecoveredValue124;
               } else {
                  int recoveredValue398 = -1;
                  int recoveredValue399 = 1;
                  int recoveredValue400 = (int)(recoveredValue117);
                  int recoveredValue401 = (int)(recoveredValue118);
                  int recoveredValue402 = (int)(recoveredValue119);
                  int recoveredValue403 = (int)(recoveredValue398);
                  int recoveredValue404 = (int)(recoveredValue399);
                  looprecoveredValue405: while (true) {
                     int recoveredValue419;
                     joinrecoveredValue406: {
               if (recoveredValue400 != 0) {
                        int recoveredValue413;
                        joinrecoveredValue407: {
                  if (recoveredValue400 != 1) {
                           recoveredValue413 = (int)(recoveredValue403);
                           break joinrecoveredValue407;
                        } else {
                           int recoveredValue409 = (2 * recoveredValue404);
                           int recoveredValue410 = (recoveredValue403 + recoveredValue409);
                           int recoveredValue411 = recoveredValue410;
                           recoveredValue413 = (int)(recoveredValue411);
                           break joinrecoveredValue407;
                        }
                        }
                        recoveredValue419 = (int)(recoveredValue413);
                        break joinrecoveredValue406;
                     } else {
                        int recoveredValue415 = (1 * recoveredValue404);
                        int recoveredValue416 = (recoveredValue403 + recoveredValue415);
                        int recoveredValue417 = recoveredValue416;
                        recoveredValue419 = (int)(recoveredValue417);
                        break joinrecoveredValue406;
                     }
                     }
                     int recoveredValue420 = (recoveredValue404 * 2);
                     int recoveredValue421 = recoveredValue420;
                     int recoveredValue427;
                     int recoveredValue428;
                     joinrecoveredValue422: {
               if (recoveredValue402 != 0) {
                        recoveredValue427 = (int)(recoveredValue401);
               recoveredValue428 = (int)(recoveredValue402);
                        break joinrecoveredValue422;
                     } else {
                        int recoveredValue424 = 50;
                        int recoveredValue425 = recoveredValue401 + (1);
                        recoveredValue427 = (int)(recoveredValue425);
               recoveredValue428 = (int)(recoveredValue424);
                        break joinrecoveredValue422;
                     }
                     }
                     int recoveredValue429 = recoveredValue428 + (-1);
                     char[] recoveredValue430 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2328_;
                     char recoveredValue431 = recoveredValue430[recoveredValue427];
                     char recoveredValue432 = recoveredValue431;
                     int[] recoveredValue433 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u06E9_;
                     int recoveredValue434 = recoveredValue433[recoveredValue432];
                     int recoveredValue435 = recoveredValue434;
                     int recoveredValue436 = this.spr_u251D__u222B_((int)(recoveredValue434));
                     int recoveredValue437 = recoveredValue436;
                     int recoveredValue438 = (int)(recoveredValue435);
                     int recoveredValue439 = (int)(recoveredValue437);
                     int recoveredValue440 = (int)(recoveredValue436);
                     looprecoveredValue441: while (true) {
                        int[][] recoveredValue442 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224B_;
                        int[] recoveredValue443 = recoveredValue442[recoveredValue432];
                        int recoveredValue444 = recoveredValue443[recoveredValue438];
                        if (recoveredValue440 <= recoveredValue444) {
                           int[][] recoveredValue445 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE34_;
                           int[] recoveredValue446 = recoveredValue445[recoveredValue432];
                           int[][] recoveredValue447 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2013_;
                           int[] recoveredValue448 = recoveredValue447[recoveredValue432];
                           int recoveredValue449 = recoveredValue448[recoveredValue438];
                           int recoveredValue450 = (recoveredValue439 - recoveredValue449);
                           int recoveredValue451 = recoveredValue446[recoveredValue450];
                           int recoveredValue452 = recoveredValue451;
                           if (recoveredValue451 == 0) {
                              int recoveredValue453 = (int)(recoveredValue452);
                              int recoveredValue454 = (int)(recoveredValue427);
                              int recoveredValue455 = (int)(recoveredValue429);
                              int recoveredValue456 = (int)(recoveredValue419);
                              int recoveredValue457 = (int)(recoveredValue421);
                              recoveredValue400 = recoveredValue453;
                              recoveredValue401 = recoveredValue454;
                              recoveredValue402 = recoveredValue455;
                              recoveredValue403 = recoveredValue456;
                              recoveredValue404 = recoveredValue457;
                              continue looprecoveredValue405;
                           } else {
                              if (recoveredValue452 == 1) {
                                 int recoveredValue458 = (int)(recoveredValue452);
                                 int recoveredValue459 = (int)(recoveredValue427);
                                 int recoveredValue460 = (int)(recoveredValue429);
                                 int recoveredValue461 = (int)(recoveredValue419);
                                 int recoveredValue462 = (int)(recoveredValue421);
                                 recoveredValue400 = recoveredValue458;
                                 recoveredValue401 = recoveredValue459;
                                 recoveredValue402 = recoveredValue460;
                                 recoveredValue403 = recoveredValue461;
                                 recoveredValue404 = recoveredValue462;
                                 continue looprecoveredValue405;
                              } else {
                                 char[] recoveredValue463 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233A_;
                                 int recoveredValue464 = recoveredValue419 + (1);
                                 char recoveredValue465 = recoveredValue1[0];
                                 char recoveredValue466 = recoveredValue463[recoveredValue465];
                                 char recoveredValue467 = recoveredValue466;
                                 int[] recoveredValue468 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u00A7_;
                                 int recoveredValue469 = recoveredValue468[recoveredValue467];
                                 int recoveredValue470 = (recoveredValue469 + recoveredValue464);
                                 recoveredValue468[recoveredValue467] = recoveredValue470;
                                 int recoveredValue471 = (int)(recoveredValue464);
                                 int recoveredValue472 = (int)(recoveredValue464);
                                 looprecoveredValue473: while (true) {
                                    if (recoveredValue472 <= 0) {
                                       int recoveredValue474 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                       if (recoveredValue474 < recoveredValue4) {
                                          int recoveredValue475 = (int)(recoveredValue452);
                                          int recoveredValue476 = (int)(recoveredValue427);
                                          int recoveredValue477 = (int)(recoveredValue429);
                                          int recoveredValue478 = (int)(recoveredValue467);
                                          int recoveredValue479 = (int)(recoveredValue471);
                                          int recoveredValue480 = (int)(recoveredValue421);
                                          recoveredValue110 = recoveredValue475;
                                          recoveredValue111 = recoveredValue476;
                                          recoveredValue112 = recoveredValue477;
                                          recoveredValue113 = recoveredValue478;
                                          recoveredValue114 = recoveredValue479;
                                          recoveredValue115 = recoveredValue480;
                                          continue looprecoveredValue116;
                                       } else {
                                          com.spire.presentation.packages.sprkpe.spr_u2547__u222B_();
                                          int recoveredValue481 = (int)(recoveredValue452);
                                          int recoveredValue482 = (int)(recoveredValue427);
                                          int recoveredValue483 = (int)(recoveredValue429);
                                          int recoveredValue484 = (int)(recoveredValue467);
                                          int recoveredValue485 = (int)(recoveredValue471);
                                          int recoveredValue486 = (int)(recoveredValue421);
                                          int recoveredValue487 = (int)(recoveredValue452);
                                          recoveredValue117 = recoveredValue481;
                                          recoveredValue118 = recoveredValue482;
                                          recoveredValue119 = recoveredValue483;
                                          recoveredValue120 = recoveredValue484;
                                          recoveredValue121 = recoveredValue485;
                                          recoveredValue122 = recoveredValue486;
                                          recoveredValue123 = recoveredValue487;
                                          continue looprecoveredValue124;
                                       }
                                    } else {
                                       int recoveredValue488 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                       int recoveredValue489 = (recoveredValue488 + 1);
                                       ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_ = recoveredValue489;
                                       char[] recoveredValue490 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222B_;
                                       int recoveredValue491 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203C_;
                                       int recoveredValue492 = recoveredValue471 + (-1);
                                       recoveredValue490[recoveredValue491] = recoveredValue467;
                                       int recoveredValue493 = (int)(recoveredValue492);
                                       int recoveredValue494 = (int)(recoveredValue492);
                                       recoveredValue471 = recoveredValue493;
                                       recoveredValue472 = recoveredValue494;
                                       continue looprecoveredValue473;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue495 = recoveredValue438 + (1);
                           com.spire.presentation.packages.sprkpe recoveredValue496 = (com.spire.presentation.packages.sprkpe)(this);
                           looprecoveredValue497: while (true) {
                              int recoveredValue498 = ((com.spire.presentation.packages.sprkpe)(recoveredValue496)).spr_u203B_;
                              if (recoveredValue498 >= 1) {
                                 int recoveredValue499 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                                 int recoveredValue500 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                                 int recoveredValue501 = (recoveredValue500 - 1);
                                 int recoveredValue502 = (recoveredValue499 >> recoveredValue501);
                                 int recoveredValue503 = (recoveredValue502 & 1);
                                 int recoveredValue504 = recoveredValue503;
                                 int recoveredValue505 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                                 int recoveredValue506 = (recoveredValue505 - 1);
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue506;
                                 int recoveredValue507 = (recoveredValue439 << 1);
                                 int recoveredValue508 = (recoveredValue507 | recoveredValue504);
                                 int recoveredValue509 = recoveredValue508;
                                 int recoveredValue510 = (int)(recoveredValue495);
                                 int recoveredValue511 = (int)(recoveredValue509);
                                 int recoveredValue512 = (int)(recoveredValue508);
                                 recoveredValue438 = recoveredValue510;
                                 recoveredValue439 = recoveredValue511;
                                 recoveredValue440 = recoveredValue512;
                                 continue looprecoveredValue441;
                              } else {
                                 int recoveredValue513 = 0;
                                 int recoveredValue514 = (int)(recoveredValue513);
                                 int recoveredValue524;
                                 int recoveredValue525;
                                 tryExitrecoveredValue515: {
                           try {
                                    java.io.InputStream recoveredValue516 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2242_;
                                    int recoveredValue517 = ((java.io.InputStream)(recoveredValue516)).read();
                                    char recoveredValue518 = (char)(recoveredValue517);
                                    char recoveredValue519 = recoveredValue518;
                                    recoveredValue514 = (int)(recoveredValue519);
                                    recoveredValue524 = (int)(recoveredValue519);
                           recoveredValue525 = (int)(recoveredValue519);
                                    break tryExitrecoveredValue515;
                                 } catch (java.io.IOException recoveredValue521) {
                                    int recoveredValue522 = recoveredValue514;
                                    com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                                    recoveredValue524 = (int)(recoveredValue522);
                           recoveredValue525 = (int)(recoveredValue522);
                                    break tryExitrecoveredValue515;
                                 }
                                 }
                                 joinrecoveredValue526: {
                           if (recoveredValue525 != -1) {
                                    
                                    break joinrecoveredValue526;
                                 } else {
                                    com.spire.presentation.packages.sprkpe.spr_u2517__u222B_();
                                    
                                    break joinrecoveredValue526;
                                 }
                                 }
                                 int recoveredValue529 = recoveredValue524;
                                 int recoveredValue530 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_;
                                 int recoveredValue531 = (recoveredValue530 << 8);
                                 int recoveredValue532 = (recoveredValue529 & 255);
                                 int recoveredValue533 = (recoveredValue531 | recoveredValue532);
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u222C_ = recoveredValue533;
                                 int recoveredValue534 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_;
                                 int recoveredValue535 = (recoveredValue534 + 8);
                                 ((com.spire.presentation.packages.sprkpe)(this)).spr_u203B_ = recoveredValue535;
                                 com.spire.presentation.packages.sprkpe recoveredValue536 = (com.spire.presentation.packages.sprkpe)(this);
                                 recoveredValue496 = recoveredValue536;
                                 continue looprecoveredValue497;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u2505__u222B_(int arg0) {
      int recoveredValue0 = this.spr_u251D__u222B_((int)(arg0));
      return (int)(recoveredValue0);
   }

   private static void spr_u2547__u222B_() {
      com.spire.presentation.packages.sprkpe.spr_u25A4__u21C6_();
      return;
   }

   private void spr_u232D__u222B_() {
      char[][] recoveredValue0 = new char[6][258];
      char[][] recoveredValue1 = recoveredValue0;
      boolean[] recoveredValue2 = new boolean[16];
      boolean[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      int recoveredValue17;
      loopExitrecoveredValue5: {
looprecoveredValue8: while (true) {
         if (recoveredValue7 >= 16) {
            recoveredValue17 = (int)(recoveredValue6);
            break loopExitrecoveredValue5;
         } else {
            int recoveredValue10 = this.spr_u251D__u222B_((int)(1));
            joinrecoveredValue11: {
      if (recoveredValue10 != 1) {
               recoveredValue3[recoveredValue6] = ((0 & 1) != 0);
               
               break joinrecoveredValue11;
            } else {
               recoveredValue3[recoveredValue6] = ((1 & 1) != 0);
               
               break joinrecoveredValue11;
            }
            }
            int recoveredValue14 = recoveredValue6 + (1);
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue6 = recoveredValue15;
            recoveredValue7 = recoveredValue16;
            continue looprecoveredValue8;
         }
      }
      }
      int recoveredValue18 = 0;
      int recoveredValue20 = (int)(recoveredValue18);
      int recoveredValue21 = (int)(0);
      int recoveredValue28;
      loopExitrecoveredValue19: {
looprecoveredValue22: while (true) {
         if (recoveredValue21 >= 256) {
            recoveredValue28 = (int)(recoveredValue20);
            break loopExitrecoveredValue19;
         } else {
            boolean[] recoveredValue24 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2026_;
            int recoveredValue25 = recoveredValue20 + (1);
            recoveredValue24[recoveredValue20] = ((0 & 1) != 0);
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue20 = recoveredValue26;
            recoveredValue21 = recoveredValue27;
            continue looprecoveredValue22;
         }
      }
      }
      int recoveredValue29 = 0;
      int recoveredValue31 = (int)(recoveredValue29);
      int recoveredValue32 = (int)(0);
      int recoveredValue56;
      loopExitrecoveredValue30: {
looprecoveredValue33: while (true) {
         if (recoveredValue32 >= 16) {
            recoveredValue56 = (int)(recoveredValue31);
            break loopExitrecoveredValue30;
         } else {
            boolean recoveredValue35 = recoveredValue3[recoveredValue31];
            if ((recoveredValue35 ? 1 : 0) == 0) {
               int recoveredValue36 = recoveredValue31 + (1);
               int recoveredValue37 = (int)(recoveredValue36);
               int recoveredValue38 = (int)(recoveredValue36);
               recoveredValue31 = recoveredValue37;
               recoveredValue32 = recoveredValue38;
               continue looprecoveredValue33;
            } else {
               int recoveredValue39 = 0;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(0);
               looprecoveredValue42: while (true) {
                  if (recoveredValue41 >= 16) {
                     int recoveredValue43 = recoveredValue31 + (1);
                     int recoveredValue44 = (int)(recoveredValue43);
                     int recoveredValue45 = (int)(recoveredValue43);
                     recoveredValue31 = recoveredValue44;
                     recoveredValue32 = recoveredValue45;
                     continue looprecoveredValue33;
                  } else {
                     int recoveredValue46 = this.spr_u251D__u222B_((int)(1));
                     joinrecoveredValue47: {
               if (recoveredValue46 != 1) {
                        
                        break joinrecoveredValue47;
                     } else {
                        boolean[] recoveredValue49 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2026_;
                        int recoveredValue50 = (recoveredValue31 * 16);
                        int recoveredValue51 = (recoveredValue50 + recoveredValue40);
                        recoveredValue49[recoveredValue51] = ((1 & 1) != 0);
                        
                        break joinrecoveredValue47;
                     }
                     }
                     int recoveredValue53 = recoveredValue40 + (1);
                     int recoveredValue54 = (int)(recoveredValue53);
                     int recoveredValue55 = (int)(recoveredValue53);
                     recoveredValue40 = recoveredValue54;
                     recoveredValue41 = recoveredValue55;
                     continue looprecoveredValue42;
                  }
               }
            }
         }
      }
      }
      this.spr_u25A2__u21C6_();
      int recoveredValue57 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_;
      int recoveredValue58 = (recoveredValue57 + 2);
      int recoveredValue59 = recoveredValue58;
      int recoveredValue60 = this.spr_u251D__u222B_((int)(3));
      int recoveredValue61 = recoveredValue60;
      int recoveredValue62 = this.spr_u251D__u222B_((int)(15));
      int recoveredValue63 = recoveredValue62;
      int recoveredValue64 = 0;
      int recoveredValue66 = (int)(recoveredValue64);
      int recoveredValue67 = (int)(0);
      int recoveredValue83;
      loopExitrecoveredValue65: {
looprecoveredValue68: while (true) {
         if (recoveredValue67 >= recoveredValue63) {
            recoveredValue83 = (int)(recoveredValue66);
            break loopExitrecoveredValue65;
         } else {
            int recoveredValue70 = 0;
            int recoveredValue71 = (int)(recoveredValue70);
            com.spire.presentation.packages.sprkpe recoveredValue72 = (com.spire.presentation.packages.sprkpe)(this);
            looprecoveredValue73: while (true) {
               int recoveredValue74 = recoveredValue72.spr_u251D__u222B_((int)(1));
               if (recoveredValue74 != 1) {
                  char[] recoveredValue75 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2030_;
                  char recoveredValue76 = (char)(recoveredValue71);
                  int recoveredValue77 = recoveredValue66 + (1);
                  recoveredValue75[recoveredValue66] = recoveredValue76;
                  int recoveredValue78 = (int)(recoveredValue77);
                  int recoveredValue79 = (int)(recoveredValue77);
                  recoveredValue66 = recoveredValue78;
                  recoveredValue67 = recoveredValue79;
                  continue looprecoveredValue68;
               } else {
                  int recoveredValue80 = recoveredValue71 + (1);
                  int recoveredValue81 = (int)(recoveredValue80);
                  com.spire.presentation.packages.sprkpe recoveredValue82 = (com.spire.presentation.packages.sprkpe)(this);
                  recoveredValue71 = recoveredValue81;
                  recoveredValue72 = recoveredValue82;
                  continue looprecoveredValue73;
               }
            }
         }
      }
      }
      char[] recoveredValue84 = new char[6];
      char[] recoveredValue85 = recoveredValue84;
      int recoveredValue86 = 0;
      int recoveredValue88 = (int)(recoveredValue86);
      int recoveredValue89 = (int)(0);
      int recoveredValue97;
      loopExitrecoveredValue87: {
looprecoveredValue90: while (true) {
         if (recoveredValue89 >= recoveredValue61) {
            recoveredValue97 = (int)(recoveredValue88);
            break loopExitrecoveredValue87;
         } else {
            recoveredValue85[recoveredValue88] = (char)(recoveredValue88);
            int recoveredValue92 = (recoveredValue88 + 1);
            char recoveredValue93 = (char)(recoveredValue92);
            char recoveredValue94 = recoveredValue93;
            int recoveredValue95 = (int)(recoveredValue94);
            int recoveredValue96 = (int)(recoveredValue93);
            recoveredValue88 = recoveredValue95;
            recoveredValue89 = recoveredValue96;
            continue looprecoveredValue90;
         }
      }
      }
      int recoveredValue98 = 0;
      int recoveredValue100 = (int)(recoveredValue98);
      int recoveredValue101 = (int)(recoveredValue97);
      int recoveredValue102 = (int)(0);
      int recoveredValue125;
      int recoveredValue126;
      loopExitrecoveredValue99: {
looprecoveredValue103: while (true) {
         if (recoveredValue102 >= recoveredValue63) {
            recoveredValue125 = (int)(recoveredValue100);
recoveredValue126 = (int)(recoveredValue101);
            break loopExitrecoveredValue99;
         } else {
            char[] recoveredValue105 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2030_;
            char recoveredValue106 = recoveredValue105[recoveredValue100];
            char recoveredValue107 = recoveredValue106;
            char recoveredValue108 = recoveredValue85[recoveredValue106];
            char recoveredValue109 = recoveredValue108;
            int recoveredValue110 = (int)(recoveredValue107);
            int recoveredValue111 = (int)(recoveredValue107);
            looprecoveredValue112: while (true) {
               if (recoveredValue111 <= 0) {
                  recoveredValue85[0] = recoveredValue109;
                  char[] recoveredValue113 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2328_;
                  int recoveredValue114 = recoveredValue100 + (1);
                  recoveredValue113[recoveredValue100] = recoveredValue109;
                  int recoveredValue115 = (int)(recoveredValue114);
                  int recoveredValue116 = (int)(recoveredValue110);
                  int recoveredValue117 = (int)(recoveredValue114);
                  recoveredValue100 = recoveredValue115;
                  recoveredValue101 = recoveredValue116;
                  recoveredValue102 = recoveredValue117;
                  continue looprecoveredValue103;
               } else {
                  int recoveredValue118 = (recoveredValue110 - 1);
                  char recoveredValue119 = recoveredValue85[recoveredValue118];
                  recoveredValue85[recoveredValue110] = recoveredValue119;
                  int recoveredValue120 = (recoveredValue110 - 1);
                  char recoveredValue121 = (char)(recoveredValue120);
                  char recoveredValue122 = recoveredValue121;
                  int recoveredValue123 = (int)(recoveredValue122);
                  int recoveredValue124 = (int)(recoveredValue121);
                  recoveredValue110 = recoveredValue123;
                  recoveredValue111 = recoveredValue124;
                  continue looprecoveredValue112;
               }
            }
         }
      }
      }
      int recoveredValue127 = 0;
      int recoveredValue129 = (int)(recoveredValue125);
      int recoveredValue130 = (int)(recoveredValue127);
      int recoveredValue131 = (int)(0);
      int recoveredValue162;
      int recoveredValue163;
      loopExitrecoveredValue128: {
looprecoveredValue132: while (true) {
         if (recoveredValue131 >= recoveredValue61) {
            recoveredValue162 = (int)(recoveredValue129);
recoveredValue163 = (int)(recoveredValue130);
            break loopExitrecoveredValue128;
         } else {
            int recoveredValue134 = this.spr_u251D__u222B_((int)(5));
            int recoveredValue135 = recoveredValue134;
            int recoveredValue136 = 0;
            int recoveredValue137 = (int)(recoveredValue136);
            int recoveredValue138 = (int)(recoveredValue135);
            int recoveredValue139 = (int)(0);
            looprecoveredValue140: while (true) {
               if (recoveredValue139 >= recoveredValue59) {
                  int recoveredValue141 = recoveredValue130 + (1);
                  int recoveredValue142 = (int)(recoveredValue137);
                  int recoveredValue143 = (int)(recoveredValue141);
                  int recoveredValue144 = (int)(recoveredValue141);
                  recoveredValue129 = recoveredValue142;
                  recoveredValue130 = recoveredValue143;
                  recoveredValue131 = recoveredValue144;
                  continue looprecoveredValue132;
               } else {
                  int recoveredValue145 = (int)(recoveredValue138);
                  com.spire.presentation.packages.sprkpe recoveredValue146 = (com.spire.presentation.packages.sprkpe)(this);
                  looprecoveredValue147: while (true) {
                     int recoveredValue148 = recoveredValue146.spr_u251D__u222B_((int)(1));
                     if (recoveredValue148 != 1) {
                        char[] recoveredValue149 = recoveredValue1[recoveredValue130];
                        char recoveredValue150 = (char)(recoveredValue145);
                        int recoveredValue151 = recoveredValue137 + (1);
                        recoveredValue149[recoveredValue137] = recoveredValue150;
                        int recoveredValue152 = (int)(recoveredValue151);
                        int recoveredValue153 = (int)(recoveredValue145);
                        int recoveredValue154 = (int)(recoveredValue151);
                        recoveredValue137 = recoveredValue152;
                        recoveredValue138 = recoveredValue153;
                        recoveredValue139 = recoveredValue154;
                        continue looprecoveredValue140;
                     } else {
                        int recoveredValue155 = this.spr_u251D__u222B_((int)(1));
                        if (recoveredValue155 != 0) {
                           int recoveredValue156 = recoveredValue145 + (-1);
                           int recoveredValue157 = (int)(recoveredValue156);
                           com.spire.presentation.packages.sprkpe recoveredValue158 = (com.spire.presentation.packages.sprkpe)(this);
                           recoveredValue145 = recoveredValue157;
                           recoveredValue146 = recoveredValue158;
                           continue looprecoveredValue147;
                        } else {
                           int recoveredValue159 = recoveredValue145 + (1);
                           int recoveredValue160 = (int)(recoveredValue159);
                           com.spire.presentation.packages.sprkpe recoveredValue161 = (com.spire.presentation.packages.sprkpe)(this);
                           recoveredValue145 = recoveredValue160;
                           recoveredValue146 = recoveredValue161;
                           continue looprecoveredValue147;
                        }
                     }
                  }
               }
            }
         }
      }
      }
      int recoveredValue164 = 0;
      int recoveredValue166 = (int)(recoveredValue162);
      int recoveredValue167 = (int)(recoveredValue164);
      int recoveredValue168 = (int)(0);
      int recoveredValue219;
      int recoveredValue220;
      loopExitrecoveredValue165: {
looprecoveredValue169: while (true) {
         if (recoveredValue168 >= recoveredValue61) {
            recoveredValue219 = (int)(recoveredValue166);
recoveredValue220 = (int)(recoveredValue167);
            break loopExitrecoveredValue165;
         } else {
            int recoveredValue171 = 32;
            int recoveredValue172 = 0;
            int recoveredValue173 = 0;
            int recoveredValue175 = (int)(recoveredValue173);
            int recoveredValue176 = (int)(recoveredValue171);
            int recoveredValue177 = (int)(recoveredValue172);
            int recoveredValue178 = (int)(0);
            int recoveredValue204;
            int recoveredValue205;
            int recoveredValue206;
            loopExitrecoveredValue174: {
      looprecoveredValue179: while (true) {
               if (recoveredValue178 >= recoveredValue59) {
                  recoveredValue204 = (int)(recoveredValue175);
      recoveredValue205 = (int)(recoveredValue176);
      recoveredValue206 = (int)(recoveredValue177);
                  break loopExitrecoveredValue174;
               } else {
                  char[] recoveredValue181 = recoveredValue1[recoveredValue167];
                  char recoveredValue182 = recoveredValue181[recoveredValue175];
                  int recoveredValue189;
                  joinrecoveredValue183: {
            if (recoveredValue182 <= recoveredValue177) {
                     recoveredValue189 = (int)(recoveredValue177);
                     break joinrecoveredValue183;
                  } else {
                     char[] recoveredValue185 = recoveredValue1[recoveredValue167];
                     char recoveredValue186 = recoveredValue185[recoveredValue175];
                     char recoveredValue187 = recoveredValue186;
                     recoveredValue189 = (int)(recoveredValue187);
                     break joinrecoveredValue183;
                  }
                  }
                  char[] recoveredValue190 = recoveredValue1[recoveredValue167];
                  char recoveredValue191 = recoveredValue190[recoveredValue175];
                  int recoveredValue198;
                  joinrecoveredValue192: {
            if (recoveredValue191 >= recoveredValue176) {
                     recoveredValue198 = (int)(recoveredValue176);
                     break joinrecoveredValue192;
                  } else {
                     char[] recoveredValue194 = recoveredValue1[recoveredValue167];
                     char recoveredValue195 = recoveredValue194[recoveredValue175];
                     char recoveredValue196 = recoveredValue195;
                     recoveredValue198 = (int)(recoveredValue196);
                     break joinrecoveredValue192;
                  }
                  }
                  int recoveredValue199 = recoveredValue175 + (1);
                  int recoveredValue200 = (int)(recoveredValue199);
                  int recoveredValue201 = (int)(recoveredValue198);
                  int recoveredValue202 = (int)(recoveredValue189);
                  int recoveredValue203 = (int)(recoveredValue199);
                  recoveredValue175 = recoveredValue200;
                  recoveredValue176 = recoveredValue201;
                  recoveredValue177 = recoveredValue202;
                  recoveredValue178 = recoveredValue203;
                  continue looprecoveredValue179;
               }
            }
            }
            int[][] recoveredValue207 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u224B_;
            int[] recoveredValue208 = recoveredValue207[recoveredValue167];
            int[][] recoveredValue209 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2013_;
            int[] recoveredValue210 = recoveredValue209[recoveredValue167];
            int[][] recoveredValue211 = ((com.spire.presentation.packages.sprkpe)(this)).spr_uFE34_;
            int[] recoveredValue212 = recoveredValue211[recoveredValue167];
            char[] recoveredValue213 = recoveredValue1[recoveredValue167];
            this.spr_u2042__u222B_((int[])(recoveredValue208), (int[])(recoveredValue210), (int[])(recoveredValue212), (char[])(recoveredValue213), (int)(recoveredValue205), (int)(recoveredValue206), (int)(recoveredValue59));
            int[] recoveredValue214 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u06E9_;
            int recoveredValue215 = recoveredValue167 + (1);
            recoveredValue214[recoveredValue167] = recoveredValue205;
            int recoveredValue216 = (int)(recoveredValue204);
            int recoveredValue217 = (int)(recoveredValue215);
            int recoveredValue218 = (int)(recoveredValue215);
            recoveredValue166 = recoveredValue216;
            recoveredValue167 = recoveredValue217;
            recoveredValue168 = recoveredValue218;
            continue looprecoveredValue169;
         }
      }
      }
      return;
   }

   private void spr_u25A2__u21C6_() {
      ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_ = 0;
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 256) {
            return;
         } else {
            boolean[] recoveredValue4 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2026_;
            boolean recoveredValue5 = recoveredValue4[recoveredValue1];
            joinrecoveredValue6: {
      if ((recoveredValue5 ? 1 : 0) == 0) {
               
               break joinrecoveredValue6;
            } else {
               char[] recoveredValue8 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233A_;
               int recoveredValue9 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_;
               char recoveredValue10 = (char)(recoveredValue1);
               recoveredValue8[recoveredValue9] = recoveredValue10;
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u2020_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_;
               char recoveredValue13 = (char)(recoveredValue12);
               recoveredValue11[recoveredValue1] = recoveredValue13;
               int recoveredValue14 = ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_;
               int recoveredValue15 = (recoveredValue14 + 1);
               ((com.spire.presentation.packages.sprkpe)(this)).spr_u233B_ = recoveredValue15;
               
               break joinrecoveredValue6;
            }
            }
            int recoveredValue17 = recoveredValue1 + (1);
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = (int)(recoveredValue17);
            recoveredValue1 = recoveredValue18;
            recoveredValue2 = recoveredValue19;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2042__u222B_(int[] arg0, int[] arg1, int[] arg2, char[] arg3, int arg4, int arg5, int arg6) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg4;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg4);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > arg5) {
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(0);
            looprecoveredValue9: while (true) {
               if (recoveredValue8 >= 23) {
                  int recoveredValue10 = 0;
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(0);
                  looprecoveredValue13: while (true) {
                     if (recoveredValue12 >= arg6) {
                        int recoveredValue14 = 1;
                        int recoveredValue15 = (int)(recoveredValue14);
                        int recoveredValue16 = (int)(1);
                        looprecoveredValue17: while (true) {
                           if (recoveredValue16 >= 23) {
                              int recoveredValue18 = 0;
                              int recoveredValue19 = (int)(recoveredValue18);
                              int recoveredValue20 = (int)(0);
                              looprecoveredValue21: while (true) {
                                 if (recoveredValue20 >= 23) {
                                    int recoveredValue22 = 0;
                                    int recoveredValue23 = arg4;
                                    int recoveredValue24 = (int)(recoveredValue23);
                                    int recoveredValue25 = (int)(recoveredValue22);
                                    int recoveredValue26 = (int)(arg4);
                                    looprecoveredValue27: while (true) {
                                       if (recoveredValue26 > arg5) {
                                          int recoveredValue28 = (arg4 + 1);
                                          int recoveredValue29 = recoveredValue28;
                                          int recoveredValue30 = (int)(recoveredValue29);
                                          int recoveredValue31 = (int)(recoveredValue28);
                                          looprecoveredValue32: while (true) {
                                             if (recoveredValue31 > arg5) {
                                                return;
                                             } else {
                                                int recoveredValue33 = (recoveredValue30 - 1);
                                                int recoveredValue34 = arg0[recoveredValue33];
                                                int recoveredValue35 = (recoveredValue34 + 1);
                                                int recoveredValue36 = (recoveredValue35 << 1);
                                                int recoveredValue37 = arg1[recoveredValue30];
                                                int recoveredValue38 = (recoveredValue36 - recoveredValue37);
                                                int recoveredValue39 = recoveredValue30 + (1);
                                                arg1[recoveredValue30] = recoveredValue38;
                                                int recoveredValue40 = (int)(recoveredValue39);
                                                int recoveredValue41 = (int)(recoveredValue39);
                                                recoveredValue30 = recoveredValue40;
                                                recoveredValue31 = recoveredValue41;
                                                continue looprecoveredValue32;
                                             }
                                          }
                                       } else {
                                          int recoveredValue42 = (recoveredValue24 + 1);
                                          int recoveredValue43 = arg1[recoveredValue42];
                                          int recoveredValue44 = arg1[recoveredValue24];
                                          int recoveredValue45 = (recoveredValue43 - recoveredValue44);
                                          int recoveredValue46 = (recoveredValue25 + recoveredValue45);
                                          int recoveredValue47 = recoveredValue46;
                                          int recoveredValue48 = (recoveredValue47 - 1);
                                          arg0[recoveredValue24] = recoveredValue48;
                                          int recoveredValue49 = recoveredValue24 + (1);
                                          int recoveredValue50 = (recoveredValue47 << 1);
                                          int recoveredValue51 = recoveredValue50;
                                          int recoveredValue52 = (int)(recoveredValue49);
                                          int recoveredValue53 = (int)(recoveredValue51);
                                          int recoveredValue54 = (int)(recoveredValue49);
                                          recoveredValue24 = recoveredValue52;
                                          recoveredValue25 = recoveredValue53;
                                          recoveredValue26 = recoveredValue54;
                                          continue looprecoveredValue27;
                                       }
                                    }
                                 } else {
                                    int recoveredValue55 = recoveredValue19 + (1);
                                    arg0[recoveredValue19] = 0;
                                    int recoveredValue56 = (int)(recoveredValue55);
                                    int recoveredValue57 = (int)(recoveredValue55);
                                    recoveredValue19 = recoveredValue56;
                                    recoveredValue20 = recoveredValue57;
                                    continue looprecoveredValue21;
                                 }
                              }
                           } else {
                              int recoveredValue58 = arg1[recoveredValue15];
                              int recoveredValue59 = (recoveredValue15 - 1);
                              int recoveredValue60 = arg1[recoveredValue59];
                              int recoveredValue61 = (recoveredValue58 + recoveredValue60);
                              int recoveredValue62 = recoveredValue15 + (1);
                              arg1[recoveredValue15] = recoveredValue61;
                              int recoveredValue63 = (int)(recoveredValue62);
                              int recoveredValue64 = (int)(recoveredValue62);
                              recoveredValue15 = recoveredValue63;
                              recoveredValue16 = recoveredValue64;
                              continue looprecoveredValue17;
                           }
                        }
                     } else {
                        char recoveredValue65 = arg3[recoveredValue11];
                        int recoveredValue66 = (recoveredValue65 + 1);
                        int recoveredValue67 = arg1[recoveredValue66];
                        int recoveredValue68 = (recoveredValue67 + 1);
                        int recoveredValue69 = recoveredValue11 + (1);
                        arg1[recoveredValue66] = recoveredValue68;
                        int recoveredValue70 = (int)(recoveredValue69);
                        int recoveredValue71 = (int)(recoveredValue69);
                        recoveredValue11 = recoveredValue70;
                        recoveredValue12 = recoveredValue71;
                        continue looprecoveredValue13;
                     }
                  }
               } else {
                  int recoveredValue72 = recoveredValue7 + (1);
                  arg1[recoveredValue7] = 0;
                  int recoveredValue73 = (int)(recoveredValue72);
                  int recoveredValue74 = (int)(recoveredValue72);
                  recoveredValue7 = recoveredValue73;
                  recoveredValue8 = recoveredValue74;
                  continue looprecoveredValue9;
               }
            }
         } else {
            int recoveredValue75 = 0;
            int recoveredValue76 = (int)(recoveredValue2);
            int recoveredValue77 = (int)(recoveredValue75);
            int recoveredValue78 = (int)(0);
            looprecoveredValue79: while (true) {
               if (recoveredValue78 >= arg6) {
                  int recoveredValue80 = recoveredValue3 + (1);
                  int recoveredValue81 = (int)(recoveredValue76);
                  int recoveredValue82 = (int)(recoveredValue80);
                  int recoveredValue83 = (int)(recoveredValue80);
                  recoveredValue2 = recoveredValue81;
                  recoveredValue3 = recoveredValue82;
                  recoveredValue4 = recoveredValue83;
                  continue looprecoveredValue5;
               } else {
                  char recoveredValue84 = arg3[recoveredValue77];
                  int recoveredValue89;
                  joinrecoveredValue85: {
            if (recoveredValue84 != recoveredValue3) {
                     recoveredValue89 = (int)(recoveredValue76);
                     break joinrecoveredValue85;
                  } else {
                     int recoveredValue87 = recoveredValue76 + (1);
                     arg2[recoveredValue76] = recoveredValue77;
                     recoveredValue89 = (int)(recoveredValue87);
                     break joinrecoveredValue85;
                  }
                  }
                  int recoveredValue90 = recoveredValue77 + (1);
                  int recoveredValue91 = (int)(recoveredValue89);
                  int recoveredValue92 = (int)(recoveredValue90);
                  int recoveredValue93 = (int)(recoveredValue90);
                  recoveredValue76 = recoveredValue91;
                  recoveredValue77 = recoveredValue92;
                  recoveredValue78 = recoveredValue93;
                  continue looprecoveredValue79;
               }
            }
         }
      }
   }
}
