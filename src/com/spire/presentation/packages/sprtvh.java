package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbjo;
import com.spire.presentation.packages.sprboh;
import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.spridm;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sprpaz;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxo;
import com.spire.presentation.packages.sprxvh;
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

public class sprtvh implements ECPrivateKey, sprxo, sprof, sprjq {
   private String spr_u2018_ ;
   private BigInteger spr_u2020_;
   private sprtlj spr_u2026_ ;
   private ECParameterSpec spr_u203C_;
   private sprgbf spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u203C_);
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u2026_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprpaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004gat3M7E5Aao$]")).append(s);
      stringbuffer.append(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f2\u001f2\u001f2\u001f2\u001f2\u001f2\u001fA\u00052"))
         .append(this.spr_u2020_.toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2031_ = !sprpaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014j\u0002k\ft\u0013a\u0012w\u0004`").equalsIgnoreCase(s);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2026_.spr_u2109_/* $VF was: spr℉ */();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprxvh);
      com.spire.presentation.packages.sprcgm recoveredValue54;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
         if (recoveredValue3 != null) {
            java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
            java.security.spec.EllipticCurve recoveredValue5 = ((java.security.spec.ECParameterSpec)(recoveredValue4)).getCurve();
            com.spire.presentation.packages.sprgxh recoveredValue6 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue5));
            com.spire.presentation.packages.sprgxh recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprhfm recoveredValue24 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue7), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue7), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprtvh)(this)).spr_u2031_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprhfm recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprcgm recoveredValue27 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue25));
            com.spire.presentation.packages.sprcgm recoveredValue28 = recoveredValue27;
            recoveredValue54 = (com.spire.presentation.packages.sprcgm)(recoveredValue28);
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.sprcgm recoveredValue32 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprfan)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprcgm recoveredValue33 = recoveredValue32;
            recoveredValue54 = (com.spire.presentation.packages.sprcgm)(recoveredValue33);
            break joinrecoveredValue2;
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue35 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
         com.spire.presentation.packages.sprxvh recoveredValue36 = (com.spire.presentation.packages.sprxvh)((java.lang.Object)(recoveredValue35));
         java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprxvh)(recoveredValue36)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprlem recoveredValue38 = com.spire.presentation.packages.sprqpj.spr_u2522__u2022_((java.lang.String)(recoveredValue37));
         com.spire.presentation.packages.sprlem recoveredValue39 = recoveredValue38;
         com.spire.presentation.packages.sprlem recoveredValue49;
         joinrecoveredValue40: {
   if (recoveredValue38 != null) {
            recoveredValue49 = (com.spire.presentation.packages.sprlem)(recoveredValue39);
            break joinrecoveredValue40;
         } else {
            com.spire.presentation.packages.sprlem recoveredValue46 = new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprlem recoveredValue47 = recoveredValue46;
            recoveredValue49 = (com.spire.presentation.packages.sprlem)(recoveredValue47);
            break joinrecoveredValue40;
         }
         }
         com.spire.presentation.packages.sprcgm recoveredValue51 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprlem)(recoveredValue49));
         com.spire.presentation.packages.sprcgm recoveredValue52 = recoveredValue51;
         recoveredValue54 = (com.spire.presentation.packages.sprcgm)(recoveredValue52);
         break joinrecoveredValue2;
      }
      }
      java.security.spec.ECParameterSpec recoveredValue55 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
      int recoveredValue67;
      joinrecoveredValue56: {
if (recoveredValue55 != null) {
         java.security.spec.ECParameterSpec recoveredValue57 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u203C_;
         java.math.BigInteger recoveredValue58 = ((java.security.spec.ECParameterSpec)(recoveredValue57)).getOrder();
         java.math.BigInteger recoveredValue59 = ((com.spire.presentation.packages.sprtvh)(this)).getS();
         int recoveredValue60 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(null), (java.math.BigInteger)(recoveredValue58), (java.math.BigInteger)(recoveredValue59));
         int recoveredValue61 = recoveredValue60;
         recoveredValue67 = (int)(recoveredValue61);
         break joinrecoveredValue56;
      } else {
         java.math.BigInteger recoveredValue63 = ((com.spire.presentation.packages.sprtvh)(this)).getS();
         int recoveredValue64 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(null), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue63));
         int recoveredValue65 = recoveredValue64;
         recoveredValue67 = (int)(recoveredValue65);
         break joinrecoveredValue56;
      }
      }
      com.spire.presentation.packages.sprgbf recoveredValue68 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u201D_;
      com.spire.presentation.packages.spridm recoveredValue80;
      joinrecoveredValue70: {
if (recoveredValue68 == null) {
         com.spire.presentation.packages.spridm recoveredValue72 = new com.spire.presentation.packages.spridm((int)(recoveredValue67), (java.math.BigInteger)((((com.spire.presentation.packages.sprtvh)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue54));
         com.spire.presentation.packages.spridm recoveredValue73 = recoveredValue72;
         recoveredValue80 = (com.spire.presentation.packages.spridm)(recoveredValue73);
         break joinrecoveredValue70;
      } else {
         com.spire.presentation.packages.spridm recoveredValue77 = new com.spire.presentation.packages.spridm((int)(recoveredValue67), (java.math.BigInteger)((((com.spire.presentation.packages.sprtvh)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprtvh)(this)).spr_u201D_)), (com.spire.presentation.packages.sprco)(recoveredValue54));
         com.spire.presentation.packages.spridm recoveredValue78 = recoveredValue77;
         recoveredValue80 = (com.spire.presentation.packages.spridm)(recoveredValue78);
         break joinrecoveredValue70;
      }
      }
      try {
         java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprtvh)(this)).spr_u2018_;
         java.lang.String recoveredValue82 = "ECGOST3410";
         boolean recoveredValue83 = ((java.lang.String)(recoveredValue81)).equals((java.lang.Object)(recoveredValue82));
         com.spire.presentation.packages.sprcom recoveredValue102;
         com.spire.presentation.packages.sprcom recoveredValue103;
         joinrecoveredValue85: {
   if ((recoveredValue83 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcom recoveredValue91 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue54)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue80)).spr_u201C_())));
            com.spire.presentation.packages.sprcom recoveredValue92 = recoveredValue91;
            recoveredValue102 = (com.spire.presentation.packages.sprcom)(recoveredValue92);
   recoveredValue103 = (com.spire.presentation.packages.sprcom)(recoveredValue91);
            break joinrecoveredValue85;
         } else {
            com.spire.presentation.packages.sprcom recoveredValue99 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_u00AE_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue54)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue80)).spr_u201C_())));
            com.spire.presentation.packages.sprcom recoveredValue100 = recoveredValue99;
            recoveredValue102 = (com.spire.presentation.packages.sprcom)(recoveredValue100);
   recoveredValue103 = (com.spire.presentation.packages.sprcom)(recoveredValue99);
            break joinrecoveredValue85;
         }
         }
         java.lang.String recoveredValue104 = "DER";
         byte[] recoveredValue105 = ((com.spire.presentation.packages.sprcom)(recoveredValue103)).spr_u2339__u201C_((java.lang.String)(recoveredValue104));
         return (byte[])(recoveredValue105);
      } catch (java.io.IOException recoveredValue106) {
         return (byte[])(null);
      }
   }

   @Override
   public BigInteger getS() {
      return this.spr_u2020_;
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u2026_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public String getFormat() {
      return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oY|A\u001c*");
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2018_;
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2020_;
   }

   

   

   

   

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u203C_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprtvh)) {
         return false;
      }

      sprtvh sprtvh = (sprtvh)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprtvh.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprtvh.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   

   

   private /* synthetic */ sprgbf spr_u322C__u20DD__u233E_(sprboh arg0) {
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
      com.spire.presentation.packages.sprcgm recoveredValue2 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprcgm recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprcgm)(recoveredValue2)).spr_u258C__u21AE_();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprcgm)(recoveredValue3)).spr_u2544__u21AE_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprxgf recoveredValue6 = ((com.spire.presentation.packages.sprcgm)(recoveredValue3)).spr_u25D1_();
            com.spire.presentation.packages.sprhfm recoveredValue7 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprhfm recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprgxh recoveredValue9 = ((com.spire.presentation.packages.sprhfm)(recoveredValue7)).spr_u00AC__u203C_();
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprhfm)(recoveredValue8)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue11 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue9), (byte[])(recoveredValue10));
            java.security.spec.EllipticCurve recoveredValue12 = recoveredValue11;
            java.security.spec.ECParameterSpec recoveredValue19 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue12), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue8)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue8)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue8)).spr_u2507__u2046_()))).intValue())));
            this.spr_u203C_ = recoveredValue19;
            com.spire.presentation.packages.sprco recoveredValue20 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue21 = recoveredValue20;
            boolean recoveredValue22 = (recoveredValue20 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue22 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue23 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
               com.spire.presentation.packages.spridm recoveredValue24 = recoveredValue23;
               java.math.BigInteger recoveredValue25 = ((com.spire.presentation.packages.spridm)(recoveredValue24)).spr_u2447_();
               this.spr_u2020_ = recoveredValue25;
               com.spire.presentation.packages.sprgbf recoveredValue26 = ((com.spire.presentation.packages.spridm)(recoveredValue23)).spr_u2157_();
               this.spr_u201D_ = recoveredValue26;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue27 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
               com.spire.presentation.packages.sprktm recoveredValue28 = recoveredValue27;
               java.math.BigInteger recoveredValue29 = ((com.spire.presentation.packages.sprktm)(recoveredValue28)).spr_u2540_();
               this.spr_u2020_ = recoveredValue29;
               return;
            }
         } else {
            this.spr_u203C_ = null;
            com.spire.presentation.packages.sprco recoveredValue30 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue31 = recoveredValue30;
            boolean recoveredValue32 = (recoveredValue30 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue32 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue33 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue31));
               com.spire.presentation.packages.spridm recoveredValue34 = recoveredValue33;
               java.math.BigInteger recoveredValue35 = ((com.spire.presentation.packages.spridm)(recoveredValue34)).spr_u2447_();
               this.spr_u2020_ = recoveredValue35;
               com.spire.presentation.packages.sprgbf recoveredValue36 = ((com.spire.presentation.packages.spridm)(recoveredValue33)).spr_u2157_();
               this.spr_u201D_ = recoveredValue36;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue37 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue31));
               com.spire.presentation.packages.sprktm recoveredValue38 = recoveredValue37;
               java.math.BigInteger recoveredValue39 = ((com.spire.presentation.packages.sprktm)(recoveredValue38)).spr_u2540_();
               this.spr_u2020_ = recoveredValue39;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprxgf recoveredValue40 = ((com.spire.presentation.packages.sprcgm)(recoveredValue3)).spr_u25D1_();
         com.spire.presentation.packages.sprlem recoveredValue41 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue40));
         com.spire.presentation.packages.sprlem recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprhfm recoveredValue43 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue41));
         com.spire.presentation.packages.sprhfm recoveredValue44 = recoveredValue43;
         if (recoveredValue43 == null) {
            com.spire.presentation.packages.sprco recoveredValue45 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue46 = recoveredValue45;
            boolean recoveredValue47 = (recoveredValue45 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue47 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue48 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue46));
               com.spire.presentation.packages.spridm recoveredValue49 = recoveredValue48;
               java.math.BigInteger recoveredValue50 = ((com.spire.presentation.packages.spridm)(recoveredValue49)).spr_u2447_();
               this.spr_u2020_ = recoveredValue50;
               com.spire.presentation.packages.sprgbf recoveredValue51 = ((com.spire.presentation.packages.spridm)(recoveredValue48)).spr_u2157_();
               this.spr_u201D_ = recoveredValue51;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue52 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue46));
               com.spire.presentation.packages.sprktm recoveredValue53 = recoveredValue52;
               java.math.BigInteger recoveredValue54 = ((com.spire.presentation.packages.sprktm)(recoveredValue53)).spr_u2540_();
               this.spr_u2020_ = recoveredValue54;
               return;
            }
         } else {
            com.spire.presentation.packages.sprgxh recoveredValue55 = ((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u00AC__u203C_();
            byte[] recoveredValue56 = ((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue57 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue55), (byte[])(recoveredValue56));
            java.security.spec.EllipticCurve recoveredValue58 = recoveredValue57;
            com.spire.presentation.packages.sprxvh recoveredValue65 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue42)))), (java.security.spec.EllipticCurve)(recoveredValue58), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u2507__u2046_())));
            this.spr_u203C_ = recoveredValue65;
            com.spire.presentation.packages.sprco recoveredValue66 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue67 = recoveredValue66;
            boolean recoveredValue68 = (recoveredValue66 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue68 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue69 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue67));
               com.spire.presentation.packages.spridm recoveredValue70 = recoveredValue69;
               java.math.BigInteger recoveredValue71 = ((com.spire.presentation.packages.spridm)(recoveredValue70)).spr_u2447_();
               this.spr_u2020_ = recoveredValue71;
               com.spire.presentation.packages.sprgbf recoveredValue72 = ((com.spire.presentation.packages.spridm)(recoveredValue69)).spr_u2157_();
               this.spr_u201D_ = recoveredValue72;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue73 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue67));
               com.spire.presentation.packages.sprktm recoveredValue74 = recoveredValue73;
               java.math.BigInteger recoveredValue75 = ((com.spire.presentation.packages.sprktm)(recoveredValue74)).spr_u2540_();
               this.spr_u2020_ = recoveredValue75;
               return;
            }
         }
      }
   }


   public sprtvh(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1, com.spire.presentation.packages.sprboh arg2, java.security.spec.ECParameterSpec arg3) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue3;
      if (arg3 != null) {
         this.spr_u203C_ = arg3;
         com.spire.presentation.packages.sprgbf recoveredValue4 = this.spr_u322C__u20DD__u233E_((com.spire.presentation.packages.sprboh)(arg2));
         this.spr_u201D_ = recoveredValue4;
         return;
      } else {
         com.spire.presentation.packages.sprqxk recoveredValue5 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u25D1_();
         com.spire.presentation.packages.sprqxk recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprgxh recoveredValue7 = ((com.spire.presentation.packages.sprqxk)(recoveredValue5)).spr_u00AC__u203C_();
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprqxk)(recoveredValue6)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue9 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue7), (byte[])(recoveredValue8));
         java.security.spec.EllipticCurve recoveredValue10 = recoveredValue9;
         java.security.spec.ECParameterSpec recoveredValue17 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue10), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue6)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue6)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue6)).spr_u2507__u2046_()))).intValue())));
         this.spr_u203C_ = recoveredValue17;
         com.spire.presentation.packages.sprgbf recoveredValue18 = this.spr_u322C__u20DD__u233E_((com.spire.presentation.packages.sprboh)(arg2));
         this.spr_u201D_ = recoveredValue18;
         return;
      }
   }

   public sprtvh(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2030__u233E_((com.spire.presentation.packages.sprcom)(arg0));
      return;
   }

   public sprtvh() {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      return;
   }

   public sprtvh(java.lang.String arg0, com.spire.presentation.packages.sprtvh arg1) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprtvh)(arg1)).spr_u2020_;
      this.spr_u2020_ = recoveredValue3;
      java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprtvh)(arg1)).spr_u203C_;
      this.spr_u203C_ = recoveredValue4;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprtvh)(arg1)).spr_u2031_;
      this.spr_u2031_ = recoveredValue5;
      com.spire.presentation.packages.sprtlj recoveredValue6 = ((com.spire.presentation.packages.sprtvh)(arg1)).spr_u2026_;
      this.spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprgbf recoveredValue7 = ((com.spire.presentation.packages.sprtvh)(arg1)).spr_u201D_;
      this.spr_u201D_ = recoveredValue7;
      return;
   }

   public sprtvh(java.lang.String arg0, java.security.spec.ECPrivateKeySpec arg1) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((java.security.spec.ECPrivateKeySpec)(arg1)).getS();
      this.spr_u2020_ = recoveredValue3;
      java.security.spec.ECParameterSpec recoveredValue4 = ((java.security.spec.ECPrivateKeySpec)(arg1)).getParams();
      this.spr_u203C_ = recoveredValue4;
      return;
   }

   public sprtvh(java.lang.String arg0, com.spire.presentation.packages.sprguh arg1) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprguh)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue3;
      com.spire.presentation.packages.sprrxh recoveredValue4 = ((com.spire.presentation.packages.sprguh)(arg1)).spr_u253E__u2013_();
      if (!(recoveredValue4 == null)) {
         com.spire.presentation.packages.sprrxh recoveredValue5 = ((com.spire.presentation.packages.sprguh)(arg1)).spr_u253E__u2013_();
         com.spire.presentation.packages.sprgxh recoveredValue6 = ((com.spire.presentation.packages.sprrxh)(recoveredValue5)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprrxh recoveredValue7 = ((com.spire.presentation.packages.sprguh)(arg1)).spr_u253E__u2013_();
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprrxh)(recoveredValue7)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue9 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue6), (byte[])(recoveredValue8));
         java.security.spec.EllipticCurve recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprrxh recoveredValue11 = ((com.spire.presentation.packages.sprguh)(arg1)).spr_u253E__u2013_();
         java.security.spec.ECParameterSpec recoveredValue12 = com.spire.presentation.packages.sprnlj.spr_u2506__u233E_((java.security.spec.EllipticCurve)(recoveredValue10), (com.spire.presentation.packages.sprrxh)(recoveredValue11));
         this.spr_u203C_ = recoveredValue12;
         return;
      }
      this.spr_u203C_ = null;
      return;
   }

   public sprtvh(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1, com.spire.presentation.packages.sprboh arg2, com.spire.presentation.packages.sprrxh arg3) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue3;
      if (arg3 != null) {
         com.spire.presentation.packages.sprgxh recoveredValue4 = ((com.spire.presentation.packages.sprrxh)(arg3)).spr_u00AC__u203C_();
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprrxh)(arg3)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue6 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue4), (byte[])(recoveredValue5));
         java.security.spec.EllipticCurve recoveredValue7 = recoveredValue6;
         java.security.spec.ECParameterSpec recoveredValue14 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue7), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2507__u2046_()))).intValue())));
         this.spr_u203C_ = recoveredValue14;
         com.spire.presentation.packages.sprgbf recoveredValue15 = this.spr_u322C__u20DD__u233E_((com.spire.presentation.packages.sprboh)(arg2));
         this.spr_u201D_ = recoveredValue15;
         return;
      } else {
         com.spire.presentation.packages.sprqxk recoveredValue16 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u25D1_();
         com.spire.presentation.packages.sprqxk recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprgxh recoveredValue18 = ((com.spire.presentation.packages.sprqxk)(recoveredValue16)).spr_u00AC__u203C_();
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprqxk)(recoveredValue17)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue20 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue18), (byte[])(recoveredValue19));
         java.security.spec.EllipticCurve recoveredValue21 = recoveredValue20;
         java.security.spec.ECParameterSpec recoveredValue28 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue21), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue17)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue17)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue17)).spr_u2507__u2046_()))).intValue())));
         this.spr_u203C_ = recoveredValue28;
         com.spire.presentation.packages.sprgbf recoveredValue29 = this.spr_u322C__u20DD__u233E_((com.spire.presentation.packages.sprboh)(arg2));
         this.spr_u201D_ = recoveredValue29;
         return;
      }
   }

   public sprtvh(java.security.interfaces.ECPrivateKey arg0) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = ((java.security.interfaces.ECPrivateKey)(arg0)).getS();
      this.spr_u2020_ = recoveredValue3;
      java.lang.String recoveredValue4 = ((java.security.interfaces.ECPrivateKey)(arg0)).getAlgorithm();
      this.spr_u2018_ = recoveredValue4;
      java.security.spec.ECParameterSpec recoveredValue5 = ((java.security.interfaces.ECPrivateKey)(arg0)).getParams();
      this.spr_u203C_ = recoveredValue5;
      return;
   }

   public sprtvh(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1) {
      java.lang.String recoveredValue0 = "EC";
      super();
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u2026_ = recoveredValue2;
      this.spr_u2018_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue3;
      this.spr_u203C_ = null;
      return;
   }
}
