package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprynd {
   private static final BigInteger spr_u00A9_ = BigInteger.valueOf(1L);
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private static final BigInteger spr_u2018_ = BigInteger.valueOf(0L);
   private SecureRandom spr_u2020_;
   private sprlc spr_u2026_;
   private int spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(2L);
   private boolean spr_u2031_;

   public sprynd(sprlc sprlc) {
      this.spr_u2026_ = sprlc;
   }

   public void spr_u232E__uFE3C_/* $VF was: spr⌮︼ */(sprged sprged) {
      this.spr_u2031_ = true;
      this.spr_u201C_ = sprged.spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
      this.spr_u203C_ = sprged.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2019_ = sprged.spr_u2328__uFE3B_/* $VF was: spr⌨︻ */();
      this.spr_u2020_ = sprged.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u00B6_ = sprged.spr_u257D__uFE3C_/* $VF was: spr╽︼ */();
      if (this.spr_u201C_ < 1024 || this.spr_u201C_ > 3072 || this.spr_u201C_ % 1024 != 0) {
         throw new IllegalArgumentException(
            sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\\Vf\u0017|\u0003u\u00050\u001be\u0005dVr\u00130\u0014u\u0002g\u0013u\u00180G D$Vq\u0018tV#F'D0\u0017~\u00120\u00170\u001be\u001ad\u001f`\u001auV\u007f\u00100G D$"
            )
         );
      }

      if (this.spr_u201C_ == 1024 && this.spr_u203C_ != 160) {
         throw new IllegalArgumentException(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("_;|nbo1yt; -!;wtc;];,; +#/"));
      }

      if (this.spr_u201C_ == 2048 && this.spr_u203C_ != 224 && this.spr_u203C_ != 256) {
         throw new IllegalArgumentException(sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("^V}\u0003c\u00020\u0014uV\"D$V\u007f\u00040D%@0\u0010\u007f\u00040:0K0D B("));
      }

      if (this.spr_u201C_ == 3072 && this.spr_u203C_ != 256) {
         throw new IllegalArgumentException(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("_;|nbo1yt;#.';wtc;];,;\"+&)"));
      }

      if (this.spr_u2026_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8 < this.spr_u203C_) {
         throw new IllegalStateException(
            sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "T\u001fw\u0013c\u00020\u0019e\u0002`\u0003dVc\u001fj\u00130\u0002\u007f\u00190\u0005}\u0017|\u001a0\u0010\u007f\u00040\u0000q\u001ae\u00130\u0019vV^"
            )
         );
      }
   }

   public sprynd() {
      this(new sprlid());
   }

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u2031_ = false;
      this.spr_u201C_ = i;
      this.spr_u203C_ = spr_u215F__uFE3C_/* $VF was: spr⅟︼ */(i);
      this.spr_u2019_ = j;
      this.spr_u2020_ = securerandom;
   }

   public com.spire.presentation.packages.sprcld spr_u2580__uFE3B_() {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprcld recoveredValue1 = this.spr_u253F__uFE3C_();
         return (com.spire.presentation.packages.sprcld)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprcld recoveredValue2 = this.spr_u222D__uFE3C_();
         return (com.spire.presentation.packages.sprcld)(recoveredValue2);
      }
   }

   private static int spr_u215F__uFE3C_(int arg0) {
      if (arg0 <= 1024) {
         return (int)(160);
      } else {
         return (int)(256);
      }
   }

   private com.spire.presentation.packages.sprcld spr_u253F__uFE3C_() {
      byte[] recoveredValue0 = new byte[20];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[20];
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[20];
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = new byte[20];
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
      int recoveredValue9 = (recoveredValue8 - 1);
      int recoveredValue10 = (recoveredValue9 / 160);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
      int recoveredValue13 = (recoveredValue12 / 8);
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprlc recoveredValue16 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
      boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprlid);
      if (!((recoveredValue17 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprafz.spr_u2156__u201C_((java.lang.String)(("s\u0017~V\u007f\u0018|\u000f0\u0003c\u00130%X7=G0\u0010\u007f\u00040\u0011u\u0018u\u0004q\u0002y\u0018wVV?@%0G(@=D0\u0006q\u0004q\u001bu\u0002u\u0004c"))))));
         throw recoveredValue21;
      }
      looprecoveredValue22: while (true) {
         com.spire.presentation.packages.sprynd recoveredValue23 = (com.spire.presentation.packages.sprynd)(this);
         looprecoveredValue24: while (true) {
            java.security.SecureRandom recoveredValue25 = ((com.spire.presentation.packages.sprynd)(recoveredValue23)).spr_u2020_;
            ((java.security.SecureRandom)(recoveredValue25)).nextBytes((byte[])(recoveredValue1));
            com.spire.presentation.packages.sprlc recoveredValue26 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue26), (byte[])(recoveredValue1), (byte[])(recoveredValue3));
            int recoveredValue27 = recoveredValue1.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue5), (int)(0), (int)(recoveredValue27));
            com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue5));
            com.spire.presentation.packages.sprlc recoveredValue28 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue28), (byte[])(recoveredValue5), (byte[])(recoveredValue5));
            int recoveredValue29 = 0;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(0);
            looprecoveredValue32: while (true) {
               int recoveredValue33 = recoveredValue7.length;
               if (recoveredValue31 == recoveredValue33) {
                  byte recoveredValue34 = recoveredValue7[0];
                  int recoveredValue35 = (recoveredValue34 | -128);
                  byte recoveredValue36 = (byte)(recoveredValue35);
                  recoveredValue7[0] = recoveredValue36;
                  byte recoveredValue37 = recoveredValue7[19];
                  int recoveredValue38 = (recoveredValue37 | 1);
                  byte recoveredValue39 = (byte)(recoveredValue38);
                  recoveredValue7[19] = recoveredValue39;
                  java.math.BigInteger recoveredValue41 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue7));
                  java.math.BigInteger recoveredValue42 = recoveredValue41;
                  int recoveredValue43 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2019_;
                  boolean recoveredValue44 = ((java.math.BigInteger)(recoveredValue41)).isProbablePrime((int)(recoveredValue43));
                  if ((recoveredValue44 ? 1 : 0) != 0) {
                     byte[] recoveredValue45 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(recoveredValue1));
                     byte[] recoveredValue46 = recoveredValue45;
                     com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue46));
                     int recoveredValue47 = 0;
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (int)(0);
                     looprecoveredValue50: while (true) {
                        if (recoveredValue49 >= 4096) {
                           continue looprecoveredValue22;
                        } else {
                           int recoveredValue51 = 0;
                           int recoveredValue52 = (int)(recoveredValue51);
                           int recoveredValue53 = (int)(0);
                           looprecoveredValue54: while (true) {
                              if (recoveredValue53 >= recoveredValue11) {
                                 com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue46));
                                 com.spire.presentation.packages.sprlc recoveredValue55 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
                                 com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue55), (byte[])(recoveredValue46), (byte[])(recoveredValue3));
                                 int recoveredValue56 = recoveredValue3.length;
                                 int recoveredValue57 = recoveredValue15.length;
                                 int recoveredValue58 = recoveredValue3.length;
                                 int recoveredValue59 = (recoveredValue11 * recoveredValue58);
                                 int recoveredValue60 = (recoveredValue57 - recoveredValue59);
                                 int recoveredValue61 = (recoveredValue56 - recoveredValue60);
                                 int recoveredValue62 = recoveredValue15.length;
                                 int recoveredValue63 = recoveredValue3.length;
                                 int recoveredValue64 = (recoveredValue11 * recoveredValue63);
                                 int recoveredValue65 = (recoveredValue62 - recoveredValue64);
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(recoveredValue61), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue65));
                                 byte recoveredValue66 = recoveredValue15[0];
                                 int recoveredValue67 = (recoveredValue66 | -128);
                                 byte recoveredValue68 = (byte)(recoveredValue67);
                                 recoveredValue15[0] = recoveredValue68;
                                 java.math.BigInteger recoveredValue70 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue15));
                                 java.math.BigInteger recoveredValue71 = recoveredValue70;
                                 java.math.BigInteger recoveredValue72 = ((java.math.BigInteger)(recoveredValue42)).shiftLeft((int)(1));
                                 java.math.BigInteger recoveredValue73 = ((java.math.BigInteger)(recoveredValue70)).mod((java.math.BigInteger)(recoveredValue72));
                                 java.math.BigInteger recoveredValue74 = com.spire.presentation.packages.sprynd.spr_u00A9_;
                                 java.math.BigInteger recoveredValue75 = ((java.math.BigInteger)(recoveredValue73)).subtract((java.math.BigInteger)(recoveredValue74));
                                 java.math.BigInteger recoveredValue76 = ((java.math.BigInteger)(recoveredValue70)).subtract((java.math.BigInteger)(recoveredValue75));
                                 java.math.BigInteger recoveredValue77 = recoveredValue76;
                                 int recoveredValue78 = ((java.math.BigInteger)(recoveredValue76)).bitLength();
                                 int recoveredValue79 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
                                 if (recoveredValue78 == recoveredValue79) {
                                    int recoveredValue80 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2019_;
                                    boolean recoveredValue81 = ((java.math.BigInteger)(recoveredValue77)).isProbablePrime((int)(recoveredValue80));
                                    if (!((recoveredValue81 ? 1 : 0) == 0)) {
                                       java.security.SecureRandom recoveredValue82 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2020_;
                                       java.math.BigInteger recoveredValue83 = com.spire.presentation.packages.sprynd.spr_u2546__uFE3C_((java.math.BigInteger)(recoveredValue77), (java.math.BigInteger)(recoveredValue42), (java.security.SecureRandom)(recoveredValue82));
                                       java.math.BigInteger recoveredValue84 = recoveredValue83;
                                       com.spire.presentation.packages.sprcld recoveredValue88 = new com.spire.presentation.packages.sprcld((java.math.BigInteger)(recoveredValue77), (java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue84), (com.spire.presentation.packages.sprqld)((new com.spire.presentation.packages.sprqld((byte[])(recoveredValue1), (int)(recoveredValue48)))));
                                       return (com.spire.presentation.packages.sprcld)(recoveredValue88);
                                    }
                                    int recoveredValue89 = recoveredValue48 + (1);
                                    int recoveredValue90 = (int)(recoveredValue89);
                                    int recoveredValue91 = (int)(recoveredValue89);
                                    recoveredValue48 = recoveredValue90;
                                    recoveredValue49 = recoveredValue91;
                                    continue looprecoveredValue50;
                                 } else {
                                    int recoveredValue92 = recoveredValue48 + (1);
                                    int recoveredValue93 = (int)(recoveredValue92);
                                    int recoveredValue94 = (int)(recoveredValue92);
                                    recoveredValue48 = recoveredValue93;
                                    recoveredValue49 = recoveredValue94;
                                    continue looprecoveredValue50;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue46));
                                 com.spire.presentation.packages.sprlc recoveredValue95 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
                                 com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue95), (byte[])(recoveredValue46), (byte[])(recoveredValue3));
                                 int recoveredValue96 = recoveredValue15.length;
                                 int recoveredValue97 = (recoveredValue52 + 1);
                                 int recoveredValue98 = recoveredValue3.length;
                                 int recoveredValue99 = (recoveredValue97 * recoveredValue98);
                                 int recoveredValue100 = (recoveredValue96 - recoveredValue99);
                                 int recoveredValue101 = recoveredValue52 + (1);
                                 int recoveredValue102 = recoveredValue3.length;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue15), (int)(recoveredValue100), (int)(recoveredValue102));
                                 int recoveredValue103 = (int)(recoveredValue101);
                                 int recoveredValue104 = (int)(recoveredValue101);
                                 recoveredValue52 = recoveredValue103;
                                 recoveredValue53 = recoveredValue104;
                                 continue looprecoveredValue54;
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprynd recoveredValue105 = (com.spire.presentation.packages.sprynd)(this);
                     recoveredValue23 = recoveredValue105;
                     continue looprecoveredValue24;
                  }
               } else {
                  byte recoveredValue106 = recoveredValue3[recoveredValue30];
                  byte recoveredValue107 = recoveredValue5[recoveredValue30];
                  int recoveredValue108 = (recoveredValue106 ^ recoveredValue107);
                  byte recoveredValue109 = (byte)(recoveredValue108);
                  int recoveredValue110 = recoveredValue30 + (1);
                  recoveredValue7[recoveredValue30] = recoveredValue109;
                  int recoveredValue111 = (int)(recoveredValue110);
                  int recoveredValue112 = (int)(recoveredValue110);
                  recoveredValue30 = recoveredValue111;
                  recoveredValue31 = recoveredValue112;
                  continue looprecoveredValue32;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprcld spr_u222D__uFE3C_() {
      com.spire.presentation.packages.sprlc recoveredValue0 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2026_;
      com.spire.presentation.packages.sprlc recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprlc)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue2 * 8);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprynd)(this)).spr_u203C_;
      int recoveredValue6 = (recoveredValue5 / 8);
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
      int recoveredValue10 = (recoveredValue9 - 1);
      int recoveredValue11 = (recoveredValue10 / recoveredValue4);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
      int recoveredValue14 = (recoveredValue13 - 1);
      int recoveredValue15 = (recoveredValue14 % recoveredValue4);
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = ((com.spire.presentation.packages.sprlc)(recoveredValue1)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue18 = new byte[recoveredValue17];
      byte[] recoveredValue19 = recoveredValue18;
      looprecoveredValue20: while (true) {
         com.spire.presentation.packages.sprynd recoveredValue21 = (com.spire.presentation.packages.sprynd)(this);
         looprecoveredValue22: while (true) {
            java.security.SecureRandom recoveredValue23 = ((com.spire.presentation.packages.sprynd)(recoveredValue21)).spr_u2020_;
            ((java.security.SecureRandom)(recoveredValue23)).nextBytes((byte[])(recoveredValue8));
            com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue1), (byte[])(recoveredValue8), (byte[])(recoveredValue19));
            java.math.BigInteger recoveredValue25 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue19));
            java.math.BigInteger recoveredValue26 = com.spire.presentation.packages.sprynd.spr_u00A9_;
            int recoveredValue27 = ((com.spire.presentation.packages.sprynd)(this)).spr_u203C_;
            int recoveredValue28 = (recoveredValue27 - 1);
            java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(recoveredValue26)).shiftLeft((int)(recoveredValue28));
            java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue25)).mod((java.math.BigInteger)(recoveredValue29));
            java.math.BigInteger recoveredValue31 = recoveredValue30;
            java.math.BigInteger recoveredValue32 = com.spire.presentation.packages.sprynd.spr_u00A9_;
            int recoveredValue33 = ((com.spire.presentation.packages.sprynd)(this)).spr_u203C_;
            int recoveredValue34 = (recoveredValue33 - 1);
            java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue32)).shiftLeft((int)(recoveredValue34));
            java.math.BigInteger recoveredValue36 = ((java.math.BigInteger)(recoveredValue35)).add((java.math.BigInteger)(recoveredValue31));
            java.math.BigInteger recoveredValue37 = com.spire.presentation.packages.sprynd.spr_u00A9_;
            java.math.BigInteger recoveredValue38 = ((java.math.BigInteger)(recoveredValue36)).add((java.math.BigInteger)(recoveredValue37));
            java.math.BigInteger recoveredValue39 = com.spire.presentation.packages.sprynd.spr_u201D_;
            java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue31)).mod((java.math.BigInteger)(recoveredValue39));
            java.math.BigInteger recoveredValue41 = ((java.math.BigInteger)(recoveredValue38)).subtract((java.math.BigInteger)(recoveredValue40));
            java.math.BigInteger recoveredValue42 = recoveredValue41;
            int recoveredValue43 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2019_;
            boolean recoveredValue44 = ((java.math.BigInteger)(recoveredValue41)).isProbablePrime((int)(recoveredValue43));
            if ((recoveredValue44 ? 1 : 0) != 0) {
               byte[] recoveredValue45 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(recoveredValue8));
               byte[] recoveredValue46 = recoveredValue45;
               int recoveredValue47 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
               int recoveredValue48 = (4 * recoveredValue47);
               int recoveredValue49 = recoveredValue48;
               int recoveredValue50 = 0;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(0);
               looprecoveredValue53: while (true) {
                  if (recoveredValue52 >= recoveredValue49) {
                     continue looprecoveredValue20;
                  } else {
                     java.math.BigInteger recoveredValue54 = com.spire.presentation.packages.sprynd.spr_u2018_;
                     java.math.BigInteger recoveredValue55 = recoveredValue54;
                     int recoveredValue56 = 0;
                     int recoveredValue57 = 0;
                     java.math.BigInteger recoveredValue58 = (java.math.BigInteger)(recoveredValue55);
                     int recoveredValue59 = (int)(recoveredValue56);
                     int recoveredValue60 = (int)(recoveredValue57);
                     int recoveredValue61 = (int)(recoveredValue56);
                     looprecoveredValue62: while (true) {
                        if (recoveredValue61 > recoveredValue12) {
                           java.math.BigInteger recoveredValue63 = com.spire.presentation.packages.sprynd.spr_u00A9_;
                           int recoveredValue64 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
                           int recoveredValue65 = (recoveredValue64 - 1);
                           java.math.BigInteger recoveredValue66 = ((java.math.BigInteger)(recoveredValue63)).shiftLeft((int)(recoveredValue65));
                           java.math.BigInteger recoveredValue67 = ((java.math.BigInteger)(recoveredValue58)).add((java.math.BigInteger)(recoveredValue66));
                           java.math.BigInteger recoveredValue68 = recoveredValue67;
                           java.math.BigInteger recoveredValue69 = ((java.math.BigInteger)(recoveredValue42)).shiftLeft((int)(1));
                           java.math.BigInteger recoveredValue70 = ((java.math.BigInteger)(recoveredValue67)).mod((java.math.BigInteger)(recoveredValue69));
                           java.math.BigInteger recoveredValue71 = recoveredValue70;
                           java.math.BigInteger recoveredValue72 = com.spire.presentation.packages.sprynd.spr_u00A9_;
                           java.math.BigInteger recoveredValue73 = ((java.math.BigInteger)(recoveredValue70)).subtract((java.math.BigInteger)(recoveredValue72));
                           java.math.BigInteger recoveredValue74 = ((java.math.BigInteger)(recoveredValue67)).subtract((java.math.BigInteger)(recoveredValue73));
                           java.math.BigInteger recoveredValue75 = recoveredValue74;
                           int recoveredValue76 = ((java.math.BigInteger)(recoveredValue74)).bitLength();
                           int recoveredValue77 = ((com.spire.presentation.packages.sprynd)(this)).spr_u201C_;
                           if (recoveredValue76 == recoveredValue77) {
                              int recoveredValue78 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2019_;
                              boolean recoveredValue79 = ((java.math.BigInteger)(recoveredValue75)).isProbablePrime((int)(recoveredValue78));
                              if ((recoveredValue79 ? 1 : 0) == 0) {
                                 int recoveredValue80 = recoveredValue51 + (1);
                                 int recoveredValue81 = (int)(recoveredValue80);
                                 int recoveredValue82 = (int)(recoveredValue80);
                                 recoveredValue51 = recoveredValue81;
                                 recoveredValue52 = recoveredValue82;
                                 continue looprecoveredValue53;
                              } else {
                                 int recoveredValue83 = ((com.spire.presentation.packages.sprynd)(this)).spr_u00B6_;
                                 if (recoveredValue83 < 0) {
                                    java.security.SecureRandom recoveredValue84 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2020_;
                                    java.math.BigInteger recoveredValue85 = com.spire.presentation.packages.sprynd.spr_u250D__uFE3C_((java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (java.security.SecureRandom)(recoveredValue84));
                                    java.math.BigInteger recoveredValue86 = recoveredValue85;
                                    com.spire.presentation.packages.sprcld recoveredValue90 = new com.spire.presentation.packages.sprcld((java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue86), (com.spire.presentation.packages.sprqld)((new com.spire.presentation.packages.sprqld((byte[])(recoveredValue8), (int)(recoveredValue51)))));
                                    return (com.spire.presentation.packages.sprcld)(recoveredValue90);
                                 } else {
                                    int recoveredValue91 = ((com.spire.presentation.packages.sprynd)(this)).spr_u00B6_;
                                    java.math.BigInteger recoveredValue92 = com.spire.presentation.packages.sprynd.spr_u215C__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue1), (java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (byte[])(recoveredValue8), (int)(recoveredValue91));
                                    java.math.BigInteger recoveredValue93 = recoveredValue92;
                                    if (recoveredValue92 == null) {
                                       java.security.SecureRandom recoveredValue94 = ((com.spire.presentation.packages.sprynd)(this)).spr_u2020_;
                                       java.math.BigInteger recoveredValue95 = com.spire.presentation.packages.sprynd.spr_u250D__uFE3C_((java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (java.security.SecureRandom)(recoveredValue94));
                                       java.math.BigInteger recoveredValue96 = recoveredValue95;
                                       com.spire.presentation.packages.sprcld recoveredValue100 = new com.spire.presentation.packages.sprcld((java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue96), (com.spire.presentation.packages.sprqld)((new com.spire.presentation.packages.sprqld((byte[])(recoveredValue8), (int)(recoveredValue51)))));
                                       return (com.spire.presentation.packages.sprcld)(recoveredValue100);
                                    } else {
                                       com.spire.presentation.packages.sprcld recoveredValue105 = new com.spire.presentation.packages.sprcld((java.math.BigInteger)(recoveredValue75), (java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue93), (com.spire.presentation.packages.sprqld)((new com.spire.presentation.packages.sprqld((byte[])(recoveredValue8), (int)(recoveredValue51), (int)((((com.spire.presentation.packages.sprynd)(this)).spr_u00B6_))))));
                                       return (com.spire.presentation.packages.sprcld)(recoveredValue105);
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue106 = recoveredValue51 + (1);
                              int recoveredValue107 = (int)(recoveredValue106);
                              int recoveredValue108 = (int)(recoveredValue106);
                              recoveredValue51 = recoveredValue107;
                              recoveredValue52 = recoveredValue108;
                              continue looprecoveredValue53;
                           }
                        } else {
                           com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue46));
                           com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(recoveredValue1), (byte[])(recoveredValue46), (byte[])(recoveredValue19));
                           java.math.BigInteger recoveredValue110 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue19));
                           java.math.BigInteger recoveredValue111 = recoveredValue110;
                           if (recoveredValue59 != recoveredValue12) {
                              int recoveredValue112 = recoveredValue59 + (1);
                              java.math.BigInteger recoveredValue113 = ((java.math.BigInteger)(recoveredValue111)).shiftLeft((int)(recoveredValue60));
                              java.math.BigInteger recoveredValue114 = ((java.math.BigInteger)(recoveredValue58)).add((java.math.BigInteger)(recoveredValue113));
                              java.math.BigInteger recoveredValue115 = recoveredValue114;
                              int recoveredValue116 = (recoveredValue60 + recoveredValue4);
                              int recoveredValue117 = recoveredValue116;
                              java.math.BigInteger recoveredValue118 = (java.math.BigInteger)(recoveredValue115);
                              int recoveredValue119 = (int)(recoveredValue112);
                              int recoveredValue120 = (int)(recoveredValue117);
                              int recoveredValue121 = (int)(recoveredValue112);
                              recoveredValue58 = recoveredValue118;
                              recoveredValue59 = recoveredValue119;
                              recoveredValue60 = recoveredValue120;
                              recoveredValue61 = recoveredValue121;
                              continue looprecoveredValue62;
                           } else {
                              java.math.BigInteger recoveredValue122 = com.spire.presentation.packages.sprynd.spr_u00A9_;
                              java.math.BigInteger recoveredValue123 = ((java.math.BigInteger)(recoveredValue122)).shiftLeft((int)(recoveredValue16));
                              java.math.BigInteger recoveredValue124 = ((java.math.BigInteger)(recoveredValue111)).mod((java.math.BigInteger)(recoveredValue123));
                              java.math.BigInteger recoveredValue125 = recoveredValue124;
                              int recoveredValue126 = recoveredValue59 + (1);
                              java.math.BigInteger recoveredValue127 = ((java.math.BigInteger)(recoveredValue125)).shiftLeft((int)(recoveredValue60));
                              java.math.BigInteger recoveredValue128 = ((java.math.BigInteger)(recoveredValue58)).add((java.math.BigInteger)(recoveredValue127));
                              java.math.BigInteger recoveredValue129 = recoveredValue128;
                              int recoveredValue130 = (recoveredValue60 + recoveredValue4);
                              int recoveredValue131 = recoveredValue130;
                              java.math.BigInteger recoveredValue132 = (java.math.BigInteger)(recoveredValue129);
                              int recoveredValue133 = (int)(recoveredValue126);
                              int recoveredValue134 = (int)(recoveredValue131);
                              int recoveredValue135 = (int)(recoveredValue126);
                              recoveredValue58 = recoveredValue132;
                              recoveredValue59 = recoveredValue133;
                              recoveredValue60 = recoveredValue134;
                              recoveredValue61 = recoveredValue135;
                              continue looprecoveredValue62;
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprynd recoveredValue136 = (com.spire.presentation.packages.sprynd)(this);
               recoveredValue21 = recoveredValue136;
               continue looprecoveredValue22;
            }
         }
      }
   }

   private static java.math.BigInteger spr_u250D__uFE3C_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.security.SecureRandom arg2) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprynd.spr_u2546__uFE3C_((java.math.BigInteger)(arg0), (java.math.BigInteger)(arg1), (java.security.SecureRandom)(arg2));
      return (java.math.BigInteger)(recoveredValue0);
   }

   private static void spr_u3020__uFE3C_(com.spire.presentation.packages.sprlc arg0, byte[] arg1, byte[] arg2) {
      int recoveredValue0 = arg1.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u257E_((byte[])(arg2), (int)(0));
      return;
   }

   private static void spr_u2524__uFE3C_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            return;
         } else {
            byte recoveredValue6 = arg0[recoveredValue3];
            int recoveredValue7 = (recoveredValue6 + 1);
            int recoveredValue8 = (recoveredValue7 & 255);
            byte recoveredValue9 = (byte)(recoveredValue8);
            byte recoveredValue10 = recoveredValue9;
            arg0[recoveredValue3] = recoveredValue10;
            if (recoveredValue10 == 0) {
               int recoveredValue11 = recoveredValue3 + (-1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue3 = recoveredValue12;
               recoveredValue4 = recoveredValue13;
               continue looprecoveredValue5;
            } else {
               return;
            }
         }
      }
   }

   private static java.math.BigInteger spr_u2546__uFE3C_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.security.SecureRandom arg2) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprynd.spr_u00A9_;
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue1)).divide((java.math.BigInteger)(arg1));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = com.spire.presentation.packages.sprynd.spr_u201D_;
      java.math.BigInteger recoveredValue5 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue4));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         java.math.BigInteger recoveredValue8 = com.spire.presentation.packages.sprynd.spr_u201D_;
         java.math.BigInteger recoveredValue9 = com.spire.presentation.packages.sprvpa.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue8), (java.math.BigInteger)(recoveredValue6), (java.security.SecureRandom)(arg2));
         java.math.BigInteger recoveredValue10 = ((java.math.BigInteger)(recoveredValue9)).modPow((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(arg0));
         java.math.BigInteger recoveredValue11 = recoveredValue10;
         int recoveredValue12 = ((java.math.BigInteger)(recoveredValue10)).bitLength();
         if (recoveredValue12 <= 1) {
            continue looprecoveredValue7;
         } else {
            return (java.math.BigInteger)(recoveredValue11);
         }
      }
   }

   private static java.math.BigInteger spr_u215C__uFE3C_(com.spire.presentation.packages.sprlc arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, byte[] arg3, int arg4) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprynd.spr_u00A9_;
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(arg1)).subtract((java.math.BigInteger)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue1)).divide((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = "',','.'^";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.spreoq.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      byte[] recoveredValue6 = com.spire.presentation.packages.sprmma.spr_u250A__u201D_((java.lang.String)(recoveredValue5));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = arg3.length;
      int recoveredValue9 = recoveredValue7.length;
      int recoveredValue10 = (recoveredValue8 + recoveredValue9);
      int recoveredValue11 = (recoveredValue10 + 1);
      int recoveredValue12 = (recoveredValue11 + 2);
      byte[] recoveredValue13 = new byte[recoveredValue12];
      byte[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = arg3.length;
      java.lang.System.arraycopy((java.lang.Object)(arg3), (int)(0), (java.lang.Object)(recoveredValue14), (int)(0), (int)(recoveredValue15));
      int recoveredValue16 = arg3.length;
      int recoveredValue17 = recoveredValue7.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue14), (int)(recoveredValue16), (int)(recoveredValue17));
      int recoveredValue18 = recoveredValue14.length;
      int recoveredValue19 = (recoveredValue18 - 3);
      byte recoveredValue20 = (byte)(arg4);
      recoveredValue14[recoveredValue19] = recoveredValue20;
      int recoveredValue21 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue22 = new byte[recoveredValue21];
      byte[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 1;
      int recoveredValue25 = (int)(recoveredValue24);
      int recoveredValue26 = (int)(1);
      looprecoveredValue27: while (true) {
         if (recoveredValue26 >= 65536) {
            return (java.math.BigInteger)(null);
         } else {
            com.spire.presentation.packages.sprynd.spr_u2524__uFE3C_((byte[])(recoveredValue14));
            com.spire.presentation.packages.sprynd.spr_u3020__uFE3C_((com.spire.presentation.packages.sprlc)(arg0), (byte[])(recoveredValue14), (byte[])(recoveredValue23));
            java.math.BigInteger recoveredValue29 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue23));
            java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue29)).modPow((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(arg1));
            java.math.BigInteger recoveredValue31 = recoveredValue30;
            java.math.BigInteger recoveredValue32 = com.spire.presentation.packages.sprynd.spr_u201D_;
            int recoveredValue33 = ((java.math.BigInteger)(recoveredValue30)).compareTo((java.math.BigInteger)(recoveredValue32));
            if (!(recoveredValue33 < 0)) {
               return (java.math.BigInteger)(recoveredValue31);
            }
            int recoveredValue34 = recoveredValue25 + (1);
            int recoveredValue35 = (int)(recoveredValue34);
            int recoveredValue36 = (int)(recoveredValue34);
            recoveredValue25 = recoveredValue35;
            recoveredValue26 = recoveredValue36;
            continue looprecoveredValue27;
         }
      }
   }
}
