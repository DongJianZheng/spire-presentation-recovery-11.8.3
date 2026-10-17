package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;

public class spread extends AlgorithmParameterGeneratorSpi {
   public SecureRandom spr_u203C_;
   public sprged spr_u201D_;
   public int spr_u2031_ = 1024;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      if (i < 512 || i > 3072) {
         throw new InvalidParameterException(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0014O\u0005S\u0007I\b\u001d\rH\u0013I@_\u0005\u001d\u0006O\u000fP@\bQ\u000f@\u0010@\u000eP\nR")
         );
      }

      if (i <= 1024 && i % 64 != 0) {
         throw new InvalidParameterException(
            sprgkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<[=J!H;GoB:\\;\u000f-JoNoB:C;F?C*\u000f Io\u0019{\u000f-J#@8\u000f~\u001f}\u001boM&[<\u0001")
         );
      }

      if (i > 1024 && i % 1024 != 0) {
         throw new InvalidParameterException(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0014O\u0005S\u0007I\b\u001d\rH\u0013I@_\u0005\u001d\u0001\u001d\rH\fI\tM\fX@R\u0006\u001dQ\rR\t@\\\u0002R\u0016X@\fP\u000fT\u001d\u0002T\u0014NN"
            )
         );
      }

      this.spr_u2031_ = i;
      this.spr_u203C_ = securerandom;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprgkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a \u000f<Z?_ ];J+\u000f\u000eC(@=F;G\"\u007f.].B*[*]\u001c_*LoI ]ok\u001cno_.].B*[*]oH*A*].[&@!\u0001")
      );
   }

   @Override
   public java.security.AlgorithmParameters engineGenerateParameters() {
      int recoveredValue0 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
      if (recoveredValue0 > 1024) {
         com.spire.presentation.packages.sprynd recoveredValue4 = new com.spire.presentation.packages.sprynd((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprtfd())));
         com.spire.presentation.packages.sprynd recoveredValue5 = recoveredValue4;
         java.security.SecureRandom recoveredValue6 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
         if (recoveredValue6 != null) {
            int recoveredValue7 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
            if (recoveredValue7 != 1024) {
               int recoveredValue8 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
               if (recoveredValue8 <= 1024) {
                  int recoveredValue9 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
                  java.security.SecureRandom recoveredValue10 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2532__uFE3C_((int)(recoveredValue9), (int)(20), (java.security.SecureRandom)(recoveredValue10));
                  com.spire.presentation.packages.sprcld recoveredValue11 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue12 = recoveredValue11;
                  try {
                     java.lang.String recoveredValue13 = "DSA";
                     java.lang.String recoveredValue14 = "BC";
                     java.security.AlgorithmParameters recoveredValue15 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
                     java.security.AlgorithmParameters recoveredValue16 = recoveredValue15;
                     java.security.spec.DSAParameterSpec recoveredValue21 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue12)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue12)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue12)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue15)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue21));
                     return (java.security.AlgorithmParameters)(recoveredValue16);
                  } catch (java.lang.Exception recoveredValue22) {
                     java.lang.RuntimeException recoveredValue25 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue22)).getMessage())));
                     throw recoveredValue25;
                  }
               } else {
                  com.spire.presentation.packages.sprged recoveredValue29 = new com.spire.presentation.packages.sprged((int)((((com.spire.presentation.packages.spread)(this)).spr_u2031_)), (int)(256), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue29;
                  com.spire.presentation.packages.sprged recoveredValue30 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue30));
                  com.spire.presentation.packages.sprcld recoveredValue31 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue32 = recoveredValue31;
                  try {
                     java.lang.String recoveredValue33 = "DSA";
                     java.lang.String recoveredValue34 = "BC";
                     java.security.AlgorithmParameters recoveredValue35 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34));
                     java.security.AlgorithmParameters recoveredValue36 = recoveredValue35;
                     java.security.spec.DSAParameterSpec recoveredValue41 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue32)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue32)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue32)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue35)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue41));
                     return (java.security.AlgorithmParameters)(recoveredValue36);
                  } catch (java.lang.Exception recoveredValue42) {
                     java.lang.RuntimeException recoveredValue45 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue42)).getMessage())));
                     throw recoveredValue45;
                  }
               }
            } else {
               com.spire.presentation.packages.sprged recoveredValue48 = new com.spire.presentation.packages.sprged((int)(1024), (int)(160), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue48;
               com.spire.presentation.packages.sprged recoveredValue49 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue49));
               com.spire.presentation.packages.sprcld recoveredValue50 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprcld recoveredValue51 = recoveredValue50;
               try {
                  java.lang.String recoveredValue52 = "DSA";
                  java.lang.String recoveredValue53 = "BC";
                  java.security.AlgorithmParameters recoveredValue54 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue53));
                  java.security.AlgorithmParameters recoveredValue55 = recoveredValue54;
                  java.security.spec.DSAParameterSpec recoveredValue60 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue51)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue51)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue51)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue54)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue60));
                  return (java.security.AlgorithmParameters)(recoveredValue55);
               } catch (java.lang.Exception recoveredValue61) {
                  java.lang.RuntimeException recoveredValue64 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue61)).getMessage())));
                  throw recoveredValue64;
               }
            }
         } else {
            java.security.SecureRandom recoveredValue66 = new java.security.SecureRandom();
            ((com.spire.presentation.packages.spread)(this)).spr_u203C_ = recoveredValue66;
            int recoveredValue67 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
            if (recoveredValue67 != 1024) {
               int recoveredValue68 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
               if (recoveredValue68 <= 1024) {
                  int recoveredValue69 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
                  java.security.SecureRandom recoveredValue70 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2532__uFE3C_((int)(recoveredValue69), (int)(20), (java.security.SecureRandom)(recoveredValue70));
                  com.spire.presentation.packages.sprcld recoveredValue71 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue72 = recoveredValue71;
                  try {
                     java.lang.String recoveredValue73 = "DSA";
                     java.lang.String recoveredValue74 = "BC";
                     java.security.AlgorithmParameters recoveredValue75 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue73), (java.lang.String)(recoveredValue74));
                     java.security.AlgorithmParameters recoveredValue76 = recoveredValue75;
                     java.security.spec.DSAParameterSpec recoveredValue81 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue72)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue72)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue72)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue75)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue81));
                     return (java.security.AlgorithmParameters)(recoveredValue76);
                  } catch (java.lang.Exception recoveredValue82) {
                     java.lang.RuntimeException recoveredValue85 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue82)).getMessage())));
                     throw recoveredValue85;
                  }
               } else {
                  com.spire.presentation.packages.sprged recoveredValue89 = new com.spire.presentation.packages.sprged((int)((((com.spire.presentation.packages.spread)(this)).spr_u2031_)), (int)(256), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue89;
                  com.spire.presentation.packages.sprged recoveredValue90 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue90));
                  com.spire.presentation.packages.sprcld recoveredValue91 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue92 = recoveredValue91;
                  try {
                     java.lang.String recoveredValue93 = "DSA";
                     java.lang.String recoveredValue94 = "BC";
                     java.security.AlgorithmParameters recoveredValue95 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue93), (java.lang.String)(recoveredValue94));
                     java.security.AlgorithmParameters recoveredValue96 = recoveredValue95;
                     java.security.spec.DSAParameterSpec recoveredValue101 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue92)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue92)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue92)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue95)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue101));
                     return (java.security.AlgorithmParameters)(recoveredValue96);
                  } catch (java.lang.Exception recoveredValue102) {
                     java.lang.RuntimeException recoveredValue105 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue102)).getMessage())));
                     throw recoveredValue105;
                  }
               }
            } else {
               com.spire.presentation.packages.sprged recoveredValue108 = new com.spire.presentation.packages.sprged((int)(1024), (int)(160), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue108;
               com.spire.presentation.packages.sprged recoveredValue109 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue109));
               com.spire.presentation.packages.sprcld recoveredValue110 = ((com.spire.presentation.packages.sprynd)(recoveredValue5)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprcld recoveredValue111 = recoveredValue110;
               try {
                  java.lang.String recoveredValue112 = "DSA";
                  java.lang.String recoveredValue113 = "BC";
                  java.security.AlgorithmParameters recoveredValue114 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue112), (java.lang.String)(recoveredValue113));
                  java.security.AlgorithmParameters recoveredValue115 = recoveredValue114;
                  java.security.spec.DSAParameterSpec recoveredValue120 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue111)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue111)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue111)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue114)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue120));
                  return (java.security.AlgorithmParameters)(recoveredValue115);
               } catch (java.lang.Exception recoveredValue121) {
                  java.lang.RuntimeException recoveredValue124 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue121)).getMessage())));
                  throw recoveredValue124;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprynd recoveredValue126 = new com.spire.presentation.packages.sprynd();
         com.spire.presentation.packages.sprynd recoveredValue127 = recoveredValue126;
         java.security.SecureRandom recoveredValue128 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
         if (recoveredValue128 != null) {
            int recoveredValue129 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
            if (recoveredValue129 != 1024) {
               int recoveredValue130 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
               if (recoveredValue130 <= 1024) {
                  int recoveredValue131 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
                  java.security.SecureRandom recoveredValue132 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2532__uFE3C_((int)(recoveredValue131), (int)(20), (java.security.SecureRandom)(recoveredValue132));
                  com.spire.presentation.packages.sprcld recoveredValue133 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue134 = recoveredValue133;
                  try {
                     java.lang.String recoveredValue135 = "DSA";
                     java.lang.String recoveredValue136 = "BC";
                     java.security.AlgorithmParameters recoveredValue137 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue136));
                     java.security.AlgorithmParameters recoveredValue138 = recoveredValue137;
                     java.security.spec.DSAParameterSpec recoveredValue143 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue134)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue134)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue134)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue137)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue143));
                     return (java.security.AlgorithmParameters)(recoveredValue138);
                  } catch (java.lang.Exception recoveredValue144) {
                     java.lang.RuntimeException recoveredValue147 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue144)).getMessage())));
                     throw recoveredValue147;
                  }
               } else {
                  com.spire.presentation.packages.sprged recoveredValue151 = new com.spire.presentation.packages.sprged((int)((((com.spire.presentation.packages.spread)(this)).spr_u2031_)), (int)(256), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue151;
                  com.spire.presentation.packages.sprged recoveredValue152 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue152));
                  com.spire.presentation.packages.sprcld recoveredValue153 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue154 = recoveredValue153;
                  try {
                     java.lang.String recoveredValue155 = "DSA";
                     java.lang.String recoveredValue156 = "BC";
                     java.security.AlgorithmParameters recoveredValue157 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue155), (java.lang.String)(recoveredValue156));
                     java.security.AlgorithmParameters recoveredValue158 = recoveredValue157;
                     java.security.spec.DSAParameterSpec recoveredValue163 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue154)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue154)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue154)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue157)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue163));
                     return (java.security.AlgorithmParameters)(recoveredValue158);
                  } catch (java.lang.Exception recoveredValue164) {
                     java.lang.RuntimeException recoveredValue167 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue164)).getMessage())));
                     throw recoveredValue167;
                  }
               }
            } else {
               com.spire.presentation.packages.sprged recoveredValue170 = new com.spire.presentation.packages.sprged((int)(1024), (int)(160), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue170;
               com.spire.presentation.packages.sprged recoveredValue171 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue171));
               com.spire.presentation.packages.sprcld recoveredValue172 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprcld recoveredValue173 = recoveredValue172;
               try {
                  java.lang.String recoveredValue174 = "DSA";
                  java.lang.String recoveredValue175 = "BC";
                  java.security.AlgorithmParameters recoveredValue176 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue174), (java.lang.String)(recoveredValue175));
                  java.security.AlgorithmParameters recoveredValue177 = recoveredValue176;
                  java.security.spec.DSAParameterSpec recoveredValue182 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue173)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue173)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue173)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue176)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue182));
                  return (java.security.AlgorithmParameters)(recoveredValue177);
               } catch (java.lang.Exception recoveredValue183) {
                  java.lang.RuntimeException recoveredValue186 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue183)).getMessage())));
                  throw recoveredValue186;
               }
            }
         } else {
            java.security.SecureRandom recoveredValue188 = new java.security.SecureRandom();
            ((com.spire.presentation.packages.spread)(this)).spr_u203C_ = recoveredValue188;
            int recoveredValue189 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
            if (recoveredValue189 != 1024) {
               int recoveredValue190 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
               if (recoveredValue190 <= 1024) {
                  int recoveredValue191 = ((com.spire.presentation.packages.spread)(this)).spr_u2031_;
                  java.security.SecureRandom recoveredValue192 = ((com.spire.presentation.packages.spread)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2532__uFE3C_((int)(recoveredValue191), (int)(20), (java.security.SecureRandom)(recoveredValue192));
                  com.spire.presentation.packages.sprcld recoveredValue193 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue194 = recoveredValue193;
                  try {
                     java.lang.String recoveredValue195 = "DSA";
                     java.lang.String recoveredValue196 = "BC";
                     java.security.AlgorithmParameters recoveredValue197 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue195), (java.lang.String)(recoveredValue196));
                     java.security.AlgorithmParameters recoveredValue198 = recoveredValue197;
                     java.security.spec.DSAParameterSpec recoveredValue203 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue194)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue194)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue194)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue197)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue203));
                     return (java.security.AlgorithmParameters)(recoveredValue198);
                  } catch (java.lang.Exception recoveredValue204) {
                     java.lang.RuntimeException recoveredValue207 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue204)).getMessage())));
                     throw recoveredValue207;
                  }
               } else {
                  com.spire.presentation.packages.sprged recoveredValue211 = new com.spire.presentation.packages.sprged((int)((((com.spire.presentation.packages.spread)(this)).spr_u2031_)), (int)(256), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue211;
                  com.spire.presentation.packages.sprged recoveredValue212 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue212));
                  com.spire.presentation.packages.sprcld recoveredValue213 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprcld recoveredValue214 = recoveredValue213;
                  try {
                     java.lang.String recoveredValue215 = "DSA";
                     java.lang.String recoveredValue216 = "BC";
                     java.security.AlgorithmParameters recoveredValue217 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue215), (java.lang.String)(recoveredValue216));
                     java.security.AlgorithmParameters recoveredValue218 = recoveredValue217;
                     java.security.spec.DSAParameterSpec recoveredValue223 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue214)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue214)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue214)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue217)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue223));
                     return (java.security.AlgorithmParameters)(recoveredValue218);
                  } catch (java.lang.Exception recoveredValue224) {
                     java.lang.RuntimeException recoveredValue227 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue224)).getMessage())));
                     throw recoveredValue227;
                  }
               }
            } else {
               com.spire.presentation.packages.sprged recoveredValue230 = new com.spire.presentation.packages.sprged((int)(1024), (int)(160), (int)(80), (java.security.SecureRandom)((((com.spire.presentation.packages.spread)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.spread)(this)).spr_u201D_ = recoveredValue230;
               com.spire.presentation.packages.sprged recoveredValue231 = ((com.spire.presentation.packages.spread)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u232E__uFE3C_((com.spire.presentation.packages.sprged)(recoveredValue231));
               com.spire.presentation.packages.sprcld recoveredValue232 = ((com.spire.presentation.packages.sprynd)(recoveredValue127)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprcld recoveredValue233 = recoveredValue232;
               try {
                  java.lang.String recoveredValue234 = "DSA";
                  java.lang.String recoveredValue235 = "BC";
                  java.security.AlgorithmParameters recoveredValue236 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue234), (java.lang.String)(recoveredValue235));
                  java.security.AlgorithmParameters recoveredValue237 = recoveredValue236;
                  java.security.spec.DSAParameterSpec recoveredValue242 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue233)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue233)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprcld)(recoveredValue233)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue236)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue242));
                  return (java.security.AlgorithmParameters)(recoveredValue237);
               } catch (java.lang.Exception recoveredValue243) {
                  java.lang.RuntimeException recoveredValue246 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue243)).getMessage())));
                  throw recoveredValue246;
               }
            }
         }
      }
   }
}
