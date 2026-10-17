package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class spryan extends InputStream implements sprph {
   private final sprxxm spr_u2328_ = new sprxxm();
   private static final int spr_u232E_ = 4;
   private int spr_u222B_;
   private int[] spr_u21C6_;
   public int spr_u06E9_;
   public int spr_u233A_;
   private int[][] spr_u222C_;
   public int spr_u2326_;
   private int spr_u2243_;
   private int spr_u2327_;
   private int[] spr_u232B_;
   private int spr_u2339_;
   public int spr_u21A0_;
   private byte[] spr_u233B_;
   private int spr_u224C_;
   public int spr_u232D_;
   public int spr_u222E_;
   public int spr_u232C_;
   private static final int spr_u224B_ = 1;
   private int[][] spr_uFE34_;
   private InputStream spr_u2042_;
   private byte[] spr_u2030_;
   private int spr_uFE3C_;
   private boolean spr_u2023_;
   private static final int spr_u2013_ = 3;
   public int spr_uFEFF__u2014_;
   public int spr_u00AC_;
   private int spr_uFE3B_;
   private int spr_u203B_;
   private int spr_u00A7_;
   private static final int spr_u2046_ = 2;
   private int spr_u2122_;
   public int spr_u2021_;
   private int spr_u2022_;
   private int[] spr_u203C_;
   private int[][] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int read() throws IOException {
      if (this.spr_u2023_) {
         return -1;
      }

      int i = this.spr_u2339_;
      switch (this.spr_u2122_) {
         case 1:

            this.spr_u251C__u222B_/* $VF was: spr├∫ */();
            return i;
         case 2:
            this.spr_u2531__u222B_/* $VF was: spr┱∫ */();
            return i;
         case 3:
            this.spr_u203B__u222B_/* $VF was: spr※∫ */();
            return i;
         case 4:
            this.spr_u2018__u222B_/* $VF was: spr‘∫ */();
            return i;
         default:
            throw new IllegalStateException();
      }
   }

   public spryan(InputStream inputstream) throws IOException {
      byte[] abyte2 = new byte[256];
      boolean flag5 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[18002];
      boolean flag2 = true;
      this.spr_u2030_ = abyte1;
      int[] aint = new int[256];
      boolean flag = true;
      this.spr_u203C_ = aint;
      this.spr_uFE34_ = new int[6][21];
      this.spr_u222C_ = new int[6][21];
      this.spr_u201D_ = new int[6][258];
      int[] aint1 = new int[6];
      boolean flag6 = true;
      this.spr_u21C6_ = aint1;
      this.spr_u2023_ = false;
      this.spr_u2339_ = -1;
      this.spr_u2122_ = 0;
      this.spr_u06E9_ = 0;
      this.spr_u00AC_ = 0;
      this.spr_u233B_ = null;
      this.spr_u232B_ = null;
      this.spr_u2042_ = inputstream;
      this.spr_u2243_ = 0;
      this.spr_u00A7_ = 0;
      int i = this.spr_u2042_.read();
      int j = this.spr_u2042_.read();
      int k = this.spr_u2042_.read();
      int l;
      if ((l = this.spr_u2042_.read()) < 0) {
         throw new EOFException();
      }

      boolean flag3;
      int j1;
      if (i != 66) {
         flag3 = true;
         j1 = j;
      } else {
         flag3 = false;
         j1 = j;
      }

      if (flag3 | j1 != 90 | k != 104 | l < 49 | l > 57) {
         throw new IOException(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */(":A\u0005N\u001fF\u0017\u000f\u0000[\u0001J\u0012BSG\u0016N\u0017J\u0001"));
      }

      this.spr_uFE3B_ = l - 48;
      int i1;
      byte[] abyte = new byte[i1 = 100000 * this.spr_uFE3B_];
      boolean flag4 = true;
      this.spr_u233B_ = abyte;
      aint = new int[i1];
      boolean flag1 = true;
      this.spr_u232B_ = aint;
      this.spr_u203B_ = 0;
      this.spr_u2515__u2502_/* $VF was: spr┕│ */();
   }

   private void spr_u2018__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u21A0_;
      int recoveredValue1 = this.spr_u232C_;
      if (recoveredValue0 >= recoveredValue1) {
         int recoveredValue2 = this.spr_u233A_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u233A_ = recoveredValue3;
         this.spr_u2326_ = 0;
         this.spr_u2109__u222B_();
         return;
      } else {
         int recoveredValue4 = this.spr_u232D_;
         this.spr_u2339_ = recoveredValue4;
         com.spire.presentation.packages.sprxxm recoveredValue5 = this.spr_u2328_;
         int recoveredValue6 = this.spr_u232D_;
         ((com.spire.presentation.packages.sprxxm)(recoveredValue5)).spr_u2586__u2476_((int)(recoveredValue6));
         int recoveredValue7 = this.spr_u21A0_;
         int recoveredValue8 = (recoveredValue7 + 1);
         this.spr_u21A0_ = recoveredValue8;
         return;
      }
   }

   private void spr_u2531__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u21A0_;
      int recoveredValue1 = this.spr_u232C_;
      if (recoveredValue0 >= recoveredValue1) {
         int recoveredValue2 = this.spr_u233A_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u233A_ = recoveredValue3;
         this.spr_u2326_ = 0;
         this.spr_u25A2__u222B_();
         return;
      } else {
         int recoveredValue4 = this.spr_u232D_;
         this.spr_u2339_ = recoveredValue4;
         com.spire.presentation.packages.sprxxm recoveredValue5 = this.spr_u2328_;
         int recoveredValue6 = this.spr_u232D_;
         ((com.spire.presentation.packages.sprxxm)(recoveredValue5)).spr_u2586__u2476_((int)(recoveredValue6));
         int recoveredValue7 = this.spr_u21A0_;
         int recoveredValue8 = (recoveredValue7 + 1);
         this.spr_u21A0_ = recoveredValue8;
         return;
      }
   }

   private void spr_u203B__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u232D_;
      int recoveredValue1 = this.spr_uFEFF__u2014_;
      if (recoveredValue0 == recoveredValue1) {
         int recoveredValue2 = this.spr_u2326_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u2326_ = recoveredValue3;
         if (recoveredValue3 >= 4) {
            byte[] recoveredValue4 = this.spr_u233B_;
            int recoveredValue5 = this.spr_u222E_;
            byte recoveredValue6 = recoveredValue4[recoveredValue5];
            int recoveredValue7 = (recoveredValue6 & 255);
            this.spr_u232C_ = recoveredValue7;
            int[] recoveredValue8 = this.spr_u232B_;
            int recoveredValue9 = this.spr_u222E_;
            int recoveredValue10 = recoveredValue8[recoveredValue9];
            this.spr_u222E_ = recoveredValue10;
            this.spr_u2122_ = 4;
            this.spr_u21A0_ = 0;
            this.spr_u2018__u222B_();
            return;
         } else {
            this.spr_u2109__u222B_();
            return;
         }
      } else {
         this.spr_u2326_ = 1;
         this.spr_u2109__u222B_();
         return;
      }
   }

   private void spr_u2109__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u233A_;
      int recoveredValue1 = this.spr_u222B_;
      if (recoveredValue0 > recoveredValue1) {
         this.spr_u2120__u222B_();
         this.spr_u2515__u2502_();
         return;
      } else {
         int recoveredValue2 = this.spr_u232D_;
         this.spr_uFEFF__u2014_ = recoveredValue2;
         byte[] recoveredValue3 = this.spr_u233B_;
         int recoveredValue4 = this.spr_u222E_;
         byte recoveredValue5 = recoveredValue3[recoveredValue4];
         int recoveredValue6 = (recoveredValue5 & 255);
         this.spr_u232D_ = recoveredValue6;
         int[] recoveredValue7 = this.spr_u232B_;
         int recoveredValue8 = this.spr_u222E_;
         int recoveredValue9 = recoveredValue7[recoveredValue8];
         this.spr_u222E_ = recoveredValue9;
         int recoveredValue10 = this.spr_u233A_;
         int recoveredValue11 = (recoveredValue10 + 1);
         this.spr_u233A_ = recoveredValue11;
         int recoveredValue12 = this.spr_u232D_;
         this.spr_u2339_ = recoveredValue12;
         this.spr_u2122_ = 3;
         com.spire.presentation.packages.sprxxm recoveredValue13 = this.spr_u2328_;
         int recoveredValue14 = this.spr_u232D_;
         ((com.spire.presentation.packages.sprxxm)(recoveredValue13)).spr_u2586__u2476_((int)(recoveredValue14));
         return;
      }
   }

   private void spr_u2120__u222B_() throws java.io.IOException {
      com.spire.presentation.packages.sprxxm recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxxm)(recoveredValue0)).spr_u25A9__u2501_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u2022_;
      if (!(recoveredValue3 == recoveredValue2)) {
         java.io.IOException recoveredValue7 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("!F\fI\b\n x \n\u0006X\u0011E\u0011"))))));
         throw recoveredValue7;
      }
      int recoveredValue8 = ((com.spire.presentation.packages.spryan)(this)).spr_u203B_;
      int recoveredValue9 = com.spire.presentation.packages.spruaf.spr_u00AE__u2021_((int)(recoveredValue8), (int)(1));
      int recoveredValue10 = (recoveredValue9 ^ recoveredValue2);
      ((com.spire.presentation.packages.spryan)(this)).spr_u203B_ = recoveredValue10;
      return;
   }

   private void spr_u251C__u222B_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
      int recoveredValue1 = ((com.spire.presentation.packages.spryan)(this)).spr_uFEFF__u2014_;
      if (recoveredValue0 == recoveredValue1) {
         int recoveredValue2 = ((com.spire.presentation.packages.spryan)(this)).spr_u2326_;
         int recoveredValue3 = (recoveredValue2 + 1);
         ((com.spire.presentation.packages.spryan)(this)).spr_u2326_ = recoveredValue3;
         if (recoveredValue3 >= 4) {
            byte[] recoveredValue4 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
            int recoveredValue5 = ((com.spire.presentation.packages.spryan)(this)).spr_u222E_;
            byte recoveredValue6 = recoveredValue4[recoveredValue5];
            int recoveredValue7 = (recoveredValue6 & 255);
            ((com.spire.presentation.packages.spryan)(this)).spr_u232C_ = recoveredValue7;
            int[] recoveredValue8 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
            int recoveredValue9 = ((com.spire.presentation.packages.spryan)(this)).spr_u222E_;
            int recoveredValue10 = recoveredValue8[recoveredValue9];
            ((com.spire.presentation.packages.spryan)(this)).spr_u222E_ = recoveredValue10;
            int recoveredValue11 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
            if (recoveredValue11 != 0) {
               int recoveredValue12 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
               int recoveredValue13 = (recoveredValue12 - 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue13;
               int recoveredValue14 = ((com.spire.presentation.packages.spryan)(this)).spr_u232C_;
               int recoveredValue15 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
               if (recoveredValue15 != 1) {
                  int recoveredValue16 = (recoveredValue14 ^ 0);
                  ((com.spire.presentation.packages.spryan)(this)).spr_u232C_ = recoveredValue16;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u21A0_ = 0;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 2;
                  this.spr_u2531__u222B_();
                  return;
               } else {
                  int recoveredValue17 = (recoveredValue14 ^ 1);
                  ((com.spire.presentation.packages.spryan)(this)).spr_u232C_ = recoveredValue17;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u21A0_ = 0;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 2;
                  this.spr_u2531__u222B_();
                  return;
               }
            } else {
               short[] recoveredValue18 = com.spire.presentation.packages.sprsrg.spr_uFE3B_;
               int recoveredValue19 = ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_;
               int recoveredValue20 = (recoveredValue19 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = recoveredValue20;
               short recoveredValue21 = recoveredValue18[recoveredValue19];
               ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue21;
               int recoveredValue22 = ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_;
               int recoveredValue23 = (recoveredValue22 & 511);
               ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = recoveredValue23;
               int recoveredValue24 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
               int recoveredValue25 = (recoveredValue24 - 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue25;
               int recoveredValue26 = ((com.spire.presentation.packages.spryan)(this)).spr_u232C_;
               int recoveredValue27 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
               if (recoveredValue27 != 1) {
                  int recoveredValue28 = (recoveredValue26 ^ 0);
                  ((com.spire.presentation.packages.spryan)(this)).spr_u232C_ = recoveredValue28;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u21A0_ = 0;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 2;
                  this.spr_u2531__u222B_();
                  return;
               } else {
                  int recoveredValue29 = (recoveredValue26 ^ 1);
                  ((com.spire.presentation.packages.spryan)(this)).spr_u232C_ = recoveredValue29;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u21A0_ = 0;
                  ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 2;
                  this.spr_u2531__u222B_();
                  return;
               }
            }
         } else {
            this.spr_u25A2__u222B_();
            return;
         }
      } else {
         ((com.spire.presentation.packages.spryan)(this)).spr_u2326_ = 1;
         this.spr_u25A2__u222B_();
         return;
      }
   }

   private void spr_u25A2__u222B_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u233A_;
      int recoveredValue1 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
      if (recoveredValue0 > recoveredValue1) {
         this.spr_u2120__u222B_();
         this.spr_u2515__u2502_();
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
         ((com.spire.presentation.packages.spryan)(this)).spr_uFEFF__u2014_ = recoveredValue2;
         byte[] recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
         int recoveredValue4 = ((com.spire.presentation.packages.spryan)(this)).spr_u222E_;
         byte recoveredValue5 = recoveredValue3[recoveredValue4];
         int recoveredValue6 = (recoveredValue5 & 255);
         ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = recoveredValue6;
         int[] recoveredValue7 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
         int recoveredValue8 = ((com.spire.presentation.packages.spryan)(this)).spr_u222E_;
         int recoveredValue9 = recoveredValue7[recoveredValue8];
         ((com.spire.presentation.packages.spryan)(this)).spr_u222E_ = recoveredValue9;
         int recoveredValue10 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
         if (recoveredValue10 != 0) {
            int recoveredValue11 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
            int recoveredValue12 = (recoveredValue11 - 1);
            ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue12;
            int recoveredValue13 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
            int recoveredValue14 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
            if (recoveredValue14 != 1) {
               int recoveredValue15 = (recoveredValue13 ^ 0);
               ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = recoveredValue15;
               int recoveredValue16 = ((com.spire.presentation.packages.spryan)(this)).spr_u233A_;
               int recoveredValue17 = (recoveredValue16 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = recoveredValue17;
               int recoveredValue18 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2339_ = recoveredValue18;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 1;
               com.spire.presentation.packages.sprxxm recoveredValue19 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
               int recoveredValue20 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.sprxxm)(recoveredValue19)).spr_u2586__u2476_((int)(recoveredValue20));
               return;
            } else {
               int recoveredValue21 = (recoveredValue13 ^ 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = recoveredValue21;
               int recoveredValue22 = ((com.spire.presentation.packages.spryan)(this)).spr_u233A_;
               int recoveredValue23 = (recoveredValue22 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = recoveredValue23;
               int recoveredValue24 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2339_ = recoveredValue24;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 1;
               com.spire.presentation.packages.sprxxm recoveredValue25 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
               int recoveredValue26 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.sprxxm)(recoveredValue25)).spr_u2586__u2476_((int)(recoveredValue26));
               return;
            }
         } else {
            short[] recoveredValue27 = com.spire.presentation.packages.sprsrg.spr_uFE3B_;
            int recoveredValue28 = ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_;
            int recoveredValue29 = (recoveredValue28 + 1);
            ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = recoveredValue29;
            short recoveredValue30 = recoveredValue27[recoveredValue28];
            ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue30;
            int recoveredValue31 = ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_;
            int recoveredValue32 = (recoveredValue31 & 511);
            ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = recoveredValue32;
            int recoveredValue33 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
            int recoveredValue34 = (recoveredValue33 - 1);
            ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = recoveredValue34;
            int recoveredValue35 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
            int recoveredValue36 = ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_;
            if (recoveredValue36 != 1) {
               int recoveredValue37 = (recoveredValue35 ^ 0);
               ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = recoveredValue37;
               int recoveredValue38 = ((com.spire.presentation.packages.spryan)(this)).spr_u233A_;
               int recoveredValue39 = (recoveredValue38 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = recoveredValue39;
               int recoveredValue40 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2339_ = recoveredValue40;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 1;
               com.spire.presentation.packages.sprxxm recoveredValue41 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
               int recoveredValue42 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.sprxxm)(recoveredValue41)).spr_u2586__u2476_((int)(recoveredValue42));
               return;
            } else {
               int recoveredValue43 = (recoveredValue35 ^ 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = recoveredValue43;
               int recoveredValue44 = ((com.spire.presentation.packages.spryan)(this)).spr_u233A_;
               int recoveredValue45 = (recoveredValue44 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = recoveredValue45;
               int recoveredValue46 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2339_ = recoveredValue46;
               ((com.spire.presentation.packages.spryan)(this)).spr_u2122_ = 1;
               com.spire.presentation.packages.sprxxm recoveredValue47 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
               int recoveredValue48 = ((com.spire.presentation.packages.spryan)(this)).spr_u232D_;
               ((com.spire.presentation.packages.sprxxm)(recoveredValue47)).spr_u2586__u2476_((int)(recoveredValue48));
               return;
            }
         }
      }
   }

   private void spr_u2515__u2502_() throws java.io.IOException {
      long recoveredValue0 = this.spr_u215A__u2502_();
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 > 54156738319193L ? 1 : recoveredValue0 == 54156738319193L ? 0 : -1);
      if (!(recoveredValue2 == 0)) {
         int recoveredValue3 = (recoveredValue1 > 25779555029136L ? 1 : recoveredValue1 == 25779555029136L ? 0 : -1);
         if (!(recoveredValue3 == 0)) {
            java.io.IOException recoveredValue7 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfica.spr_u2156__u201C_((java.lang.String)(("m\u001f@\u0010DSG\u0016N\u0017J\u0001\u000f\u0016]\u0001@\u0001"))))));
            throw recoveredValue7;
         }
         int recoveredValue8 = this.spr_u2102__u21C6_();
         ((com.spire.presentation.packages.spryan)(this)).spr_uFE3C_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE3C_;
         int recoveredValue10 = ((com.spire.presentation.packages.spryan)(this)).spr_u203B_;
         if (!(recoveredValue9 == recoveredValue10)) {
            java.io.IOException recoveredValue14 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("y\u0017X\u0006K\u000e\n x \n\u0006X\u0011E\u0011"))))));
            throw recoveredValue14;
         }
         this.spr_u232B__u222B_();
         ((com.spire.presentation.packages.spryan)(this)).spr_u2023_ = ((1 & 1) != 0);
         return;
      }
      int recoveredValue15 = this.spr_u2102__u21C6_();
      ((com.spire.presentation.packages.spryan)(this)).spr_u2022_ = recoveredValue15;
      int recoveredValue16 = this.spr_u3004__u2501_();
      if (recoveredValue16 != 1) {
         int recoveredValue17 = 0;
         this.spr_u322F__u20E0__u222B_();
         com.spire.presentation.packages.sprxxm recoveredValue18 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
         ((com.spire.presentation.packages.sprxxm)(recoveredValue18)).spr_u2021__u2502_();
         int[] recoveredValue19 = new int[257];
         int[] recoveredValue20 = recoveredValue19;
         recoveredValue19[0] = 0;
         int recoveredValue21 = 0;
         ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = 0;
         int recoveredValue22 = (int)(recoveredValue21);
         com.spire.presentation.packages.spryan recoveredValue23 = (com.spire.presentation.packages.spryan)(this);
         looprecoveredValue24: while (true) {
            int recoveredValue25 = ((com.spire.presentation.packages.spryan)(recoveredValue23)).spr_u2021_;
            if (recoveredValue25 >= 256) {
               int recoveredValue26 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
               int recoveredValue27 = (recoveredValue26 + 1);
               if (!(recoveredValue22 == recoveredValue27)) {
                  java.lang.IllegalStateException recoveredValue29 = new java.lang.IllegalStateException();
                  throw recoveredValue29;
               }
               ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = 0;
               int recoveredValue30 = (int)(recoveredValue22);
               com.spire.presentation.packages.spryan recoveredValue31 = (com.spire.presentation.packages.spryan)(this);
               looprecoveredValue32: while (true) {
                  int recoveredValue33 = ((com.spire.presentation.packages.spryan)(recoveredValue31)).spr_u2021_;
                  int recoveredValue34 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                  if (recoveredValue33 > recoveredValue34) {
                     int[] recoveredValue35 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
                     int recoveredValue36 = ((com.spire.presentation.packages.spryan)(this)).spr_u224C_;
                     int recoveredValue37 = recoveredValue35[recoveredValue36];
                     ((com.spire.presentation.packages.spryan)(this)).spr_u222E_ = recoveredValue37;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u2326_ = 0;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = 0;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = 256;
                     if (!(recoveredValue17 == 0)) {
                        ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = 0;
                        ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = 0;
                        this.spr_u25A2__u222B_();
                        return;
                     }
                     this.spr_u2109__u222B_();
                     return;
                  } else {
                     byte[] recoveredValue38 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
                     int recoveredValue39 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     byte recoveredValue40 = recoveredValue38[recoveredValue39];
                     int recoveredValue41 = (recoveredValue40 & 255);
                     int recoveredValue42 = recoveredValue41;
                     int[] recoveredValue43 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
                     int recoveredValue44 = recoveredValue20[recoveredValue42];
                     int recoveredValue45 = (recoveredValue44 + 1);
                     recoveredValue20[recoveredValue42] = recoveredValue45;
                     int recoveredValue46 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     recoveredValue43[recoveredValue44] = recoveredValue46;
                     int recoveredValue47 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     int recoveredValue48 = (recoveredValue47 + 1);
                     ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = recoveredValue48;
                     int recoveredValue49 = (int)(recoveredValue42);
                     com.spire.presentation.packages.spryan recoveredValue50 = (com.spire.presentation.packages.spryan)(this);
                     recoveredValue30 = recoveredValue49;
                     recoveredValue31 = recoveredValue50;
                     continue looprecoveredValue32;
                  }
               }
            } else {
               int[] recoveredValue51 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
               int recoveredValue52 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue53 = recoveredValue51[recoveredValue52];
               int recoveredValue54 = (recoveredValue22 + recoveredValue53);
               int recoveredValue55 = recoveredValue54;
               int recoveredValue56 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue57 = (recoveredValue56 + 1);
               recoveredValue20[recoveredValue57] = recoveredValue55;
               int recoveredValue58 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue59 = (recoveredValue58 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = recoveredValue59;
               int recoveredValue60 = (int)(recoveredValue55);
               com.spire.presentation.packages.spryan recoveredValue61 = (com.spire.presentation.packages.spryan)(this);
               recoveredValue22 = recoveredValue60;
               recoveredValue23 = recoveredValue61;
               continue looprecoveredValue24;
            }
         }
      } else {
         int recoveredValue62 = 1;
         this.spr_u322F__u20E0__u222B_();
         com.spire.presentation.packages.sprxxm recoveredValue63 = ((com.spire.presentation.packages.spryan)(this)).spr_u2328_;
         ((com.spire.presentation.packages.sprxxm)(recoveredValue63)).spr_u2021__u2502_();
         int[] recoveredValue64 = new int[257];
         int[] recoveredValue65 = recoveredValue64;
         recoveredValue64[0] = 0;
         int recoveredValue66 = 0;
         ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = 0;
         int recoveredValue67 = (int)(recoveredValue66);
         com.spire.presentation.packages.spryan recoveredValue68 = (com.spire.presentation.packages.spryan)(this);
         looprecoveredValue69: while (true) {
            int recoveredValue70 = ((com.spire.presentation.packages.spryan)(recoveredValue68)).spr_u2021_;
            if (recoveredValue70 >= 256) {
               int recoveredValue71 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
               int recoveredValue72 = (recoveredValue71 + 1);
               if (!(recoveredValue67 == recoveredValue72)) {
                  java.lang.IllegalStateException recoveredValue74 = new java.lang.IllegalStateException();
                  throw recoveredValue74;
               }
               ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = 0;
               int recoveredValue75 = (int)(recoveredValue67);
               com.spire.presentation.packages.spryan recoveredValue76 = (com.spire.presentation.packages.spryan)(this);
               looprecoveredValue77: while (true) {
                  int recoveredValue78 = ((com.spire.presentation.packages.spryan)(recoveredValue76)).spr_u2021_;
                  int recoveredValue79 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                  if (recoveredValue78 > recoveredValue79) {
                     int[] recoveredValue80 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
                     int recoveredValue81 = ((com.spire.presentation.packages.spryan)(this)).spr_u224C_;
                     int recoveredValue82 = recoveredValue80[recoveredValue81];
                     ((com.spire.presentation.packages.spryan)(this)).spr_u222E_ = recoveredValue82;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u2326_ = 0;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u233A_ = 0;
                     ((com.spire.presentation.packages.spryan)(this)).spr_u232D_ = 256;
                     if (!(recoveredValue62 == 0)) {
                        ((com.spire.presentation.packages.spryan)(this)).spr_u06E9_ = 0;
                        ((com.spire.presentation.packages.spryan)(this)).spr_u00AC_ = 0;
                        this.spr_u25A2__u222B_();
                        return;
                     }
                     this.spr_u2109__u222B_();
                     return;
                  } else {
                     byte[] recoveredValue83 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
                     int recoveredValue84 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     byte recoveredValue85 = recoveredValue83[recoveredValue84];
                     int recoveredValue86 = (recoveredValue85 & 255);
                     int recoveredValue87 = recoveredValue86;
                     int[] recoveredValue88 = ((com.spire.presentation.packages.spryan)(this)).spr_u232B_;
                     int recoveredValue89 = recoveredValue65[recoveredValue87];
                     int recoveredValue90 = (recoveredValue89 + 1);
                     recoveredValue65[recoveredValue87] = recoveredValue90;
                     int recoveredValue91 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     recoveredValue88[recoveredValue89] = recoveredValue91;
                     int recoveredValue92 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
                     int recoveredValue93 = (recoveredValue92 + 1);
                     ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = recoveredValue93;
                     int recoveredValue94 = (int)(recoveredValue87);
                     com.spire.presentation.packages.spryan recoveredValue95 = (com.spire.presentation.packages.spryan)(this);
                     recoveredValue75 = recoveredValue94;
                     recoveredValue76 = recoveredValue95;
                     continue looprecoveredValue77;
                  }
               }
            } else {
               int[] recoveredValue96 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
               int recoveredValue97 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue98 = recoveredValue96[recoveredValue97];
               int recoveredValue99 = (recoveredValue67 + recoveredValue98);
               int recoveredValue100 = recoveredValue99;
               int recoveredValue101 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue102 = (recoveredValue101 + 1);
               recoveredValue65[recoveredValue102] = recoveredValue100;
               int recoveredValue103 = ((com.spire.presentation.packages.spryan)(this)).spr_u2021_;
               int recoveredValue104 = (recoveredValue103 + 1);
               ((com.spire.presentation.packages.spryan)(this)).spr_u2021_ = recoveredValue104;
               int recoveredValue105 = (int)(recoveredValue100);
               com.spire.presentation.packages.spryan recoveredValue106 = (com.spire.presentation.packages.spryan)(this);
               recoveredValue67 = recoveredValue105;
               recoveredValue68 = recoveredValue106;
               continue looprecoveredValue69;
            }
         }
      }
   }

   private long spr_u215A__u2502_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u2587__u2502_((int)(24));
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (recoveredValue1 << 24);
      int recoveredValue3 = this.spr_u2587__u2502_((int)(24));
      long recoveredValue4 = (long)(recoveredValue3);
      long recoveredValue5 = (recoveredValue2 | recoveredValue4);
      return (long)(recoveredValue5);
   }

   private int spr_u2102__u21C6_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u2587__u2502_((int)(16));
      int recoveredValue1 = (recoveredValue0 << 16);
      int recoveredValue2 = this.spr_u2587__u2502_((int)(16));
      int recoveredValue3 = (recoveredValue1 | recoveredValue2);
      return (int)(recoveredValue3);
   }

   private int spr_u3004__u2501_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
      if (recoveredValue0 != 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue2 = (recoveredValue1 - 1);
         ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
         int recoveredValue4 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue5 = (recoveredValue3 >>> recoveredValue4);
         int recoveredValue6 = (recoveredValue5 & 1);
         return (int)(recoveredValue6);
      } else {
         int recoveredValue7 = this.spr_u222C__u2502_();
         ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_ = recoveredValue7;
         ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = 7;
         int recoveredValue8 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
         int recoveredValue9 = (recoveredValue8 >>> 7);
         return (int)(recoveredValue9);
      }
   }

   private int spr_u222C__u2502_() throws java.io.IOException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u2042_;
      int recoveredValue1 = ((java.io.InputStream)(recoveredValue0)).read();
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 >= 0) {
         int recoveredValue3 = (recoveredValue2 & 255);
         return (int)(recoveredValue3);
      } else {
         java.io.EOFException recoveredValue5 = new java.io.EOFException();
         throw recoveredValue5;
      }
   }

   private int spr_u2587__u2502_(int arg0) throws java.io.IOException {
      com.spire.presentation.packages.spryan recoveredValue0 = (com.spire.presentation.packages.spryan)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.spryan)(recoveredValue0)).spr_u2243_;
         if (recoveredValue2 >= arg0) {
            int recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
            int recoveredValue4 = (recoveredValue3 - arg0);
            ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue4;
            int recoveredValue5 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
            int recoveredValue6 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
            int recoveredValue7 = (recoveredValue5 >>> recoveredValue6);
            int recoveredValue8 = (1 << arg0);
            int recoveredValue9 = (recoveredValue8 - 1);
            int recoveredValue10 = (recoveredValue7 & recoveredValue9);
            return (int)(recoveredValue10);
         } else {
            int recoveredValue11 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
            int recoveredValue12 = (recoveredValue11 << 8);
            int recoveredValue13 = this.spr_u222C__u2502_();
            int recoveredValue14 = (recoveredValue12 | recoveredValue13);
            ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_ = recoveredValue14;
            int recoveredValue15 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
            int recoveredValue16 = (recoveredValue15 + 8);
            ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue16;
            com.spire.presentation.packages.spryan recoveredValue17 = (com.spire.presentation.packages.spryan)(this);
            recoveredValue0 = recoveredValue17;
            continue looprecoveredValue1;
         }
      }
   }

   private void spr_u232B__u222B_() {
      try {
         java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u2042_;
         if (recoveredValue0 == null) {
            return;
         } else {
            java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.spryan)(this)).spr_u2042_;
            java.io.InputStream recoveredValue2 = java.lang.System.in;
            if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue2))) {
               return;
            } else {
               java.io.InputStream recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u2042_;
               ((java.io.InputStream)(recoveredValue3)).close();
               ((com.spire.presentation.packages.spryan)(this)).spr_u2042_ = null;
               return;
            }
         }
      } catch (java.io.IOException recoveredValue4) {
         return;
      }
   }

   private void spr_u322F__u20E0__u222B_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE3B_;
      int recoveredValue1 = (100000 * recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u2587__u2502_((int)(24));
      ((com.spire.presentation.packages.spryan)(this)).spr_u224C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.spryan)(this)).spr_u224C_;
      int recoveredValue5 = (10 + recoveredValue2);
      if (!(recoveredValue4 <= recoveredValue5)) {
         java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException();
         throw recoveredValue7;
      }
      int recoveredValue8 = this.spr_u232D__u222B_();
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
      int recoveredValue11 = (recoveredValue10 + 2);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
      int recoveredValue14 = (recoveredValue13 + 1);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = 0;
      int recoveredValue17 = (int)(recoveredValue16);
      int recoveredValue18 = (int)(0);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 > 255) {
            int recoveredValue20 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
            byte[] recoveredValue21 = new byte[recoveredValue20];
            byte[] recoveredValue22 = recoveredValue21;
            int recoveredValue23 = 0;
            int recoveredValue24 = (int)(recoveredValue23);
            int recoveredValue25 = (int)(0);
            looprecoveredValue26: while (true) {
               int recoveredValue27 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
               if (recoveredValue25 >= recoveredValue27) {
                  ((com.spire.presentation.packages.spryan)(this)).spr_u222B_ = -1;
                  int recoveredValue28 = 0;
                  int recoveredValue29 = 49;
                  byte[] recoveredValue30 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                  byte recoveredValue31 = recoveredValue30[recoveredValue28];
                  int recoveredValue32 = (recoveredValue31 & 255);
                  int recoveredValue33 = recoveredValue32;
                  int[] recoveredValue34 = ((com.spire.presentation.packages.spryan)(this)).spr_u21C6_;
                  int recoveredValue35 = recoveredValue34[recoveredValue33];
                  int recoveredValue36 = recoveredValue35;
                  int[][] recoveredValue37 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE34_;
                  int[] recoveredValue38 = recoveredValue37[recoveredValue33];
                  int[] recoveredValue39 = recoveredValue38;
                  int[][] recoveredValue40 = ((com.spire.presentation.packages.spryan)(this)).spr_u201D_;
                  int[] recoveredValue41 = recoveredValue40[recoveredValue33];
                  int[] recoveredValue42 = recoveredValue41;
                  int[][] recoveredValue43 = ((com.spire.presentation.packages.spryan)(this)).spr_u222C_;
                  int[] recoveredValue44 = recoveredValue43[recoveredValue33];
                  int[] recoveredValue45 = recoveredValue44;
                  int recoveredValue46 = recoveredValue36;
                  int recoveredValue47 = this.spr_u2587__u2502_((int)(recoveredValue36));
                  int recoveredValue48 = recoveredValue47;
                  int recoveredValue49 = (int)(recoveredValue46);
                  int recoveredValue50 = (int)(recoveredValue48);
                  int recoveredValue51 = (int)(recoveredValue47);
                  looprecoveredValue52: while (true) {
                     int recoveredValue53 = recoveredValue39[recoveredValue49];
                     if (recoveredValue51 < recoveredValue53) {
                        int recoveredValue54 = recoveredValue45[recoveredValue49];
                        int recoveredValue55 = (recoveredValue50 - recoveredValue54);
                        int recoveredValue56 = recoveredValue55;
                        if (!(recoveredValue55 < recoveredValue12)) {
                           java.lang.IllegalStateException recoveredValue58 = new java.lang.IllegalStateException();
                           throw recoveredValue58;
                        }
                        int recoveredValue59 = recoveredValue42[recoveredValue56];
                        int recoveredValue60 = recoveredValue59;
                        int recoveredValue61 = (int)(recoveredValue60);
                        int recoveredValue62 = (int)(recoveredValue28);
                        int recoveredValue63 = (int)(recoveredValue29);
                        int recoveredValue64 = (int)(recoveredValue33);
                        int recoveredValue65 = (int)(recoveredValue36);
                        int[] recoveredValue66 = (int[])(recoveredValue39);
                        int[] recoveredValue67 = (int[])(recoveredValue42);
                        int[] recoveredValue68 = (int[])(recoveredValue45);
                        int recoveredValue69 = (int)(recoveredValue49);
                        int recoveredValue70 = (int)(recoveredValue50);
                        int recoveredValue71 = (int)(recoveredValue56);
                        looprecoveredValue72: while (true) {
                           int recoveredValue73 = (int)(recoveredValue61);
                           int recoveredValue74 = (int)(recoveredValue62);
                           int recoveredValue75 = (int)(recoveredValue63);
                           int recoveredValue76 = (int)(recoveredValue64);
                           int recoveredValue77 = (int)(recoveredValue65);
                           int[] recoveredValue78 = (int[])(recoveredValue66);
                           int[] recoveredValue79 = (int[])(recoveredValue67);
                           int[] recoveredValue80 = (int[])(recoveredValue68);
                           int recoveredValue81 = (int)(recoveredValue69);
                           int recoveredValue82 = (int)(recoveredValue70);
                           int recoveredValue83 = (int)(recoveredValue71);
                           int recoveredValue84 = (int)(recoveredValue61);
                           looprecoveredValue85: while (true) {
                              if (recoveredValue84 == recoveredValue15) {
                                 int recoveredValue86 = ((com.spire.presentation.packages.spryan)(this)).spr_u224C_;
                                 int recoveredValue87 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                 if (!(recoveredValue86 <= recoveredValue87)) {
                                    java.lang.IllegalStateException recoveredValue89 = new java.lang.IllegalStateException();
                                    throw recoveredValue89;
                                 }
                                 int recoveredValue90 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                 int recoveredValue91 = (recoveredValue90 + 1);
                                 int recoveredValue92 = recoveredValue91;
                                 int recoveredValue93 = 0;
                                 int recoveredValue94 = 0;
                                 int recoveredValue95 = (int)(recoveredValue94);
                                 int recoveredValue96 = (int)(recoveredValue93);
                                 int recoveredValue97 = (int)(recoveredValue83);
                                 int recoveredValue98 = (int)(0);
                                 looprecoveredValue99: while (true) {
                                    if (recoveredValue98 > 255) {
                                       if (!(recoveredValue96 >= 0)) {
                                          java.lang.IllegalStateException recoveredValue101 = new java.lang.IllegalStateException();
                                          throw recoveredValue101;
                                       }
                                       return;
                                    } else {
                                       int[] recoveredValue102 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
                                       int recoveredValue103 = recoveredValue102[recoveredValue95];
                                       int recoveredValue104 = recoveredValue103;
                                       int recoveredValue105 = (recoveredValue96 | recoveredValue104);
                                       int recoveredValue106 = recoveredValue105;
                                       int recoveredValue107 = recoveredValue95 + (1);
                                       int recoveredValue108 = (recoveredValue92 - recoveredValue104);
                                       int recoveredValue109 = (recoveredValue105 | recoveredValue108);
                                       int recoveredValue110 = recoveredValue109;
                                       int recoveredValue111 = (int)(recoveredValue107);
                                       int recoveredValue112 = (int)(recoveredValue110);
                                       int recoveredValue113 = (int)(recoveredValue104);
                                       int recoveredValue114 = (int)(recoveredValue107);
                                       recoveredValue95 = recoveredValue111;
                                       recoveredValue96 = recoveredValue112;
                                       recoveredValue97 = recoveredValue113;
                                       recoveredValue98 = recoveredValue114;
                                       continue looprecoveredValue99;
                                    }
                                 }
                              } else {
                                 if (recoveredValue73 > 1) {
                                    int recoveredValue115 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                    int recoveredValue116 = (recoveredValue115 + 1);
                                    ((com.spire.presentation.packages.spryan)(this)).spr_u222B_ = recoveredValue116;
                                    if (!(recoveredValue116 < recoveredValue2)) {
                                       java.lang.IllegalStateException recoveredValue120 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("!F\fI\b\n\f\\\u0006X\u0011_\r"))))));
                                       throw recoveredValue120;
                                    }
                                    int recoveredValue121 = (recoveredValue73 - 1);
                                    byte recoveredValue122 = recoveredValue22[recoveredValue121];
                                    byte recoveredValue123 = recoveredValue122;
                                    int[] recoveredValue124 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
                                    int recoveredValue125 = (recoveredValue123 & 255);
                                    int recoveredValue126 = recoveredValue124[recoveredValue125];
                                    int recoveredValue127 = (recoveredValue126 + 1);
                                    recoveredValue124[recoveredValue125] = recoveredValue127;
                                    byte[] recoveredValue128 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
                                    int recoveredValue129 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                    recoveredValue128[recoveredValue129] = recoveredValue123;
                                    if (recoveredValue73 > 16) {
                                       int recoveredValue130 = (recoveredValue73 - 1);
                                       java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue22), (int)(1), (int)(recoveredValue130));
                                       recoveredValue22[0] = recoveredValue123;
                                       if (recoveredValue75 != 0) {
                                          int recoveredValue131 = recoveredValue75 + (-1);
                                          int recoveredValue132 = recoveredValue77;
                                          int recoveredValue133 = this.spr_u2587__u2502_((int)(recoveredValue77));
                                          int recoveredValue134 = recoveredValue133;
                                          int recoveredValue135 = (int)(recoveredValue132);
                                          int recoveredValue136 = (int)(recoveredValue134);
                                          int recoveredValue137 = (int)(recoveredValue133);
                                          looprecoveredValue138: while (true) {
                                             int recoveredValue139 = recoveredValue78[recoveredValue135];
                                             if (recoveredValue137 < recoveredValue139) {
                                                int recoveredValue140 = recoveredValue80[recoveredValue135];
                                                int recoveredValue141 = (recoveredValue136 - recoveredValue140);
                                                int recoveredValue142 = recoveredValue141;
                                                if (!(recoveredValue141 < recoveredValue12)) {
                                                   java.lang.IllegalStateException recoveredValue144 = new java.lang.IllegalStateException();
                                                   throw recoveredValue144;
                                                }
                                                int recoveredValue145 = recoveredValue79[recoveredValue142];
                                                int recoveredValue146 = recoveredValue145;
                                                int recoveredValue147 = (int)(recoveredValue146);
                                                int recoveredValue148 = (int)(recoveredValue74);
                                                int recoveredValue149 = (int)(recoveredValue131);
                                                int recoveredValue150 = (int)(recoveredValue76);
                                                int recoveredValue151 = (int)(recoveredValue77);
                                                int[] recoveredValue152 = (int[])(recoveredValue78);
                                                int[] recoveredValue153 = (int[])(recoveredValue79);
                                                int[] recoveredValue154 = (int[])(recoveredValue80);
                                                int recoveredValue155 = (int)(recoveredValue123);
                                                int recoveredValue156 = (int)(recoveredValue135);
                                                int recoveredValue157 = (int)(recoveredValue136);
                                                int recoveredValue158 = (int)(recoveredValue145);
                                                recoveredValue73 = recoveredValue147;
                                                recoveredValue74 = recoveredValue148;
                                                recoveredValue75 = recoveredValue149;
                                                recoveredValue76 = recoveredValue150;
                                                recoveredValue77 = recoveredValue151;
                                                recoveredValue78 = recoveredValue152;
                                                recoveredValue79 = recoveredValue153;
                                                recoveredValue80 = recoveredValue154;
                                                recoveredValue81 = recoveredValue155;
                                                recoveredValue82 = recoveredValue156;
                                                recoveredValue83 = recoveredValue157;
                                                recoveredValue84 = recoveredValue158;
                                                continue looprecoveredValue85;
                                             } else {
                                                int recoveredValue159 = recoveredValue135 + (1);
                                                if (!(recoveredValue159 <= 20)) {
                                                   java.lang.IllegalStateException recoveredValue161 = new java.lang.IllegalStateException();
                                                   throw recoveredValue161;
                                                }
                                                int recoveredValue162 = (recoveredValue136 << 1);
                                                int recoveredValue163 = this.spr_u3004__u2501_();
                                                int recoveredValue164 = (recoveredValue162 | recoveredValue163);
                                                int recoveredValue165 = recoveredValue164;
                                                int recoveredValue166 = (int)(recoveredValue159);
                                                int recoveredValue167 = (int)(recoveredValue165);
                                                int recoveredValue168 = (int)(recoveredValue164);
                                                recoveredValue135 = recoveredValue166;
                                                recoveredValue136 = recoveredValue167;
                                                recoveredValue137 = recoveredValue168;
                                                continue looprecoveredValue138;
                                             }
                                          }
                                       } else {
                                          int recoveredValue169 = recoveredValue74 + (1);
                                          if (!(recoveredValue169 < recoveredValue9)) {
                                             java.lang.IllegalStateException recoveredValue171 = new java.lang.IllegalStateException();
                                             throw recoveredValue171;
                                          }
                                          int recoveredValue172 = 50;
                                          byte[] recoveredValue173 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                          byte recoveredValue174 = recoveredValue173[recoveredValue169];
                                          int recoveredValue175 = (recoveredValue174 & 255);
                                          int recoveredValue176 = recoveredValue175;
                                          int[] recoveredValue177 = ((com.spire.presentation.packages.spryan)(this)).spr_u21C6_;
                                          int recoveredValue178 = recoveredValue177[recoveredValue176];
                                          int recoveredValue179 = recoveredValue178;
                                          int[][] recoveredValue180 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE34_;
                                          int[] recoveredValue181 = recoveredValue180[recoveredValue176];
                                          int[] recoveredValue182 = recoveredValue181;
                                          int[][] recoveredValue183 = ((com.spire.presentation.packages.spryan)(this)).spr_u201D_;
                                          int[] recoveredValue184 = recoveredValue183[recoveredValue176];
                                          int[] recoveredValue185 = recoveredValue184;
                                          int[][] recoveredValue186 = ((com.spire.presentation.packages.spryan)(this)).spr_u222C_;
                                          int[] recoveredValue187 = recoveredValue186[recoveredValue176];
                                          int[] recoveredValue188 = recoveredValue187;
                                          int recoveredValue189 = recoveredValue172 + (-1);
                                          int recoveredValue190 = recoveredValue179;
                                          int recoveredValue191 = this.spr_u2587__u2502_((int)(recoveredValue179));
                                          int recoveredValue192 = recoveredValue191;
                                          int recoveredValue193 = (int)(recoveredValue190);
                                          int recoveredValue194 = (int)(recoveredValue192);
                                          int recoveredValue195 = (int)(recoveredValue191);
                                          looprecoveredValue196: while (true) {
                                             int recoveredValue197 = recoveredValue182[recoveredValue193];
                                             if (recoveredValue195 < recoveredValue197) {
                                                int recoveredValue198 = recoveredValue188[recoveredValue193];
                                                int recoveredValue199 = (recoveredValue194 - recoveredValue198);
                                                int recoveredValue200 = recoveredValue199;
                                                if (!(recoveredValue199 < recoveredValue12)) {
                                                   java.lang.IllegalStateException recoveredValue202 = new java.lang.IllegalStateException();
                                                   throw recoveredValue202;
                                                }
                                                int recoveredValue203 = recoveredValue185[recoveredValue200];
                                                int recoveredValue204 = recoveredValue203;
                                                int recoveredValue205 = (int)(recoveredValue204);
                                                int recoveredValue206 = (int)(recoveredValue169);
                                                int recoveredValue207 = (int)(recoveredValue189);
                                                int recoveredValue208 = (int)(recoveredValue176);
                                                int recoveredValue209 = (int)(recoveredValue179);
                                                int[] recoveredValue210 = (int[])(recoveredValue182);
                                                int[] recoveredValue211 = (int[])(recoveredValue185);
                                                int[] recoveredValue212 = (int[])(recoveredValue188);
                                                int recoveredValue213 = (int)(recoveredValue123);
                                                int recoveredValue214 = (int)(recoveredValue193);
                                                int recoveredValue215 = (int)(recoveredValue194);
                                                int recoveredValue216 = (int)(recoveredValue203);
                                                recoveredValue73 = recoveredValue205;
                                                recoveredValue74 = recoveredValue206;
                                                recoveredValue75 = recoveredValue207;
                                                recoveredValue76 = recoveredValue208;
                                                recoveredValue77 = recoveredValue209;
                                                recoveredValue78 = recoveredValue210;
                                                recoveredValue79 = recoveredValue211;
                                                recoveredValue80 = recoveredValue212;
                                                recoveredValue81 = recoveredValue213;
                                                recoveredValue82 = recoveredValue214;
                                                recoveredValue83 = recoveredValue215;
                                                recoveredValue84 = recoveredValue216;
                                                continue looprecoveredValue85;
                                             } else {
                                                int recoveredValue217 = recoveredValue193 + (1);
                                                if (!(recoveredValue217 <= 20)) {
                                                   java.lang.IllegalStateException recoveredValue219 = new java.lang.IllegalStateException();
                                                   throw recoveredValue219;
                                                }
                                                int recoveredValue220 = (recoveredValue194 << 1);
                                                int recoveredValue221 = this.spr_u3004__u2501_();
                                                int recoveredValue222 = (recoveredValue220 | recoveredValue221);
                                                int recoveredValue223 = recoveredValue222;
                                                int recoveredValue224 = (int)(recoveredValue217);
                                                int recoveredValue225 = (int)(recoveredValue223);
                                                int recoveredValue226 = (int)(recoveredValue222);
                                                recoveredValue193 = recoveredValue224;
                                                recoveredValue194 = recoveredValue225;
                                                recoveredValue195 = recoveredValue226;
                                                continue looprecoveredValue196;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue227 = (recoveredValue73 - 1);
                                       int recoveredValue228 = recoveredValue227;
                                       int recoveredValue229 = (int)(recoveredValue228);
                                       int recoveredValue230 = (int)(recoveredValue227);
                                       looprecoveredValue231: while (true) {
                                          if (recoveredValue230 <= 0) {
                                             recoveredValue22[0] = recoveredValue123;
                                             if (recoveredValue75 != 0) {
                                                int recoveredValue232 = recoveredValue75 + (-1);
                                                int recoveredValue233 = recoveredValue77;
                                                int recoveredValue234 = this.spr_u2587__u2502_((int)(recoveredValue77));
                                                int recoveredValue235 = recoveredValue234;
                                                int recoveredValue236 = (int)(recoveredValue233);
                                                int recoveredValue237 = (int)(recoveredValue235);
                                                int recoveredValue238 = (int)(recoveredValue234);
                                                looprecoveredValue239: while (true) {
                                                   int recoveredValue240 = recoveredValue78[recoveredValue236];
                                                   if (recoveredValue238 < recoveredValue240) {
                                                      int recoveredValue241 = recoveredValue80[recoveredValue236];
                                                      int recoveredValue242 = (recoveredValue237 - recoveredValue241);
                                                      int recoveredValue243 = recoveredValue242;
                                                      if (!(recoveredValue242 < recoveredValue12)) {
                                                         java.lang.IllegalStateException recoveredValue245 = new java.lang.IllegalStateException();
                                                         throw recoveredValue245;
                                                      }
                                                      int recoveredValue246 = recoveredValue79[recoveredValue243];
                                                      int recoveredValue247 = recoveredValue246;
                                                      int recoveredValue248 = (int)(recoveredValue247);
                                                      int recoveredValue249 = (int)(recoveredValue74);
                                                      int recoveredValue250 = (int)(recoveredValue232);
                                                      int recoveredValue251 = (int)(recoveredValue76);
                                                      int recoveredValue252 = (int)(recoveredValue77);
                                                      int[] recoveredValue253 = (int[])(recoveredValue78);
                                                      int[] recoveredValue254 = (int[])(recoveredValue79);
                                                      int[] recoveredValue255 = (int[])(recoveredValue80);
                                                      int recoveredValue256 = (int)(recoveredValue123);
                                                      int recoveredValue257 = (int)(recoveredValue236);
                                                      int recoveredValue258 = (int)(recoveredValue237);
                                                      int recoveredValue259 = (int)(recoveredValue246);
                                                      recoveredValue73 = recoveredValue248;
                                                      recoveredValue74 = recoveredValue249;
                                                      recoveredValue75 = recoveredValue250;
                                                      recoveredValue76 = recoveredValue251;
                                                      recoveredValue77 = recoveredValue252;
                                                      recoveredValue78 = recoveredValue253;
                                                      recoveredValue79 = recoveredValue254;
                                                      recoveredValue80 = recoveredValue255;
                                                      recoveredValue81 = recoveredValue256;
                                                      recoveredValue82 = recoveredValue257;
                                                      recoveredValue83 = recoveredValue258;
                                                      recoveredValue84 = recoveredValue259;
                                                      continue looprecoveredValue85;
                                                   } else {
                                                      int recoveredValue260 = recoveredValue236 + (1);
                                                      if (!(recoveredValue260 <= 20)) {
                                                         java.lang.IllegalStateException recoveredValue262 = new java.lang.IllegalStateException();
                                                         throw recoveredValue262;
                                                      }
                                                      int recoveredValue263 = (recoveredValue237 << 1);
                                                      int recoveredValue264 = this.spr_u3004__u2501_();
                                                      int recoveredValue265 = (recoveredValue263 | recoveredValue264);
                                                      int recoveredValue266 = recoveredValue265;
                                                      int recoveredValue267 = (int)(recoveredValue260);
                                                      int recoveredValue268 = (int)(recoveredValue266);
                                                      int recoveredValue269 = (int)(recoveredValue265);
                                                      recoveredValue236 = recoveredValue267;
                                                      recoveredValue237 = recoveredValue268;
                                                      recoveredValue238 = recoveredValue269;
                                                      continue looprecoveredValue239;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue270 = recoveredValue74 + (1);
                                                if (!(recoveredValue270 < recoveredValue9)) {
                                                   java.lang.IllegalStateException recoveredValue272 = new java.lang.IllegalStateException();
                                                   throw recoveredValue272;
                                                }
                                                int recoveredValue273 = 50;
                                                byte[] recoveredValue274 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                                byte recoveredValue275 = recoveredValue274[recoveredValue270];
                                                int recoveredValue276 = (recoveredValue275 & 255);
                                                int recoveredValue277 = recoveredValue276;
                                                int[] recoveredValue278 = ((com.spire.presentation.packages.spryan)(this)).spr_u21C6_;
                                                int recoveredValue279 = recoveredValue278[recoveredValue277];
                                                int recoveredValue280 = recoveredValue279;
                                                int[][] recoveredValue281 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE34_;
                                                int[] recoveredValue282 = recoveredValue281[recoveredValue277];
                                                int[] recoveredValue283 = recoveredValue282;
                                                int[][] recoveredValue284 = ((com.spire.presentation.packages.spryan)(this)).spr_u201D_;
                                                int[] recoveredValue285 = recoveredValue284[recoveredValue277];
                                                int[] recoveredValue286 = recoveredValue285;
                                                int[][] recoveredValue287 = ((com.spire.presentation.packages.spryan)(this)).spr_u222C_;
                                                int[] recoveredValue288 = recoveredValue287[recoveredValue277];
                                                int[] recoveredValue289 = recoveredValue288;
                                                int recoveredValue290 = recoveredValue273 + (-1);
                                                int recoveredValue291 = recoveredValue280;
                                                int recoveredValue292 = this.spr_u2587__u2502_((int)(recoveredValue280));
                                                int recoveredValue293 = recoveredValue292;
                                                int recoveredValue294 = (int)(recoveredValue291);
                                                int recoveredValue295 = (int)(recoveredValue293);
                                                int recoveredValue296 = (int)(recoveredValue292);
                                                looprecoveredValue297: while (true) {
                                                   int recoveredValue298 = recoveredValue283[recoveredValue294];
                                                   if (recoveredValue296 < recoveredValue298) {
                                                      int recoveredValue299 = recoveredValue289[recoveredValue294];
                                                      int recoveredValue300 = (recoveredValue295 - recoveredValue299);
                                                      int recoveredValue301 = recoveredValue300;
                                                      if (!(recoveredValue300 < recoveredValue12)) {
                                                         java.lang.IllegalStateException recoveredValue303 = new java.lang.IllegalStateException();
                                                         throw recoveredValue303;
                                                      }
                                                      int recoveredValue304 = recoveredValue286[recoveredValue301];
                                                      int recoveredValue305 = recoveredValue304;
                                                      int recoveredValue306 = (int)(recoveredValue305);
                                                      int recoveredValue307 = (int)(recoveredValue270);
                                                      int recoveredValue308 = (int)(recoveredValue290);
                                                      int recoveredValue309 = (int)(recoveredValue277);
                                                      int recoveredValue310 = (int)(recoveredValue280);
                                                      int[] recoveredValue311 = (int[])(recoveredValue283);
                                                      int[] recoveredValue312 = (int[])(recoveredValue286);
                                                      int[] recoveredValue313 = (int[])(recoveredValue289);
                                                      int recoveredValue314 = (int)(recoveredValue123);
                                                      int recoveredValue315 = (int)(recoveredValue294);
                                                      int recoveredValue316 = (int)(recoveredValue295);
                                                      int recoveredValue317 = (int)(recoveredValue304);
                                                      recoveredValue73 = recoveredValue306;
                                                      recoveredValue74 = recoveredValue307;
                                                      recoveredValue75 = recoveredValue308;
                                                      recoveredValue76 = recoveredValue309;
                                                      recoveredValue77 = recoveredValue310;
                                                      recoveredValue78 = recoveredValue311;
                                                      recoveredValue79 = recoveredValue312;
                                                      recoveredValue80 = recoveredValue313;
                                                      recoveredValue81 = recoveredValue314;
                                                      recoveredValue82 = recoveredValue315;
                                                      recoveredValue83 = recoveredValue316;
                                                      recoveredValue84 = recoveredValue317;
                                                      continue looprecoveredValue85;
                                                   } else {
                                                      int recoveredValue318 = recoveredValue294 + (1);
                                                      if (!(recoveredValue318 <= 20)) {
                                                         java.lang.IllegalStateException recoveredValue320 = new java.lang.IllegalStateException();
                                                         throw recoveredValue320;
                                                      }
                                                      int recoveredValue321 = (recoveredValue295 << 1);
                                                      int recoveredValue322 = this.spr_u3004__u2501_();
                                                      int recoveredValue323 = (recoveredValue321 | recoveredValue322);
                                                      int recoveredValue324 = recoveredValue323;
                                                      int recoveredValue325 = (int)(recoveredValue318);
                                                      int recoveredValue326 = (int)(recoveredValue324);
                                                      int recoveredValue327 = (int)(recoveredValue323);
                                                      recoveredValue294 = recoveredValue325;
                                                      recoveredValue295 = recoveredValue326;
                                                      recoveredValue296 = recoveredValue327;
                                                      continue looprecoveredValue297;
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue328 = (recoveredValue229 - 1);
                                             byte recoveredValue329 = recoveredValue22[recoveredValue328];
                                             int recoveredValue330 = recoveredValue229 + (-1);
                                             recoveredValue22[recoveredValue229] = recoveredValue329;
                                             int recoveredValue331 = (int)(recoveredValue330);
                                             int recoveredValue332 = (int)(recoveredValue330);
                                             recoveredValue229 = recoveredValue331;
                                             recoveredValue230 = recoveredValue332;
                                             continue looprecoveredValue231;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue333 = 1;
                                    int recoveredValue334 = 0;
                                    int recoveredValue335 = (int)(recoveredValue73);
                                    int recoveredValue336 = (int)(recoveredValue74);
                                    int recoveredValue337 = (int)(recoveredValue75);
                                    int recoveredValue338 = (int)(recoveredValue76);
                                    int recoveredValue339 = (int)(recoveredValue77);
                                    int[] recoveredValue340 = (int[])(recoveredValue78);
                                    int[] recoveredValue341 = (int[])(recoveredValue79);
                                    int[] recoveredValue342 = (int[])(recoveredValue80);
                                    int recoveredValue343 = (int)(recoveredValue333);
                                    int recoveredValue344 = (int)(recoveredValue334);
                                    int recoveredValue345 = (int)(recoveredValue83);
                                    looprecoveredValue346: while (true) {
                                       if (!(recoveredValue343 <= 1048576)) {
                                          java.lang.IllegalStateException recoveredValue348 = new java.lang.IllegalStateException();
                                          throw recoveredValue348;
                                       }
                                       int recoveredValue349 = (recoveredValue343 << recoveredValue335);
                                       int recoveredValue350 = (recoveredValue344 + recoveredValue349);
                                       int recoveredValue351 = recoveredValue350;
                                       int recoveredValue352 = (recoveredValue343 << 1);
                                       int recoveredValue353 = recoveredValue352;
                                       if (recoveredValue337 != 0) {
                                          int recoveredValue354 = recoveredValue337 + (-1);
                                          int recoveredValue355 = recoveredValue339;
                                          int recoveredValue356 = this.spr_u2587__u2502_((int)(recoveredValue339));
                                          int recoveredValue357 = recoveredValue356;
                                          int recoveredValue358 = (int)(recoveredValue355);
                                          int recoveredValue359 = (int)(recoveredValue357);
                                          int recoveredValue360 = (int)(recoveredValue356);
                                          looprecoveredValue361: while (true) {
                                             int recoveredValue362 = recoveredValue340[recoveredValue358];
                                             if (recoveredValue360 < recoveredValue362) {
                                                int recoveredValue363 = recoveredValue342[recoveredValue358];
                                                int recoveredValue364 = (recoveredValue359 - recoveredValue363);
                                                int recoveredValue365 = recoveredValue364;
                                                if (!(recoveredValue364 < recoveredValue12)) {
                                                   java.lang.IllegalStateException recoveredValue367 = new java.lang.IllegalStateException();
                                                   throw recoveredValue367;
                                                }
                                                int recoveredValue368 = recoveredValue341[recoveredValue365];
                                                int recoveredValue369 = recoveredValue368;
                                                if (recoveredValue368 <= 1) {
                                                   int recoveredValue370 = (int)(recoveredValue369);
                                                   int recoveredValue371 = (int)(recoveredValue336);
                                                   int recoveredValue372 = (int)(recoveredValue354);
                                                   int recoveredValue373 = (int)(recoveredValue338);
                                                   int recoveredValue374 = (int)(recoveredValue339);
                                                   int[] recoveredValue375 = (int[])(recoveredValue340);
                                                   int[] recoveredValue376 = (int[])(recoveredValue341);
                                                   int[] recoveredValue377 = (int[])(recoveredValue342);
                                                   int recoveredValue378 = (int)(recoveredValue353);
                                                   int recoveredValue379 = (int)(recoveredValue351);
                                                   int recoveredValue380 = (int)(recoveredValue358);
                                                   recoveredValue335 = recoveredValue370;
                                                   recoveredValue336 = recoveredValue371;
                                                   recoveredValue337 = recoveredValue372;
                                                   recoveredValue338 = recoveredValue373;
                                                   recoveredValue339 = recoveredValue374;
                                                   recoveredValue340 = recoveredValue375;
                                                   recoveredValue341 = recoveredValue376;
                                                   recoveredValue342 = recoveredValue377;
                                                   recoveredValue343 = recoveredValue378;
                                                   recoveredValue344 = recoveredValue379;
                                                   recoveredValue345 = recoveredValue380;
                                                   continue looprecoveredValue346;
                                                } else {
                                                   byte recoveredValue381 = recoveredValue22[0];
                                                   byte recoveredValue382 = recoveredValue381;
                                                   int[] recoveredValue383 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
                                                   int recoveredValue384 = (recoveredValue382 & 255);
                                                   int recoveredValue385 = recoveredValue383[recoveredValue384];
                                                   int recoveredValue386 = (recoveredValue385 + recoveredValue351);
                                                   recoveredValue383[recoveredValue384] = recoveredValue386;
                                                   int recoveredValue387 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                                   int recoveredValue388 = (recoveredValue2 - recoveredValue351);
                                                   if (!(recoveredValue387 < recoveredValue388)) {
                                                      java.lang.IllegalStateException recoveredValue392 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfica.spr_u2156__u201C_((java.lang.String)(("1C\u001cL\u0018\u000f\u001cY\u0016]\u0001Z\u001d"))))));
                                                      throw recoveredValue392;
                                                   }
                                                   int recoveredValue393 = (int)(recoveredValue351);
                                                   looprecoveredValue394: while (true) {
                                                      int recoveredValue395 = recoveredValue393 + (-1);
                                                      if (recoveredValue395 < 0) {
                                                         int recoveredValue396 = (int)(recoveredValue369);
                                                         int recoveredValue397 = (int)(recoveredValue336);
                                                         int recoveredValue398 = (int)(recoveredValue354);
                                                         int recoveredValue399 = (int)(recoveredValue338);
                                                         int recoveredValue400 = (int)(recoveredValue339);
                                                         int[] recoveredValue401 = (int[])(recoveredValue340);
                                                         int[] recoveredValue402 = (int[])(recoveredValue341);
                                                         int[] recoveredValue403 = (int[])(recoveredValue342);
                                                         int recoveredValue404 = (int)(recoveredValue353);
                                                         int recoveredValue405 = (int)(recoveredValue395);
                                                         int recoveredValue406 = (int)(recoveredValue382);
                                                         recoveredValue61 = recoveredValue396;
                                                         recoveredValue62 = recoveredValue397;
                                                         recoveredValue63 = recoveredValue398;
                                                         recoveredValue64 = recoveredValue399;
                                                         recoveredValue65 = recoveredValue400;
                                                         recoveredValue66 = recoveredValue401;
                                                         recoveredValue67 = recoveredValue402;
                                                         recoveredValue68 = recoveredValue403;
                                                         recoveredValue69 = recoveredValue404;
                                                         recoveredValue70 = recoveredValue405;
                                                         recoveredValue71 = recoveredValue406;
                                                         continue looprecoveredValue72;
                                                      } else {
                                                         byte[] recoveredValue407 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
                                                         int recoveredValue408 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                                         int recoveredValue409 = (recoveredValue408 + 1);
                                                         ((com.spire.presentation.packages.spryan)(this)).spr_u222B_ = recoveredValue409;
                                                         recoveredValue407[recoveredValue409] = recoveredValue382;
                                                         int recoveredValue410 = (int)(recoveredValue395);
                                                         recoveredValue393 = recoveredValue410;
                                                         continue looprecoveredValue394;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue411 = recoveredValue358 + (1);
                                                if (!(recoveredValue411 <= 20)) {
                                                   java.lang.IllegalStateException recoveredValue413 = new java.lang.IllegalStateException();
                                                   throw recoveredValue413;
                                                }
                                                int recoveredValue414 = (recoveredValue359 << 1);
                                                int recoveredValue415 = this.spr_u3004__u2501_();
                                                int recoveredValue416 = (recoveredValue414 | recoveredValue415);
                                                int recoveredValue417 = recoveredValue416;
                                                int recoveredValue418 = (int)(recoveredValue411);
                                                int recoveredValue419 = (int)(recoveredValue417);
                                                int recoveredValue420 = (int)(recoveredValue416);
                                                recoveredValue358 = recoveredValue418;
                                                recoveredValue359 = recoveredValue419;
                                                recoveredValue360 = recoveredValue420;
                                                continue looprecoveredValue361;
                                             }
                                          }
                                       } else {
                                          int recoveredValue421 = recoveredValue336 + (1);
                                          if (!(recoveredValue421 < recoveredValue9)) {
                                             java.lang.IllegalStateException recoveredValue423 = new java.lang.IllegalStateException();
                                             throw recoveredValue423;
                                          }
                                          int recoveredValue424 = 50;
                                          byte[] recoveredValue425 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                          byte recoveredValue426 = recoveredValue425[recoveredValue421];
                                          int recoveredValue427 = (recoveredValue426 & 255);
                                          int recoveredValue428 = recoveredValue427;
                                          int[] recoveredValue429 = ((com.spire.presentation.packages.spryan)(this)).spr_u21C6_;
                                          int recoveredValue430 = recoveredValue429[recoveredValue428];
                                          int recoveredValue431 = recoveredValue430;
                                          int[][] recoveredValue432 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE34_;
                                          int[] recoveredValue433 = recoveredValue432[recoveredValue428];
                                          int[] recoveredValue434 = recoveredValue433;
                                          int[][] recoveredValue435 = ((com.spire.presentation.packages.spryan)(this)).spr_u201D_;
                                          int[] recoveredValue436 = recoveredValue435[recoveredValue428];
                                          int[] recoveredValue437 = recoveredValue436;
                                          int[][] recoveredValue438 = ((com.spire.presentation.packages.spryan)(this)).spr_u222C_;
                                          int[] recoveredValue439 = recoveredValue438[recoveredValue428];
                                          int[] recoveredValue440 = recoveredValue439;
                                          int recoveredValue441 = recoveredValue424 + (-1);
                                          int recoveredValue442 = recoveredValue431;
                                          int recoveredValue443 = this.spr_u2587__u2502_((int)(recoveredValue431));
                                          int recoveredValue444 = recoveredValue443;
                                          int recoveredValue445 = (int)(recoveredValue442);
                                          int recoveredValue446 = (int)(recoveredValue444);
                                          int recoveredValue447 = (int)(recoveredValue443);
                                          looprecoveredValue448: while (true) {
                                             int recoveredValue449 = recoveredValue434[recoveredValue445];
                                             if (recoveredValue447 < recoveredValue449) {
                                                int recoveredValue450 = recoveredValue440[recoveredValue445];
                                                int recoveredValue451 = (recoveredValue446 - recoveredValue450);
                                                int recoveredValue452 = recoveredValue451;
                                                if (!(recoveredValue451 < recoveredValue12)) {
                                                   java.lang.IllegalStateException recoveredValue454 = new java.lang.IllegalStateException();
                                                   throw recoveredValue454;
                                                }
                                                int recoveredValue455 = recoveredValue437[recoveredValue452];
                                                int recoveredValue456 = recoveredValue455;
                                                if (recoveredValue455 <= 1) {
                                                   int recoveredValue457 = (int)(recoveredValue456);
                                                   int recoveredValue458 = (int)(recoveredValue421);
                                                   int recoveredValue459 = (int)(recoveredValue441);
                                                   int recoveredValue460 = (int)(recoveredValue428);
                                                   int recoveredValue461 = (int)(recoveredValue431);
                                                   int[] recoveredValue462 = (int[])(recoveredValue434);
                                                   int[] recoveredValue463 = (int[])(recoveredValue437);
                                                   int[] recoveredValue464 = (int[])(recoveredValue440);
                                                   int recoveredValue465 = (int)(recoveredValue353);
                                                   int recoveredValue466 = (int)(recoveredValue351);
                                                   int recoveredValue467 = (int)(recoveredValue445);
                                                   recoveredValue335 = recoveredValue457;
                                                   recoveredValue336 = recoveredValue458;
                                                   recoveredValue337 = recoveredValue459;
                                                   recoveredValue338 = recoveredValue460;
                                                   recoveredValue339 = recoveredValue461;
                                                   recoveredValue340 = recoveredValue462;
                                                   recoveredValue341 = recoveredValue463;
                                                   recoveredValue342 = recoveredValue464;
                                                   recoveredValue343 = recoveredValue465;
                                                   recoveredValue344 = recoveredValue466;
                                                   recoveredValue345 = recoveredValue467;
                                                   continue looprecoveredValue346;
                                                } else {
                                                   byte recoveredValue468 = recoveredValue22[0];
                                                   byte recoveredValue469 = recoveredValue468;
                                                   int[] recoveredValue470 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
                                                   int recoveredValue471 = (recoveredValue469 & 255);
                                                   int recoveredValue472 = recoveredValue470[recoveredValue471];
                                                   int recoveredValue473 = (recoveredValue472 + recoveredValue351);
                                                   recoveredValue470[recoveredValue471] = recoveredValue473;
                                                   int recoveredValue474 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                                   int recoveredValue475 = (recoveredValue2 - recoveredValue351);
                                                   if (!(recoveredValue474 < recoveredValue475)) {
                                                      java.lang.IllegalStateException recoveredValue479 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfica.spr_u2156__u201C_((java.lang.String)(("1C\u001cL\u0018\u000f\u001cY\u0016]\u0001Z\u001d"))))));
                                                      throw recoveredValue479;
                                                   }
                                                   int recoveredValue480 = (int)(recoveredValue351);
                                                   looprecoveredValue481: while (true) {
                                                      int recoveredValue482 = recoveredValue480 + (-1);
                                                      if (recoveredValue482 < 0) {
                                                         int recoveredValue483 = (int)(recoveredValue456);
                                                         int recoveredValue484 = (int)(recoveredValue421);
                                                         int recoveredValue485 = (int)(recoveredValue441);
                                                         int recoveredValue486 = (int)(recoveredValue428);
                                                         int recoveredValue487 = (int)(recoveredValue431);
                                                         int[] recoveredValue488 = (int[])(recoveredValue434);
                                                         int[] recoveredValue489 = (int[])(recoveredValue437);
                                                         int[] recoveredValue490 = (int[])(recoveredValue440);
                                                         int recoveredValue491 = (int)(recoveredValue353);
                                                         int recoveredValue492 = (int)(recoveredValue482);
                                                         int recoveredValue493 = (int)(recoveredValue469);
                                                         recoveredValue61 = recoveredValue483;
                                                         recoveredValue62 = recoveredValue484;
                                                         recoveredValue63 = recoveredValue485;
                                                         recoveredValue64 = recoveredValue486;
                                                         recoveredValue65 = recoveredValue487;
                                                         recoveredValue66 = recoveredValue488;
                                                         recoveredValue67 = recoveredValue489;
                                                         recoveredValue68 = recoveredValue490;
                                                         recoveredValue69 = recoveredValue491;
                                                         recoveredValue70 = recoveredValue492;
                                                         recoveredValue71 = recoveredValue493;
                                                         continue looprecoveredValue72;
                                                      } else {
                                                         byte[] recoveredValue494 = ((com.spire.presentation.packages.spryan)(this)).spr_u233B_;
                                                         int recoveredValue495 = ((com.spire.presentation.packages.spryan)(this)).spr_u222B_;
                                                         int recoveredValue496 = (recoveredValue495 + 1);
                                                         ((com.spire.presentation.packages.spryan)(this)).spr_u222B_ = recoveredValue496;
                                                         recoveredValue494[recoveredValue496] = recoveredValue469;
                                                         int recoveredValue497 = (int)(recoveredValue482);
                                                         recoveredValue480 = recoveredValue497;
                                                         continue looprecoveredValue481;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue498 = recoveredValue445 + (1);
                                                if (!(recoveredValue498 <= 20)) {
                                                   java.lang.IllegalStateException recoveredValue500 = new java.lang.IllegalStateException();
                                                   throw recoveredValue500;
                                                }
                                                int recoveredValue501 = (recoveredValue446 << 1);
                                                int recoveredValue502 = this.spr_u3004__u2501_();
                                                int recoveredValue503 = (recoveredValue501 | recoveredValue502);
                                                int recoveredValue504 = recoveredValue503;
                                                int recoveredValue505 = (int)(recoveredValue498);
                                                int recoveredValue506 = (int)(recoveredValue504);
                                                int recoveredValue507 = (int)(recoveredValue503);
                                                recoveredValue445 = recoveredValue505;
                                                recoveredValue446 = recoveredValue506;
                                                recoveredValue447 = recoveredValue507;
                                                continue looprecoveredValue448;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue508 = recoveredValue49 + (1);
                        if (!(recoveredValue508 <= 20)) {
                           java.lang.IllegalStateException recoveredValue510 = new java.lang.IllegalStateException();
                           throw recoveredValue510;
                        }
                        int recoveredValue511 = (recoveredValue50 << 1);
                        int recoveredValue512 = this.spr_u3004__u2501_();
                        int recoveredValue513 = (recoveredValue511 | recoveredValue512);
                        int recoveredValue514 = recoveredValue513;
                        int recoveredValue515 = (int)(recoveredValue508);
                        int recoveredValue516 = (int)(recoveredValue514);
                        int recoveredValue517 = (int)(recoveredValue513);
                        recoveredValue49 = recoveredValue515;
                        recoveredValue50 = recoveredValue516;
                        recoveredValue51 = recoveredValue517;
                        continue looprecoveredValue52;
                     }
                  }
               } else {
                  byte[] recoveredValue518 = ((com.spire.presentation.packages.spryan)(this)).spr_u2031_;
                  byte recoveredValue519 = recoveredValue518[recoveredValue24];
                  int recoveredValue520 = recoveredValue24 + (1);
                  recoveredValue22[recoveredValue24] = recoveredValue519;
                  int recoveredValue521 = (int)(recoveredValue520);
                  int recoveredValue522 = (int)(recoveredValue520);
                  recoveredValue24 = recoveredValue521;
                  recoveredValue25 = recoveredValue522;
                  continue looprecoveredValue26;
               }
            }
         } else {
            int[] recoveredValue523 = ((com.spire.presentation.packages.spryan)(this)).spr_u203C_;
            int recoveredValue524 = recoveredValue17 + (1);
            recoveredValue523[recoveredValue17] = 0;
            int recoveredValue525 = (int)(recoveredValue524);
            int recoveredValue526 = (int)(recoveredValue524);
            recoveredValue17 = recoveredValue525;
            recoveredValue18 = recoveredValue526;
            continue looprecoveredValue19;
         }
      }
   }

   private int spr_u232D__u222B_() throws java.io.IOException {
      ((com.spire.presentation.packages.spryan)(this)).spr_u2327_ = 0;
      int recoveredValue0 = this.spr_u2587__u2502_((int)(16));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 16) {
            int recoveredValue6 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
            if (!(recoveredValue6 >= 1)) {
               java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException();
               throw recoveredValue8;
            }
            int recoveredValue9 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
            int recoveredValue10 = (recoveredValue9 + 2);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = this.spr_u21A0__u2502_((int)(3));
            int recoveredValue13 = recoveredValue12;
            if (recoveredValue12 < 2) {
               java.lang.IllegalStateException recoveredValue15 = new java.lang.IllegalStateException();
               throw recoveredValue15;
            } else {
               if (!(recoveredValue13 <= 6)) {
                  java.lang.IllegalStateException recoveredValue17 = new java.lang.IllegalStateException();
                  throw recoveredValue17;
               }
               int recoveredValue18 = this.spr_u2587__u2502_((int)(15));
               int recoveredValue19 = recoveredValue18;
               if (!(recoveredValue18 >= 1)) {
                  java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException();
                  throw recoveredValue21;
               }
               int recoveredValue22 = 5517840;
               int recoveredValue23 = 0;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue22);
               int recoveredValue26 = (int)(0);
               looprecoveredValue27: while (true) {
                  if (recoveredValue26 >= recoveredValue19) {
                     byte[] recoveredValue28 = new byte[recoveredValue11];
                     byte[] recoveredValue29 = recoveredValue28;
                     int recoveredValue30 = 0;
                     int recoveredValue31 = (int)(recoveredValue24);
                     int recoveredValue32 = (int)(recoveredValue30);
                     int recoveredValue33 = (int)(0);
                     looprecoveredValue34: while (true) {
                        if (recoveredValue33 >= recoveredValue13) {
                           return (int)(recoveredValue19);
                        } else {
                           int recoveredValue35 = 0;
                           int recoveredValue36 = 32;
                           int recoveredValue37 = this.spr_u21A0__u2502_((int)(5));
                           int recoveredValue38 = recoveredValue37;
                           int recoveredValue42;
                           joinrecoveredValue39: {
                     if (recoveredValue37 >= 1) {
                              recoveredValue42 = (int)(0);
                              break joinrecoveredValue39;
                           } else {
                              recoveredValue42 = (int)(1);
                              break joinrecoveredValue39;
                           }
                           }
                           int recoveredValue46;
                           joinrecoveredValue43: {
                     if (recoveredValue38 <= 20) {
                              recoveredValue46 = (int)(0);
                              break joinrecoveredValue43;
                           } else {
                              recoveredValue46 = (int)(1);
                              break joinrecoveredValue43;
                           }
                           }
                           int recoveredValue47 = (recoveredValue42 | recoveredValue46);
                           if (!(recoveredValue47 == 0)) {
                              java.lang.IllegalStateException recoveredValue49 = new java.lang.IllegalStateException();
                              throw recoveredValue49;
                           }
                           int recoveredValue50 = 0;
                           int recoveredValue51 = (int)(recoveredValue50);
                           int recoveredValue52 = (int)(recoveredValue35);
                           int recoveredValue53 = (int)(recoveredValue36);
                           int recoveredValue54 = (int)(recoveredValue38);
                           int recoveredValue55 = (int)(0);
                           looprecoveredValue56: while (true) {
                              if (recoveredValue55 >= recoveredValue11) {
                                 int[][] recoveredValue57 = ((com.spire.presentation.packages.spryan)(this)).spr_uFE34_;
                                 int[] recoveredValue58 = recoveredValue57[recoveredValue32];
                                 int[][] recoveredValue59 = ((com.spire.presentation.packages.spryan)(this)).spr_u222C_;
                                 int[] recoveredValue60 = recoveredValue59[recoveredValue32];
                                 int[][] recoveredValue61 = ((com.spire.presentation.packages.spryan)(this)).spr_u201D_;
                                 int[] recoveredValue62 = recoveredValue61[recoveredValue32];
                                 this.spr_u215B__u2501_((int[])(recoveredValue58), (int[])(recoveredValue60), (int[])(recoveredValue62), (byte[])(recoveredValue29), (int)(recoveredValue53), (int)(recoveredValue52), (int)(recoveredValue11));
                                 int[] recoveredValue63 = ((com.spire.presentation.packages.spryan)(this)).spr_u21C6_;
                                 int recoveredValue64 = recoveredValue32 + (1);
                                 recoveredValue63[recoveredValue32] = recoveredValue53;
                                 int recoveredValue65 = (int)(recoveredValue51);
                                 int recoveredValue66 = (int)(recoveredValue64);
                                 int recoveredValue67 = (int)(recoveredValue64);
                                 recoveredValue31 = recoveredValue65;
                                 recoveredValue32 = recoveredValue66;
                                 recoveredValue33 = recoveredValue67;
                                 continue looprecoveredValue34;
                              } else {
                                 int recoveredValue68 = this.spr_u3004__u2501_();
                                 int recoveredValue69 = recoveredValue68;
                                 int recoveredValue70 = (int)(recoveredValue54);
                                 int recoveredValue71 = (int)(recoveredValue69);
                                 int recoveredValue72 = (int)(recoveredValue68);
                                 looprecoveredValue73: while (true) {
                                    if (recoveredValue72 == 0) {
                                       byte recoveredValue74 = (byte)(recoveredValue70);
                                       recoveredValue29[recoveredValue51] = recoveredValue74;
                                       int recoveredValue75 = java.lang.Math.max((int)(recoveredValue52), (int)(recoveredValue70));
                                       int recoveredValue76 = recoveredValue75;
                                       int recoveredValue77 = recoveredValue51 + (1);
                                       int recoveredValue78 = java.lang.Math.min((int)(recoveredValue53), (int)(recoveredValue70));
                                       int recoveredValue79 = recoveredValue78;
                                       int recoveredValue80 = (int)(recoveredValue77);
                                       int recoveredValue81 = (int)(recoveredValue76);
                                       int recoveredValue82 = (int)(recoveredValue79);
                                       int recoveredValue83 = (int)(recoveredValue70);
                                       int recoveredValue84 = (int)(recoveredValue77);
                                       recoveredValue51 = recoveredValue80;
                                       recoveredValue52 = recoveredValue81;
                                       recoveredValue53 = recoveredValue82;
                                       recoveredValue54 = recoveredValue83;
                                       recoveredValue55 = recoveredValue84;
                                       continue looprecoveredValue56;
                                    } else {
                                       int recoveredValue85 = this.spr_u21A0__u2502_((int)(2));
                                       int recoveredValue86 = recoveredValue85;
                                       int recoveredValue87 = (recoveredValue86 & 2);
                                       int recoveredValue88 = (1 - recoveredValue87);
                                       int recoveredValue89 = (recoveredValue70 + recoveredValue88);
                                       int recoveredValue90 = recoveredValue89;
                                       int recoveredValue94;
                                       joinrecoveredValue91: {
                                 if (recoveredValue89 >= 1) {
                                          recoveredValue94 = (int)(0);
                                          break joinrecoveredValue91;
                                       } else {
                                          recoveredValue94 = (int)(1);
                                          break joinrecoveredValue91;
                                       }
                                       }
                                       int recoveredValue98;
                                       joinrecoveredValue95: {
                                 if (recoveredValue90 <= 20) {
                                          recoveredValue98 = (int)(0);
                                          break joinrecoveredValue95;
                                       } else {
                                          recoveredValue98 = (int)(1);
                                          break joinrecoveredValue95;
                                       }
                                       }
                                       int recoveredValue99 = (recoveredValue94 | recoveredValue98);
                                       if (!(recoveredValue99 == 0)) {
                                          java.lang.IllegalStateException recoveredValue101 = new java.lang.IllegalStateException();
                                          throw recoveredValue101;
                                       }
                                       int recoveredValue102 = (recoveredValue86 & 1);
                                       int recoveredValue103 = recoveredValue102;
                                       int recoveredValue104 = (int)(recoveredValue90);
                                       int recoveredValue105 = (int)(recoveredValue103);
                                       int recoveredValue106 = (int)(recoveredValue102);
                                       recoveredValue70 = recoveredValue104;
                                       recoveredValue71 = recoveredValue105;
                                       recoveredValue72 = recoveredValue106;
                                       continue looprecoveredValue73;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue107 = 0;
                     int recoveredValue108 = (int)(recoveredValue107);
                     looprecoveredValue109: while (true) {
                        int recoveredValue110 = this.spr_u3004__u2501_();
                        if (recoveredValue110 != 1) {
                           if (recoveredValue24 < 18002) {
                              switch ((int)(recoveredValue108)) {
                                 case 0: {
                                 byte[] recoveredValue111 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                 int recoveredValue112 = (recoveredValue25 & 15);
                                 byte recoveredValue113 = (byte)(recoveredValue112);
                                 recoveredValue111[recoveredValue24] = recoveredValue113;
                                 int recoveredValue114 = recoveredValue24 + (1);
                                 int recoveredValue115 = (int)(recoveredValue114);
                                 int recoveredValue116 = (int)(recoveredValue25);
                                 int recoveredValue117 = (int)(recoveredValue114);
                                 recoveredValue24 = recoveredValue115;
                                 recoveredValue25 = recoveredValue116;
                                 recoveredValue26 = recoveredValue117;
                                 continue looprecoveredValue27;
                                 }
                                 case 1: {
                                 int recoveredValue118 = (int)(recoveredValue25);
                                 int recoveredValue119 = (int)(recoveredValue25);
                                 looprecoveredValue120: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue121 = (int)(recoveredValue118);
                                       int recoveredValue122 = (int)(recoveredValue119);
                                       recoveredValue118 = recoveredValue121;
                                       recoveredValue119 = recoveredValue122;
                                       continue looprecoveredValue120;
                                    } else {
                                       int recoveredValue123 = (recoveredValue119 >>> 4);
                                       int recoveredValue124 = (recoveredValue123 & 15);
                                       int recoveredValue125 = (recoveredValue118 << 4);
                                       int recoveredValue126 = (recoveredValue125 & 240);
                                       int recoveredValue127 = (recoveredValue124 | recoveredValue126);
                                       int recoveredValue128 = (recoveredValue118 & 16776960);
                                       int recoveredValue129 = (recoveredValue127 | recoveredValue128);
                                       int recoveredValue130 = recoveredValue129;
                                       byte[] recoveredValue131 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                       int recoveredValue132 = (recoveredValue130 & 15);
                                       byte recoveredValue133 = (byte)(recoveredValue132);
                                       recoveredValue131[recoveredValue24] = recoveredValue133;
                                       int recoveredValue134 = recoveredValue24 + (1);
                                       int recoveredValue135 = (int)(recoveredValue134);
                                       int recoveredValue136 = (int)(recoveredValue130);
                                       int recoveredValue137 = (int)(recoveredValue134);
                                       recoveredValue24 = recoveredValue135;
                                       recoveredValue25 = recoveredValue136;
                                       recoveredValue26 = recoveredValue137;
                                       continue looprecoveredValue27;
                                    }
                                 }
                                 }
                                 case 2: {
                                 int recoveredValue138 = (recoveredValue25 >>> 8);
                                 int recoveredValue139 = (recoveredValue138 & 15);
                                 int recoveredValue140 = (recoveredValue25 << 4);
                                 int recoveredValue141 = (recoveredValue140 & 4080);
                                 int recoveredValue142 = (recoveredValue139 | recoveredValue141);
                                 int recoveredValue143 = (recoveredValue25 & 16773120);
                                 int recoveredValue144 = (recoveredValue142 | recoveredValue143);
                                 int recoveredValue145 = recoveredValue144;
                                 byte[] recoveredValue146 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                 int recoveredValue147 = (recoveredValue145 & 15);
                                 byte recoveredValue148 = (byte)(recoveredValue147);
                                 recoveredValue146[recoveredValue24] = recoveredValue148;
                                 int recoveredValue149 = recoveredValue24 + (1);
                                 int recoveredValue150 = (int)(recoveredValue149);
                                 int recoveredValue151 = (int)(recoveredValue145);
                                 int recoveredValue152 = (int)(recoveredValue149);
                                 recoveredValue24 = recoveredValue150;
                                 recoveredValue25 = recoveredValue151;
                                 recoveredValue26 = recoveredValue152;
                                 continue looprecoveredValue27;
                                 }
                                 case 3: {
                                 int recoveredValue153 = (recoveredValue25 >>> 12);
                                 int recoveredValue154 = (recoveredValue153 & 15);
                                 int recoveredValue155 = (recoveredValue25 << 4);
                                 int recoveredValue156 = (recoveredValue155 & 65520);
                                 int recoveredValue157 = (recoveredValue154 | recoveredValue156);
                                 int recoveredValue158 = (recoveredValue25 & 16711680);
                                 int recoveredValue159 = (recoveredValue157 | recoveredValue158);
                                 int recoveredValue160 = recoveredValue159;
                                 byte[] recoveredValue161 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                 int recoveredValue162 = (recoveredValue160 & 15);
                                 byte recoveredValue163 = (byte)(recoveredValue162);
                                 recoveredValue161[recoveredValue24] = recoveredValue163;
                                 int recoveredValue164 = recoveredValue24 + (1);
                                 int recoveredValue165 = (int)(recoveredValue164);
                                 int recoveredValue166 = (int)(recoveredValue160);
                                 int recoveredValue167 = (int)(recoveredValue164);
                                 recoveredValue24 = recoveredValue165;
                                 recoveredValue25 = recoveredValue166;
                                 recoveredValue26 = recoveredValue167;
                                 continue looprecoveredValue27;
                                 }
                                 case 4: {
                                 int recoveredValue168 = (recoveredValue25 >>> 16);
                                 int recoveredValue169 = (recoveredValue168 & 15);
                                 int recoveredValue170 = (recoveredValue25 << 4);
                                 int recoveredValue171 = (recoveredValue170 & 1048560);
                                 int recoveredValue172 = (recoveredValue169 | recoveredValue171);
                                 int recoveredValue173 = (recoveredValue25 & 15728640);
                                 int recoveredValue174 = (recoveredValue172 | recoveredValue173);
                                 int recoveredValue175 = recoveredValue174;
                                 byte[] recoveredValue176 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                 int recoveredValue177 = (recoveredValue175 & 15);
                                 byte recoveredValue178 = (byte)(recoveredValue177);
                                 recoveredValue176[recoveredValue24] = recoveredValue178;
                                 int recoveredValue179 = recoveredValue24 + (1);
                                 int recoveredValue180 = (int)(recoveredValue179);
                                 int recoveredValue181 = (int)(recoveredValue175);
                                 int recoveredValue182 = (int)(recoveredValue179);
                                 recoveredValue24 = recoveredValue180;
                                 recoveredValue25 = recoveredValue181;
                                 recoveredValue26 = recoveredValue182;
                                 continue looprecoveredValue27;
                                 }
                                 case 5: {
                                 int recoveredValue183 = (recoveredValue25 >>> 20);
                                 int recoveredValue184 = (recoveredValue183 & 15);
                                 int recoveredValue185 = (recoveredValue25 << 4);
                                 int recoveredValue186 = (recoveredValue185 & 16777200);
                                 int recoveredValue187 = (recoveredValue184 | recoveredValue186);
                                 int recoveredValue188 = recoveredValue187;
                                 byte[] recoveredValue189 = ((com.spire.presentation.packages.spryan)(this)).spr_u2030_;
                                 int recoveredValue190 = (recoveredValue188 & 15);
                                 byte recoveredValue191 = (byte)(recoveredValue190);
                                 recoveredValue189[recoveredValue24] = recoveredValue191;
                                 int recoveredValue192 = recoveredValue24 + (1);
                                 int recoveredValue193 = (int)(recoveredValue192);
                                 int recoveredValue194 = (int)(recoveredValue188);
                                 int recoveredValue195 = (int)(recoveredValue192);
                                 recoveredValue24 = recoveredValue193;
                                 recoveredValue25 = recoveredValue194;
                                 recoveredValue26 = recoveredValue195;
                                 continue looprecoveredValue27;
                                 }
                                 default: {
                                 java.lang.IllegalStateException recoveredValue197 = new java.lang.IllegalStateException();
                                 throw recoveredValue197;
                                 }
                              }
                           } else {
                              int recoveredValue198 = recoveredValue24 + (1);
                              int recoveredValue199 = (int)(recoveredValue198);
                              int recoveredValue200 = (int)(recoveredValue25);
                              int recoveredValue201 = (int)(recoveredValue198);
                              recoveredValue24 = recoveredValue199;
                              recoveredValue25 = recoveredValue200;
                              recoveredValue26 = recoveredValue201;
                              continue looprecoveredValue27;
                           }
                        } else {
                           int recoveredValue202 = recoveredValue108 + (1);
                           if (recoveredValue202 < recoveredValue13) {
                              int recoveredValue203 = (int)(recoveredValue202);
                              recoveredValue108 = recoveredValue203;
                              continue looprecoveredValue109;
                           } else {
                              java.lang.IllegalStateException recoveredValue205 = new java.lang.IllegalStateException();
                              throw recoveredValue205;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue206 = (32768 >>> recoveredValue3);
            int recoveredValue207 = (recoveredValue1 & recoveredValue206);
            if (recoveredValue207 == 0) {
               int recoveredValue208 = recoveredValue3 + (1);
               int recoveredValue209 = (int)(recoveredValue208);
               int recoveredValue210 = (int)(recoveredValue208);
               recoveredValue3 = recoveredValue209;
               recoveredValue4 = recoveredValue210;
               continue looprecoveredValue5;
            } else {
               int recoveredValue211 = this.spr_u2587__u2502_((int)(16));
               int recoveredValue212 = recoveredValue211;
               int recoveredValue213 = (recoveredValue3 * 16);
               int recoveredValue214 = recoveredValue213;
               int recoveredValue215 = 0;
               int recoveredValue216 = (int)(recoveredValue215);
               int recoveredValue217 = (int)(0);
               looprecoveredValue218: while (true) {
                  if (recoveredValue217 >= 16) {
                     int recoveredValue219 = recoveredValue3 + (1);
                     int recoveredValue220 = (int)(recoveredValue219);
                     int recoveredValue221 = (int)(recoveredValue219);
                     recoveredValue3 = recoveredValue220;
                     recoveredValue4 = recoveredValue221;
                     continue looprecoveredValue5;
                  } else {
                     int recoveredValue222 = (32768 >>> recoveredValue216);
                     int recoveredValue223 = (recoveredValue212 & recoveredValue222);
                     joinrecoveredValue224: {
               if (recoveredValue223 == 0) {
                        
                        break joinrecoveredValue224;
                     } else {
                        byte[] recoveredValue226 = ((com.spire.presentation.packages.spryan)(this)).spr_u2031_;
                        int recoveredValue227 = ((com.spire.presentation.packages.spryan)(this)).spr_u2327_;
                        int recoveredValue228 = (recoveredValue227 + 1);
                        ((com.spire.presentation.packages.spryan)(this)).spr_u2327_ = recoveredValue228;
                        int recoveredValue229 = (recoveredValue214 + recoveredValue216);
                        byte recoveredValue230 = (byte)(recoveredValue229);
                        recoveredValue226[recoveredValue227] = recoveredValue230;
                        
                        break joinrecoveredValue224;
                     }
                     }
                     int recoveredValue232 = recoveredValue216 + (1);
                     int recoveredValue233 = (int)(recoveredValue232);
                     int recoveredValue234 = (int)(recoveredValue232);
                     recoveredValue216 = recoveredValue233;
                     recoveredValue217 = recoveredValue234;
                     continue looprecoveredValue218;
                  }
               }
            }
         }
      }
   }

   private int spr_u21A0__u2502_(int arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
      if (recoveredValue0 >= arg0) {
         int recoveredValue1 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue2 = (recoveredValue1 - arg0);
         ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
         int recoveredValue4 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue5 = (recoveredValue3 >>> recoveredValue4);
         int recoveredValue6 = (1 << arg0);
         int recoveredValue7 = (recoveredValue6 - 1);
         int recoveredValue8 = (recoveredValue5 & recoveredValue7);
         return (int)(recoveredValue8);
      } else {
         int recoveredValue9 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
         int recoveredValue10 = (recoveredValue9 << 8);
         int recoveredValue11 = this.spr_u222C__u2502_();
         int recoveredValue12 = (recoveredValue10 | recoveredValue11);
         ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_ = recoveredValue12;
         int recoveredValue13 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue14 = (recoveredValue13 + 8);
         ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue14;
         int recoveredValue15 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue16 = (recoveredValue15 - arg0);
         ((com.spire.presentation.packages.spryan)(this)).spr_u2243_ = recoveredValue16;
         int recoveredValue17 = ((com.spire.presentation.packages.spryan)(this)).spr_u00A7_;
         int recoveredValue18 = ((com.spire.presentation.packages.spryan)(this)).spr_u2243_;
         int recoveredValue19 = (recoveredValue17 >>> recoveredValue18);
         int recoveredValue20 = (1 << arg0);
         int recoveredValue21 = (recoveredValue20 - 1);
         int recoveredValue22 = (recoveredValue19 & recoveredValue21);
         return (int)(recoveredValue22);
      }
   }

   private void spr_u215B__u2501_(int[] arg0, int[] arg1, int[] arg2, byte[] arg3, int arg4, int arg5, int arg6) {
      com.spire.presentation.packages.sproze.spr_u322F__u20E0__u201D_((int[])(arg1), (int)(0));
      com.spire.presentation.packages.sproze.spr_u322F__u20E0__u201D_((int[])(arg0), (int)(0));
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = arg4;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(arg4);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 > arg5) {
            return;
         } else {
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue3);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= arg6) {
                  arg1[recoveredValue5] = recoveredValue4;
                  int recoveredValue13 = (recoveredValue4 + recoveredValue9);
                  arg0[recoveredValue5] = recoveredValue13;
                  int recoveredValue14 = recoveredValue5 + (1);
                  int recoveredValue15 = (recoveredValue4 + recoveredValue9);
                  int recoveredValue16 = (recoveredValue4 + recoveredValue15);
                  int recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = (int)(recoveredValue9);
                  int recoveredValue19 = (int)(recoveredValue17);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue14);
                  recoveredValue3 = recoveredValue18;
                  recoveredValue4 = recoveredValue19;
                  recoveredValue5 = recoveredValue20;
                  recoveredValue6 = recoveredValue21;
                  continue looprecoveredValue7;
               } else {
                  byte recoveredValue22 = arg3[recoveredValue10];
                  int recoveredValue23 = (recoveredValue22 & 255);
                  int recoveredValue28;
                  joinrecoveredValue24: {
            if (recoveredValue23 != recoveredValue5) {
                     recoveredValue28 = (int)(recoveredValue9);
                     break joinrecoveredValue24;
                  } else {
                     int recoveredValue26 = recoveredValue9 + (1);
                     arg2[recoveredValue9] = recoveredValue10;
                     recoveredValue28 = (int)(recoveredValue26);
                     break joinrecoveredValue24;
                  }
                  }
                  int recoveredValue29 = recoveredValue10 + (1);
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue29);
                  int recoveredValue32 = (int)(recoveredValue29);
                  recoveredValue9 = recoveredValue30;
                  recoveredValue10 = recoveredValue31;
                  recoveredValue11 = recoveredValue32;
                  continue looprecoveredValue12;
               }
            }
         }
      }
   }
}
