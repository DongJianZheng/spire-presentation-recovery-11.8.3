package com.spire.presentation.packages;

@sprtea
public class sprtxo extends sprkqo {
   @sprtea
   public short spr_u203B_;
   @sprtea
   public static final int spr_u00A7_ = 151552;
   @sprtea
   public sprwvn spr_u2046_;
   @sprtea
   public int spr_u2122_;
   private static final int spr_u2021_ = 258;
   @sprtea
   public int spr_u2022_;
   @sprtea
   public static final int spr_u00AE_ = 196608;
   @sprtea
   public int spr_u00A9_;
   @sprtea
   public short spr_u2019_;
   @sprtea
   public static final int spr_u00B6_ = 131072;
   @sprtea
   public static final int spr_u201C_ = 65536;
   @sprtea
   public int spr_u2018_;
   @sprtea
   public int spr_u2020_;
   @sprtea
   public int spr_u2026_;
   @sprtea
   public int spr_u203C_;
   @sprtea
   public int[] spr_u201D_;
   @sprtea
   public int spr_u2031_;

   @sprtea
   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u2019_);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u203B_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2122_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u00A9_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2022_);
      switch (this.spr_u203C_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u2018_);
            int[] aint = this.spr_u201D_;
            int i = this.spr_u201D_.length;

            int j;
            for (int i1 = j = 0; i1 < i; i1 = j) {
               sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(aint[j++]);
            }

            for (int k = 0; k < this.spr_u2046_.size(); ) {
               Object object = this.spr_u2046_.get(k);
               k++;
               spr_u2030__u2525_/* $VF was: spr‰┥ */((String)object, sprruo);
            }

            return;
         default:
            throw new IllegalStateException(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pv@`U}Fl@|\u0005HJkQKFjLhQ8QyGt@8S}WkLwK6"));
      }
   }

   @sprtea
   public void spr_u215F__u2524_/* $VF was: spr⅟┤ */(sprdsp sprdsp) {
      this.spr_u2122_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2022_ = 0;
      switch (this.spr_u203C_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            this.spr_u2580__u251D_/* $VF was: spr▀┝ */(sprdsp);
            return;
         default:
            throw new IllegalStateException(
               sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("<}\fk\u0019v\ng\fwIC\u0006`\u001d@\na\u0000c\u001d3\u001dr\u000b\u007f\f3\u001fv\u001b`\u0000|\u0007=")
            );
      }
   }

   @sprtea
   public sprtxo(sprmzo sprmzo, long i) {
      long j = sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u203C_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2020_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2019_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u203B_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2026_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2122_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u00A9_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2022_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      switch (this.spr_u203C_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            this.spr_u2018_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
            int[] aint = new int[this.spr_u2018_];
            boolean flag = true;
            this.spr_u201D_ = aint;
            int k = 0;
            int l;
            int k1 = l = 0;

            for (; k1 < this.spr_u201D_.length; k1 = ++l) {
               int i1 = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
               this.spr_u201D_[l] = i1 & 65535;
               if ((i1 & 65535) <= 32767) {
                  k = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(i1 & 65535, k);
               }
            }

            l = (l = k - 258 + 1) < 0 ? 0 : l;
            k1 = 258;
            this.spr_u2046_ = new sprwvn(l);

            for (int j1 = 258; k1 <= k; k1 = j1) {
               if (sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() >= j + i) {
                  return;
               }

               j1++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2046_, spr_u258C__u2524_/* $VF was: spr▌┤ */(sprmzo));
            }

            return;
         default:
            throw new IllegalStateException(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pv@`U}Fl@|\u0005HJkQKFjLhQ8QyGt@8S}WkLwK6"));
      }
   }

   private static java.lang.String spr_u258C__u2524_(com.spire.presentation.packages.sprmzo arg0) {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2501__u00A9_();
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spreen recoveredValue3 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue4 = ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u25A6_();
      long recoveredValue5 = (long)(recoveredValue2);
      long recoveredValue6 = (recoveredValue4 + recoveredValue5);
      com.spire.presentation.packages.spreen recoveredValue7 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue8 = ((com.spire.presentation.packages.spreen)(recoveredValue7)).spr_u2031__u2013_();
      int recoveredValue9 = (recoveredValue6 > recoveredValue8 ? 1 : recoveredValue6 == recoveredValue8 ? 0 : -1);
      if (recoveredValue9 <= 0) {
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2046__u2514_((int)(recoveredValue2));
         byte[] recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprszca recoveredValue12 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprszca)(recoveredValue12)).spr_u2532__u2518_((byte[])(recoveredValue11));
         return (java.lang.String)(recoveredValue13);
      } else {
         com.spire.presentation.packages.spreen recoveredValue14 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
         long recoveredValue15 = ((com.spire.presentation.packages.spreen)(recoveredValue14)).spr_u2031__u2013_();
         com.spire.presentation.packages.spreen recoveredValue16 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
         long recoveredValue17 = ((com.spire.presentation.packages.spreen)(recoveredValue16)).spr_u25A6_();
         long recoveredValue18 = (recoveredValue15 - recoveredValue17);
         int recoveredValue19 = (int)(recoveredValue18);
         int recoveredValue20 = recoveredValue19;
         byte[] recoveredValue21 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2046__u2514_((int)(recoveredValue20));
         byte[] recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprszca recoveredValue23 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
         java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprszca)(recoveredValue23)).spr_u2532__u2518_((byte[])(recoveredValue22));
         return (java.lang.String)(recoveredValue24);
      }
   }

   private static void spr_u2030__u2525_(java.lang.String arg0, com.spire.presentation.packages.sprruo arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 <= 255)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdrda.spr_u2156__u201C_((java.lang.String)(("={\f39|\u001ag:p\u001bz\u0019gIt\u0005j\u0019{I}\b~\f3\u0000`Ig\u0006|I\u007f\u0006}\u000e="))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprszca recoveredValue5 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprszca)(recoveredValue5)).spr_u2557__u2513_((java.lang.String)(arg0));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue7.length;
      byte recoveredValue9 = (byte)(recoveredValue8);
      ((com.spire.presentation.packages.sprruo)(arg1)).spr_u00AE__u2503_((byte)(recoveredValue9));
      int recoveredValue10 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprruo)(arg1)).spr_u2581__u2513_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue10));
      return;
   }

   private void spr_u2580__u251D_(com.spire.presentation.packages.sprdsp arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2593__u00AC_();
      int[] recoveredValue1 = new int[recoveredValue0];
      int[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue4 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue8 >= recoveredValue10) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2593__u00AC_();
            int recoveredValue12 = (recoveredValue11 & 65535);
            ((com.spire.presentation.packages.sprtxo)(this)).spr_u2018_ = recoveredValue12;
            ((com.spire.presentation.packages.sprtxo)(this)).spr_u201D_ = recoveredValue2;
            ((com.spire.presentation.packages.sprtxo)(this)).spr_u2046_ = recoveredValue5;
            return;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2153__u2326_((int)(recoveredValue7));
            int recoveredValue14 = recoveredValue13;
            java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u253C__u250D_((int)(recoveredValue7));
            java.lang.Integer recoveredValue16 = (java.lang.Integer)(recoveredValue15);
            int recoveredValue17 = ((java.lang.Integer)(recoveredValue16)).intValue();
            int recoveredValue18 = recoveredValue17;
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprtxo)(this)).spr_u201D_;
            int recoveredValue20 = recoveredValue19[recoveredValue14];
            int recoveredValue21 = recoveredValue20;
            if (recoveredValue20 < 258) {
               int recoveredValue22 = (recoveredValue21 & 65535);
               recoveredValue2[recoveredValue18] = recoveredValue22;
               int recoveredValue23 = recoveredValue7 + (1);
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               recoveredValue7 = recoveredValue24;
               recoveredValue8 = recoveredValue25;
               continue looprecoveredValue9;
            } else {
               if (recoveredValue21 <= 32767) {
                  int recoveredValue26 = (recoveredValue21 - 258);
                  int recoveredValue27 = recoveredValue26;
                  com.spire.presentation.packages.sprwvn recoveredValue28 = ((com.spire.presentation.packages.sprtxo)(this)).spr_u2046_;
                  int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                  if (recoveredValue26 < recoveredValue29) {
                     com.spire.presentation.packages.sprwvn recoveredValue30 = ((com.spire.presentation.packages.sprtxo)(this)).spr_u2046_;
                     java.lang.Object recoveredValue31 = ((com.spire.presentation.packages.sprwvn)(recoveredValue30)).get((int)(recoveredValue27));
                     java.lang.String recoveredValue32 = (java.lang.String)(recoveredValue31);
                     java.lang.String recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue5), (java.lang.Object)(recoveredValue33));
                     int recoveredValue35 = recoveredValue34;
                     int recoveredValue36 = (recoveredValue35 + 258);
                     int recoveredValue37 = (recoveredValue36 & 65535);
                     recoveredValue2[recoveredValue18] = recoveredValue37;
                     int recoveredValue38 = recoveredValue7 + (1);
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue7 = recoveredValue39;
                     recoveredValue8 = recoveredValue40;
                     continue looprecoveredValue9;
                  } else {
                     recoveredValue2[recoveredValue18] = 0;
                     int recoveredValue41 = recoveredValue7 + (1);
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue41);
                     recoveredValue7 = recoveredValue42;
                     recoveredValue8 = recoveredValue43;
                     continue looprecoveredValue9;
                  }
               } else {
                  int recoveredValue44 = (recoveredValue21 & 65535);
                  recoveredValue2[recoveredValue18] = recoveredValue44;
                  int recoveredValue45 = recoveredValue7 + (1);
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = (int)(recoveredValue45);
                  recoveredValue7 = recoveredValue46;
                  recoveredValue8 = recoveredValue47;
                  continue looprecoveredValue9;
               }
            }
         }
      }
   }
}
