package com.spire.presentation.packages;


import com.spire.presentation.packages.spralm;
import com.spire.presentation.packages.sprbgp;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.sprekj;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.spridm;
import com.spire.presentation.packages.sprizc;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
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

public class sprlmj implements ECPrivateKey, sprxo, sprof, sprjq {
   private transient BigInteger spr_u00B6_;
   private transient sprxum spr_u201C_;
   private transient ECParameterSpec spr_u2018_;
   private boolean spr_u2020_;
   public static final long spr_u2026_ = 7245981689601667138L;
   private String spr_u203C_ = "ECGOST3410-2012";
   private transient sprtlj spr_u201D_ = new sprtlj();
   private transient sprgbf spr_u2031_;

   @Override
   public String getAlgorithm() {
      return this.spr_u203C_;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2018_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2018_);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprlmj(sprlmj sprlmj) {
      this.spr_u00B6_ = sprlmj.spr_u00B6_;
      this.spr_u2018_ = sprlmj.spr_u2018_;
      this.spr_u2020_ = sprlmj.spr_u2020_;
      this.spr_u201D_ = sprlmj.spr_u201D_;
      this.spr_u2031_ = sprlmj.spr_u2031_;
      this.spr_u201C_ = sprlmj.spr_u201C_;
   }

   public sprlmj(ECPrivateKey ecprivatekey) {
      this.spr_u00B6_ = ecprivatekey.getS();
      this.spr_u203C_ = ecprivatekey.getAlgorithm();
      this.spr_u2018_ = ecprivatekey.getParams();
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2018_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprlmj)) {
         return false;
      }

      sprlmj sprlmj = (sprlmj)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprlmj.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprlmj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2020_ = !sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("IP_QQNN[OMYZ").equalsIgnoreCase(s);
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2522__u233E_/* $VF was: spr┢⌾ */(this.spr_u203C_, this.spr_u00B6_, this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprlmj(String s, sprzuk sprzuk, sprekj sprekj, sprrxh sprrxh) {
      sprqxk sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u203C_ = s;
      this.spr_u00B6_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprlmj sprlmj;
      if (sprrxh == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprlmj = this;
         this.spr_u2018_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprlmj = this;
         this.spr_u2018_ = new ECParameterSpec(
            ellipticcurve1,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      }

      sprlmj.spr_u201C_ = sprekj.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u2031_ = this.spr_uFE34__u2440_/* $VF was: spr︴⑀ */(sprekj);
   }

   public sprlmj(ECPrivateKeySpec ecprivatekeyspec) {
      this.spr_u00B6_ = ecprivatekeyspec.getS();
      this.spr_u2018_ = ecprivatekeyspec.getParams();
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2018_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2018_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u201D_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public byte[] getEncoded() {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u00B6_;
      int recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).bitLength();
      int recoveredValue5;
      joinrecoveredValue2: {
if (recoveredValue1 <= 256) {
         recoveredValue5 = (int)(0);
         break joinrecoveredValue2;
      } else {
         recoveredValue5 = (int)(1);
         break joinrecoveredValue2;
      }
      }
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprlem recoveredValue12;
      joinrecoveredValue7: {
if (recoveredValue6 == 0) {
         com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
         recoveredValue12 = (com.spire.presentation.packages.sprlem)(recoveredValue8);
         break joinrecoveredValue7;
      } else {
         com.spire.presentation.packages.sprlem recoveredValue10 = com.spire.presentation.packages.sprdt.spr_u2018_;
         recoveredValue12 = (com.spire.presentation.packages.sprlem)(recoveredValue10);
         break joinrecoveredValue7;
      }
      }
      com.spire.presentation.packages.sprlem recoveredValue13 = recoveredValue12;
      int recoveredValue17;
      joinrecoveredValue14: {
if (recoveredValue6 == 0) {
         recoveredValue17 = (int)(32);
         break joinrecoveredValue14;
      } else {
         recoveredValue17 = (int)(64);
         break joinrecoveredValue14;
      }
      }
      int recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprxum recoveredValue19 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u201C_;
      if (!(recoveredValue19 == null)) {
         byte[] recoveredValue20 = new byte[recoveredValue18];
         byte[] recoveredValue21 = recoveredValue20;
         java.math.BigInteger recoveredValue22 = ((com.spire.presentation.packages.sprlmj)(this)).getS();
         this.spr_u203B__u2440_((byte[])(recoveredValue21), (int)(recoveredValue18), (int)(0), (java.math.BigInteger)(recoveredValue22));
         try {
            com.spire.presentation.packages.sprcom recoveredValue29 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue13), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprlmj)(this)).spr_u201C_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue21)))));
            com.spire.presentation.packages.sprcom recoveredValue30 = recoveredValue29;
            java.lang.String recoveredValue31 = "DER";
            byte[] recoveredValue32 = ((com.spire.presentation.packages.sprcom)(recoveredValue29)).spr_u2339__u201C_((java.lang.String)(recoveredValue31));
            return (byte[])(recoveredValue32);
         } catch (java.io.IOException recoveredValue33) {
            return (byte[])(null);
         }
      }
      java.security.spec.ECParameterSpec recoveredValue34 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
      boolean recoveredValue35 = ((java.lang.Object)(recoveredValue34) instanceof com.spire.presentation.packages.sprxvh);
      com.spire.presentation.packages.sprcgm recoveredValue104;
      int recoveredValue105;
      joinrecoveredValue36: {
if ((recoveredValue35 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue37 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
         if (recoveredValue37 != null) {
            java.security.spec.ECParameterSpec recoveredValue38 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
            java.security.spec.EllipticCurve recoveredValue39 = ((java.security.spec.ECParameterSpec)(recoveredValue38)).getCurve();
            com.spire.presentation.packages.sprgxh recoveredValue40 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue39));
            com.spire.presentation.packages.sprgxh recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprhfm recoveredValue58 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue41), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue41), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2020_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprhfm recoveredValue59 = recoveredValue58;
            com.spire.presentation.packages.sprcgm recoveredValue61 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue59));
            com.spire.presentation.packages.sprcgm recoveredValue62 = recoveredValue61;
            com.spire.presentation.packages.sprqw recoveredValue63 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.security.spec.ECParameterSpec recoveredValue64 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
            java.math.BigInteger recoveredValue65 = ((java.security.spec.ECParameterSpec)(recoveredValue64)).getOrder();
            java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.sprlmj)(this)).getS();
            int recoveredValue67 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue63), (java.math.BigInteger)(recoveredValue65), (java.math.BigInteger)(recoveredValue66));
            int recoveredValue68 = recoveredValue67;
            recoveredValue104 = (com.spire.presentation.packages.sprcgm)(recoveredValue62);
recoveredValue105 = (int)(recoveredValue68);
            break joinrecoveredValue36;
         } else {
            com.spire.presentation.packages.sprcgm recoveredValue72 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprfan)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprcgm recoveredValue73 = recoveredValue72;
            com.spire.presentation.packages.sprqw recoveredValue74 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.math.BigInteger recoveredValue75 = ((com.spire.presentation.packages.sprlmj)(this)).getS();
            int recoveredValue76 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue74), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue75));
            int recoveredValue77 = recoveredValue76;
            recoveredValue104 = (com.spire.presentation.packages.sprcgm)(recoveredValue73);
recoveredValue105 = (int)(recoveredValue77);
            break joinrecoveredValue36;
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue79 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
         com.spire.presentation.packages.sprxvh recoveredValue80 = (com.spire.presentation.packages.sprxvh)((java.lang.Object)(recoveredValue79));
         java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprxvh)(recoveredValue80)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprlem recoveredValue82 = com.spire.presentation.packages.sprqpj.spr_u2522__u2022_((java.lang.String)(recoveredValue81));
         com.spire.presentation.packages.sprlem recoveredValue83 = recoveredValue82;
         com.spire.presentation.packages.sprlem recoveredValue93;
         joinrecoveredValue84: {
   if (recoveredValue82 != null) {
            recoveredValue93 = (com.spire.presentation.packages.sprlem)(recoveredValue83);
            break joinrecoveredValue84;
         } else {
            com.spire.presentation.packages.sprlem recoveredValue90 = new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprlem recoveredValue91 = recoveredValue90;
            recoveredValue93 = (com.spire.presentation.packages.sprlem)(recoveredValue91);
            break joinrecoveredValue84;
         }
         }
         com.spire.presentation.packages.sprcgm recoveredValue95 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprlem)(recoveredValue93));
         com.spire.presentation.packages.sprcgm recoveredValue96 = recoveredValue95;
         com.spire.presentation.packages.sprqw recoveredValue97 = com.spire.presentation.packages.sprsci.spr_u203B_;
         java.security.spec.ECParameterSpec recoveredValue98 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2018_;
         java.math.BigInteger recoveredValue99 = ((java.security.spec.ECParameterSpec)(recoveredValue98)).getOrder();
         java.math.BigInteger recoveredValue100 = ((com.spire.presentation.packages.sprlmj)(this)).getS();
         int recoveredValue101 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue97), (java.math.BigInteger)(recoveredValue99), (java.math.BigInteger)(recoveredValue100));
         int recoveredValue102 = recoveredValue101;
         recoveredValue104 = (com.spire.presentation.packages.sprcgm)(recoveredValue96);
recoveredValue105 = (int)(recoveredValue102);
         break joinrecoveredValue36;
      }
      }
      com.spire.presentation.packages.sprgbf recoveredValue106 = ((com.spire.presentation.packages.sprlmj)(this)).spr_u2031_;
      com.spire.presentation.packages.spridm recoveredValue118;
      joinrecoveredValue108: {
if (recoveredValue106 == null) {
         com.spire.presentation.packages.spridm recoveredValue110 = new com.spire.presentation.packages.spridm((int)(recoveredValue105), (java.math.BigInteger)((((com.spire.presentation.packages.sprlmj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue104));
         com.spire.presentation.packages.spridm recoveredValue111 = recoveredValue110;
         recoveredValue118 = (com.spire.presentation.packages.spridm)(recoveredValue111);
         break joinrecoveredValue108;
      } else {
         com.spire.presentation.packages.spridm recoveredValue115 = new com.spire.presentation.packages.spridm((int)(recoveredValue105), (java.math.BigInteger)((((com.spire.presentation.packages.sprlmj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprlmj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprco)(recoveredValue104));
         com.spire.presentation.packages.spridm recoveredValue116 = recoveredValue115;
         recoveredValue118 = (com.spire.presentation.packages.spridm)(recoveredValue116);
         break joinrecoveredValue108;
      }
      }
      try {
         com.spire.presentation.packages.sprcom recoveredValue124 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue13), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue104)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue118)).spr_u201C_())));
         com.spire.presentation.packages.sprcom recoveredValue125 = recoveredValue124;
         java.lang.String recoveredValue126 = "DER";
         byte[] recoveredValue127 = ((com.spire.presentation.packages.sprcom)(recoveredValue124)).spr_u2339__u201C_((java.lang.String)(recoveredValue126));
         return (byte[])(recoveredValue127);
      } catch (java.io.IOException recoveredValue128) {
         return (byte[])(null);
      }
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprlmj(sprcom sprcom) throws IOException {
      this.spr_u2030__u233E_/* $VF was: spr‰⌾ */(sprcom);
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public BigInteger getS() {
      return this.spr_u00B6_;
   }

   public sprlmj(String s, sprzuk sprzuk) {
      this.spr_u203C_ = s;
      this.spr_u00B6_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2018_ = null;
   }

   @Override
   public String getFormat() {
      return sprbgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\t\u000f\u0011oz");
   }

   public sprlmj(sprguh sprguh) {
      this.spr_u00B6_ = sprguh.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (sprguh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2018_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprguh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         this.spr_u2018_ = null;
      }
   }

   public sprlmj(String s, sprzuk sprzuk, sprekj sprekj, ECParameterSpec ecparameterspec) {
      sprqxk sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u203C_ = s;
      this.spr_u00B6_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprlmj sprlmj;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprlmj = this;
         this.spr_u2018_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         sprlmj = this;
         this.spr_u2018_ = ecparameterspec;
      }

      sprlmj.spr_u201C_ = sprekj.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u2031_ = this.spr_uFE34__u2440_/* $VF was: spr︴⑀ */(sprekj);
   }

   public sprlmj() {
   }

   private /* synthetic */ sprgbf spr_uFE34__u2440_(sprekj arg0) {
        return sprvhm.spr_u2531__u201C_((Object)arg0.getEncoded()).spr_u2153__u21A0_();
    }

   private void spr_u2030__u233E_(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprco)(recoveredValue1)).spr_u201C_();
      com.spire.presentation.packages.sprxgf recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = (recoveredValue2 instanceof com.spire.presentation.packages.sprszm);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
         com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprddm)(recoveredValue5)).spr_u25D1_();
         com.spire.presentation.packages.sprcgm recoveredValue7 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.sprcgm recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u258C__u21AE_();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprcgm)(recoveredValue8)).spr_u2544__u21AE_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxgf recoveredValue11 = ((com.spire.presentation.packages.sprcgm)(recoveredValue8)).spr_u25D1_();
               com.spire.presentation.packages.sprhfm recoveredValue12 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprhfm recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprgxh recoveredValue14 = ((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u00AC__u203C_();
               byte[] recoveredValue15 = ((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue16 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue14), (byte[])(recoveredValue15));
               java.security.spec.EllipticCurve recoveredValue17 = recoveredValue16;
               java.security.spec.ECParameterSpec recoveredValue24 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue17), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2507__u2046_()))).intValue())));
               this.spr_u2018_ = recoveredValue24;
               com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue26 = recoveredValue25;
               boolean recoveredValue27 = (recoveredValue25 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue27 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue28 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue26));
                  com.spire.presentation.packages.spridm recoveredValue29 = recoveredValue28;
                  java.math.BigInteger recoveredValue30 = ((com.spire.presentation.packages.spridm)(recoveredValue29)).spr_u2447_();
                  this.spr_u00B6_ = recoveredValue30;
                  com.spire.presentation.packages.sprgbf recoveredValue31 = ((com.spire.presentation.packages.spridm)(recoveredValue28)).spr_u2157_();
                  this.spr_u2031_ = recoveredValue31;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue32 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue26));
                  com.spire.presentation.packages.sprktm recoveredValue33 = recoveredValue32;
                  java.math.BigInteger recoveredValue34 = ((com.spire.presentation.packages.sprktm)(recoveredValue33)).spr_u2540_();
                  this.spr_u00B6_ = recoveredValue34;
                  return;
               }
            } else {
               this.spr_u2018_ = null;
               com.spire.presentation.packages.sprco recoveredValue35 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue36 = recoveredValue35;
               boolean recoveredValue37 = (recoveredValue35 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue38 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue36));
                  com.spire.presentation.packages.spridm recoveredValue39 = recoveredValue38;
                  java.math.BigInteger recoveredValue40 = ((com.spire.presentation.packages.spridm)(recoveredValue39)).spr_u2447_();
                  this.spr_u00B6_ = recoveredValue40;
                  com.spire.presentation.packages.sprgbf recoveredValue41 = ((com.spire.presentation.packages.spridm)(recoveredValue38)).spr_u2157_();
                  this.spr_u2031_ = recoveredValue41;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue42 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue36));
                  com.spire.presentation.packages.sprktm recoveredValue43 = recoveredValue42;
                  java.math.BigInteger recoveredValue44 = ((com.spire.presentation.packages.sprktm)(recoveredValue43)).spr_u2540_();
                  this.spr_u00B6_ = recoveredValue44;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprxgf recoveredValue45 = ((com.spire.presentation.packages.sprcgm)(recoveredValue8)).spr_u25D1_();
            com.spire.presentation.packages.sprlem recoveredValue46 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue45));
            com.spire.presentation.packages.sprlem recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprhfm recoveredValue48 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue46));
            com.spire.presentation.packages.sprhfm recoveredValue49 = recoveredValue48;
            if (recoveredValue48 != null) {
               com.spire.presentation.packages.sprgxh recoveredValue50 = ((com.spire.presentation.packages.sprhfm)(recoveredValue49)).spr_u00AC__u203C_();
               byte[] recoveredValue51 = ((com.spire.presentation.packages.sprhfm)(recoveredValue49)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue52 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue50), (byte[])(recoveredValue51));
               java.security.spec.EllipticCurve recoveredValue53 = recoveredValue52;
               com.spire.presentation.packages.sprxvh recoveredValue60 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue47)))), (java.security.spec.EllipticCurve)(recoveredValue53), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue49)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue49)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue49)).spr_u2507__u2046_())));
               this.spr_u2018_ = recoveredValue60;
               com.spire.presentation.packages.sprco recoveredValue61 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue62 = recoveredValue61;
               boolean recoveredValue63 = (recoveredValue61 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue63 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue64 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue62));
                  com.spire.presentation.packages.spridm recoveredValue65 = recoveredValue64;
                  java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.spridm)(recoveredValue65)).spr_u2447_();
                  this.spr_u00B6_ = recoveredValue66;
                  com.spire.presentation.packages.sprgbf recoveredValue67 = ((com.spire.presentation.packages.spridm)(recoveredValue64)).spr_u2157_();
                  this.spr_u2031_ = recoveredValue67;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue68 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue62));
                  com.spire.presentation.packages.sprktm recoveredValue69 = recoveredValue68;
                  java.math.BigInteger recoveredValue70 = ((com.spire.presentation.packages.sprktm)(recoveredValue69)).spr_u2540_();
                  this.spr_u00B6_ = recoveredValue70;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhfm recoveredValue71 = com.spire.presentation.packages.spralm.spr_u21A0__u2501_((com.spire.presentation.packages.sprlem)(recoveredValue47));
               com.spire.presentation.packages.sprhfm recoveredValue72 = recoveredValue71;
               com.spire.presentation.packages.sprgxh recoveredValue73 = ((com.spire.presentation.packages.sprhfm)(recoveredValue71)).spr_u00AC__u203C_();
               byte[] recoveredValue74 = ((com.spire.presentation.packages.sprhfm)(recoveredValue72)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue75 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue73), (byte[])(recoveredValue74));
               java.security.spec.EllipticCurve recoveredValue76 = recoveredValue75;
               com.spire.presentation.packages.sprxvh recoveredValue83 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue47)))), (java.security.spec.EllipticCurve)(recoveredValue76), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue72)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue72)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue72)).spr_u2507__u2046_())));
               this.spr_u2018_ = recoveredValue83;
               com.spire.presentation.packages.sprco recoveredValue84 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue85 = recoveredValue84;
               boolean recoveredValue86 = (recoveredValue84 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue86 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue87 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue85));
                  com.spire.presentation.packages.spridm recoveredValue88 = recoveredValue87;
                  java.math.BigInteger recoveredValue89 = ((com.spire.presentation.packages.spridm)(recoveredValue88)).spr_u2447_();
                  this.spr_u00B6_ = recoveredValue89;
                  com.spire.presentation.packages.sprgbf recoveredValue90 = ((com.spire.presentation.packages.spridm)(recoveredValue87)).spr_u2157_();
                  this.spr_u2031_ = recoveredValue90;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue91 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue85));
                  com.spire.presentation.packages.sprktm recoveredValue92 = recoveredValue91;
                  java.math.BigInteger recoveredValue93 = ((com.spire.presentation.packages.sprktm)(recoveredValue92)).spr_u2540_();
                  this.spr_u00B6_ = recoveredValue93;
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprszm recoveredValue94 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         int recoveredValue95 = ((com.spire.presentation.packages.sprszm)(recoveredValue94)).spr_u2339_();
         if (recoveredValue95 == 2) {
            com.spire.presentation.packages.sprddm recoveredValue96 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue97 = ((com.spire.presentation.packages.sprddm)(recoveredValue96)).spr_u25D1_();
            com.spire.presentation.packages.sprxum recoveredValue98 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue97));
            this.spr_u201C_ = recoveredValue98;
            com.spire.presentation.packages.sprxum recoveredValue99 = this.spr_u201C_;
            com.spire.presentation.packages.sprlem recoveredValue100 = ((com.spire.presentation.packages.sprxum)(recoveredValue99)).spr_u25D1__u222B_();
            java.lang.String recoveredValue101 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue100));
            com.spire.presentation.packages.spreph recoveredValue102 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue101));
            com.spire.presentation.packages.spreph recoveredValue103 = recoveredValue102;
            com.spire.presentation.packages.sprgxh recoveredValue104 = ((com.spire.presentation.packages.spreph)(recoveredValue102)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue105 = recoveredValue104;
            byte[] recoveredValue106 = ((com.spire.presentation.packages.spreph)(recoveredValue103)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue107 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue104), (byte[])(recoveredValue106));
            java.security.spec.EllipticCurve recoveredValue108 = recoveredValue107;
            com.spire.presentation.packages.sprxvh recoveredValue117 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)((this.spr_u201C_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue108), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue103)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue103)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue103)).spr_u2507__u2046_())));
            this.spr_u2018_ = recoveredValue117;
            com.spire.presentation.packages.sproug recoveredValue118 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u2042_();
            com.spire.presentation.packages.sproug recoveredValue119 = recoveredValue118;
            byte[] recoveredValue120 = ((com.spire.presentation.packages.sproug)(recoveredValue118)).spr_u222D__u21C6_();
            int recoveredValue121 = recoveredValue120.length;
            if (recoveredValue121 == 32) {
               java.math.BigInteger recoveredValue125 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue119)).spr_u222D__u21C6_()))))));
               this.spr_u00B6_ = recoveredValue125;
               return;
            } else {
               byte[] recoveredValue126 = ((com.spire.presentation.packages.sproug)(recoveredValue119)).spr_u222D__u21C6_();
               int recoveredValue127 = recoveredValue126.length;
               if (recoveredValue127 != 64) {
                  com.spire.presentation.packages.sprco recoveredValue128 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                  com.spire.presentation.packages.sprco recoveredValue129 = recoveredValue128;
                  boolean recoveredValue130 = (recoveredValue128 instanceof com.spire.presentation.packages.sprktm);
                  if ((recoveredValue130 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sproug recoveredValue131 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue129));
                     byte[] recoveredValue132 = ((com.spire.presentation.packages.sproug)(recoveredValue131)).spr_u222D__u21C6_();
                     byte[] recoveredValue133 = recoveredValue132;
                     java.math.BigInteger recoveredValue136 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])(recoveredValue133)))));
                     this.spr_u00B6_ = recoveredValue136;
                     return;
                  } else {
                     com.spire.presentation.packages.sprktm recoveredValue137 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue129));
                     java.math.BigInteger recoveredValue138 = ((com.spire.presentation.packages.sprktm)(recoveredValue137)).spr_u322C__u20DD__u21C6_();
                     this.spr_u00B6_ = recoveredValue138;
                     return;
                  }
               } else {
                  java.math.BigInteger recoveredValue142 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue119)).spr_u222D__u21C6_()))))));
                  this.spr_u00B6_ = recoveredValue142;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprszm recoveredValue143 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
            int recoveredValue144 = ((com.spire.presentation.packages.sprszm)(recoveredValue143)).spr_u2339_();
            if (recoveredValue144 != 3) {
               com.spire.presentation.packages.sprddm recoveredValue145 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue146 = ((com.spire.presentation.packages.sprddm)(recoveredValue145)).spr_u25D1_();
               com.spire.presentation.packages.sprcgm recoveredValue147 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue146));
               com.spire.presentation.packages.sprcgm recoveredValue148 = recoveredValue147;
               boolean recoveredValue149 = ((com.spire.presentation.packages.sprcgm)(recoveredValue147)).spr_u258C__u21AE_();
               if ((recoveredValue149 ? 1 : 0) == 0) {
                  boolean recoveredValue150 = ((com.spire.presentation.packages.sprcgm)(recoveredValue148)).spr_u2544__u21AE_();
                  if ((recoveredValue150 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprxgf recoveredValue151 = ((com.spire.presentation.packages.sprcgm)(recoveredValue148)).spr_u25D1_();
                     com.spire.presentation.packages.sprhfm recoveredValue152 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue151));
                     com.spire.presentation.packages.sprhfm recoveredValue153 = recoveredValue152;
                     com.spire.presentation.packages.sprgxh recoveredValue154 = ((com.spire.presentation.packages.sprhfm)(recoveredValue152)).spr_u00AC__u203C_();
                     byte[] recoveredValue155 = ((com.spire.presentation.packages.sprhfm)(recoveredValue153)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue156 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue154), (byte[])(recoveredValue155));
                     java.security.spec.EllipticCurve recoveredValue157 = recoveredValue156;
                     java.security.spec.ECParameterSpec recoveredValue164 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue157), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue153)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue153)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue153)).spr_u2507__u2046_()))).intValue())));
                     this.spr_u2018_ = recoveredValue164;
                     com.spire.presentation.packages.sprco recoveredValue165 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue166 = recoveredValue165;
                     boolean recoveredValue167 = (recoveredValue165 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue167 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue168 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue166));
                        com.spire.presentation.packages.spridm recoveredValue169 = recoveredValue168;
                        java.math.BigInteger recoveredValue170 = ((com.spire.presentation.packages.spridm)(recoveredValue169)).spr_u2447_();
                        this.spr_u00B6_ = recoveredValue170;
                        com.spire.presentation.packages.sprgbf recoveredValue171 = ((com.spire.presentation.packages.spridm)(recoveredValue168)).spr_u2157_();
                        this.spr_u2031_ = recoveredValue171;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue172 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue166));
                        com.spire.presentation.packages.sprktm recoveredValue173 = recoveredValue172;
                        java.math.BigInteger recoveredValue174 = ((com.spire.presentation.packages.sprktm)(recoveredValue173)).spr_u2540_();
                        this.spr_u00B6_ = recoveredValue174;
                        return;
                     }
                  } else {
                     this.spr_u2018_ = null;
                     com.spire.presentation.packages.sprco recoveredValue175 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue176 = recoveredValue175;
                     boolean recoveredValue177 = (recoveredValue175 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue177 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue178 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue176));
                        com.spire.presentation.packages.spridm recoveredValue179 = recoveredValue178;
                        java.math.BigInteger recoveredValue180 = ((com.spire.presentation.packages.spridm)(recoveredValue179)).spr_u2447_();
                        this.spr_u00B6_ = recoveredValue180;
                        com.spire.presentation.packages.sprgbf recoveredValue181 = ((com.spire.presentation.packages.spridm)(recoveredValue178)).spr_u2157_();
                        this.spr_u2031_ = recoveredValue181;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue182 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue176));
                        com.spire.presentation.packages.sprktm recoveredValue183 = recoveredValue182;
                        java.math.BigInteger recoveredValue184 = ((com.spire.presentation.packages.sprktm)(recoveredValue183)).spr_u2540_();
                        this.spr_u00B6_ = recoveredValue184;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprxgf recoveredValue185 = ((com.spire.presentation.packages.sprcgm)(recoveredValue148)).spr_u25D1_();
                  com.spire.presentation.packages.sprlem recoveredValue186 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue185));
                  com.spire.presentation.packages.sprlem recoveredValue187 = recoveredValue186;
                  com.spire.presentation.packages.sprhfm recoveredValue188 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue186));
                  com.spire.presentation.packages.sprhfm recoveredValue189 = recoveredValue188;
                  if (recoveredValue188 != null) {
                     com.spire.presentation.packages.sprgxh recoveredValue190 = ((com.spire.presentation.packages.sprhfm)(recoveredValue189)).spr_u00AC__u203C_();
                     byte[] recoveredValue191 = ((com.spire.presentation.packages.sprhfm)(recoveredValue189)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue192 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue190), (byte[])(recoveredValue191));
                     java.security.spec.EllipticCurve recoveredValue193 = recoveredValue192;
                     com.spire.presentation.packages.sprxvh recoveredValue200 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue187)))), (java.security.spec.EllipticCurve)(recoveredValue193), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue189)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue189)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue189)).spr_u2507__u2046_())));
                     this.spr_u2018_ = recoveredValue200;
                     com.spire.presentation.packages.sprco recoveredValue201 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue202 = recoveredValue201;
                     boolean recoveredValue203 = (recoveredValue201 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue203 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue204 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue202));
                        com.spire.presentation.packages.spridm recoveredValue205 = recoveredValue204;
                        java.math.BigInteger recoveredValue206 = ((com.spire.presentation.packages.spridm)(recoveredValue205)).spr_u2447_();
                        this.spr_u00B6_ = recoveredValue206;
                        com.spire.presentation.packages.sprgbf recoveredValue207 = ((com.spire.presentation.packages.spridm)(recoveredValue204)).spr_u2157_();
                        this.spr_u2031_ = recoveredValue207;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue208 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue202));
                        com.spire.presentation.packages.sprktm recoveredValue209 = recoveredValue208;
                        java.math.BigInteger recoveredValue210 = ((com.spire.presentation.packages.sprktm)(recoveredValue209)).spr_u2540_();
                        this.spr_u00B6_ = recoveredValue210;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhfm recoveredValue211 = com.spire.presentation.packages.spralm.spr_u21A0__u2501_((com.spire.presentation.packages.sprlem)(recoveredValue187));
                     com.spire.presentation.packages.sprhfm recoveredValue212 = recoveredValue211;
                     com.spire.presentation.packages.sprgxh recoveredValue213 = ((com.spire.presentation.packages.sprhfm)(recoveredValue211)).spr_u00AC__u203C_();
                     byte[] recoveredValue214 = ((com.spire.presentation.packages.sprhfm)(recoveredValue212)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue215 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue213), (byte[])(recoveredValue214));
                     java.security.spec.EllipticCurve recoveredValue216 = recoveredValue215;
                     com.spire.presentation.packages.sprxvh recoveredValue223 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue187)))), (java.security.spec.EllipticCurve)(recoveredValue216), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue212)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue212)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue212)).spr_u2507__u2046_())));
                     this.spr_u2018_ = recoveredValue223;
                     com.spire.presentation.packages.sprco recoveredValue224 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue225 = recoveredValue224;
                     boolean recoveredValue226 = (recoveredValue224 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue226 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spridm recoveredValue227 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue225));
                        com.spire.presentation.packages.spridm recoveredValue228 = recoveredValue227;
                        java.math.BigInteger recoveredValue229 = ((com.spire.presentation.packages.spridm)(recoveredValue228)).spr_u2447_();
                        this.spr_u00B6_ = recoveredValue229;
                        com.spire.presentation.packages.sprgbf recoveredValue230 = ((com.spire.presentation.packages.spridm)(recoveredValue227)).spr_u2157_();
                        this.spr_u2031_ = recoveredValue230;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue231 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue225));
                        com.spire.presentation.packages.sprktm recoveredValue232 = recoveredValue231;
                        java.math.BigInteger recoveredValue233 = ((com.spire.presentation.packages.sprktm)(recoveredValue232)).spr_u2540_();
                        this.spr_u00B6_ = recoveredValue233;
                        return;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprddm recoveredValue234 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue235 = ((com.spire.presentation.packages.sprddm)(recoveredValue234)).spr_u25D1_();
               com.spire.presentation.packages.sprxum recoveredValue236 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue235));
               this.spr_u201C_ = recoveredValue236;
               com.spire.presentation.packages.sprxum recoveredValue237 = this.spr_u201C_;
               com.spire.presentation.packages.sprlem recoveredValue238 = ((com.spire.presentation.packages.sprxum)(recoveredValue237)).spr_u25D1__u222B_();
               java.lang.String recoveredValue239 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue238));
               com.spire.presentation.packages.spreph recoveredValue240 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue239));
               com.spire.presentation.packages.spreph recoveredValue241 = recoveredValue240;
               com.spire.presentation.packages.sprgxh recoveredValue242 = ((com.spire.presentation.packages.spreph)(recoveredValue240)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue243 = recoveredValue242;
               byte[] recoveredValue244 = ((com.spire.presentation.packages.spreph)(recoveredValue241)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue245 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue242), (byte[])(recoveredValue244));
               java.security.spec.EllipticCurve recoveredValue246 = recoveredValue245;
               com.spire.presentation.packages.sprxvh recoveredValue255 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)((this.spr_u201C_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue246), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue241)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue241)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue241)).spr_u2507__u2046_())));
               this.spr_u2018_ = recoveredValue255;
               com.spire.presentation.packages.sproug recoveredValue256 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u2042_();
               com.spire.presentation.packages.sproug recoveredValue257 = recoveredValue256;
               byte[] recoveredValue258 = ((com.spire.presentation.packages.sproug)(recoveredValue256)).spr_u222D__u21C6_();
               int recoveredValue259 = recoveredValue258.length;
               if (recoveredValue259 == 32) {
                  java.math.BigInteger recoveredValue263 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue257)).spr_u222D__u21C6_()))))));
                  this.spr_u00B6_ = recoveredValue263;
                  return;
               } else {
                  byte[] recoveredValue264 = ((com.spire.presentation.packages.sproug)(recoveredValue257)).spr_u222D__u21C6_();
                  int recoveredValue265 = recoveredValue264.length;
                  if (recoveredValue265 != 64) {
                     com.spire.presentation.packages.sprco recoveredValue266 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprco recoveredValue267 = recoveredValue266;
                     boolean recoveredValue268 = (recoveredValue266 instanceof com.spire.presentation.packages.sprktm);
                     if ((recoveredValue268 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sproug recoveredValue269 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue267));
                        byte[] recoveredValue270 = ((com.spire.presentation.packages.sproug)(recoveredValue269)).spr_u222D__u21C6_();
                        byte[] recoveredValue271 = recoveredValue270;
                        java.math.BigInteger recoveredValue274 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])(recoveredValue271)))));
                        this.spr_u00B6_ = recoveredValue274;
                        return;
                     } else {
                        com.spire.presentation.packages.sprktm recoveredValue275 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue267));
                        java.math.BigInteger recoveredValue276 = ((com.spire.presentation.packages.sprktm)(recoveredValue275)).spr_u322C__u20DD__u21C6_();
                        this.spr_u00B6_ = recoveredValue276;
                        return;
                     }
                  } else {
                     java.math.BigInteger recoveredValue280 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue257)).spr_u222D__u21C6_()))))));
                     this.spr_u00B6_ = recoveredValue280;
                     return;
                  }
               }
            }
         }
      }
   }

   private void spr_u203B__u2440_(byte[] arg0, int arg1, int arg2, java.math.BigInteger arg3) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg3)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 >= arg1) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 == arg1) {
               return;
            } else {
               int recoveredValue7 = (arg2 + recoveredValue4);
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
         byte[] recoveredValue15 = new byte[arg1];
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
            if (recoveredValue24 == arg1) {
               return;
            } else {
               int recoveredValue26 = (arg2 + recoveredValue23);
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
