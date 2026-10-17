package com.spire.presentation.packages;

public class sprhjr extends sprgnr {
   public int spr_u203B_;
   private static final int spr_u00A7_ = 258;
   public int spr_u2046_;
   public static final int spr_u2122_ = 151552;
   public static final int spr_u2021_ = 131072;
   public short spr_u2022_;
   public static final int spr_u00AE_ = 65536;
   public int spr_u00A9_;
   public int spr_u2019_;
   public sprwvn spr_u00B6_;
   public int[] spr_u201C_;
   public short spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public static final int spr_u201D_ = 196608;
   public int spr_u2031_;

   public sprhjr(sprmzo sprmzo) {
      this.spr_u2019_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203B_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2022_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2018_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2020_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2026_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2046_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u00A9_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      switch (this.spr_u2019_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            this.spr_u2031_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            int[] aint = new int[this.spr_u2031_];
            boolean flag = true;
            this.spr_u201C_ = aint;
            int i = 0;
            int a;
            int i1 = a = 0;

            for (; i1 < this.spr_u201C_.length; i1 = ++a) {
               int ax = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
               this.spr_u201C_[a] = ax & 65535;
               if ((ax & 65535) <= 32767) {
                  i = Math.max(ax & 65535, i);
               }
            }

            a = (a = i - 258 + 1) < 0 ? 0 : a;
            i1 = 0;
            this.spr_u00B6_ = new sprwvn(a);

            for (int l = 0; i1 < a; i1 = l) {
               l++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, spr_u258C__u2524_/* $VF was: spr▌┤ */(sprmzo));
            }

            return;
         default:
            throw new IllegalStateException(
               sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ",L\u001cZ\tG\u001aV\u001cFYr\u0016Q\rq\u001aP\u0010R\r\u0002\rC\u001bN\u001c\u0002\u000fG\u000bQ\u0010M\u0017\f"
               )
            );
      }
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2019_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203B_);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2022_);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2018_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2046_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u00A9_);
      switch (this.spr_u2019_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2031_);
            int[] a = this.spr_u201C_;
            int i = this.spr_u201C_.length;

            int ax;
            for (int i1 = ax = 0; i1 < i; i1 = ax) {
               sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)a[ax++]);
            }

int k; // recovered missing int local from for initializer
            for (int l = k = 0; l < this.spr_u00B6_.size(); l = k) {
               Object object = this.spr_u00B6_.get(k);
               k++;
               spr_u224B__u2541_/* $VF was: spr≋╁ */((String)object, sprfgja);
            }

            return;
         default:
            throw new IllegalStateException(
               sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\tf\u001fs\u0002`\u0013f\u0003#7l\u0014w4`\u0015j\u0017wGw\u0006a\u000bfGu\u0002q\u0014j\bmI")
            );
      }
   }

   public void spr_u215F__u2524_/* $VF was: spr⅟┤ */(sprdsp sprdsp) {
      this.spr_u2026_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2046_ = 0;
      this.spr_u00A9_ = 0;
      switch (this.spr_u2019_) {
         case 65536:
         case 196608:
            return;
         case 131072:
            this.spr_u2580__u251D_/* $VF was: spr▀┝ */(sprdsp);
            return;
         default:
            throw new IllegalStateException(
               sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\tf\u001fs\u0002`\u0013f\u0003#7l\u0014w4`\u0015j\u0017wGw\u0006a\u000bfGu\u0002q\u0014j\bmI")
            );
      }
   }

   private static java.lang.String spr_u258C__u2524_(com.spire.presentation.packages.sprmzo arg0) {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2501__u00A9_();
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2046__u2514_((int)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprszca recoveredValue3 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprszca)(recoveredValue3)).spr_u2532__u2518_((byte[])(recoveredValue2));
      return recoveredValue4;
   }

   private static void spr_u224B__u2541_(java.lang.String arg0, com.spire.presentation.packages.sprfgja arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 <= 255)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprbeea.spr_u2156__u201C_((java.lang.String)(("-J\u001c\u0002)M\nV*A\u000bK\tVYE\u0015[\tJYL\u0018O\u001c\u0002\u0010QYV\u0016MYN\u0016L\u001e\f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprszca recoveredValue5 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprszca)(recoveredValue5)).spr_u2557__u2513_((java.lang.String)(arg0));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue7.length;
      byte recoveredValue9 = (byte)(recoveredValue8);
      ((com.spire.presentation.packages.sprfgja)(arg1)).spr_u00AE__u2503_((byte)(recoveredValue9));
      int recoveredValue10 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprfgja)(arg1)).spr_u2581__u2513_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue10));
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
            ((com.spire.presentation.packages.sprhjr)(this)).spr_u2031_ = recoveredValue12;
            ((com.spire.presentation.packages.sprhjr)(this)).spr_u201C_ = recoveredValue2;
            ((com.spire.presentation.packages.sprhjr)(this)).spr_u00B6_ = recoveredValue5;
            return;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2153__u2326_((int)(recoveredValue7));
            int recoveredValue14 = recoveredValue13;
            java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u253C__u250D_((int)(recoveredValue7));
            java.lang.Integer recoveredValue16 = (java.lang.Integer)(recoveredValue15);
            int recoveredValue17 = ((java.lang.Integer)(recoveredValue16)).intValue();
            int recoveredValue18 = recoveredValue17;
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprhjr)(this)).spr_u201C_;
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
                  com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprhjr)(this)).spr_u00B6_;
                  int recoveredValue27 = (recoveredValue21 - 258);
                  java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).get((int)(recoveredValue27));
                  java.lang.String recoveredValue29 = (java.lang.String)(recoveredValue28);
                  java.lang.String recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue5), (java.lang.Object)(recoveredValue30));
                  int recoveredValue32 = recoveredValue31;
                  int recoveredValue33 = (recoveredValue32 + 258);
                  int recoveredValue34 = (recoveredValue33 & 65535);
                  recoveredValue2[recoveredValue18] = recoveredValue34;
                  int recoveredValue35 = recoveredValue7 + (1);
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue35);
                  recoveredValue7 = recoveredValue36;
                  recoveredValue8 = recoveredValue37;
                  continue looprecoveredValue9;
               } else {
                  int recoveredValue38 = (recoveredValue21 & 65535);
                  recoveredValue2[recoveredValue18] = recoveredValue38;
                  int recoveredValue39 = recoveredValue7 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue7 = recoveredValue40;
                  recoveredValue8 = recoveredValue41;
                  continue looprecoveredValue9;
               }
            }
         }
      }
   }
}
