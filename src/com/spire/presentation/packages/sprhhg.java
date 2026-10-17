package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.HashSet;
import java.util.Set;

public class sprhhg {
   private AlgorithmParameterSpec spr_u2018_;
   private final String spr_u2020_;
   private sprddm spr_u2026_;
   private static final Set spr_u203C_ = new HashSet();
   private SecureRandom spr_u201D_;
   private sprvng spr_u2031_ = new sprvng(new sprrul());

   public sprhhg(String s) {
      this.spr_u2020_ = s;
   }

   public sprhhg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   static {
      spr_u203C_.add(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002K\nK\u0012J\u000fW\u000b"));
      spr_u203C_.add(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ABZ[\\QA9"));
      spr_u203C_.add(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015R\u000eK\bA\u0015R*w5"));
   }

   public sprhhg(String s, AlgorithmParameterSpec algorithmparameterspec) {
      this.spr_u2020_ = s;
      if (algorithmparameterspec instanceof PSSParameterSpec) {
         PSSParameterSpec pssparameterspec = (PSSParameterSpec)algorithmparameterspec;
         this.spr_u2018_ = pssparameterspec;
         this.spr_u2026_ = new sprddm(sprdl.spr_u2545_, spr_u322D__u20DF__u2327_/* $VF was: spr㈭⃟⌧ */(pssparameterspec));
      } else if (algorithmparameterspec instanceof sprpzh) {
         sprpzh sprpzh = (sprpzh)algorithmparameterspec;
         this.spr_u2018_ = sprpzh;
         this.spr_u2026_ = new sprddm(sprow.spr_u2013_, spr_u2449__u2327_/* $VF was: spr⑉⌧ */(sprpzh));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("g|y|}e|2a{uBs`s\u007fAbwq(2"))
               .append(algorithmparameterspec == null ? "null" : algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   public com.spire.presentation.packages.sprcf spr_u25A7__u2042_(java.security.PrivateKey arg0) throws com.spire.presentation.packages.sprhjg {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprutj);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprutj recoveredValue1 = (com.spire.presentation.packages.sprutj)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprcf recoveredValue2 = this.spr_u2517__u232B_((com.spire.presentation.packages.sprutj)(recoveredValue1));
         return (com.spire.presentation.packages.sprcf)(recoveredValue2);
      }
      try {
         java.security.spec.AlgorithmParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2018_;
         if (recoveredValue3 != null) {
            com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
            com.spire.presentation.packages.sprddm recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprvng recoveredValue6 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue7 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
            java.security.Signature recoveredValue8 = ((com.spire.presentation.packages.sprvng)(recoveredValue6)).spr_u2502__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue7));
            java.security.Signature recoveredValue9 = recoveredValue8;
            java.security.SecureRandom recoveredValue10 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
            if (recoveredValue10 == null) {
               ((java.security.Signature)(recoveredValue9)).initSign((java.security.PrivateKey)(arg0));
               com.spire.presentation.packages.spryng recoveredValue12 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue9), (com.spire.presentation.packages.sprddm)(recoveredValue5));
               return (com.spire.presentation.packages.sprcf)(recoveredValue12);
            } else {
               java.security.SecureRandom recoveredValue13 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
               ((java.security.Signature)(recoveredValue9)).initSign((java.security.PrivateKey)(arg0), (java.security.SecureRandom)(recoveredValue13));
               com.spire.presentation.packages.spryng recoveredValue15 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue9), (com.spire.presentation.packages.sprddm)(recoveredValue5));
               return (com.spire.presentation.packages.sprcf)(recoveredValue15);
            }
         } else {
            java.util.Set recoveredValue16 = com.spire.presentation.packages.sprhhg.spr_u203C_;
            java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2020_;
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue17));
            boolean recoveredValue19 = ((java.util.Set)(recoveredValue16)).contains((java.lang.Object)(recoveredValue18));
            if ((recoveredValue19 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprhmg recoveredValue21 = new com.spire.presentation.packages.sprhmg();
               java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2020_;
               com.spire.presentation.packages.sprddm recoveredValue23 = ((com.spire.presentation.packages.sprhmg)(recoveredValue21)).spr_u2524_((java.lang.String)(recoveredValue22));
               ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_ = recoveredValue23;
               ((com.spire.presentation.packages.sprhhg)(this)).spr_u2018_ = null;
               com.spire.presentation.packages.sprddm recoveredValue24 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
               com.spire.presentation.packages.sprddm recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprvng recoveredValue26 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2031_;
               com.spire.presentation.packages.sprddm recoveredValue27 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
               java.security.Signature recoveredValue28 = ((com.spire.presentation.packages.sprvng)(recoveredValue26)).spr_u2502__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue27));
               java.security.Signature recoveredValue29 = recoveredValue28;
               java.security.SecureRandom recoveredValue30 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
               if (recoveredValue30 == null) {
                  ((java.security.Signature)(recoveredValue29)).initSign((java.security.PrivateKey)(arg0));
                  com.spire.presentation.packages.spryng recoveredValue32 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue29), (com.spire.presentation.packages.sprddm)(recoveredValue25));
                  return (com.spire.presentation.packages.sprcf)(recoveredValue32);
               } else {
                  java.security.SecureRandom recoveredValue33 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
                  ((java.security.Signature)(recoveredValue29)).initSign((java.security.PrivateKey)(arg0), (java.security.SecureRandom)(recoveredValue33));
                  com.spire.presentation.packages.spryng recoveredValue35 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue29), (com.spire.presentation.packages.sprddm)(recoveredValue25));
                  return (com.spire.presentation.packages.sprcf)(recoveredValue35);
               }
            } else {
               byte[] recoveredValue36 = ((java.security.PrivateKey)(arg0)).getEncoded();
               com.spire.presentation.packages.sprcom recoveredValue37 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue36));
               com.spire.presentation.packages.sprddm recoveredValue38 = ((com.spire.presentation.packages.sprcom)(recoveredValue37)).spr_u25D1__u21C7_();
               ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_ = recoveredValue38;
               ((com.spire.presentation.packages.sprhhg)(this)).spr_u2018_ = null;
               com.spire.presentation.packages.sprddm recoveredValue39 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
               com.spire.presentation.packages.sprddm recoveredValue40 = recoveredValue39;
               com.spire.presentation.packages.sprvng recoveredValue41 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2031_;
               com.spire.presentation.packages.sprddm recoveredValue42 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
               java.security.Signature recoveredValue43 = ((com.spire.presentation.packages.sprvng)(recoveredValue41)).spr_u2502__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue42));
               java.security.Signature recoveredValue44 = recoveredValue43;
               java.security.SecureRandom recoveredValue45 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
               if (recoveredValue45 == null) {
                  ((java.security.Signature)(recoveredValue44)).initSign((java.security.PrivateKey)(arg0));
                  com.spire.presentation.packages.spryng recoveredValue47 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue44), (com.spire.presentation.packages.sprddm)(recoveredValue40));
                  return (com.spire.presentation.packages.sprcf)(recoveredValue47);
               } else {
                  java.security.SecureRandom recoveredValue48 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
                  ((java.security.Signature)(recoveredValue44)).initSign((java.security.PrivateKey)(arg0), (java.security.SecureRandom)(recoveredValue48));
                  com.spire.presentation.packages.spryng recoveredValue50 = new com.spire.presentation.packages.spryng((com.spire.presentation.packages.sprhhg)(this), (java.security.Signature)(recoveredValue44), (com.spire.presentation.packages.sprddm)(recoveredValue40));
                  return (com.spire.presentation.packages.sprcf)(recoveredValue50);
               }
            }
         }
      } catch (java.security.GeneralSecurityException recoveredValue51) {
         com.spire.presentation.packages.sprhjg recoveredValue61 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("a'l(m2\"%p#c2gfq/e(g48f"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue51)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue51));
         throw recoveredValue61;
      }
   }

   public sprhhg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprvng(new sprxil(s));
      return this;
   }

   public sprhhg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public static com.spire.presentation.packages.sprddm spr_uFEFF__u2014__u2327_(com.spire.presentation.packages.sprhhg arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.sprrsm spr_u322D__u20DF__u2327_(java.security.spec.PSSParameterSpec arg0) {
      com.spire.presentation.packages.sprcog recoveredValue1 = new com.spire.presentation.packages.sprcog();
      com.spire.presentation.packages.sprcog recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((java.security.spec.PSSParameterSpec)(arg0)).getDigestAlgorithm();
      com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprve)(recoveredValue1)).spr_u2524_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.sprddm recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprddm)(recoveredValue4)).spr_u25D1_();
      if (recoveredValue6 != null) {
         java.security.spec.AlgorithmParameterSpec recoveredValue7 = ((java.security.spec.PSSParameterSpec)(arg0)).getMGFParameters();
         java.security.spec.MGF1ParameterSpec recoveredValue8 = (java.security.spec.MGF1ParameterSpec)(recoveredValue7);
         java.lang.String recoveredValue9 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue8)).getDigestAlgorithm();
         com.spire.presentation.packages.sprddm recoveredValue10 = ((com.spire.presentation.packages.sprve)(recoveredValue2)).spr_u2524_((java.lang.String)(recoveredValue9));
         com.spire.presentation.packages.sprddm recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprddm)(recoveredValue10)).spr_u25D1_();
         if (recoveredValue12 != null) {
            com.spire.presentation.packages.sprrsm recoveredValue25 = new com.spire.presentation.packages.sprrsm((com.spire.presentation.packages.sprddm)(recoveredValue5), (com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue11)))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getSaltLength()))))))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getTrailerField()))))))));
            return (com.spire.presentation.packages.sprrsm)(recoveredValue25);
         } else {
            com.spire.presentation.packages.sprddm recoveredValue29 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(recoveredValue11)).spr_u250F_())), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprddm recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprrsm recoveredValue43 = new com.spire.presentation.packages.sprrsm((com.spire.presentation.packages.sprddm)(recoveredValue5), (com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue30)))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getSaltLength()))))))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getTrailerField()))))))));
            return (com.spire.presentation.packages.sprrsm)(recoveredValue43);
         }
      } else {
         com.spire.presentation.packages.sprddm recoveredValue47 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(recoveredValue5)).spr_u250F_())), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
         com.spire.presentation.packages.sprddm recoveredValue48 = recoveredValue47;
         java.security.spec.AlgorithmParameterSpec recoveredValue49 = ((java.security.spec.PSSParameterSpec)(arg0)).getMGFParameters();
         java.security.spec.MGF1ParameterSpec recoveredValue50 = (java.security.spec.MGF1ParameterSpec)(recoveredValue49);
         java.lang.String recoveredValue51 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue50)).getDigestAlgorithm();
         com.spire.presentation.packages.sprddm recoveredValue52 = ((com.spire.presentation.packages.sprve)(recoveredValue2)).spr_u2524_((java.lang.String)(recoveredValue51));
         com.spire.presentation.packages.sprddm recoveredValue53 = recoveredValue52;
         com.spire.presentation.packages.sprco recoveredValue54 = ((com.spire.presentation.packages.sprddm)(recoveredValue52)).spr_u25D1_();
         if (recoveredValue54 != null) {
            com.spire.presentation.packages.sprrsm recoveredValue67 = new com.spire.presentation.packages.sprrsm((com.spire.presentation.packages.sprddm)(recoveredValue48), (com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue53)))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getSaltLength()))))))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getTrailerField()))))))));
            return (com.spire.presentation.packages.sprrsm)(recoveredValue67);
         } else {
            com.spire.presentation.packages.sprddm recoveredValue71 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(recoveredValue53)).spr_u250F_())), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprddm recoveredValue72 = recoveredValue71;
            com.spire.presentation.packages.sprrsm recoveredValue85 = new com.spire.presentation.packages.sprrsm((com.spire.presentation.packages.sprddm)(recoveredValue48), (com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue72)))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getSaltLength()))))))), (com.spire.presentation.packages.sprktm)((new com.spire.presentation.packages.sprktm((long)(((long)((((java.security.spec.PSSParameterSpec)(arg0)).getTrailerField()))))))));
            return (com.spire.presentation.packages.sprrsm)(recoveredValue85);
         }
      }
   }

   private static com.spire.presentation.packages.sprszm spr_u2449__u2327_(com.spire.presentation.packages.sprpzh arg0) {
      com.spire.presentation.packages.sprhmg recoveredValue1 = new com.spire.presentation.packages.sprhmg();
      com.spire.presentation.packages.sprhmg recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprrvm recoveredValue4 = new com.spire.presentation.packages.sprrvm();
      com.spire.presentation.packages.sprrvm recoveredValue5 = recoveredValue4;
      java.util.List recoveredValue6 = ((com.spire.presentation.packages.sprpzh)(arg0)).spr_u2588__u233C_();
      java.util.List recoveredValue7 = recoveredValue6;
      java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprpzh)(arg0)).spr_u2530__u233E_();
      java.util.List recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((java.util.List)(recoveredValue7)).size();
         if (recoveredValue12 == recoveredValue14) {
            com.spire.presentation.packages.sprcen recoveredValue16 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue5));
            return (com.spire.presentation.packages.sprszm)(recoveredValue16);
         } else {
            java.lang.Object recoveredValue17 = ((java.util.List)(recoveredValue9)).get((int)(recoveredValue11));
            java.security.spec.AlgorithmParameterSpec recoveredValue18 = (java.security.spec.AlgorithmParameterSpec)((java.lang.Object)(recoveredValue17));
            java.security.spec.AlgorithmParameterSpec recoveredValue19 = recoveredValue18;
            if (recoveredValue18 != null) {
               boolean recoveredValue20 = ((java.lang.Object)(recoveredValue19) instanceof java.security.spec.PSSParameterSpec);
               if ((recoveredValue20 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrvy.spr_u2156__u201C_((java.lang.String)(("g|`wq}u|{hwv2bs`s\u007fwfw`Abwq"))))));
                  throw recoveredValue24;
               } else {
                  java.security.spec.PSSParameterSpec recoveredValue25 = (java.security.spec.PSSParameterSpec)((java.lang.Object)(recoveredValue19));
                  com.spire.presentation.packages.sprrsm recoveredValue26 = com.spire.presentation.packages.sprhhg.spr_u322D__u20DF__u2327_((java.security.spec.PSSParameterSpec)(recoveredValue25));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue5)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue26));
                  int recoveredValue27 = recoveredValue11 + (1);
                  int recoveredValue28 = (int)(recoveredValue27);
                  int recoveredValue29 = (int)(recoveredValue27);
                  recoveredValue11 = recoveredValue28;
                  recoveredValue12 = recoveredValue29;
                  continue looprecoveredValue13;
               }
            } else {
               java.lang.Object recoveredValue30 = ((java.util.List)(recoveredValue7)).get((int)(recoveredValue11));
               java.lang.String recoveredValue31 = (java.lang.String)((java.lang.Object)(recoveredValue30));
               com.spire.presentation.packages.sprddm recoveredValue32 = ((com.spire.presentation.packages.sprsi)(recoveredValue2)).spr_u2524_((java.lang.String)(recoveredValue31));
               ((com.spire.presentation.packages.sprrvm)(recoveredValue5)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue32));
               int recoveredValue33 = recoveredValue11 + (1);
               int recoveredValue34 = (int)(recoveredValue33);
               int recoveredValue35 = (int)(recoveredValue33);
               recoveredValue11 = recoveredValue34;
               recoveredValue12 = recoveredValue35;
               continue looprecoveredValue13;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprcf spr_u2517__u232B_(com.spire.presentation.packages.sprutj arg0) throws com.spire.presentation.packages.sprhjg {
      try {
         java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprutj)(arg0)).spr_u25A8__u2440_();
         java.util.List recoveredValue1 = recoveredValue0;
         com.spire.presentation.packages.sprddm recoveredValue2 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2026_;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u25D1_();
         com.spire.presentation.packages.sprszm recoveredValue4 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprszm recoveredValue5 = recoveredValue4;
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2339_();
         java.security.Signature[] recoveredValue7 = new java.security.Signature[recoveredValue6];
         java.security.Signature[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprszm)(recoveredValue5)).spr_u2339_();
            if (recoveredValue11 == recoveredValue13) {
               java.security.Signature recoveredValue14 = recoveredValue8[0];
               java.io.OutputStream recoveredValue15 = com.spire.presentation.packages.sprrxj.spr_u250B__u2444_((java.security.Signature)(recoveredValue14));
               java.io.OutputStream recoveredValue16 = recoveredValue15;
               int recoveredValue17 = 1;
               java.io.OutputStream recoveredValue18 = (java.io.OutputStream)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(1);
               looprecoveredValue21: while (true) {
                  int recoveredValue22 = recoveredValue8.length;
                  if (recoveredValue20 == recoveredValue22) {
                     java.io.OutputStream recoveredValue23 = recoveredValue18;
                     com.spire.presentation.packages.sprepg recoveredValue25 = new com.spire.presentation.packages.sprepg((com.spire.presentation.packages.sprhhg)(this), (java.io.OutputStream)(recoveredValue23), (java.security.Signature[])(recoveredValue8));
                     return (com.spire.presentation.packages.sprcf)(recoveredValue25);
                  } else {
                     java.security.Signature recoveredValue27;
                     int recoveredValue28;
                     java.io.OutputStream recoveredValue29;
                     com.spire.presentation.packages.sprmve recoveredValue30 = new com.spire.presentation.packages.sprmve((switch (0) { default -> {
                        recoveredValue27 = recoveredValue8[recoveredValue19];
                        recoveredValue28 = recoveredValue19 + (1);
                        recoveredValue29 = com.spire.presentation.packages.sprrxj.spr_u250B__u2444_((java.security.Signature)(recoveredValue27));
                        yield (java.io.OutputStream)(recoveredValue18);
                     } }), (java.io.OutputStream)(recoveredValue29));
                     com.spire.presentation.packages.sprmve recoveredValue31 = recoveredValue30;
                     java.io.OutputStream recoveredValue32 = (java.io.OutputStream)(recoveredValue31);
                     int recoveredValue33 = (int)(recoveredValue28);
                     int recoveredValue34 = (int)(recoveredValue28);
                     recoveredValue18 = recoveredValue32;
                     recoveredValue19 = recoveredValue33;
                     recoveredValue20 = recoveredValue34;
                     continue looprecoveredValue21;
                  }
               }
            } else {
               com.spire.presentation.packages.sprvng recoveredValue35 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u2031_;
               com.spire.presentation.packages.sprco recoveredValue36 = ((com.spire.presentation.packages.sprszm)(recoveredValue5)).spr_u2026__u222B_((int)(recoveredValue10));
               com.spire.presentation.packages.sprddm recoveredValue37 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue36));
               java.security.Signature recoveredValue38 = ((com.spire.presentation.packages.sprvng)(recoveredValue35)).spr_u2502__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue37));
               ((java.lang.Object[])(recoveredValue8))[recoveredValue10] = recoveredValue38;
               java.security.SecureRandom recoveredValue39 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
               if (recoveredValue39 == null) {
                  java.security.Signature recoveredValue40 = recoveredValue8[recoveredValue10];
                  java.lang.Object recoveredValue41 = ((java.util.List)(recoveredValue1)).get((int)(recoveredValue10));
                  java.security.PrivateKey recoveredValue42 = (java.security.PrivateKey)((java.lang.Object)(recoveredValue41));
                  ((java.security.Signature)(recoveredValue40)).initSign((java.security.PrivateKey)(recoveredValue42));
                  int recoveredValue43 = recoveredValue10 + (1);
                  int recoveredValue44 = (int)(recoveredValue43);
                  int recoveredValue45 = (int)(recoveredValue43);
                  recoveredValue10 = recoveredValue44;
                  recoveredValue11 = recoveredValue45;
                  continue looprecoveredValue12;
               } else {
                  java.security.Signature recoveredValue46 = recoveredValue8[recoveredValue10];
                  java.lang.Object recoveredValue47 = ((java.util.List)(recoveredValue1)).get((int)(recoveredValue10));
                  java.security.PrivateKey recoveredValue48 = (java.security.PrivateKey)((java.lang.Object)(recoveredValue47));
                  java.security.SecureRandom recoveredValue49 = ((com.spire.presentation.packages.sprhhg)(this)).spr_u201D_;
                  ((java.security.Signature)(recoveredValue46)).initSign((java.security.PrivateKey)(recoveredValue48), (java.security.SecureRandom)(recoveredValue49));
                  int recoveredValue50 = recoveredValue10 + (1);
                  int recoveredValue51 = (int)(recoveredValue50);
                  int recoveredValue52 = (int)(recoveredValue50);
                  recoveredValue10 = recoveredValue51;
                  recoveredValue11 = recoveredValue52;
                  continue looprecoveredValue12;
               }
            }
         }
      } catch (java.security.GeneralSecurityException recoveredValue53) {
         com.spire.presentation.packages.sprhjg recoveredValue63 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("a'l(m2\"%p#c2gfq/e(g48f"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue53)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue53));
         throw recoveredValue63;
      }
   }
}
