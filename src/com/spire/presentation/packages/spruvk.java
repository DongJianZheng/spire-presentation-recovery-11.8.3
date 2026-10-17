package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdfq;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprizk;
import com.spire.presentation.packages.sprkkk;
import com.spire.presentation.packages.sprlsa;
import com.spire.presentation.packages.sprmqk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrsk;
import com.spire.presentation.packages.sprwil;
import java.math.BigInteger;
import java.security.SecureRandom;

public class spruvk {
   private sprgf spr_u00AE_;
   private int spr_u00A9_;
   private static final BigInteger spr_u2019_ = BigInteger.valueOf(0L);
   private static final BigInteger spr_u00B6_ = BigInteger.valueOf(1L);
   private int spr_u201C_;
   private int spr_u2018_;
   private SecureRandom spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(2L);
   private int spr_u2031_;

   public void spr_u253F__u2447_/* $VF was: spr┿⑇ */(sprrsk sprrsk) {
      int i = sprrsk.spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
      int j = sprrsk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      if (i < 1024 || i > 3072 || i % 1024 != 0) {
         throw new IllegalArgumentException(
            sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "]Ng\u000f}\u001bt\u001d1\u0003d\u001deNs\u000b1\ft\u001af\u000bt\u00001_!\\%Np\u0000uN\"^&\\1\u000f\u007f\n1\u000f1\u0003d\u0002e\u0007a\u0002tN~\b1_!\\%"
            )
         );
      }

      if (i == 1024 && j != 160) {
         throw new IllegalArgumentException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rb.706c &brtsb%-1b\u000fb~brrqv"));
      }

      if (i == 2048 && j != 224 && j != 256) {
         throw new IllegalArgumentException(sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("_N|\u001bb\u001a1\ftN#\\%N~\u001c1\\$X1\b~\u001c1\"1S1\\!Z)"));
      }

      if (i == 3072 && j != 256) {
         throw new IllegalArgumentException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rb.706c &bqwub%-1b\u000fb~bprtp"));
      }

      if (this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8 < j) {
         throw new IllegalStateException(
            sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "U\u0007v\u000bb\u001a1\u0001d\u001aa\u001beNb\u0007k\u000b1\u001a~\u00011\u001d|\u000f}\u00021\b~\u001c1\u0018p\u0002d\u000b1\u0001wN_"
            )
         );
      }

      this.spr_u2031_ = i;
      this.spr_u201C_ = j;
      this.spr_u2018_ = sprrsk.spr_u2328__uFE3B_/* $VF was: spr⌨︻ */();
      this.spr_u00A9_ = Math.max(spr_u2550__u2447_/* $VF was: spr═⑇ */(i), (this.spr_u2018_ + 1) / 2);
      this.spr_u2020_ = sprrsk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u203C_ = true;
      this.spr_u2026_ = sprrsk.spr_u257D__uFE3C_/* $VF was: spr╽︼ */();
   }

   public com.spire.presentation.packages.sprmqk spr_u2580__uFE3B_() {
      boolean recoveredValue0 = this.spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprmqk recoveredValue1 = this.spr_u253F__uFE3C_();
         return (com.spire.presentation.packages.sprmqk)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprmqk recoveredValue2 = this.spr_u222D__uFE3C_();
         return (com.spire.presentation.packages.sprmqk)(recoveredValue2);
      }
   }

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u201C_ = spr_u215F__uFE3C_/* $VF was: spr⅟︼ */(this.spr_u2031_ = i);
      this.spr_u2018_ = j;
      this.spr_u00A9_ = Math.max(spr_u2550__u2447_/* $VF was: spr═⑇ */(this.spr_u2031_), (j + 1) / 2);
      this.spr_u2020_ = securerandom;
      this.spr_u203C_ = false;
      this.spr_u2026_ = -1;
   }

   public spruvk(sprgf sprgf) {
      this.spr_u00AE_ = sprgf;
   }

   public spruvk() {
      this(sprkkk.spr_u2500__u2446_/* $VF was: spr─⑆ */());
   }

   private static /* synthetic */ int spr_u2550__u2447_(int arg0) {
        if (arg0 <= 1024) {
            return 40;
        }
        return 48 + 8 * ((arg0 - 1) / 1024);
    }

   private static int spr_u215F__uFE3C_(int arg0) {
      if (arg0 <= 1024) {
         return (int)(160);
      } else {
         return (int)(256);
      }
   }

   private com.spire.presentation.packages.sprmqk spr_u222D__uFE3C_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprgf recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue2 * 8);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.spruvk)(this)).spr_u201C_;
      int recoveredValue6 = (recoveredValue5 / 8);
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
      int recoveredValue10 = (recoveredValue9 - 1);
      int recoveredValue11 = (recoveredValue10 / recoveredValue4);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
      int recoveredValue14 = (recoveredValue13 - 1);
      int recoveredValue15 = (recoveredValue14 % recoveredValue4);
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
      int recoveredValue18 = (recoveredValue17 / 8);
      byte[] recoveredValue19 = new byte[recoveredValue18];
      byte[] recoveredValue20 = recoveredValue19;
      int recoveredValue21 = ((com.spire.presentation.packages.sprgf)(recoveredValue1)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue22 = new byte[recoveredValue21];
      byte[] recoveredValue23 = recoveredValue22;
      looprecoveredValue24: while (true) {
         com.spire.presentation.packages.spruvk recoveredValue25 = (com.spire.presentation.packages.spruvk)(this);
         looprecoveredValue26: while (true) {
            java.security.SecureRandom recoveredValue27 = ((com.spire.presentation.packages.spruvk)(recoveredValue25)).spr_u2020_;
            ((java.security.SecureRandom)(recoveredValue27)).nextBytes((byte[])(recoveredValue8));
            com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue1), (byte[])(recoveredValue8), (byte[])(recoveredValue23), (int)(0));
            java.math.BigInteger recoveredValue29 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue23));
            java.math.BigInteger recoveredValue30 = com.spire.presentation.packages.spruvk.spr_u00B6_;
            int recoveredValue31 = ((com.spire.presentation.packages.spruvk)(this)).spr_u201C_;
            int recoveredValue32 = (recoveredValue31 - 1);
            java.math.BigInteger recoveredValue33 = ((java.math.BigInteger)(recoveredValue30)).shiftLeft((int)(recoveredValue32));
            java.math.BigInteger recoveredValue34 = ((java.math.BigInteger)(recoveredValue29)).mod((java.math.BigInteger)(recoveredValue33));
            java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).setBit((int)(0));
            int recoveredValue36 = ((com.spire.presentation.packages.spruvk)(this)).spr_u201C_;
            int recoveredValue37 = (recoveredValue36 - 1);
            java.math.BigInteger recoveredValue38 = ((java.math.BigInteger)(recoveredValue35)).setBit((int)(recoveredValue37));
            java.math.BigInteger recoveredValue39 = recoveredValue38;
            boolean recoveredValue40 = this.spr_u25A1__u2446_((java.math.BigInteger)(recoveredValue39));
            if ((recoveredValue40 ? 1 : 0) != 0) {
               byte[] recoveredValue41 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue8));
               byte[] recoveredValue42 = recoveredValue41;
               int recoveredValue43 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
               int recoveredValue44 = (4 * recoveredValue43);
               int recoveredValue45 = recoveredValue44;
               int recoveredValue46 = 0;
               int recoveredValue47 = (int)(recoveredValue46);
               int recoveredValue48 = (int)(0);
               looprecoveredValue49: while (true) {
                  if (recoveredValue48 >= recoveredValue45) {
                     continue looprecoveredValue24;
                  } else {
                     int recoveredValue50 = 1;
                     int recoveredValue51 = (int)(recoveredValue50);
                     int recoveredValue52 = (int)(1);
                     looprecoveredValue53: while (true) {
                        if (recoveredValue52 > recoveredValue12) {
                           int recoveredValue54 = recoveredValue20.length;
                           int recoveredValue55 = recoveredValue23.length;
                           int recoveredValue56 = (recoveredValue12 * recoveredValue55);
                           int recoveredValue57 = (recoveredValue54 - recoveredValue56);
                           int recoveredValue58 = recoveredValue57;
                           com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue42));
                           com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue1), (byte[])(recoveredValue42), (byte[])(recoveredValue23), (int)(0));
                           int recoveredValue59 = recoveredValue23.length;
                           int recoveredValue60 = (recoveredValue59 - recoveredValue58);
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue23), (int)(recoveredValue60), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue58));
                           byte recoveredValue61 = recoveredValue20[0];
                           int recoveredValue62 = (recoveredValue61 | -128);
                           byte recoveredValue63 = (byte)(recoveredValue62);
                           recoveredValue20[0] = recoveredValue63;
                           java.math.BigInteger recoveredValue65 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue20));
                           java.math.BigInteger recoveredValue66 = recoveredValue65;
                           java.math.BigInteger recoveredValue67 = ((java.math.BigInteger)(recoveredValue39)).shiftLeft((int)(1));
                           java.math.BigInteger recoveredValue68 = ((java.math.BigInteger)(recoveredValue65)).mod((java.math.BigInteger)(recoveredValue67));
                           java.math.BigInteger recoveredValue69 = com.spire.presentation.packages.spruvk.spr_u00B6_;
                           java.math.BigInteger recoveredValue70 = ((java.math.BigInteger)(recoveredValue68)).subtract((java.math.BigInteger)(recoveredValue69));
                           java.math.BigInteger recoveredValue71 = ((java.math.BigInteger)(recoveredValue65)).subtract((java.math.BigInteger)(recoveredValue70));
                           java.math.BigInteger recoveredValue72 = recoveredValue71;
                           int recoveredValue73 = ((java.math.BigInteger)(recoveredValue71)).bitLength();
                           int recoveredValue74 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
                           if (recoveredValue73 == recoveredValue74) {
                              boolean recoveredValue75 = this.spr_u25A1__u2446_((java.math.BigInteger)(recoveredValue72));
                              if ((recoveredValue75 ? 1 : 0) == 0) {
                                 int recoveredValue76 = recoveredValue47 + (1);
                                 int recoveredValue77 = (int)(recoveredValue76);
                                 int recoveredValue78 = (int)(recoveredValue76);
                                 recoveredValue47 = recoveredValue77;
                                 recoveredValue48 = recoveredValue78;
                                 continue looprecoveredValue49;
                              } else {
                                 int recoveredValue79 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2026_;
                                 if (recoveredValue79 < 0) {
                                    java.security.SecureRandom recoveredValue80 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2020_;
                                    java.math.BigInteger recoveredValue81 = com.spire.presentation.packages.spruvk.spr_u250D__uFE3C_((java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (java.security.SecureRandom)(recoveredValue80));
                                    java.math.BigInteger recoveredValue82 = recoveredValue81;
                                    com.spire.presentation.packages.sprmqk recoveredValue86 = new com.spire.presentation.packages.sprmqk((java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (java.math.BigInteger)(recoveredValue82), (com.spire.presentation.packages.sprizk)((new com.spire.presentation.packages.sprizk((byte[])(recoveredValue8), (int)(recoveredValue47)))));
                                    return (com.spire.presentation.packages.sprmqk)(recoveredValue86);
                                 } else {
                                    int recoveredValue87 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2026_;
                                    java.math.BigInteger recoveredValue88 = com.spire.presentation.packages.spruvk.spr_u232E__u2447_((com.spire.presentation.packages.sprgf)(recoveredValue1), (java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (byte[])(recoveredValue8), (int)(recoveredValue87));
                                    java.math.BigInteger recoveredValue89 = recoveredValue88;
                                    if (recoveredValue88 == null) {
                                       java.security.SecureRandom recoveredValue90 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2020_;
                                       java.math.BigInteger recoveredValue91 = com.spire.presentation.packages.spruvk.spr_u250D__uFE3C_((java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (java.security.SecureRandom)(recoveredValue90));
                                       java.math.BigInteger recoveredValue92 = recoveredValue91;
                                       com.spire.presentation.packages.sprmqk recoveredValue96 = new com.spire.presentation.packages.sprmqk((java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (java.math.BigInteger)(recoveredValue92), (com.spire.presentation.packages.sprizk)((new com.spire.presentation.packages.sprizk((byte[])(recoveredValue8), (int)(recoveredValue47)))));
                                       return (com.spire.presentation.packages.sprmqk)(recoveredValue96);
                                    } else {
                                       com.spire.presentation.packages.sprmqk recoveredValue101 = new com.spire.presentation.packages.sprmqk((java.math.BigInteger)(recoveredValue72), (java.math.BigInteger)(recoveredValue39), (java.math.BigInteger)(recoveredValue89), (com.spire.presentation.packages.sprizk)((new com.spire.presentation.packages.sprizk((byte[])(recoveredValue8), (int)(recoveredValue47), (int)((((com.spire.presentation.packages.spruvk)(this)).spr_u2026_))))));
                                       return (com.spire.presentation.packages.sprmqk)(recoveredValue101);
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue102 = recoveredValue47 + (1);
                              int recoveredValue103 = (int)(recoveredValue102);
                              int recoveredValue104 = (int)(recoveredValue102);
                              recoveredValue47 = recoveredValue103;
                              recoveredValue48 = recoveredValue104;
                              continue looprecoveredValue49;
                           }
                        } else {
                           com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue42));
                           int recoveredValue105 = recoveredValue20.length;
                           int recoveredValue106 = recoveredValue23.length;
                           int recoveredValue107 = recoveredValue51 + (1);
                           int recoveredValue108 = (recoveredValue51 * recoveredValue106);
                           int recoveredValue109 = (recoveredValue105 - recoveredValue108);
                           com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue1), (byte[])(recoveredValue42), (byte[])(recoveredValue20), (int)(recoveredValue109));
                           int recoveredValue110 = (int)(recoveredValue107);
                           int recoveredValue111 = (int)(recoveredValue107);
                           recoveredValue51 = recoveredValue110;
                           recoveredValue52 = recoveredValue111;
                           continue looprecoveredValue53;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spruvk recoveredValue112 = (com.spire.presentation.packages.spruvk)(this);
               recoveredValue25 = recoveredValue112;
               continue looprecoveredValue26;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprmqk spr_u253F__uFE3C_() {
      byte[] recoveredValue0 = new byte[20];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[20];
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[20];
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = new byte[20];
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
      int recoveredValue9 = (recoveredValue8 - 1);
      int recoveredValue10 = (recoveredValue9 / 160);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
      int recoveredValue13 = (recoveredValue12 / 8);
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprgf recoveredValue16 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
      boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprwil);
      if (!((recoveredValue17 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdfq.spr_u2156__u201C_((java.lang.String)(("r\u000f\u007fN~\u0000}\u00171\u001bb\u000b1=Y/<_1\b~\u001c1\tt\u0000t\u001cp\u001ax\u0000vNW'A=1_)X<\\1\u001ep\u001cp\u0003t\u001at\u001cb"))))));
         throw recoveredValue21;
      }
      looprecoveredValue22: while (true) {
         com.spire.presentation.packages.spruvk recoveredValue23 = (com.spire.presentation.packages.spruvk)(this);
         looprecoveredValue24: while (true) {
            java.security.SecureRandom recoveredValue25 = ((com.spire.presentation.packages.spruvk)(recoveredValue23)).spr_u2020_;
            ((java.security.SecureRandom)(recoveredValue25)).nextBytes((byte[])(recoveredValue1));
            com.spire.presentation.packages.sprgf recoveredValue26 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
            com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue26), (byte[])(recoveredValue1), (byte[])(recoveredValue3), (int)(0));
            int recoveredValue27 = recoveredValue1.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue5), (int)(0), (int)(recoveredValue27));
            com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue5));
            com.spire.presentation.packages.sprgf recoveredValue28 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
            com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue28), (byte[])(recoveredValue5), (byte[])(recoveredValue5), (int)(0));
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
                  boolean recoveredValue43 = this.spr_u25A1__u2446_((java.math.BigInteger)(recoveredValue42));
                  if ((recoveredValue43 ? 1 : 0) != 0) {
                     byte[] recoveredValue44 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue1));
                     byte[] recoveredValue45 = recoveredValue44;
                     com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue45));
                     int recoveredValue46 = 0;
                     int recoveredValue47 = (int)(recoveredValue46);
                     int recoveredValue48 = (int)(0);
                     looprecoveredValue49: while (true) {
                        if (recoveredValue48 >= 4096) {
                           continue looprecoveredValue22;
                        } else {
                           int recoveredValue50 = 1;
                           int recoveredValue51 = (int)(recoveredValue50);
                           int recoveredValue52 = (int)(1);
                           looprecoveredValue53: while (true) {
                              if (recoveredValue52 > recoveredValue11) {
                                 int recoveredValue54 = recoveredValue15.length;
                                 int recoveredValue55 = recoveredValue3.length;
                                 int recoveredValue56 = (recoveredValue11 * recoveredValue55);
                                 int recoveredValue57 = (recoveredValue54 - recoveredValue56);
                                 int recoveredValue58 = recoveredValue57;
                                 com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue45));
                                 com.spire.presentation.packages.sprgf recoveredValue59 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
                                 com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue59), (byte[])(recoveredValue45), (byte[])(recoveredValue3), (int)(0));
                                 int recoveredValue60 = recoveredValue3.length;
                                 int recoveredValue61 = (recoveredValue60 - recoveredValue58);
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(recoveredValue61), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue58));
                                 byte recoveredValue62 = recoveredValue15[0];
                                 int recoveredValue63 = (recoveredValue62 | -128);
                                 byte recoveredValue64 = (byte)(recoveredValue63);
                                 recoveredValue15[0] = recoveredValue64;
                                 java.math.BigInteger recoveredValue66 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue15));
                                 java.math.BigInteger recoveredValue67 = recoveredValue66;
                                 java.math.BigInteger recoveredValue68 = ((java.math.BigInteger)(recoveredValue42)).shiftLeft((int)(1));
                                 java.math.BigInteger recoveredValue69 = ((java.math.BigInteger)(recoveredValue66)).mod((java.math.BigInteger)(recoveredValue68));
                                 java.math.BigInteger recoveredValue70 = com.spire.presentation.packages.spruvk.spr_u00B6_;
                                 java.math.BigInteger recoveredValue71 = ((java.math.BigInteger)(recoveredValue69)).subtract((java.math.BigInteger)(recoveredValue70));
                                 java.math.BigInteger recoveredValue72 = ((java.math.BigInteger)(recoveredValue66)).subtract((java.math.BigInteger)(recoveredValue71));
                                 java.math.BigInteger recoveredValue73 = recoveredValue72;
                                 int recoveredValue74 = ((java.math.BigInteger)(recoveredValue72)).bitLength();
                                 int recoveredValue75 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2031_;
                                 if (recoveredValue74 == recoveredValue75) {
                                    boolean recoveredValue76 = this.spr_u25A1__u2446_((java.math.BigInteger)(recoveredValue73));
                                    if (!((recoveredValue76 ? 1 : 0) == 0)) {
                                       java.security.SecureRandom recoveredValue77 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2020_;
                                       java.math.BigInteger recoveredValue78 = com.spire.presentation.packages.spruvk.spr_u2546__uFE3C_((java.math.BigInteger)(recoveredValue73), (java.math.BigInteger)(recoveredValue42), (java.security.SecureRandom)(recoveredValue77));
                                       java.math.BigInteger recoveredValue79 = recoveredValue78;
                                       com.spire.presentation.packages.sprmqk recoveredValue83 = new com.spire.presentation.packages.sprmqk((java.math.BigInteger)(recoveredValue73), (java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue79), (com.spire.presentation.packages.sprizk)((new com.spire.presentation.packages.sprizk((byte[])(recoveredValue1), (int)(recoveredValue47)))));
                                       return (com.spire.presentation.packages.sprmqk)(recoveredValue83);
                                    }
                                    int recoveredValue84 = recoveredValue47 + (1);
                                    int recoveredValue85 = (int)(recoveredValue84);
                                    int recoveredValue86 = (int)(recoveredValue84);
                                    recoveredValue47 = recoveredValue85;
                                    recoveredValue48 = recoveredValue86;
                                    continue looprecoveredValue49;
                                 } else {
                                    int recoveredValue87 = recoveredValue47 + (1);
                                    int recoveredValue88 = (int)(recoveredValue87);
                                    int recoveredValue89 = (int)(recoveredValue87);
                                    recoveredValue47 = recoveredValue88;
                                    recoveredValue48 = recoveredValue89;
                                    continue looprecoveredValue49;
                                 }
                              } else {
                                 com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue45));
                                 com.spire.presentation.packages.sprgf recoveredValue90 = ((com.spire.presentation.packages.spruvk)(this)).spr_u00AE_;
                                 int recoveredValue91 = recoveredValue15.length;
                                 int recoveredValue92 = recoveredValue3.length;
                                 int recoveredValue93 = recoveredValue51 + (1);
                                 int recoveredValue94 = (recoveredValue51 * recoveredValue92);
                                 int recoveredValue95 = (recoveredValue91 - recoveredValue94);
                                 com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(recoveredValue90), (byte[])(recoveredValue45), (byte[])(recoveredValue15), (int)(recoveredValue95));
                                 int recoveredValue96 = (int)(recoveredValue93);
                                 int recoveredValue97 = (int)(recoveredValue93);
                                 recoveredValue51 = recoveredValue96;
                                 recoveredValue52 = recoveredValue97;
                                 continue looprecoveredValue53;
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spruvk recoveredValue98 = (com.spire.presentation.packages.spruvk)(this);
                     recoveredValue23 = recoveredValue98;
                     continue looprecoveredValue24;
                  }
               } else {
                  byte recoveredValue99 = recoveredValue3[recoveredValue30];
                  byte recoveredValue100 = recoveredValue5[recoveredValue30];
                  int recoveredValue101 = (recoveredValue99 ^ recoveredValue100);
                  byte recoveredValue102 = (byte)(recoveredValue101);
                  int recoveredValue103 = recoveredValue30 + (1);
                  recoveredValue7[recoveredValue30] = recoveredValue102;
                  int recoveredValue104 = (int)(recoveredValue103);
                  int recoveredValue105 = (int)(recoveredValue103);
                  recoveredValue30 = recoveredValue104;
                  recoveredValue31 = recoveredValue105;
                  continue looprecoveredValue32;
               }
            }
         }
      }
   }

   private boolean spr_u25A1__u2446_(java.math.BigInteger arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.spruvk)(this)).spr_u2018_;
      boolean recoveredValue1 = ((java.math.BigInteger)(arg0)).isProbablePrime((int)(recoveredValue0));
      return recoveredValue1;
   }

   private static void spr_u2517__u233C_(com.spire.presentation.packages.sprgf arg0, byte[] arg1, byte[] arg2, int arg3) {
      int recoveredValue0 = arg1.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u257E_((byte[])(arg2), (int)(arg3));
      return;
   }

   private static java.math.BigInteger spr_u250D__uFE3C_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.security.SecureRandom arg2) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.spruvk.spr_u2546__uFE3C_((java.math.BigInteger)(arg0), (java.math.BigInteger)(arg1), (java.security.SecureRandom)(arg2));
      return (java.math.BigInteger)(recoveredValue0);
   }

   private static java.math.BigInteger spr_u232E__u2447_(com.spire.presentation.packages.sprgf arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, byte[] arg3, int arg4) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.spruvk.spr_u00B6_;
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(arg1)).subtract((java.math.BigInteger)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue1)).divide((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = "uuuuuwu\u0007";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprlsa.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      byte[] recoveredValue6 = com.spire.presentation.packages.sprfqe.spr_uFE3B__u222D_((java.lang.String)(recoveredValue5));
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
      int recoveredValue21 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue22 = new byte[recoveredValue21];
      byte[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 1;
      int recoveredValue25 = (int)(recoveredValue24);
      int recoveredValue26 = (int)(1);
      looprecoveredValue27: while (true) {
         if (recoveredValue26 >= 65536) {
            return (java.math.BigInteger)(null);
         } else {
            com.spire.presentation.packages.spruvk.spr_u2524__uFE3C_((byte[])(recoveredValue14));
            com.spire.presentation.packages.spruvk.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(recoveredValue14), (byte[])(recoveredValue23), (int)(0));
            java.math.BigInteger recoveredValue29 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue23));
            java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue29)).modPow((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(arg1));
            java.math.BigInteger recoveredValue31 = recoveredValue30;
            java.math.BigInteger recoveredValue32 = com.spire.presentation.packages.spruvk.spr_u201D_;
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
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.spruvk.spr_u00B6_;
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue1)).divide((java.math.BigInteger)(arg1));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = com.spire.presentation.packages.spruvk.spr_u201D_;
      java.math.BigInteger recoveredValue5 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue4));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         java.math.BigInteger recoveredValue8 = com.spire.presentation.packages.spruvk.spr_u201D_;
         java.math.BigInteger recoveredValue9 = com.spire.presentation.packages.sprhdf.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue8), (java.math.BigInteger)(recoveredValue6), (java.security.SecureRandom)(arg2));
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
}
