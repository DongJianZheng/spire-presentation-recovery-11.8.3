package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprcr;
import com.spire.presentation.packages.sprctj;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgoh;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.spridm;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sprokk;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.spruhm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwim;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxo;
import com.spire.presentation.packages.sprxvh;
import com.spire.presentation.packages.sprxzl;
import com.spire.presentation.packages.sprysha;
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

public class sprqbk implements ECPrivateKey, sprxo, sprof, sprjq {
   private transient sprgbf spr_u201C_;
   public static final long spr_u2018_ = 7245981689601667138L;
   private String spr_u2020_ ;
   private transient ECParameterSpec spr_u2026_;
   private transient sprtlj spr_u203C_ ;
   private boolean spr_u201D_;
   private transient BigInteger spr_u2031_;

   

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_;
   }

   @Override
   public BigInteger getS() {
      return this.spr_u2031_;
   }

   

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprqbk)) {
         return false;
      }

      sprqbk sprqbk = (sprqbk)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprqbk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprqbk.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public String getFormat() {
      return sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("W!D9$R");
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u201D_ = !sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0004t\u0005z\u001ae\u000fd\u0019r\u000e").equalsIgnoreCase(s);
   }

   

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u203C_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2026_;
   }

   

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2026_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2026_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   

   

   

   

   

   @Override
   public String toString() {
      return sprqpj.spr_u2522__u233E_/* $VF was: spr┢⌾ */(this.spr_u2020_, this.spr_u2031_, this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2031_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprxvh);
      com.spire.presentation.packages.sprcgm recoveredValue70;
      int recoveredValue71;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
         if (recoveredValue3 != null) {
            java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
            java.security.spec.EllipticCurve recoveredValue5 = ((java.security.spec.ECParameterSpec)(recoveredValue4)).getCurve();
            com.spire.presentation.packages.sprgxh recoveredValue6 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue5));
            com.spire.presentation.packages.sprgxh recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprhfm recoveredValue24 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue7), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue7), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprqbk)(this)).spr_u201D_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprhfm recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprcgm recoveredValue27 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue25));
            com.spire.presentation.packages.sprcgm recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.sprqw recoveredValue29 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.security.spec.ECParameterSpec recoveredValue30 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
            java.math.BigInteger recoveredValue31 = ((java.security.spec.ECParameterSpec)(recoveredValue30)).getOrder();
            java.math.BigInteger recoveredValue32 = ((com.spire.presentation.packages.sprqbk)(this)).getS();
            int recoveredValue33 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue29), (java.math.BigInteger)(recoveredValue31), (java.math.BigInteger)(recoveredValue32));
            int recoveredValue34 = recoveredValue33;
            recoveredValue70 = (com.spire.presentation.packages.sprcgm)(recoveredValue28);
recoveredValue71 = (int)(recoveredValue34);
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.sprcgm recoveredValue38 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprfan)((com.spire.presentation.packages.sprpen.spr_u2031_)));
            com.spire.presentation.packages.sprcgm recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprqw recoveredValue40 = com.spire.presentation.packages.sprsci.spr_u203B_;
            java.math.BigInteger recoveredValue41 = ((com.spire.presentation.packages.sprqbk)(this)).getS();
            int recoveredValue42 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue40), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue41));
            int recoveredValue43 = recoveredValue42;
            recoveredValue70 = (com.spire.presentation.packages.sprcgm)(recoveredValue39);
recoveredValue71 = (int)(recoveredValue43);
            break joinrecoveredValue2;
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue45 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
         com.spire.presentation.packages.sprxvh recoveredValue46 = (com.spire.presentation.packages.sprxvh)((java.lang.Object)(recoveredValue45));
         java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprxvh)(recoveredValue46)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprlem recoveredValue48 = com.spire.presentation.packages.sprqpj.spr_u2522__u2022_((java.lang.String)(recoveredValue47));
         com.spire.presentation.packages.sprlem recoveredValue49 = recoveredValue48;
         com.spire.presentation.packages.sprlem recoveredValue59;
         joinrecoveredValue50: {
   if (recoveredValue48 != null) {
            recoveredValue59 = (com.spire.presentation.packages.sprlem)(recoveredValue49);
            break joinrecoveredValue50;
         } else {
            com.spire.presentation.packages.sprlem recoveredValue56 = new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprlem recoveredValue57 = recoveredValue56;
            recoveredValue59 = (com.spire.presentation.packages.sprlem)(recoveredValue57);
            break joinrecoveredValue50;
         }
         }
         com.spire.presentation.packages.sprcgm recoveredValue61 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprlem)(recoveredValue59));
         com.spire.presentation.packages.sprcgm recoveredValue62 = recoveredValue61;
         com.spire.presentation.packages.sprqw recoveredValue63 = com.spire.presentation.packages.sprsci.spr_u203B_;
         java.security.spec.ECParameterSpec recoveredValue64 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_;
         java.math.BigInteger recoveredValue65 = ((java.security.spec.ECParameterSpec)(recoveredValue64)).getOrder();
         java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.sprqbk)(this)).getS();
         int recoveredValue67 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue63), (java.math.BigInteger)(recoveredValue65), (java.math.BigInteger)(recoveredValue66));
         int recoveredValue68 = recoveredValue67;
         recoveredValue70 = (com.spire.presentation.packages.sprcgm)(recoveredValue62);
recoveredValue71 = (int)(recoveredValue68);
         break joinrecoveredValue2;
      }
      }
      com.spire.presentation.packages.sprgbf recoveredValue72 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_;
      com.spire.presentation.packages.spridm recoveredValue84;
      joinrecoveredValue74: {
if (recoveredValue72 == null) {
         com.spire.presentation.packages.spridm recoveredValue76 = new com.spire.presentation.packages.spridm((int)(recoveredValue71), (java.math.BigInteger)((((com.spire.presentation.packages.sprqbk)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue70));
         com.spire.presentation.packages.spridm recoveredValue77 = recoveredValue76;
         recoveredValue84 = (com.spire.presentation.packages.spridm)(recoveredValue77);
         break joinrecoveredValue74;
      } else {
         com.spire.presentation.packages.spridm recoveredValue81 = new com.spire.presentation.packages.spridm((int)(recoveredValue71), (java.math.BigInteger)((((com.spire.presentation.packages.sprqbk)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue70));
         com.spire.presentation.packages.spridm recoveredValue82 = recoveredValue81;
         recoveredValue84 = (com.spire.presentation.packages.spridm)(recoveredValue82);
         break joinrecoveredValue74;
      }
      }
      try {
         java.lang.String recoveredValue85 = ((com.spire.presentation.packages.sprqbk)(this)).spr_u2020_;
         java.lang.String recoveredValue86 = "DSTU4145";
         boolean recoveredValue87 = ((java.lang.String)(recoveredValue85)).equals((java.lang.Object)(recoveredValue86));
         com.spire.presentation.packages.sprcom recoveredValue106;
         com.spire.presentation.packages.sprcom recoveredValue107;
         joinrecoveredValue89: {
   if ((recoveredValue87 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcom recoveredValue95 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue70)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue84)).spr_u201C_())));
            com.spire.presentation.packages.sprcom recoveredValue96 = recoveredValue95;
            recoveredValue106 = (com.spire.presentation.packages.sprcom)(recoveredValue96);
   recoveredValue107 = (com.spire.presentation.packages.sprcom)(recoveredValue95);
            break joinrecoveredValue89;
         } else {
            com.spire.presentation.packages.sprcom recoveredValue103 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprcr.spr_u232B_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprcgm)(recoveredValue70)).spr_u201C_()))))), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.spridm)(recoveredValue84)).spr_u201C_())));
            com.spire.presentation.packages.sprcom recoveredValue104 = recoveredValue103;
            recoveredValue106 = (com.spire.presentation.packages.sprcom)(recoveredValue104);
   recoveredValue107 = (com.spire.presentation.packages.sprcom)(recoveredValue103);
            break joinrecoveredValue89;
         }
         }
         java.lang.String recoveredValue108 = "DER";
         byte[] recoveredValue109 = ((com.spire.presentation.packages.sprcom)(recoveredValue107)).spr_u2339__u201C_((java.lang.String)(recoveredValue108));
         return (byte[])(recoveredValue109);
      } catch (java.io.IOException recoveredValue110) {
         return (byte[])(null);
      }
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2026_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2026_);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u203C_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u203C_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   private /* synthetic */ sprgbf spr_u257C__u2440_(sprctj arg0) {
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
            com.spire.presentation.packages.sprszm recoveredValue7 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprszm recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(recoveredValue7)).spr_u2026__u222B_((int)(0));
            boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxzl recoveredValue11 = com.spire.presentation.packages.sprxzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
               com.spire.presentation.packages.sprxzl recoveredValue12 = recoveredValue11;
               boolean recoveredValue13 = ((com.spire.presentation.packages.sprxzl)(recoveredValue11)).spr_u258C__u21AE_();
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spryfm recoveredValue14 = ((com.spire.presentation.packages.sprxzl)(recoveredValue12)).spr_u2447__u21C6_();
                  com.spire.presentation.packages.spryfm recoveredValue15 = recoveredValue14;
                  byte[] recoveredValue16 = ((com.spire.presentation.packages.spryfm)(recoveredValue14)).spr_u2512__u00AC_();
                  byte[] recoveredValue17 = recoveredValue16;
                  com.spire.presentation.packages.sprddm recoveredValue18 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
                  com.spire.presentation.packages.sprlem recoveredValue19 = ((com.spire.presentation.packages.sprddm)(recoveredValue18)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue20 = com.spire.presentation.packages.sprcr.spr_u2030_;
                  boolean recoveredValue21 = ((com.spire.presentation.packages.sprlem)(recoveredValue19)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue20));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzgm recoveredValue22 = ((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2580__u2020_();
                     com.spire.presentation.packages.sprzgm recoveredValue23 = recoveredValue22;
                     com.spire.presentation.packages.sprgoh recoveredValue32 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue23)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue23)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue23)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue23)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue17)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                     com.spire.presentation.packages.sprgoh recoveredValue33 = recoveredValue32;
                     byte[] recoveredValue34 = ((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2584__u2020_();
                     byte[] recoveredValue35 = recoveredValue34;
                     com.spire.presentation.packages.sprddm recoveredValue36 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
                     com.spire.presentation.packages.sprlem recoveredValue37 = ((com.spire.presentation.packages.sprddm)(recoveredValue36)).spr_u250F_();
                     com.spire.presentation.packages.sprlem recoveredValue38 = com.spire.presentation.packages.sprcr.spr_u2030_;
                     boolean recoveredValue39 = ((com.spire.presentation.packages.sprlem)(recoveredValue37)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue38));
                     if ((recoveredValue39 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrxh recoveredValue43 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue33), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue33), (byte[])(recoveredValue35)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2444__u00AC_())));
                        com.spire.presentation.packages.sprrxh recoveredValue44 = recoveredValue43;
                        com.spire.presentation.packages.sprgxh recoveredValue45 = ((com.spire.presentation.packages.sprrxh)(recoveredValue43)).spr_u00AC__u203C_();
                        byte[] recoveredValue46 = ((com.spire.presentation.packages.sprrxh)(recoveredValue44)).spr_u222E__u2031_();
                        java.security.spec.EllipticCurve recoveredValue47 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue45), (byte[])(recoveredValue46));
                        java.security.spec.EllipticCurve recoveredValue48 = recoveredValue47;
                        java.security.spec.ECParameterSpec recoveredValue55 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue48), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(recoveredValue44)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue44)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue44)).spr_u2507__u2046_()))).intValue())));
                        ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue55;
                        com.spire.presentation.packages.sprco recoveredValue56 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                        com.spire.presentation.packages.sprco recoveredValue57 = recoveredValue56;
                        boolean recoveredValue58 = (recoveredValue56 instanceof com.spire.presentation.packages.sprktm);
                        if ((recoveredValue58 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridm recoveredValue59 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue57));
                           com.spire.presentation.packages.spridm recoveredValue60 = recoveredValue59;
                           java.math.BigInteger recoveredValue61 = ((com.spire.presentation.packages.spridm)(recoveredValue60)).spr_u2447_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue61;
                           com.spire.presentation.packages.sprgbf recoveredValue62 = ((com.spire.presentation.packages.spridm)(recoveredValue59)).spr_u2157_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue62;
                           return;
                        } else {
                           com.spire.presentation.packages.sprktm recoveredValue63 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue57));
                           com.spire.presentation.packages.sprktm recoveredValue64 = recoveredValue63;
                           java.math.BigInteger recoveredValue65 = ((com.spire.presentation.packages.sprktm)(recoveredValue64)).spr_u2540_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue65;
                           return;
                        }
                     } else {
                        this.spr_u25A4__u2031_((byte[])(recoveredValue35));
                        com.spire.presentation.packages.sprrxh recoveredValue69 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue33), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue33), (byte[])(recoveredValue35)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2444__u00AC_())));
                        com.spire.presentation.packages.sprrxh recoveredValue70 = recoveredValue69;
                        com.spire.presentation.packages.sprgxh recoveredValue71 = ((com.spire.presentation.packages.sprrxh)(recoveredValue69)).spr_u00AC__u203C_();
                        byte[] recoveredValue72 = ((com.spire.presentation.packages.sprrxh)(recoveredValue70)).spr_u222E__u2031_();
                        java.security.spec.EllipticCurve recoveredValue73 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue71), (byte[])(recoveredValue72));
                        java.security.spec.EllipticCurve recoveredValue74 = recoveredValue73;
                        java.security.spec.ECParameterSpec recoveredValue81 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue74), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(recoveredValue70)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue70)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue70)).spr_u2507__u2046_()))).intValue())));
                        ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue81;
                        com.spire.presentation.packages.sprco recoveredValue82 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                        com.spire.presentation.packages.sprco recoveredValue83 = recoveredValue82;
                        boolean recoveredValue84 = (recoveredValue82 instanceof com.spire.presentation.packages.sprktm);
                        if ((recoveredValue84 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridm recoveredValue85 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue83));
                           com.spire.presentation.packages.spridm recoveredValue86 = recoveredValue85;
                           java.math.BigInteger recoveredValue87 = ((com.spire.presentation.packages.spridm)(recoveredValue86)).spr_u2447_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue87;
                           com.spire.presentation.packages.sprgbf recoveredValue88 = ((com.spire.presentation.packages.spridm)(recoveredValue85)).spr_u2157_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue88;
                           return;
                        } else {
                           com.spire.presentation.packages.sprktm recoveredValue89 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue83));
                           com.spire.presentation.packages.sprktm recoveredValue90 = recoveredValue89;
                           java.math.BigInteger recoveredValue91 = ((com.spire.presentation.packages.sprktm)(recoveredValue90)).spr_u2540_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue91;
                           return;
                        }
                     }
                  } else {
                     this.spr_u25A4__u2031_((byte[])(recoveredValue17));
                     com.spire.presentation.packages.sprzgm recoveredValue92 = ((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2580__u2020_();
                     com.spire.presentation.packages.sprzgm recoveredValue93 = recoveredValue92;
                     com.spire.presentation.packages.sprgoh recoveredValue102 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue93)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue93)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue93)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue93)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue17)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                     com.spire.presentation.packages.sprgoh recoveredValue103 = recoveredValue102;
                     byte[] recoveredValue104 = ((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2584__u2020_();
                     byte[] recoveredValue105 = recoveredValue104;
                     com.spire.presentation.packages.sprddm recoveredValue106 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
                     com.spire.presentation.packages.sprlem recoveredValue107 = ((com.spire.presentation.packages.sprddm)(recoveredValue106)).spr_u250F_();
                     com.spire.presentation.packages.sprlem recoveredValue108 = com.spire.presentation.packages.sprcr.spr_u2030_;
                     boolean recoveredValue109 = ((com.spire.presentation.packages.sprlem)(recoveredValue107)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue108));
                     if ((recoveredValue109 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrxh recoveredValue113 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue103), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue103), (byte[])(recoveredValue105)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2444__u00AC_())));
                        com.spire.presentation.packages.sprrxh recoveredValue114 = recoveredValue113;
                        com.spire.presentation.packages.sprgxh recoveredValue115 = ((com.spire.presentation.packages.sprrxh)(recoveredValue113)).spr_u00AC__u203C_();
                        byte[] recoveredValue116 = ((com.spire.presentation.packages.sprrxh)(recoveredValue114)).spr_u222E__u2031_();
                        java.security.spec.EllipticCurve recoveredValue117 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue115), (byte[])(recoveredValue116));
                        java.security.spec.EllipticCurve recoveredValue118 = recoveredValue117;
                        java.security.spec.ECParameterSpec recoveredValue125 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue118), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(recoveredValue114)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue114)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue114)).spr_u2507__u2046_()))).intValue())));
                        ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue125;
                        com.spire.presentation.packages.sprco recoveredValue126 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                        com.spire.presentation.packages.sprco recoveredValue127 = recoveredValue126;
                        boolean recoveredValue128 = (recoveredValue126 instanceof com.spire.presentation.packages.sprktm);
                        if ((recoveredValue128 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridm recoveredValue129 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue127));
                           com.spire.presentation.packages.spridm recoveredValue130 = recoveredValue129;
                           java.math.BigInteger recoveredValue131 = ((com.spire.presentation.packages.spridm)(recoveredValue130)).spr_u2447_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue131;
                           com.spire.presentation.packages.sprgbf recoveredValue132 = ((com.spire.presentation.packages.spridm)(recoveredValue129)).spr_u2157_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue132;
                           return;
                        } else {
                           com.spire.presentation.packages.sprktm recoveredValue133 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue127));
                           com.spire.presentation.packages.sprktm recoveredValue134 = recoveredValue133;
                           java.math.BigInteger recoveredValue135 = ((com.spire.presentation.packages.sprktm)(recoveredValue134)).spr_u2540_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue135;
                           return;
                        }
                     } else {
                        this.spr_u25A4__u2031_((byte[])(recoveredValue105));
                        com.spire.presentation.packages.sprrxh recoveredValue139 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue103), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue103), (byte[])(recoveredValue105)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue15)).spr_u2444__u00AC_())));
                        com.spire.presentation.packages.sprrxh recoveredValue140 = recoveredValue139;
                        com.spire.presentation.packages.sprgxh recoveredValue141 = ((com.spire.presentation.packages.sprrxh)(recoveredValue139)).spr_u00AC__u203C_();
                        byte[] recoveredValue142 = ((com.spire.presentation.packages.sprrxh)(recoveredValue140)).spr_u222E__u2031_();
                        java.security.spec.EllipticCurve recoveredValue143 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue141), (byte[])(recoveredValue142));
                        java.security.spec.EllipticCurve recoveredValue144 = recoveredValue143;
                        java.security.spec.ECParameterSpec recoveredValue151 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue144), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(recoveredValue140)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue140)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue140)).spr_u2507__u2046_()))).intValue())));
                        ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue151;
                        com.spire.presentation.packages.sprco recoveredValue152 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                        com.spire.presentation.packages.sprco recoveredValue153 = recoveredValue152;
                        boolean recoveredValue154 = (recoveredValue152 instanceof com.spire.presentation.packages.sprktm);
                        if ((recoveredValue154 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridm recoveredValue155 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue153));
                           com.spire.presentation.packages.spridm recoveredValue156 = recoveredValue155;
                           java.math.BigInteger recoveredValue157 = ((com.spire.presentation.packages.spridm)(recoveredValue156)).spr_u2447_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue157;
                           com.spire.presentation.packages.sprgbf recoveredValue158 = ((com.spire.presentation.packages.spridm)(recoveredValue155)).spr_u2157_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue158;
                           return;
                        } else {
                           com.spire.presentation.packages.sprktm recoveredValue159 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue153));
                           com.spire.presentation.packages.sprktm recoveredValue160 = recoveredValue159;
                           java.math.BigInteger recoveredValue161 = ((com.spire.presentation.packages.sprktm)(recoveredValue160)).spr_u2540_();
                           ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue161;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprlem recoveredValue162 = ((com.spire.presentation.packages.sprxzl)(recoveredValue12)).spr_u2544__u21C6_();
                  com.spire.presentation.packages.sprlem recoveredValue163 = recoveredValue162;
                  com.spire.presentation.packages.sprqxk recoveredValue164 = com.spire.presentation.packages.sprwim.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue162));
                  com.spire.presentation.packages.sprqxk recoveredValue165 = recoveredValue164;
                  com.spire.presentation.packages.spreph recoveredValue173 = new com.spire.presentation.packages.spreph((java.lang.String)((((com.spire.presentation.packages.sprlem)(recoveredValue163)).spr_u2539__u2018_())), (com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprqxk)(recoveredValue165)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue165)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue165)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue165)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprqxk)(recoveredValue165)).spr_u222E__u2031_())));
                  com.spire.presentation.packages.spreph recoveredValue174 = recoveredValue173;
                  com.spire.presentation.packages.sprgxh recoveredValue175 = ((com.spire.presentation.packages.sprrxh)(recoveredValue173)).spr_u00AC__u203C_();
                  byte[] recoveredValue176 = ((com.spire.presentation.packages.sprrxh)(recoveredValue174)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue177 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue175), (byte[])(recoveredValue176));
                  java.security.spec.EllipticCurve recoveredValue178 = recoveredValue177;
                  java.security.spec.ECParameterSpec recoveredValue185 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue178), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(recoveredValue174)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue174)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue174)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue185;
                  com.spire.presentation.packages.sprco recoveredValue186 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
                  com.spire.presentation.packages.sprco recoveredValue187 = recoveredValue186;
                  boolean recoveredValue188 = (recoveredValue186 instanceof com.spire.presentation.packages.sprktm);
                  if ((recoveredValue188 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spridm recoveredValue189 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue187));
                     com.spire.presentation.packages.spridm recoveredValue190 = recoveredValue189;
                     java.math.BigInteger recoveredValue191 = ((com.spire.presentation.packages.spridm)(recoveredValue190)).spr_u2447_();
                     ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue191;
                     com.spire.presentation.packages.sprgbf recoveredValue192 = ((com.spire.presentation.packages.spridm)(recoveredValue189)).spr_u2157_();
                     ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue192;
                     return;
                  } else {
                     com.spire.presentation.packages.sprktm recoveredValue193 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue187));
                     com.spire.presentation.packages.sprktm recoveredValue194 = recoveredValue193;
                     java.math.BigInteger recoveredValue195 = ((com.spire.presentation.packages.sprktm)(recoveredValue194)).spr_u2540_();
                     ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue195;
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxgf recoveredValue196 = ((com.spire.presentation.packages.sprcgm)(recoveredValue3)).spr_u25D1_();
               com.spire.presentation.packages.sprhfm recoveredValue197 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue196));
               com.spire.presentation.packages.sprhfm recoveredValue198 = recoveredValue197;
               com.spire.presentation.packages.sprgxh recoveredValue199 = ((com.spire.presentation.packages.sprhfm)(recoveredValue197)).spr_u00AC__u203C_();
               byte[] recoveredValue200 = ((com.spire.presentation.packages.sprhfm)(recoveredValue198)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue201 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue199), (byte[])(recoveredValue200));
               java.security.spec.EllipticCurve recoveredValue202 = recoveredValue201;
               java.security.spec.ECParameterSpec recoveredValue209 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue202), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue198)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue198)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue198)).spr_u2507__u2046_()))).intValue())));
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue209;
               com.spire.presentation.packages.sprco recoveredValue210 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.sprco recoveredValue211 = recoveredValue210;
               boolean recoveredValue212 = (recoveredValue210 instanceof com.spire.presentation.packages.sprktm);
               if ((recoveredValue212 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spridm recoveredValue213 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue211));
                  com.spire.presentation.packages.spridm recoveredValue214 = recoveredValue213;
                  java.math.BigInteger recoveredValue215 = ((com.spire.presentation.packages.spridm)(recoveredValue214)).spr_u2447_();
                  ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue215;
                  com.spire.presentation.packages.sprgbf recoveredValue216 = ((com.spire.presentation.packages.spridm)(recoveredValue213)).spr_u2157_();
                  ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue216;
                  return;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue217 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue211));
                  com.spire.presentation.packages.sprktm recoveredValue218 = recoveredValue217;
                  java.math.BigInteger recoveredValue219 = ((com.spire.presentation.packages.sprktm)(recoveredValue218)).spr_u2540_();
                  ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue219;
                  return;
               }
            }
         } else {
            ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = null;
            com.spire.presentation.packages.sprco recoveredValue220 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue221 = recoveredValue220;
            boolean recoveredValue222 = (recoveredValue220 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue222 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue223 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue221));
               com.spire.presentation.packages.spridm recoveredValue224 = recoveredValue223;
               java.math.BigInteger recoveredValue225 = ((com.spire.presentation.packages.spridm)(recoveredValue224)).spr_u2447_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue225;
               com.spire.presentation.packages.sprgbf recoveredValue226 = ((com.spire.presentation.packages.spridm)(recoveredValue223)).spr_u2157_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue226;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue227 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue221));
               com.spire.presentation.packages.sprktm recoveredValue228 = recoveredValue227;
               java.math.BigInteger recoveredValue229 = ((com.spire.presentation.packages.sprktm)(recoveredValue228)).spr_u2540_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue229;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprxgf recoveredValue230 = ((com.spire.presentation.packages.sprcgm)(recoveredValue3)).spr_u25D1_();
         com.spire.presentation.packages.sprlem recoveredValue231 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue230));
         com.spire.presentation.packages.sprlem recoveredValue232 = recoveredValue231;
         com.spire.presentation.packages.sprhfm recoveredValue233 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue231));
         com.spire.presentation.packages.sprhfm recoveredValue234 = recoveredValue233;
         if (recoveredValue233 != null) {
            com.spire.presentation.packages.sprgxh recoveredValue235 = ((com.spire.presentation.packages.sprhfm)(recoveredValue234)).spr_u00AC__u203C_();
            byte[] recoveredValue236 = ((com.spire.presentation.packages.sprhfm)(recoveredValue234)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue237 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue235), (byte[])(recoveredValue236));
            java.security.spec.EllipticCurve recoveredValue238 = recoveredValue237;
            com.spire.presentation.packages.sprxvh recoveredValue245 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue232)))), (java.security.spec.EllipticCurve)(recoveredValue238), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue234)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue234)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue234)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue245;
            com.spire.presentation.packages.sprco recoveredValue246 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue247 = recoveredValue246;
            boolean recoveredValue248 = (recoveredValue246 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue248 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue249 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue247));
               com.spire.presentation.packages.spridm recoveredValue250 = recoveredValue249;
               java.math.BigInteger recoveredValue251 = ((com.spire.presentation.packages.spridm)(recoveredValue250)).spr_u2447_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue251;
               com.spire.presentation.packages.sprgbf recoveredValue252 = ((com.spire.presentation.packages.spridm)(recoveredValue249)).spr_u2157_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue252;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue253 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue247));
               com.spire.presentation.packages.sprktm recoveredValue254 = recoveredValue253;
               java.math.BigInteger recoveredValue255 = ((com.spire.presentation.packages.sprktm)(recoveredValue254)).spr_u2540_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue255;
               return;
            }
         } else {
            com.spire.presentation.packages.sprqxk recoveredValue256 = com.spire.presentation.packages.sprwim.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue232));
            com.spire.presentation.packages.sprqxk recoveredValue257 = recoveredValue256;
            com.spire.presentation.packages.sprgxh recoveredValue258 = ((com.spire.presentation.packages.sprqxk)(recoveredValue256)).spr_u00AC__u203C_();
            byte[] recoveredValue259 = ((com.spire.presentation.packages.sprqxk)(recoveredValue257)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue260 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue258), (byte[])(recoveredValue259));
            java.security.spec.EllipticCurve recoveredValue261 = recoveredValue260;
            com.spire.presentation.packages.sprxvh recoveredValue268 = new com.spire.presentation.packages.sprxvh((java.lang.String)((((com.spire.presentation.packages.sprlem)(recoveredValue232)).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue261), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue257)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue257)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue257)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprqbk)(this)).spr_u2026_ = recoveredValue268;
            com.spire.presentation.packages.sprco recoveredValue269 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.sprco recoveredValue270 = recoveredValue269;
            boolean recoveredValue271 = (recoveredValue269 instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue271 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spridm recoveredValue272 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue270));
               com.spire.presentation.packages.spridm recoveredValue273 = recoveredValue272;
               java.math.BigInteger recoveredValue274 = ((com.spire.presentation.packages.spridm)(recoveredValue273)).spr_u2447_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue274;
               com.spire.presentation.packages.sprgbf recoveredValue275 = ((com.spire.presentation.packages.spridm)(recoveredValue272)).spr_u2157_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u201C_ = recoveredValue275;
               return;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue276 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue270));
               com.spire.presentation.packages.sprktm recoveredValue277 = recoveredValue276;
               java.math.BigInteger recoveredValue278 = ((com.spire.presentation.packages.sprktm)(recoveredValue277)).spr_u2540_();
               ((com.spire.presentation.packages.sprqbk)(this)).spr_u2031_ = recoveredValue278;
               return;
            }
         }
      }
   }

   private void spr_u25A4__u2031_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         int recoveredValue5 = (recoveredValue4 / 2);
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            byte recoveredValue6 = arg0[recoveredValue1];
            byte recoveredValue7 = recoveredValue6;
            int recoveredValue8 = arg0.length;
            int recoveredValue9 = (recoveredValue8 - 1);
            int recoveredValue10 = (recoveredValue9 - recoveredValue1);
            byte recoveredValue11 = arg0[recoveredValue10];
            arg0[recoveredValue1] = recoveredValue11;
            int recoveredValue12 = arg0.length;
            int recoveredValue13 = (recoveredValue12 - 1);
            int recoveredValue14 = (recoveredValue13 - recoveredValue1);
            int recoveredValue15 = recoveredValue1 + (1);
            arg0[recoveredValue14] = recoveredValue7;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }


   public sprqbk(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      this.spr_u2030__u233E_((com.spire.presentation.packages.sprcom)(arg0));
      return;
   }

   public sprqbk(com.spire.presentation.packages.sprqbk arg0) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprqbk)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue3;
      java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprqbk)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue4;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprqbk)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue5;
      com.spire.presentation.packages.sprtlj recoveredValue6 = ((com.spire.presentation.packages.sprqbk)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprgbf recoveredValue7 = ((com.spire.presentation.packages.sprqbk)(arg0)).spr_u201C_;
      this.spr_u201C_ = recoveredValue7;
      return;
   }

   public sprqbk() {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      return;
   }

   public sprqbk(java.security.spec.ECPrivateKeySpec arg0) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = ((java.security.spec.ECPrivateKeySpec)(arg0)).getS();
      this.spr_u2031_ = recoveredValue3;
      java.security.spec.ECParameterSpec recoveredValue4 = ((java.security.spec.ECPrivateKeySpec)(arg0)).getParams();
      this.spr_u2026_ = recoveredValue4;
      return;
   }

   public sprqbk(com.spire.presentation.packages.sprguh arg0) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprguh)(arg0)).spr_u2026__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue3;
      com.spire.presentation.packages.sprrxh recoveredValue4 = ((com.spire.presentation.packages.sprguh)(arg0)).spr_u253E__u2013_();
      if (!(recoveredValue4 == null)) {
         com.spire.presentation.packages.sprrxh recoveredValue5 = ((com.spire.presentation.packages.sprguh)(arg0)).spr_u253E__u2013_();
         com.spire.presentation.packages.sprgxh recoveredValue6 = ((com.spire.presentation.packages.sprrxh)(recoveredValue5)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprrxh recoveredValue7 = ((com.spire.presentation.packages.sprguh)(arg0)).spr_u253E__u2013_();
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprrxh)(recoveredValue7)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue9 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue6), (byte[])(recoveredValue8));
         java.security.spec.EllipticCurve recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprrxh recoveredValue11 = ((com.spire.presentation.packages.sprguh)(arg0)).spr_u253E__u2013_();
         java.security.spec.ECParameterSpec recoveredValue12 = com.spire.presentation.packages.sprnlj.spr_u2506__u233E_((java.security.spec.EllipticCurve)(recoveredValue10), (com.spire.presentation.packages.sprrxh)(recoveredValue11));
         this.spr_u2026_ = recoveredValue12;
         return;
      }
      this.spr_u2026_ = null;
      return;
   }

   public sprqbk(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1, com.spire.presentation.packages.sprctj arg2, java.security.spec.ECParameterSpec arg3) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprqxk recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u25D1_();
      com.spire.presentation.packages.sprqxk recoveredValue4 = recoveredValue3;
      this.spr_u2020_ = arg0;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue5;
      if (arg3 != null) {
         this.spr_u2026_ = arg3;
         com.spire.presentation.packages.sprgbf recoveredValue6 = this.spr_u257C__u2440_((com.spire.presentation.packages.sprctj)(arg2));
         this.spr_u201C_ = recoveredValue6;
         return;
      } else {
         com.spire.presentation.packages.sprgxh recoveredValue7 = ((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u00AC__u203C_();
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue9 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue7), (byte[])(recoveredValue8));
         java.security.spec.EllipticCurve recoveredValue10 = recoveredValue9;
         java.security.spec.ECParameterSpec recoveredValue17 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue10), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2507__u2046_()))).intValue())));
         this.spr_u2026_ = recoveredValue17;
         com.spire.presentation.packages.sprgbf recoveredValue18 = this.spr_u257C__u2440_((com.spire.presentation.packages.sprctj)(arg2));
         this.spr_u201C_ = recoveredValue18;
         return;
      }
   }

   public sprqbk(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      this.spr_u2020_ = arg0;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue3;
      this.spr_u2026_ = null;
      return;
   }

   public sprqbk(java.lang.String arg0, com.spire.presentation.packages.sprzuk arg1, com.spire.presentation.packages.sprctj arg2, com.spire.presentation.packages.sprrxh arg3) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprqxk recoveredValue3 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u25D1_();
      com.spire.presentation.packages.sprqxk recoveredValue4 = recoveredValue3;
      this.spr_u2020_ = arg0;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprzuk)(arg1)).spr_u2026__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue5;
      if (arg3 != null) {
         com.spire.presentation.packages.sprgxh recoveredValue6 = ((com.spire.presentation.packages.sprrxh)(arg3)).spr_u00AC__u203C_();
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprrxh)(arg3)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue8 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue6), (byte[])(recoveredValue7));
         java.security.spec.EllipticCurve recoveredValue9 = recoveredValue8;
         java.security.spec.ECParameterSpec recoveredValue16 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue9), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(arg3)).spr_u2507__u2046_()))).intValue())));
         this.spr_u2026_ = recoveredValue16;
         com.spire.presentation.packages.sprgbf recoveredValue17 = this.spr_u257C__u2440_((com.spire.presentation.packages.sprctj)(arg2));
         this.spr_u201C_ = recoveredValue17;
         return;
      } else {
         com.spire.presentation.packages.sprgxh recoveredValue18 = ((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u00AC__u203C_();
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue20 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue18), (byte[])(recoveredValue19));
         java.security.spec.EllipticCurve recoveredValue21 = recoveredValue20;
         java.security.spec.ECParameterSpec recoveredValue28 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue21), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue4)).spr_u2507__u2046_()))).intValue())));
         this.spr_u2026_ = recoveredValue28;
         com.spire.presentation.packages.sprgbf recoveredValue29 = this.spr_u257C__u2440_((com.spire.presentation.packages.sprctj)(arg2));
         this.spr_u201C_ = recoveredValue29;
         return;
      }
   }

   public sprqbk(java.security.interfaces.ECPrivateKey arg0) {
      java.lang.String recoveredValue0 = "DSTU4145";
      super();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.sprtlj recoveredValue2 = new com.spire.presentation.packages.sprtlj();
      this.spr_u203C_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = ((java.security.interfaces.ECPrivateKey)(arg0)).getS();
      this.spr_u2031_ = recoveredValue3;
      java.lang.String recoveredValue4 = ((java.security.interfaces.ECPrivateKey)(arg0)).getAlgorithm();
      this.spr_u2020_ = recoveredValue4;
      java.security.spec.ECParameterSpec recoveredValue5 = ((java.security.interfaces.ECPrivateKey)(arg0)).getParams();
      this.spr_u2026_ = recoveredValue5;
      return;
   }
}
