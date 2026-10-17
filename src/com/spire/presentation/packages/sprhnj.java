package com.spire.presentation.packages;


import com.spire.presentation.packages.spralm;
import com.spire.presentation.packages.sprceaa;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.spridm;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmon;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxlj;
import com.spire.presentation.packages.sprxo;
import com.spire.presentation.packages.sprxum;
import com.spire.presentation.packages.sprxvh;
import com.spire.presentation.packages.sprzfi;
import com.spire.presentation.packages.sprzuk;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.spec.ECPoint;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;

public class sprhnj implements ECPrivateKey, sprxo, sprof, sprjq {
   private String spr_u00B6_ = "ECGOST3410";
   private transient sprgbf spr_u201C_;
   private boolean spr_u2018_;
   private transient ECParameterSpec spr_u2020_;
   private transient sprco spr_u2026_;
   private transient sprtlj spr_u203C_ = new sprtlj();
   public static final long spr_u201D_ = 7245981689601667138L;
   private transient BigInteger spr_u2031_;

   public sprhnj(sprcom sprcom) throws IOException {
      this.spr_u2030__u233E_/* $VF was: spr‰⌾ */(sprcom);
   }

   @Override
   public BigInteger getS() {
      return this.spr_u2031_;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2020_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2020_);
   }

   public sprhnj(ECPrivateKeySpec ecprivatekeyspec) {
      this.spr_u2031_ = ecprivatekeyspec.getS();
      this.spr_u2020_ = ecprivatekeyspec.getParams();
   }

   public sprhnj(sprguh sprguh) {
      this.spr_u2031_ = sprguh.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (sprguh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2020_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprguh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         this.spr_u2020_ = null;
      }
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2018_ = !sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{'m&c9|,}:k-").equalsIgnoreCase(s);
   }

   @Override
   public byte[] getEncoded() {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         byte[] recoveredValue1 = new byte[32];
         byte[] recoveredValue2 = recoveredValue1;
         java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprhnj)(this)).getS();
         this.spr_u253F__u2030_((byte[])(recoveredValue1), (int)(0), (java.math.BigInteger)(recoveredValue3));
         try {
            com.spire.presentation.packages.sprcom recoveredValue11 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2026_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue2)))));
            com.spire.presentation.packages.sprcom recoveredValue12 = recoveredValue11;
            java.lang.String recoveredValue13 = "DER";
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprcom)(recoveredValue11)).spr_u2339__u201C_((java.lang.String)(recoveredValue13));
            return (byte[])(recoveredValue14);
         } catch (java.io.IOException recoveredValue15) {
            return (byte[])(null);
         }
      }
      java.security.spec.ECParameterSpec recoveredValue16 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
      boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprxvh);
      if ((recoveredValue17 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue18 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
         if (recoveredValue18 != null) {
            java.security.spec.ECParameterSpec recoveredValue19 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
            java.security.spec.EllipticCurve recoveredValue20 = ((java.security.spec.ECParameterSpec)(recoveredValue19)).getCurve();
            com.spire.presentation.packages.sprgxh recoveredValue21 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue20));
            com.spire.presentation.packages.sprgxh recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprhfm recoveredValue39 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue22), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue22), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2018_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprhfm recoveredValue40 = recoveredValue39;
            com.spire.presentation.packages.sprcgm recoveredValue42 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue40));
            com.spire.presentation.packages.sprcgm recoveredValue43 = recoveredValue42;
            com.spire.presentation.packages.sprqw recoveredValue44 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.security.spec.ECParameterSpec recoveredValue45 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
            java.math.BigInteger recoveredValue46 = ((java.security.spec.ECParameterSpec)(recoveredValue45)).getOrder();
            java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprhnj)(this)).getS();
            int recoveredValue48 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue44), (java.math.BigInteger)(recoveredValue46), (java.math.BigInteger)(recoveredValue47));
            int recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprgbf recoveredValue50 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_;
            com.spire.presentation.packages.spridm recoveredValue62;
            joinrecoveredValue52: {
      if (recoveredValue50 == null) {
               com.spire.presentation.packages.spridm recoveredValue54 = new com.spire.presentation.packages.spridm((int)(recoveredValue49), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue43));
               com.spire.presentation.packages.spridm recoveredValue55 = recoveredValue54;
               recoveredValue62 = (com.spire.presentation.packages.spridm)(recoveredValue55);
               break joinrecoveredValue52;
            } else {
               com.spire.presentation.packages.spridm recoveredValue59 = new com.spire.presentation.packages.spridm((int)(recoveredValue49), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue43));
               com.spire.presentation.packages.spridm recoveredValue60 = recoveredValue59;
               recoveredValue62 = (com.spire.presentation.packages.spridm)(recoveredValue60);
               break joinrecoveredValue52;
            }
            }
            try {
               com.spire.presentation.packages.sprcom recoveredValue69 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue43)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue62)).spr_u201C_())));
               com.spire.presentation.packages.sprcom recoveredValue70 = recoveredValue69;
               java.lang.String recoveredValue71 = "DER";
               byte[] recoveredValue72 = ((com.spire.presentation.packages.sprcom)(recoveredValue69)).spr_u2339__u201C_((java.lang.String)(recoveredValue71));
               return (byte[])(recoveredValue72);
            } catch (java.io.IOException recoveredValue73) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.sprcgm recoveredValue76 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprfan)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprcgm recoveredValue77 = recoveredValue76;
            com.spire.presentation.packages.sprqw recoveredValue78 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.math.BigInteger recoveredValue79 = ((com.spire.presentation.packages.sprhnj)(this)).getS();
            int recoveredValue80 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue78), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue79));
            int recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprgbf recoveredValue82 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_;
            com.spire.presentation.packages.spridm recoveredValue94;
            joinrecoveredValue84: {
      if (recoveredValue82 == null) {
               com.spire.presentation.packages.spridm recoveredValue86 = new com.spire.presentation.packages.spridm((int)(recoveredValue81), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue77));
               com.spire.presentation.packages.spridm recoveredValue87 = recoveredValue86;
               recoveredValue94 = (com.spire.presentation.packages.spridm)(recoveredValue87);
               break joinrecoveredValue84;
            } else {
               com.spire.presentation.packages.spridm recoveredValue91 = new com.spire.presentation.packages.spridm((int)(recoveredValue81), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue77));
               com.spire.presentation.packages.spridm recoveredValue92 = recoveredValue91;
               recoveredValue94 = (com.spire.presentation.packages.spridm)(recoveredValue92);
               break joinrecoveredValue84;
            }
            }
            try {
               com.spire.presentation.packages.sprcom recoveredValue101 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue77)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue94)).spr_u201C_())));
               com.spire.presentation.packages.sprcom recoveredValue102 = recoveredValue101;
               java.lang.String recoveredValue103 = "DER";
               byte[] recoveredValue104 = ((com.spire.presentation.packages.sprcom)(recoveredValue101)).spr_u2339__u201C_((java.lang.String)(recoveredValue103));
               return (byte[])(recoveredValue104);
            } catch (java.io.IOException recoveredValue105) {
               return (byte[])(null);
            }
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue106 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
         com.spire.presentation.packages.sprxvh recoveredValue107 = (com.spire.presentation.packages.sprxvh)((java.lang.Object)(recoveredValue106));
         java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprxvh)(recoveredValue107)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprlem recoveredValue109 = com.spire.presentation.packages.sprqpj.spr_u2522__u2022_((java.lang.String)(recoveredValue108));
         com.spire.presentation.packages.sprlem recoveredValue110 = recoveredValue109;
         if (recoveredValue109 != null) {
            com.spire.presentation.packages.sprcgm recoveredValue112 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprlem)(recoveredValue110));
            com.spire.presentation.packages.sprcgm recoveredValue113 = recoveredValue112;
            com.spire.presentation.packages.sprqw recoveredValue114 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.security.spec.ECParameterSpec recoveredValue115 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
            java.math.BigInteger recoveredValue116 = ((java.security.spec.ECParameterSpec)(recoveredValue115)).getOrder();
            java.math.BigInteger recoveredValue117 = ((com.spire.presentation.packages.sprhnj)(this)).getS();
            int recoveredValue118 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue114), (java.math.BigInteger)(recoveredValue116), (java.math.BigInteger)(recoveredValue117));
            int recoveredValue119 = recoveredValue118;
            com.spire.presentation.packages.sprgbf recoveredValue120 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_;
            com.spire.presentation.packages.spridm recoveredValue132;
            joinrecoveredValue122: {
      if (recoveredValue120 == null) {
               com.spire.presentation.packages.spridm recoveredValue124 = new com.spire.presentation.packages.spridm((int)(recoveredValue119), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue113));
               com.spire.presentation.packages.spridm recoveredValue125 = recoveredValue124;
               recoveredValue132 = (com.spire.presentation.packages.spridm)(recoveredValue125);
               break joinrecoveredValue122;
            } else {
               com.spire.presentation.packages.spridm recoveredValue129 = new com.spire.presentation.packages.spridm((int)(recoveredValue119), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue113));
               com.spire.presentation.packages.spridm recoveredValue130 = recoveredValue129;
               recoveredValue132 = (com.spire.presentation.packages.spridm)(recoveredValue130);
               break joinrecoveredValue122;
            }
            }
            try {
               com.spire.presentation.packages.sprcom recoveredValue139 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue113)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue132)).spr_u201C_())));
               com.spire.presentation.packages.sprcom recoveredValue140 = recoveredValue139;
               java.lang.String recoveredValue141 = "DER";
               byte[] recoveredValue142 = ((com.spire.presentation.packages.sprcom)(recoveredValue139)).spr_u2339__u201C_((java.lang.String)(recoveredValue141));
               return (byte[])(recoveredValue142);
            } catch (java.io.IOException recoveredValue143) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.sprlem recoveredValue148 = new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprlem recoveredValue149 = recoveredValue148;
            com.spire.presentation.packages.sprcgm recoveredValue151 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprlem)(recoveredValue149));
            com.spire.presentation.packages.sprcgm recoveredValue152 = recoveredValue151;
            com.spire.presentation.packages.sprqw recoveredValue153 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.security.spec.ECParameterSpec recoveredValue154 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_;
            java.math.BigInteger recoveredValue155 = ((java.security.spec.ECParameterSpec)(recoveredValue154)).getOrder();
            java.math.BigInteger recoveredValue156 = ((com.spire.presentation.packages.sprhnj)(this)).getS();
            int recoveredValue157 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue153), (java.math.BigInteger)(recoveredValue155), (java.math.BigInteger)(recoveredValue156));
            int recoveredValue158 = recoveredValue157;
            com.spire.presentation.packages.sprgbf recoveredValue159 = ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_;
            com.spire.presentation.packages.spridm recoveredValue171;
            joinrecoveredValue161: {
      if (recoveredValue159 == null) {
               com.spire.presentation.packages.spridm recoveredValue163 = new com.spire.presentation.packages.spridm((int)(recoveredValue158), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue152));
               com.spire.presentation.packages.spridm recoveredValue164 = recoveredValue163;
               recoveredValue171 = (com.spire.presentation.packages.spridm)(recoveredValue164);
               break joinrecoveredValue161;
            } else {
               com.spire.presentation.packages.spridm recoveredValue168 = new com.spire.presentation.packages.spridm((int)(recoveredValue158), (java.math.BigInteger)((((com.spire.presentation.packages.sprhnj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue152));
               com.spire.presentation.packages.spridm recoveredValue169 = recoveredValue168;
               recoveredValue171 = (com.spire.presentation.packages.spridm)(recoveredValue169);
               break joinrecoveredValue161;
            }
            }
            try {
               com.spire.presentation.packages.sprcom recoveredValue178 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue152)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue171)).spr_u201C_())));
               com.spire.presentation.packages.sprcom recoveredValue179 = recoveredValue178;
               java.lang.String recoveredValue180 = "DER";
               byte[] recoveredValue181 = ((com.spire.presentation.packages.sprcom)(recoveredValue178)).spr_u2339__u201C_((java.lang.String)(recoveredValue180));
               return (byte[])(recoveredValue181);
            } catch (java.io.IOException recoveredValue182) {
               return (byte[])(null);
            }
         }
      }
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u00B6_;
   }

   public sprhnj(String s, sprzuk sprzuk, sprxlj sprxlj, ECParameterSpec ecparameterspec) {
      this.spr_u00B6_ = s;
      this.spr_u2031_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprhnj sprhnj;
      if (ecparameterspec == null) {
         sprqxk sprqxk;
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            (sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */()).spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprhnj = this;
         this.spr_u2020_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         sprhnj = this;
         this.spr_u2020_ = ecparameterspec;
      }

      sprhnj.spr_u2026_ = sprxlj.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u201C_ = this.spr_u201D__u2444_/* $VF was: spr”⑄ */(sprxlj);
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2020_;
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public sprhnj(String s, sprzuk sprzuk, sprxlj sprxlj, sprrxh sprrxh) {
      this.spr_u00B6_ = s;
      this.spr_u2031_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprhnj sprhnj;
      if (sprrxh == null) {
         sprqxk sprqxk;
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            (sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */()).spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprhnj = this;
         this.spr_u2020_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprhnj = this;
         this.spr_u2020_ = new ECParameterSpec(
            ellipticcurve1,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      }

      sprhnj.spr_u2026_ = sprxlj.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u201C_ = this.spr_u201D__u2444_/* $VF was: spr”⑄ */(sprxlj);
   }

   public sprhnj(ECPrivateKey ecprivatekey) {
      this.spr_u2031_ = ecprivatekey.getS();
      this.spr_u00B6_ = ecprivatekey.getAlgorithm();
      this.spr_u2020_ = ecprivatekey.getParams();
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprhnj() {
   }

   @Override
   public String getFormat() {
      return sprmon.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0001!\u0019Ar");
   }

   public sprhnj(sprhnj sprhnj) {
      this.spr_u2031_ = sprhnj.spr_u2031_;
      this.spr_u2020_ = sprhnj.spr_u2020_;
      this.spr_u2018_ = sprhnj.spr_u2018_;
      this.spr_u203C_ = sprhnj.spr_u203C_;
      this.spr_u201C_ = sprhnj.spr_u201C_;
      this.spr_u2026_ = sprhnj.spr_u2026_;
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2522__u233E_/* $VF was: spr┢⌾ */(this.spr_u00B6_, this.spr_u2031_, this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhnj)) {
         return false;
      }

      sprhnj sprhnj = (sprhnj)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprhnj.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprhnj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2020_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2020_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprhnj(String s, sprzuk sprzuk) {
      this.spr_u00B6_ = s;
      this.spr_u2031_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2020_ = null;
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2031_;
   }

   private /* synthetic */ sprgbf spr_u201D__u2444_(sprxlj arg0) {
        try {
            sprvhm sprvhm2 = sprvhm.spr_u2531__u201C_((Object)sprxgf.spr_u25D1__u2019_((byte[])arg0.getEncoded()));
            return sprvhm2.spr_u2153__u21A0_();
        }
        catch (IOException iOException) {
            return null;
        }
    }

   private void spr_u2030__u233E_(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprco recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprxgf recoveredValue3 = ((com.spire.presentation.packages.sprco)(recoveredValue1)).spr_u201C_();
      com.spire.presentation.packages.sprxgf recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = (recoveredValue3 instanceof com.spire.presentation.packages.sprszm);
      if ((recoveredValue5 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprcgm recoveredValue6 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprcgm recoveredValue7 = recoveredValue6;
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprcgm)(recoveredValue6)).spr_u258C__u21AE_();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u2544__u21AE_();
            if ((recoveredValue9 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxgf recoveredValue10 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u25D1_();
               com.spire.presentation.packages.sprhfm recoveredValue11 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprhfm recoveredValue12 = recoveredValue11;
               com.spire.presentation.packages.sprgxh recoveredValue13 = ((com.spire.presentation.packages.sprhfm)(recoveredValue11)).spr_u00AC__u203C_();
               byte[] recoveredValue14 = ((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue15 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue13), (byte[])(recoveredValue14));
               java.security.spec.EllipticCurve recoveredValue16 = recoveredValue15;
               java.security.spec.ECParameterSpec recoveredValue23 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue16), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u2507__u2046_()))).intValue())));
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue23;
               com.spire.presentation.packages.sprco recoveredValue24 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue25 = recoveredValue24;
               boolean recoveredValue26 = (recoveredValue24 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue27 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
                  com.spire.presentation.packages.spridm recoveredValue28 = recoveredValue27;
                  java.math.BigInteger recoveredValue29 = ((com.spire.presentation.packages.spridm)(recoveredValue28)).spr_u2447_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue29;
                  com.spire.presentation.packages.sprgbf recoveredValue30 = ((com.spire.presentation.packages.spridm)(recoveredValue27)).spr_u2157_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue30;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue31 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
                  com.spire.presentation.packages.sprktm recoveredValue32 = recoveredValue31;
                  java.math.BigInteger recoveredValue33 = ((com.spire.presentation.packages.sprktm)(recoveredValue32)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue33;
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = null;
               com.spire.presentation.packages.sprco recoveredValue34 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue35 = recoveredValue34;
               boolean recoveredValue36 = (recoveredValue34 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue36 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue37 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue35));
                  com.spire.presentation.packages.spridm recoveredValue38 = recoveredValue37;
                  java.math.BigInteger recoveredValue39 = ((com.spire.presentation.packages.spridm)(recoveredValue38)).spr_u2447_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue39;
                  com.spire.presentation.packages.sprgbf recoveredValue40 = ((com.spire.presentation.packages.spridm)(recoveredValue37)).spr_u2157_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue40;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue41 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue35));
                  com.spire.presentation.packages.sprktm recoveredValue42 = recoveredValue41;
                  java.math.BigInteger recoveredValue43 = ((com.spire.presentation.packages.sprktm)(recoveredValue42)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue43;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprxgf recoveredValue44 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u25D1_();
            com.spire.presentation.packages.sprlem recoveredValue45 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue44));
            com.spire.presentation.packages.sprlem recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprhfm recoveredValue47 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue45));
            com.spire.presentation.packages.sprhfm recoveredValue48 = recoveredValue47;
            if (recoveredValue47 != null) {
               java.lang.String recoveredValue49 = com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue46));
               java.lang.String recoveredValue50 = recoveredValue49;
               com.spire.presentation.packages.sprgxh recoveredValue51 = ((com.spire.presentation.packages.sprhfm)(recoveredValue48)).spr_u00AC__u203C_();
               byte[] recoveredValue52 = ((com.spire.presentation.packages.sprhfm)(recoveredValue48)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue53 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue51), (byte[])(recoveredValue52));
               java.security.spec.EllipticCurve recoveredValue54 = recoveredValue53;
               com.spire.presentation.packages.sprxvh recoveredValue60 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue50), (java.security.spec.EllipticCurve)(recoveredValue54), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue48)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue48)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue48)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue60;
               com.spire.presentation.packages.sprco recoveredValue61 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue62 = recoveredValue61;
               boolean recoveredValue63 = (recoveredValue61 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue63 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue64 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue62));
                  com.spire.presentation.packages.spridm recoveredValue65 = recoveredValue64;
                  java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.spridm)(recoveredValue65)).spr_u2447_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue66;
                  com.spire.presentation.packages.sprgbf recoveredValue67 = ((com.spire.presentation.packages.spridm)(recoveredValue64)).spr_u2157_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue67;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue68 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue62));
                  com.spire.presentation.packages.sprktm recoveredValue69 = recoveredValue68;
                  java.math.BigInteger recoveredValue70 = ((com.spire.presentation.packages.sprktm)(recoveredValue69)).spr_u2540_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue70;
                  return;
               }
            } else {
               java.lang.IllegalStateException recoveredValue72 = new java.lang.IllegalStateException();
               throw recoveredValue72;
            }
         }
      } else {
         com.spire.presentation.packages.sprszm recoveredValue73 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         int recoveredValue74 = ((com.spire.presentation.packages.sprszm)(recoveredValue73)).spr_u2339_();
         if (recoveredValue74 == 2) {
            com.spire.presentation.packages.sprxum recoveredValue75 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprxum recoveredValue76 = recoveredValue75;
            ((com.spire.presentation.packages.sprhnj)(this)).spr_u2026_ = recoveredValue76;
            com.spire.presentation.packages.sprlem recoveredValue77 = ((com.spire.presentation.packages.sprxum)(recoveredValue76)).spr_u25D1__u222B_();
            java.lang.String recoveredValue78 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue77));
            com.spire.presentation.packages.spreph recoveredValue79 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue78));
            com.spire.presentation.packages.spreph recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.sprgxh recoveredValue81 = ((com.spire.presentation.packages.spreph)(recoveredValue79)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue82 = recoveredValue81;
            byte[] recoveredValue83 = ((com.spire.presentation.packages.spreph)(recoveredValue80)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue84 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue81), (byte[])(recoveredValue83));
            java.security.spec.EllipticCurve recoveredValue85 = recoveredValue84;
            com.spire.presentation.packages.sprxvh recoveredValue93 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)(recoveredValue76)).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue85), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue80)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue80)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue80)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue93;
            com.spire.presentation.packages.sprco recoveredValue94 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue95 = recoveredValue94;
            boolean recoveredValue96 = (recoveredValue94 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue96 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproug recoveredValue97 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue95));
               byte[] recoveredValue98 = ((com.spire.presentation.packages.sproug)(recoveredValue97)).spr_u222D__u21C6_();
               byte[] recoveredValue99 = recoveredValue98;
               int recoveredValue100 = recoveredValue98.length;
               byte[] recoveredValue101 = new byte[recoveredValue100];
               byte[] recoveredValue102 = recoveredValue101;
               int recoveredValue103 = 0;
               int recoveredValue104 = (int)(recoveredValue103);
               int recoveredValue105 = (int)(0);
               looprecoveredValue106: while (true) {
                  int recoveredValue107 = recoveredValue99.length;
                  if (recoveredValue105 == recoveredValue107) {
                     java.math.BigInteger recoveredValue109 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue102));
                     ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue109;
                     return;
                  } else {
                     int recoveredValue110 = recoveredValue99.length;
                     int recoveredValue111 = (recoveredValue110 - 1);
                     int recoveredValue112 = (recoveredValue111 - recoveredValue104);
                     byte recoveredValue113 = recoveredValue99[recoveredValue112];
                     int recoveredValue114 = recoveredValue104 + (1);
                     recoveredValue102[recoveredValue104] = recoveredValue113;
                     int recoveredValue115 = (int)(recoveredValue114);
                     int recoveredValue116 = (int)(recoveredValue114);
                     recoveredValue104 = recoveredValue115;
                     recoveredValue105 = recoveredValue116;
                     continue looprecoveredValue106;
                  }
               }
            } else {
               com.spire.presentation.packages.sprktm recoveredValue117 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue95));
               java.math.BigInteger recoveredValue118 = ((com.spire.presentation.packages.sprktm)(recoveredValue117)).spr_u322C__u20DD__u21C6_();
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue118;
               return;
            }
         } else {
            com.spire.presentation.packages.sprszm recoveredValue119 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
            int recoveredValue120 = ((com.spire.presentation.packages.sprszm)(recoveredValue119)).spr_u2339_();
            if (recoveredValue120 != 3) {
               com.spire.presentation.packages.sprcgm recoveredValue121 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
               com.spire.presentation.packages.sprcgm recoveredValue122 = recoveredValue121;
               boolean recoveredValue123 = ((com.spire.presentation.packages.sprcgm)(recoveredValue121)).spr_u258C__u21AE_();
               if ((recoveredValue123 ? 1 : 0) == 0) {
                  boolean recoveredValue124 = ((com.spire.presentation.packages.sprcgm)(recoveredValue122)).spr_u2544__u21AE_();
                  if ((recoveredValue124 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprxgf recoveredValue125 = ((com.spire.presentation.packages.sprcgm)(recoveredValue122)).spr_u25D1_();
                     com.spire.presentation.packages.sprhfm recoveredValue126 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue125));
                     com.spire.presentation.packages.sprhfm recoveredValue127 = recoveredValue126;
                     com.spire.presentation.packages.sprgxh recoveredValue128 = ((com.spire.presentation.packages.sprhfm)(recoveredValue126)).spr_u00AC__u203C_();
                     byte[] recoveredValue129 = ((com.spire.presentation.packages.sprhfm)(recoveredValue127)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue130 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue128), (byte[])(recoveredValue129));
                     java.security.spec.EllipticCurve recoveredValue131 = recoveredValue130;
                     java.security.spec.ECParameterSpec recoveredValue138 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue131), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue127)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue127)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue127)).spr_u2507__u2046_()))).intValue())));
                     ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue138;
                     com.spire.presentation.packages.sprco recoveredValue139 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue140 = recoveredValue139;
                     boolean recoveredValue141 = (recoveredValue139 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue141 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue142 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue140));
                        com.spire.presentation.packages.spridm recoveredValue143 = recoveredValue142;
                        java.math.BigInteger recoveredValue144 = ((com.spire.presentation.packages.spridm)(recoveredValue143)).spr_u2447_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue144;
                        com.spire.presentation.packages.sprgbf recoveredValue145 = ((com.spire.presentation.packages.spridm)(recoveredValue142)).spr_u2157_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue145;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue146 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue140));
                        com.spire.presentation.packages.sprktm recoveredValue147 = recoveredValue146;
                        java.math.BigInteger recoveredValue148 = ((com.spire.presentation.packages.sprktm)(recoveredValue147)).spr_u2540_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue148;
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = null;
                     com.spire.presentation.packages.sprco recoveredValue149 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue150 = recoveredValue149;
                     boolean recoveredValue151 = (recoveredValue149 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue151 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue152 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue150));
                        com.spire.presentation.packages.spridm recoveredValue153 = recoveredValue152;
                        java.math.BigInteger recoveredValue154 = ((com.spire.presentation.packages.spridm)(recoveredValue153)).spr_u2447_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue154;
                        com.spire.presentation.packages.sprgbf recoveredValue155 = ((com.spire.presentation.packages.spridm)(recoveredValue152)).spr_u2157_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue155;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue156 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue150));
                        com.spire.presentation.packages.sprktm recoveredValue157 = recoveredValue156;
                        java.math.BigInteger recoveredValue158 = ((com.spire.presentation.packages.sprktm)(recoveredValue157)).spr_u2540_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue158;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprxgf recoveredValue159 = ((com.spire.presentation.packages.sprcgm)(recoveredValue122)).spr_u25D1_();
                  com.spire.presentation.packages.sprlem recoveredValue160 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue159));
                  com.spire.presentation.packages.sprlem recoveredValue161 = recoveredValue160;
                  com.spire.presentation.packages.sprhfm recoveredValue162 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue160));
                  com.spire.presentation.packages.sprhfm recoveredValue163 = recoveredValue162;
                  if (recoveredValue162 != null) {
                     java.lang.String recoveredValue164 = com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue161));
                     java.lang.String recoveredValue165 = recoveredValue164;
                     com.spire.presentation.packages.sprgxh recoveredValue166 = ((com.spire.presentation.packages.sprhfm)(recoveredValue163)).spr_u00AC__u203C_();
                     byte[] recoveredValue167 = ((com.spire.presentation.packages.sprhfm)(recoveredValue163)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue168 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue166), (byte[])(recoveredValue167));
                     java.security.spec.EllipticCurve recoveredValue169 = recoveredValue168;
                     com.spire.presentation.packages.sprxvh recoveredValue175 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue165), (java.security.spec.EllipticCurve)(recoveredValue169), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue163)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue163)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue163)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue175;
                     com.spire.presentation.packages.sprco recoveredValue176 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue177 = recoveredValue176;
                     boolean recoveredValue178 = (recoveredValue176 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue178 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue179 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue177));
                        com.spire.presentation.packages.spridm recoveredValue180 = recoveredValue179;
                        java.math.BigInteger recoveredValue181 = ((com.spire.presentation.packages.spridm)(recoveredValue180)).spr_u2447_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue181;
                        com.spire.presentation.packages.sprgbf recoveredValue182 = ((com.spire.presentation.packages.spridm)(recoveredValue179)).spr_u2157_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u201C_ = recoveredValue182;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue183 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue177));
                        com.spire.presentation.packages.sprktm recoveredValue184 = recoveredValue183;
                        java.math.BigInteger recoveredValue185 = ((com.spire.presentation.packages.sprktm)(recoveredValue184)).spr_u2540_();
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue185;
                        return;
                     }
                  } else {
                     java.lang.IllegalStateException recoveredValue187 = new java.lang.IllegalStateException();
                     throw recoveredValue187;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxum recoveredValue188 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
               com.spire.presentation.packages.sprxum recoveredValue189 = recoveredValue188;
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2026_ = recoveredValue189;
               com.spire.presentation.packages.sprlem recoveredValue190 = ((com.spire.presentation.packages.sprxum)(recoveredValue189)).spr_u25D1__u222B_();
               java.lang.String recoveredValue191 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue190));
               com.spire.presentation.packages.spreph recoveredValue192 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue191));
               com.spire.presentation.packages.spreph recoveredValue193 = recoveredValue192;
               com.spire.presentation.packages.sprgxh recoveredValue194 = ((com.spire.presentation.packages.spreph)(recoveredValue192)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue195 = recoveredValue194;
               byte[] recoveredValue196 = ((com.spire.presentation.packages.spreph)(recoveredValue193)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue197 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue194), (byte[])(recoveredValue196));
               java.security.spec.EllipticCurve recoveredValue198 = recoveredValue197;
               com.spire.presentation.packages.sprxvh recoveredValue206 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)(recoveredValue189)).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue198), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue193)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue193)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue193)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprhnj)(this)).spr_u2020_ = recoveredValue206;
               com.spire.presentation.packages.sprco recoveredValue207 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue208 = recoveredValue207;
               boolean recoveredValue209 = (recoveredValue207 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue209 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproug recoveredValue210 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue208));
                  byte[] recoveredValue211 = ((com.spire.presentation.packages.sproug)(recoveredValue210)).spr_u222D__u21C6_();
                  byte[] recoveredValue212 = recoveredValue211;
                  int recoveredValue213 = recoveredValue211.length;
                  byte[] recoveredValue214 = new byte[recoveredValue213];
                  byte[] recoveredValue215 = recoveredValue214;
                  int recoveredValue216 = 0;
                  int recoveredValue217 = (int)(recoveredValue216);
                  int recoveredValue218 = (int)(0);
                  looprecoveredValue219: while (true) {
                     int recoveredValue220 = recoveredValue212.length;
                     if (recoveredValue218 == recoveredValue220) {
                        java.math.BigInteger recoveredValue222 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue215));
                        ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue222;
                        return;
                     } else {
                        int recoveredValue223 = recoveredValue212.length;
                        int recoveredValue224 = (recoveredValue223 - 1);
                        int recoveredValue225 = (recoveredValue224 - recoveredValue217);
                        byte recoveredValue226 = recoveredValue212[recoveredValue225];
                        int recoveredValue227 = recoveredValue217 + (1);
                        recoveredValue215[recoveredValue217] = recoveredValue226;
                        int recoveredValue228 = (int)(recoveredValue227);
                        int recoveredValue229 = (int)(recoveredValue227);
                        recoveredValue217 = recoveredValue228;
                        recoveredValue218 = recoveredValue229;
                        continue looprecoveredValue219;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue230 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue208));
                  java.math.BigInteger recoveredValue231 = ((com.spire.presentation.packages.sprktm)(recoveredValue230)).spr_u322C__u20DD__u21C6_();
                  ((com.spire.presentation.packages.sprhnj)(this)).spr_u2031_ = recoveredValue231;
                  return;
               }
            }
         }
      }
   }

   private void spr_u253F__u2030_(byte[] arg0, int arg1, java.math.BigInteger arg2) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg2)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 >= 32) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 == 32) {
               return;
            } else {
               int recoveredValue7 = (arg1 + recoveredValue4);
               int recoveredValue8 = recoveredValue1.length;
               int recoveredValue9 = (recoveredValue8 - 1);
               int recoveredValue10 = (recoveredValue9 - recoveredValue4);
               byte recoveredValue11 = recoveredValue1[recoveredValue10];
               int recoveredValue12 = recoveredValue4 + (1);
               arg0[recoveredValue7] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue4 = recoveredValue13;
               recoveredValue5 = recoveredValue14;
               continue looprecoveredValue6;
            }
         }
      } else {
         byte[] recoveredValue15 = new byte[32];
         byte[] recoveredValue16 = recoveredValue15;
         int recoveredValue17 = recoveredValue16.length;
         int recoveredValue18 = recoveredValue1.length;
         int recoveredValue19 = (recoveredValue17 - recoveredValue18);
         int recoveredValue20 = recoveredValue1.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue16), (int)(recoveredValue19), (int)(recoveredValue20));
         byte[] recoveredValue21 = recoveredValue16;
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            if (recoveredValue24 == 32) {
               return;
            } else {
               int recoveredValue26 = (arg1 + recoveredValue23);
               int recoveredValue27 = recoveredValue21.length;
               int recoveredValue28 = (recoveredValue27 - 1);
               int recoveredValue29 = (recoveredValue28 - recoveredValue23);
               byte recoveredValue30 = recoveredValue21[recoveredValue29];
               int recoveredValue31 = recoveredValue23 + (1);
               arg0[recoveredValue26] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue23 = recoveredValue32;
               recoveredValue24 = recoveredValue33;
               continue looprecoveredValue25;
            }
         }
      }
   }
}
