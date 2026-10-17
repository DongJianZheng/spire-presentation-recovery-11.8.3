package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;

public class sprwyj extends sprnij {
   public int spr_u203C_ = 2048;
   public sprrsk spr_u201D_;
   public SecureRandom spr_u2031_;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      if (i < 512 || i > 3072) {
         throw new InvalidParameterException(sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001en\u000fr\rh\u0002<\u0007i\u0019hJ~\u000f<\fn\u0005qJ)[.J1J/Z+X"));
      }

      if (i <= 1024 && i % 64 != 0) {
         throw new InvalidParameterException(
            sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Q\u0014P\u0005L\u0007V\b\u0002\rW\u0013V@@\u0005\u0002\u0001\u0002\rW\fV\tR\fG@M\u0006\u0002V\u0016@@\u0005N\u000fU@\u0013P\u0010T\u0002\u0002K\u0014QN"
            )
         );
      }

      if (i > 1024 && i % 1024 != 0) {
         throw new InvalidParameterException(
            sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "o\u001en\u000fr\rh\u0002<\u0007i\u0019hJ~\u000f<\u000b<\u0007i\u0006h\u0003l\u0006yJs\f<[,X(J}\bs\u001cyJ-Z.^<\bu\u001eoD"
            )
         );
      }

      this.spr_u203C_ = i;
      this.spr_u2031_ = securerandom;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ".M@Q\u0015R\u0010M\u0012V\u0005F@c\fE\u000fP\tV\bO0C\u0012C\rG\u0014G\u0012q\u0010G\u0003\u0002\u0006M\u0012\u0002$q!\u0002\u0010C\u0012C\rG\u0014G\u0012\u0002\u0007G\u000eG\u0012C\u0014K\u000fLN"
         )
      );
   }

   @Override
   public java.security.AlgorithmParameters engineGenerateParameters() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
      if (recoveredValue0 > 1024) {
         com.spire.presentation.packages.spruvk recoveredValue3 = new com.spire.presentation.packages.spruvk((com.spire.presentation.packages.sprgf)((com.spire.presentation.packages.sprohl.spr_u258F__u2449_())));
         com.spire.presentation.packages.spruvk recoveredValue4 = recoveredValue3;
         java.security.SecureRandom recoveredValue5 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
         if (recoveredValue5 != null) {
            int recoveredValue6 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            int recoveredValue7 = com.spire.presentation.packages.sprfsj.spr_u2031__u233E_((int)(recoveredValue6));
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            if (recoveredValue9 != 1024) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
               if (recoveredValue10 <= 1024) {
                  int recoveredValue11 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue12 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2532__uFE3C_((int)(recoveredValue11), (int)(recoveredValue8), (java.security.SecureRandom)(recoveredValue12));
                  com.spire.presentation.packages.sprmqk recoveredValue13 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue14 = recoveredValue13;
                  try {
                     java.lang.String recoveredValue15 = "DSA";
                     java.security.AlgorithmParameters recoveredValue16 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue15));
                     java.security.AlgorithmParameters recoveredValue17 = recoveredValue16;
                     java.security.spec.DSAParameterSpec recoveredValue22 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue14)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue14)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue14)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue16)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue22));
                     return (java.security.AlgorithmParameters)(recoveredValue17);
                  } catch (java.lang.Exception recoveredValue23) {
                     java.lang.RuntimeException recoveredValue26 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue23)).getMessage())));
                     throw recoveredValue26;
                  }
               } else {
                  com.spire.presentation.packages.sprrsk recoveredValue30 = new com.spire.presentation.packages.sprrsk((int)((((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_)), (int)(256), (int)(recoveredValue8), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
                  ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue30;
                  com.spire.presentation.packages.sprrsk recoveredValue31 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue31));
                  com.spire.presentation.packages.sprmqk recoveredValue32 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue33 = recoveredValue32;
                  try {
                     java.lang.String recoveredValue34 = "DSA";
                     java.security.AlgorithmParameters recoveredValue35 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue34));
                     java.security.AlgorithmParameters recoveredValue36 = recoveredValue35;
                     java.security.spec.DSAParameterSpec recoveredValue41 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue33)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue33)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue33)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue35)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue41));
                     return (java.security.AlgorithmParameters)(recoveredValue36);
                  } catch (java.lang.Exception recoveredValue42) {
                     java.lang.RuntimeException recoveredValue45 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue42)).getMessage())));
                     throw recoveredValue45;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrsk recoveredValue48 = new com.spire.presentation.packages.sprrsk((int)(1024), (int)(160), (int)(recoveredValue8), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue48;
               com.spire.presentation.packages.sprrsk recoveredValue49 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
               ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue49));
               com.spire.presentation.packages.sprmqk recoveredValue50 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprmqk recoveredValue51 = recoveredValue50;
               try {
                  java.lang.String recoveredValue52 = "DSA";
                  java.security.AlgorithmParameters recoveredValue53 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue52));
                  java.security.AlgorithmParameters recoveredValue54 = recoveredValue53;
                  java.security.spec.DSAParameterSpec recoveredValue59 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue51)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue51)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue51)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue53)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue59));
                  return (java.security.AlgorithmParameters)(recoveredValue54);
               } catch (java.lang.Exception recoveredValue60) {
                  java.lang.RuntimeException recoveredValue63 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue60)).getMessage())));
                  throw recoveredValue63;
               }
            }
         } else {
            java.security.SecureRandom recoveredValue64 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_ = recoveredValue64;
            int recoveredValue65 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            int recoveredValue66 = com.spire.presentation.packages.sprfsj.spr_u2031__u233E_((int)(recoveredValue65));
            int recoveredValue67 = recoveredValue66;
            int recoveredValue68 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            if (recoveredValue68 != 1024) {
               int recoveredValue69 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
               if (recoveredValue69 <= 1024) {
                  int recoveredValue70 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue71 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2532__uFE3C_((int)(recoveredValue70), (int)(recoveredValue67), (java.security.SecureRandom)(recoveredValue71));
                  com.spire.presentation.packages.sprmqk recoveredValue72 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue73 = recoveredValue72;
                  try {
                     java.lang.String recoveredValue74 = "DSA";
                     java.security.AlgorithmParameters recoveredValue75 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue74));
                     java.security.AlgorithmParameters recoveredValue76 = recoveredValue75;
                     java.security.spec.DSAParameterSpec recoveredValue81 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue73)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue73)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue73)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue75)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue81));
                     return (java.security.AlgorithmParameters)(recoveredValue76);
                  } catch (java.lang.Exception recoveredValue82) {
                     java.lang.RuntimeException recoveredValue85 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue82)).getMessage())));
                     throw recoveredValue85;
                  }
               } else {
                  com.spire.presentation.packages.sprrsk recoveredValue89 = new com.spire.presentation.packages.sprrsk((int)((((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_)), (int)(256), (int)(recoveredValue67), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
                  ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue89;
                  com.spire.presentation.packages.sprrsk recoveredValue90 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue90));
                  com.spire.presentation.packages.sprmqk recoveredValue91 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue92 = recoveredValue91;
                  try {
                     java.lang.String recoveredValue93 = "DSA";
                     java.security.AlgorithmParameters recoveredValue94 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue93));
                     java.security.AlgorithmParameters recoveredValue95 = recoveredValue94;
                     java.security.spec.DSAParameterSpec recoveredValue100 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue92)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue92)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue92)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue94)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue100));
                     return (java.security.AlgorithmParameters)(recoveredValue95);
                  } catch (java.lang.Exception recoveredValue101) {
                     java.lang.RuntimeException recoveredValue104 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue101)).getMessage())));
                     throw recoveredValue104;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrsk recoveredValue107 = new com.spire.presentation.packages.sprrsk((int)(1024), (int)(160), (int)(recoveredValue67), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue107;
               com.spire.presentation.packages.sprrsk recoveredValue108 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
               ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue108));
               com.spire.presentation.packages.sprmqk recoveredValue109 = ((com.spire.presentation.packages.spruvk)(recoveredValue4)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprmqk recoveredValue110 = recoveredValue109;
               try {
                  java.lang.String recoveredValue111 = "DSA";
                  java.security.AlgorithmParameters recoveredValue112 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue111));
                  java.security.AlgorithmParameters recoveredValue113 = recoveredValue112;
                  java.security.spec.DSAParameterSpec recoveredValue118 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue110)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue110)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue110)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue112)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue118));
                  return (java.security.AlgorithmParameters)(recoveredValue113);
               } catch (java.lang.Exception recoveredValue119) {
                  java.lang.RuntimeException recoveredValue122 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue119)).getMessage())));
                  throw recoveredValue122;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruvk recoveredValue124 = new com.spire.presentation.packages.spruvk();
         com.spire.presentation.packages.spruvk recoveredValue125 = recoveredValue124;
         java.security.SecureRandom recoveredValue126 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
         if (recoveredValue126 != null) {
            int recoveredValue127 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            int recoveredValue128 = com.spire.presentation.packages.sprfsj.spr_u2031__u233E_((int)(recoveredValue127));
            int recoveredValue129 = recoveredValue128;
            int recoveredValue130 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            if (recoveredValue130 != 1024) {
               int recoveredValue131 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
               if (recoveredValue131 <= 1024) {
                  int recoveredValue132 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue133 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2532__uFE3C_((int)(recoveredValue132), (int)(recoveredValue129), (java.security.SecureRandom)(recoveredValue133));
                  com.spire.presentation.packages.sprmqk recoveredValue134 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue135 = recoveredValue134;
                  try {
                     java.lang.String recoveredValue136 = "DSA";
                     java.security.AlgorithmParameters recoveredValue137 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue136));
                     java.security.AlgorithmParameters recoveredValue138 = recoveredValue137;
                     java.security.spec.DSAParameterSpec recoveredValue143 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue135)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue135)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue135)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue137)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue143));
                     return (java.security.AlgorithmParameters)(recoveredValue138);
                  } catch (java.lang.Exception recoveredValue144) {
                     java.lang.RuntimeException recoveredValue147 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue144)).getMessage())));
                     throw recoveredValue147;
                  }
               } else {
                  com.spire.presentation.packages.sprrsk recoveredValue151 = new com.spire.presentation.packages.sprrsk((int)((((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_)), (int)(256), (int)(recoveredValue129), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
                  ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue151;
                  com.spire.presentation.packages.sprrsk recoveredValue152 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue152));
                  com.spire.presentation.packages.sprmqk recoveredValue153 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue154 = recoveredValue153;
                  try {
                     java.lang.String recoveredValue155 = "DSA";
                     java.security.AlgorithmParameters recoveredValue156 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue155));
                     java.security.AlgorithmParameters recoveredValue157 = recoveredValue156;
                     java.security.spec.DSAParameterSpec recoveredValue162 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue154)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue154)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue154)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue156)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue162));
                     return (java.security.AlgorithmParameters)(recoveredValue157);
                  } catch (java.lang.Exception recoveredValue163) {
                     java.lang.RuntimeException recoveredValue166 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue163)).getMessage())));
                     throw recoveredValue166;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrsk recoveredValue169 = new com.spire.presentation.packages.sprrsk((int)(1024), (int)(160), (int)(recoveredValue129), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue169;
               com.spire.presentation.packages.sprrsk recoveredValue170 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
               ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue170));
               com.spire.presentation.packages.sprmqk recoveredValue171 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprmqk recoveredValue172 = recoveredValue171;
               try {
                  java.lang.String recoveredValue173 = "DSA";
                  java.security.AlgorithmParameters recoveredValue174 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue173));
                  java.security.AlgorithmParameters recoveredValue175 = recoveredValue174;
                  java.security.spec.DSAParameterSpec recoveredValue180 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue172)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue172)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue172)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue174)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue180));
                  return (java.security.AlgorithmParameters)(recoveredValue175);
               } catch (java.lang.Exception recoveredValue181) {
                  java.lang.RuntimeException recoveredValue184 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue181)).getMessage())));
                  throw recoveredValue184;
               }
            }
         } else {
            java.security.SecureRandom recoveredValue185 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_ = recoveredValue185;
            int recoveredValue186 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            int recoveredValue187 = com.spire.presentation.packages.sprfsj.spr_u2031__u233E_((int)(recoveredValue186));
            int recoveredValue188 = recoveredValue187;
            int recoveredValue189 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
            if (recoveredValue189 != 1024) {
               int recoveredValue190 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
               if (recoveredValue190 <= 1024) {
                  int recoveredValue191 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_;
                  java.security.SecureRandom recoveredValue192 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2532__uFE3C_((int)(recoveredValue191), (int)(recoveredValue188), (java.security.SecureRandom)(recoveredValue192));
                  com.spire.presentation.packages.sprmqk recoveredValue193 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue194 = recoveredValue193;
                  try {
                     java.lang.String recoveredValue195 = "DSA";
                     java.security.AlgorithmParameters recoveredValue196 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue195));
                     java.security.AlgorithmParameters recoveredValue197 = recoveredValue196;
                     java.security.spec.DSAParameterSpec recoveredValue202 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue194)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue194)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue194)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue196)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue202));
                     return (java.security.AlgorithmParameters)(recoveredValue197);
                  } catch (java.lang.Exception recoveredValue203) {
                     java.lang.RuntimeException recoveredValue206 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue203)).getMessage())));
                     throw recoveredValue206;
                  }
               } else {
                  com.spire.presentation.packages.sprrsk recoveredValue210 = new com.spire.presentation.packages.sprrsk((int)((((com.spire.presentation.packages.sprwyj)(this)).spr_u203C_)), (int)(256), (int)(recoveredValue188), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
                  ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue210;
                  com.spire.presentation.packages.sprrsk recoveredValue211 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
                  ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue211));
                  com.spire.presentation.packages.sprmqk recoveredValue212 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
                  com.spire.presentation.packages.sprmqk recoveredValue213 = recoveredValue212;
                  try {
                     java.lang.String recoveredValue214 = "DSA";
                     java.security.AlgorithmParameters recoveredValue215 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue214));
                     java.security.AlgorithmParameters recoveredValue216 = recoveredValue215;
                     java.security.spec.DSAParameterSpec recoveredValue221 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue213)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue213)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue213)).spr_u2584__u2020_())));
                     ((java.security.AlgorithmParameters)(recoveredValue215)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue221));
                     return (java.security.AlgorithmParameters)(recoveredValue216);
                  } catch (java.lang.Exception recoveredValue222) {
                     java.lang.RuntimeException recoveredValue225 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue222)).getMessage())));
                     throw recoveredValue225;
                  }
               }
            } else {
               com.spire.presentation.packages.sprrsk recoveredValue228 = new com.spire.presentation.packages.sprrsk((int)(1024), (int)(160), (int)(recoveredValue188), (java.security.SecureRandom)((((com.spire.presentation.packages.sprwyj)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_ = recoveredValue228;
               com.spire.presentation.packages.sprrsk recoveredValue229 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u201D_;
               ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u253F__u2447_((com.spire.presentation.packages.sprrsk)(recoveredValue229));
               com.spire.presentation.packages.sprmqk recoveredValue230 = ((com.spire.presentation.packages.spruvk)(recoveredValue125)).spr_u2580__uFE3B_();
               com.spire.presentation.packages.sprmqk recoveredValue231 = recoveredValue230;
               try {
                  java.lang.String recoveredValue232 = "DSA";
                  java.security.AlgorithmParameters recoveredValue233 = ((com.spire.presentation.packages.sprwyj)(this)).spr_u2157__u233C_((java.lang.String)(recoveredValue232));
                  java.security.AlgorithmParameters recoveredValue234 = recoveredValue233;
                  java.security.spec.DSAParameterSpec recoveredValue239 = new java.security.spec.DSAParameterSpec((java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue231)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue231)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprmqk)(recoveredValue231)).spr_u2584__u2020_())));
                  ((java.security.AlgorithmParameters)(recoveredValue233)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue239));
                  return (java.security.AlgorithmParameters)(recoveredValue234);
               } catch (java.lang.Exception recoveredValue240) {
                  java.lang.RuntimeException recoveredValue243 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue240)).getMessage())));
                  throw recoveredValue243;
               }
            }
         }
      }
   }
}
