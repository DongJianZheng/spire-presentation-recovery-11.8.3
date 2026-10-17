package com.spire.presentation.packages;


import com.spire.presentation.packages.spralm;
import com.spire.presentation.packages.sprbuk;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spretc;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprjij;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprnsh;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqvn;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxum;
import com.spire.presentation.packages.sprxvh;
import com.spire.presentation.packages.sprxz;
import com.spire.presentation.packages.sprzfi;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;

public class sprekj implements ECPublicKey, sprxz, sprjq {
   private transient sprxum spr_u2018_;
   private transient sprnzk spr_u2020_;
   private String spr_u2026_ = "ECGOST3410-2012";
   private boolean spr_u203C_;
   public static final long spr_u201D_ = 7026240464295649314L;
   private transient ECParameterSpec spr_u2031_;

   public sprekj(String s, sprnzk sprnzk, sprrxh sprrxh) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2026_ = s;
      this.spr_u2020_ = sprnzk;
      if (sprrxh == null) {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve1, sprqxk);
      } else {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprrxh);
      }
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2031_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprekj)) {
         return false;
      }

      sprekj sprekj = (sprekj)object;
      return this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sprekj.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprekj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprekj(String s, sprnzk sprnzk) {
      this.spr_u2026_ = s;
      this.spr_u2020_ = sprnzk;
      this.spr_u2031_ = null;
   }

   public sprekj(ECPublicKeySpec ecpublickeyspec) {
      this.spr_u2031_ = ecpublickeyspec.getParams();
      this.spr_u2020_ = new sprnzk(
         sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u2031_, ecpublickeyspec.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(null, ecpublickeyspec.getParams())
      );
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2510__u233E_/* $VF was: spr┐⌾ */(this.spr_u2026_, this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public spreuh spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_ == null ? this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
   }

   @Override
   public byte[] getEncoded() {
      com.spire.presentation.packages.sprnzk recoveredValue0 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2020_;
      com.spire.presentation.packages.spreuh recoveredValue1 = ((com.spire.presentation.packages.sprnzk)(recoveredValue0)).spr_u322C__u20DD_();
      com.spire.presentation.packages.sprlsh recoveredValue2 = ((com.spire.presentation.packages.spreuh)(recoveredValue1)).spr_u25A8__u203B_();
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprlsh)(recoveredValue2)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprnzk recoveredValue5 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2020_;
      com.spire.presentation.packages.spreuh recoveredValue6 = ((com.spire.presentation.packages.sprnzk)(recoveredValue5)).spr_u322C__u20DD_();
      com.spire.presentation.packages.sprlsh recoveredValue7 = ((com.spire.presentation.packages.spreuh)(recoveredValue6)).spr_u2578__u203C_();
      java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprlsh)(recoveredValue7)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((java.math.BigInteger)(recoveredValue4)).bitLength();
      if (recoveredValue10 <= 256) {
         int recoveredValue11 = 0;
         com.spire.presentation.packages.sprxum recoveredValue12 = ((com.spire.presentation.packages.sprekj)(this)).spr_u258F__u2022_();
         com.spire.presentation.packages.sprxum recoveredValue13 = recoveredValue12;
         if (recoveredValue12 != null) {
            if (recoveredValue11 == 0) {
               int recoveredValue14 = 64;
               int recoveredValue15 = 32;
               com.spire.presentation.packages.sprlem recoveredValue16 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
               com.spire.presentation.packages.sprlem recoveredValue17 = recoveredValue16;
               byte[] recoveredValue18 = new byte[recoveredValue14];
               byte[] recoveredValue19 = recoveredValue18;
               int recoveredValue20 = (recoveredValue14 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue19), (int)(recoveredValue20), (int)(0), (java.math.BigInteger)(recoveredValue4));
               int recoveredValue21 = (recoveredValue14 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue18), (int)(recoveredValue21), (int)(recoveredValue15), (java.math.BigInteger)(recoveredValue9));
               com.spire.presentation.packages.sprvhm recoveredValue32;
               tryExitrecoveredValue22: {
         try {
                  com.spire.presentation.packages.sprvhm recoveredValue28 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue17), (com.spire.presentation.packages.sprco)(recoveredValue13)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue19)))));
                  com.spire.presentation.packages.sprvhm recoveredValue29 = recoveredValue28;
                  recoveredValue32 = (com.spire.presentation.packages.sprvhm)(recoveredValue29);
                  break tryExitrecoveredValue22;
               } catch (java.io.IOException recoveredValue31) {
                  return (byte[])(null);
               }
               }
               byte[] recoveredValue33 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue32));
               return (byte[])(recoveredValue33);
            } else {
               int recoveredValue34 = 128;
               int recoveredValue35 = 64;
               com.spire.presentation.packages.sprlem recoveredValue36 = com.spire.presentation.packages.sprdt.spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue37 = recoveredValue36;
               byte[] recoveredValue38 = new byte[recoveredValue34];
               byte[] recoveredValue39 = recoveredValue38;
               int recoveredValue40 = (recoveredValue34 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue39), (int)(recoveredValue40), (int)(0), (java.math.BigInteger)(recoveredValue4));
               int recoveredValue41 = (recoveredValue34 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue38), (int)(recoveredValue41), (int)(recoveredValue35), (java.math.BigInteger)(recoveredValue9));
               com.spire.presentation.packages.sprvhm recoveredValue52;
               tryExitrecoveredValue42: {
         try {
                  com.spire.presentation.packages.sprvhm recoveredValue48 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue37), (com.spire.presentation.packages.sprco)(recoveredValue13)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue39)))));
                  com.spire.presentation.packages.sprvhm recoveredValue49 = recoveredValue48;
                  recoveredValue52 = (com.spire.presentation.packages.sprvhm)(recoveredValue49);
                  break tryExitrecoveredValue42;
               } catch (java.io.IOException recoveredValue51) {
                  return (byte[])(null);
               }
               }
               byte[] recoveredValue53 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue52));
               return (byte[])(recoveredValue53);
            }
         } else {
            java.security.spec.ECParameterSpec recoveredValue54 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_;
            boolean recoveredValue55 = ((java.lang.Object)(recoveredValue54) instanceof com.spire.presentation.packages.sprxvh);
            if ((recoveredValue55 ? 1 : 0) == 0) {
               java.security.spec.ECParameterSpec recoveredValue56 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_;
               java.security.spec.EllipticCurve recoveredValue57 = ((java.security.spec.ECParameterSpec)(recoveredValue56)).getCurve();
               com.spire.presentation.packages.sprgxh recoveredValue58 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue57));
               com.spire.presentation.packages.sprgxh recoveredValue59 = recoveredValue58;
               com.spire.presentation.packages.sprhfm recoveredValue76 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue59), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue59), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprekj)(this)).spr_u203C_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getCurve()))).getSeed())));
               com.spire.presentation.packages.sprhfm recoveredValue77 = recoveredValue76;
               com.spire.presentation.packages.sprcgm recoveredValue79 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue77));
               com.spire.presentation.packages.sprcgm recoveredValue80 = recoveredValue79;
               if (recoveredValue11 == 0) {
                  int recoveredValue81 = 64;
                  int recoveredValue82 = 32;
                  com.spire.presentation.packages.sprlem recoveredValue83 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                  com.spire.presentation.packages.sprlem recoveredValue84 = recoveredValue83;
                  byte[] recoveredValue85 = new byte[recoveredValue81];
                  byte[] recoveredValue86 = recoveredValue85;
                  int recoveredValue87 = (recoveredValue81 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue86), (int)(recoveredValue87), (int)(0), (java.math.BigInteger)(recoveredValue4));
                  int recoveredValue88 = (recoveredValue81 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue85), (int)(recoveredValue88), (int)(recoveredValue82), (java.math.BigInteger)(recoveredValue9));
                  com.spire.presentation.packages.sprvhm recoveredValue99;
                  tryExitrecoveredValue89: {
            try {
                     com.spire.presentation.packages.sprvhm recoveredValue95 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue84), (com.spire.presentation.packages.sprco)(recoveredValue80)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue86)))));
                     com.spire.presentation.packages.sprvhm recoveredValue96 = recoveredValue95;
                     recoveredValue99 = (com.spire.presentation.packages.sprvhm)(recoveredValue96);
                     break tryExitrecoveredValue89;
                  } catch (java.io.IOException recoveredValue98) {
                     return (byte[])(null);
                  }
                  }
                  byte[] recoveredValue100 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue99));
                  return (byte[])(recoveredValue100);
               } else {
                  int recoveredValue101 = 128;
                  int recoveredValue102 = 64;
                  com.spire.presentation.packages.sprlem recoveredValue103 = com.spire.presentation.packages.sprdt.spr_u2018_;
                  com.spire.presentation.packages.sprlem recoveredValue104 = recoveredValue103;
                  byte[] recoveredValue105 = new byte[recoveredValue101];
                  byte[] recoveredValue106 = recoveredValue105;
                  int recoveredValue107 = (recoveredValue101 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue106), (int)(recoveredValue107), (int)(0), (java.math.BigInteger)(recoveredValue4));
                  int recoveredValue108 = (recoveredValue101 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue105), (int)(recoveredValue108), (int)(recoveredValue102), (java.math.BigInteger)(recoveredValue9));
                  com.spire.presentation.packages.sprvhm recoveredValue119;
                  tryExitrecoveredValue109: {
            try {
                     com.spire.presentation.packages.sprvhm recoveredValue115 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue104), (com.spire.presentation.packages.sprco)(recoveredValue80)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue106)))));
                     com.spire.presentation.packages.sprvhm recoveredValue116 = recoveredValue115;
                     recoveredValue119 = (com.spire.presentation.packages.sprvhm)(recoveredValue116);
                     break tryExitrecoveredValue109;
                  } catch (java.io.IOException recoveredValue118) {
                     return (byte[])(null);
                  }
                  }
                  byte[] recoveredValue120 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue119));
                  return (byte[])(recoveredValue120);
               }
            } else {
               if (recoveredValue11 == 0) {
                  com.spire.presentation.packages.sprxum recoveredValue127 = new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.spralm.spr_u215B__u2031_((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_)))))).spr_u232D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdt.spr_u2031_)));
                  com.spire.presentation.packages.sprxum recoveredValue128 = recoveredValue127;
                  if (recoveredValue11 == 0) {
                     int recoveredValue129 = 64;
                     int recoveredValue130 = 32;
                     com.spire.presentation.packages.sprlem recoveredValue131 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                     com.spire.presentation.packages.sprlem recoveredValue132 = recoveredValue131;
                     byte[] recoveredValue133 = new byte[recoveredValue129];
                     byte[] recoveredValue134 = recoveredValue133;
                     int recoveredValue135 = (recoveredValue129 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue134), (int)(recoveredValue135), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue136 = (recoveredValue129 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue133), (int)(recoveredValue136), (int)(recoveredValue130), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue147;
                     tryExitrecoveredValue137: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue143 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue132), (com.spire.presentation.packages.sprco)(recoveredValue128)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue134)))));
                        com.spire.presentation.packages.sprvhm recoveredValue144 = recoveredValue143;
                        recoveredValue147 = (com.spire.presentation.packages.sprvhm)(recoveredValue144);
                        break tryExitrecoveredValue137;
                     } catch (java.io.IOException recoveredValue146) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue148 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue147));
                     return (byte[])(recoveredValue148);
                  } else {
                     int recoveredValue149 = 128;
                     int recoveredValue150 = 64;
                     com.spire.presentation.packages.sprlem recoveredValue151 = com.spire.presentation.packages.sprdt.spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue152 = recoveredValue151;
                     byte[] recoveredValue153 = new byte[recoveredValue149];
                     byte[] recoveredValue154 = recoveredValue153;
                     int recoveredValue155 = (recoveredValue149 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue154), (int)(recoveredValue155), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue156 = (recoveredValue149 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue153), (int)(recoveredValue156), (int)(recoveredValue150), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue167;
                     tryExitrecoveredValue157: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue163 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue152), (com.spire.presentation.packages.sprco)(recoveredValue128)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue154)))));
                        com.spire.presentation.packages.sprvhm recoveredValue164 = recoveredValue163;
                        recoveredValue167 = (com.spire.presentation.packages.sprvhm)(recoveredValue164);
                        break tryExitrecoveredValue157;
                     } catch (java.io.IOException recoveredValue166) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue168 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue167));
                     return (byte[])(recoveredValue168);
                  }
               } else {
                  com.spire.presentation.packages.sprxum recoveredValue175 = new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.spralm.spr_u215B__u2031_((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_)))))).spr_u232D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdt.spr_u201D_)));
                  com.spire.presentation.packages.sprxum recoveredValue176 = recoveredValue175;
                  if (recoveredValue11 == 0) {
                     int recoveredValue177 = 64;
                     int recoveredValue178 = 32;
                     com.spire.presentation.packages.sprlem recoveredValue179 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                     com.spire.presentation.packages.sprlem recoveredValue180 = recoveredValue179;
                     byte[] recoveredValue181 = new byte[recoveredValue177];
                     byte[] recoveredValue182 = recoveredValue181;
                     int recoveredValue183 = (recoveredValue177 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue182), (int)(recoveredValue183), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue184 = (recoveredValue177 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue181), (int)(recoveredValue184), (int)(recoveredValue178), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue195;
                     tryExitrecoveredValue185: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue191 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue180), (com.spire.presentation.packages.sprco)(recoveredValue176)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue182)))));
                        com.spire.presentation.packages.sprvhm recoveredValue192 = recoveredValue191;
                        recoveredValue195 = (com.spire.presentation.packages.sprvhm)(recoveredValue192);
                        break tryExitrecoveredValue185;
                     } catch (java.io.IOException recoveredValue194) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue196 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue195));
                     return (byte[])(recoveredValue196);
                  } else {
                     int recoveredValue197 = 128;
                     int recoveredValue198 = 64;
                     com.spire.presentation.packages.sprlem recoveredValue199 = com.spire.presentation.packages.sprdt.spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue200 = recoveredValue199;
                     byte[] recoveredValue201 = new byte[recoveredValue197];
                     byte[] recoveredValue202 = recoveredValue201;
                     int recoveredValue203 = (recoveredValue197 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue202), (int)(recoveredValue203), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue204 = (recoveredValue197 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue201), (int)(recoveredValue204), (int)(recoveredValue198), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue215;
                     tryExitrecoveredValue205: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue211 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue200), (com.spire.presentation.packages.sprco)(recoveredValue176)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue202)))));
                        com.spire.presentation.packages.sprvhm recoveredValue212 = recoveredValue211;
                        recoveredValue215 = (com.spire.presentation.packages.sprvhm)(recoveredValue212);
                        break tryExitrecoveredValue205;
                     } catch (java.io.IOException recoveredValue214) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue216 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue215));
                     return (byte[])(recoveredValue216);
                  }
               }
            }
         }
      } else {
         int recoveredValue217 = 1;
         com.spire.presentation.packages.sprxum recoveredValue218 = ((com.spire.presentation.packages.sprekj)(this)).spr_u258F__u2022_();
         com.spire.presentation.packages.sprxum recoveredValue219 = recoveredValue218;
         if (recoveredValue218 != null) {
            if (recoveredValue217 == 0) {
               int recoveredValue220 = 64;
               int recoveredValue221 = 32;
               com.spire.presentation.packages.sprlem recoveredValue222 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
               com.spire.presentation.packages.sprlem recoveredValue223 = recoveredValue222;
               byte[] recoveredValue224 = new byte[recoveredValue220];
               byte[] recoveredValue225 = recoveredValue224;
               int recoveredValue226 = (recoveredValue220 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue225), (int)(recoveredValue226), (int)(0), (java.math.BigInteger)(recoveredValue4));
               int recoveredValue227 = (recoveredValue220 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue224), (int)(recoveredValue227), (int)(recoveredValue221), (java.math.BigInteger)(recoveredValue9));
               com.spire.presentation.packages.sprvhm recoveredValue238;
               tryExitrecoveredValue228: {
         try {
                  com.spire.presentation.packages.sprvhm recoveredValue234 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue223), (com.spire.presentation.packages.sprco)(recoveredValue219)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue225)))));
                  com.spire.presentation.packages.sprvhm recoveredValue235 = recoveredValue234;
                  recoveredValue238 = (com.spire.presentation.packages.sprvhm)(recoveredValue235);
                  break tryExitrecoveredValue228;
               } catch (java.io.IOException recoveredValue237) {
                  return (byte[])(null);
               }
               }
               byte[] recoveredValue239 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue238));
               return (byte[])(recoveredValue239);
            } else {
               int recoveredValue240 = 128;
               int recoveredValue241 = 64;
               com.spire.presentation.packages.sprlem recoveredValue242 = com.spire.presentation.packages.sprdt.spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue243 = recoveredValue242;
               byte[] recoveredValue244 = new byte[recoveredValue240];
               byte[] recoveredValue245 = recoveredValue244;
               int recoveredValue246 = (recoveredValue240 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue245), (int)(recoveredValue246), (int)(0), (java.math.BigInteger)(recoveredValue4));
               int recoveredValue247 = (recoveredValue240 / 2);
               this.spr_u203B__u2440_((byte[])(recoveredValue244), (int)(recoveredValue247), (int)(recoveredValue241), (java.math.BigInteger)(recoveredValue9));
               com.spire.presentation.packages.sprvhm recoveredValue258;
               tryExitrecoveredValue248: {
         try {
                  com.spire.presentation.packages.sprvhm recoveredValue254 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue243), (com.spire.presentation.packages.sprco)(recoveredValue219)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue245)))));
                  com.spire.presentation.packages.sprvhm recoveredValue255 = recoveredValue254;
                  recoveredValue258 = (com.spire.presentation.packages.sprvhm)(recoveredValue255);
                  break tryExitrecoveredValue248;
               } catch (java.io.IOException recoveredValue257) {
                  return (byte[])(null);
               }
               }
               byte[] recoveredValue259 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue258));
               return (byte[])(recoveredValue259);
            }
         } else {
            java.security.spec.ECParameterSpec recoveredValue260 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_;
            boolean recoveredValue261 = ((java.lang.Object)(recoveredValue260) instanceof com.spire.presentation.packages.sprxvh);
            if ((recoveredValue261 ? 1 : 0) == 0) {
               java.security.spec.ECParameterSpec recoveredValue262 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_;
               java.security.spec.EllipticCurve recoveredValue263 = ((java.security.spec.ECParameterSpec)(recoveredValue262)).getCurve();
               com.spire.presentation.packages.sprgxh recoveredValue264 = com.spire.presentation.packages.sprnlj.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue263));
               com.spire.presentation.packages.sprgxh recoveredValue265 = recoveredValue264;
               com.spire.presentation.packages.sprhfm recoveredValue282 = new com.spire.presentation.packages.sprhfm((com.spire.presentation.packages.sprgxh)(recoveredValue265), (com.spire.presentation.packages.sprfim)((new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.sprnlj.spr_u06E9__u233E_((com.spire.presentation.packages.sprgxh)(recoveredValue265), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getGenerator()))))), (boolean)((((com.spire.presentation.packages.sprekj)(this)).spr_u203C_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_))).getCurve()))).getSeed())));
               com.spire.presentation.packages.sprhfm recoveredValue283 = recoveredValue282;
               com.spire.presentation.packages.sprcgm recoveredValue285 = new com.spire.presentation.packages.sprcgm((com.spire.presentation.packages.sprhfm)(recoveredValue283));
               com.spire.presentation.packages.sprcgm recoveredValue286 = recoveredValue285;
               if (recoveredValue217 == 0) {
                  int recoveredValue287 = 64;
                  int recoveredValue288 = 32;
                  com.spire.presentation.packages.sprlem recoveredValue289 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                  com.spire.presentation.packages.sprlem recoveredValue290 = recoveredValue289;
                  byte[] recoveredValue291 = new byte[recoveredValue287];
                  byte[] recoveredValue292 = recoveredValue291;
                  int recoveredValue293 = (recoveredValue287 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue292), (int)(recoveredValue293), (int)(0), (java.math.BigInteger)(recoveredValue4));
                  int recoveredValue294 = (recoveredValue287 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue291), (int)(recoveredValue294), (int)(recoveredValue288), (java.math.BigInteger)(recoveredValue9));
                  com.spire.presentation.packages.sprvhm recoveredValue305;
                  tryExitrecoveredValue295: {
            try {
                     com.spire.presentation.packages.sprvhm recoveredValue301 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue290), (com.spire.presentation.packages.sprco)(recoveredValue286)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue292)))));
                     com.spire.presentation.packages.sprvhm recoveredValue302 = recoveredValue301;
                     recoveredValue305 = (com.spire.presentation.packages.sprvhm)(recoveredValue302);
                     break tryExitrecoveredValue295;
                  } catch (java.io.IOException recoveredValue304) {
                     return (byte[])(null);
                  }
                  }
                  byte[] recoveredValue306 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue305));
                  return (byte[])(recoveredValue306);
               } else {
                  int recoveredValue307 = 128;
                  int recoveredValue308 = 64;
                  com.spire.presentation.packages.sprlem recoveredValue309 = com.spire.presentation.packages.sprdt.spr_u2018_;
                  com.spire.presentation.packages.sprlem recoveredValue310 = recoveredValue309;
                  byte[] recoveredValue311 = new byte[recoveredValue307];
                  byte[] recoveredValue312 = recoveredValue311;
                  int recoveredValue313 = (recoveredValue307 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue312), (int)(recoveredValue313), (int)(0), (java.math.BigInteger)(recoveredValue4));
                  int recoveredValue314 = (recoveredValue307 / 2);
                  this.spr_u203B__u2440_((byte[])(recoveredValue311), (int)(recoveredValue314), (int)(recoveredValue308), (java.math.BigInteger)(recoveredValue9));
                  com.spire.presentation.packages.sprvhm recoveredValue325;
                  tryExitrecoveredValue315: {
            try {
                     com.spire.presentation.packages.sprvhm recoveredValue321 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue310), (com.spire.presentation.packages.sprco)(recoveredValue286)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue312)))));
                     com.spire.presentation.packages.sprvhm recoveredValue322 = recoveredValue321;
                     recoveredValue325 = (com.spire.presentation.packages.sprvhm)(recoveredValue322);
                     break tryExitrecoveredValue315;
                  } catch (java.io.IOException recoveredValue324) {
                     return (byte[])(null);
                  }
                  }
                  byte[] recoveredValue326 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue325));
                  return (byte[])(recoveredValue326);
               }
            } else {
               if (recoveredValue217 == 0) {
                  com.spire.presentation.packages.sprxum recoveredValue333 = new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.spralm.spr_u215B__u2031_((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_)))))).spr_u232D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdt.spr_u2031_)));
                  com.spire.presentation.packages.sprxum recoveredValue334 = recoveredValue333;
                  if (recoveredValue217 == 0) {
                     int recoveredValue335 = 64;
                     int recoveredValue336 = 32;
                     com.spire.presentation.packages.sprlem recoveredValue337 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                     com.spire.presentation.packages.sprlem recoveredValue338 = recoveredValue337;
                     byte[] recoveredValue339 = new byte[recoveredValue335];
                     byte[] recoveredValue340 = recoveredValue339;
                     int recoveredValue341 = (recoveredValue335 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue340), (int)(recoveredValue341), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue342 = (recoveredValue335 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue339), (int)(recoveredValue342), (int)(recoveredValue336), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue353;
                     tryExitrecoveredValue343: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue349 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue338), (com.spire.presentation.packages.sprco)(recoveredValue334)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue340)))));
                        com.spire.presentation.packages.sprvhm recoveredValue350 = recoveredValue349;
                        recoveredValue353 = (com.spire.presentation.packages.sprvhm)(recoveredValue350);
                        break tryExitrecoveredValue343;
                     } catch (java.io.IOException recoveredValue352) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue354 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue353));
                     return (byte[])(recoveredValue354);
                  } else {
                     int recoveredValue355 = 128;
                     int recoveredValue356 = 64;
                     com.spire.presentation.packages.sprlem recoveredValue357 = com.spire.presentation.packages.sprdt.spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue358 = recoveredValue357;
                     byte[] recoveredValue359 = new byte[recoveredValue355];
                     byte[] recoveredValue360 = recoveredValue359;
                     int recoveredValue361 = (recoveredValue355 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue360), (int)(recoveredValue361), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue362 = (recoveredValue355 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue359), (int)(recoveredValue362), (int)(recoveredValue356), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue373;
                     tryExitrecoveredValue363: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue369 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue358), (com.spire.presentation.packages.sprco)(recoveredValue334)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue360)))));
                        com.spire.presentation.packages.sprvhm recoveredValue370 = recoveredValue369;
                        recoveredValue373 = (com.spire.presentation.packages.sprvhm)(recoveredValue370);
                        break tryExitrecoveredValue363;
                     } catch (java.io.IOException recoveredValue372) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue374 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue373));
                     return (byte[])(recoveredValue374);
                  }
               } else {
                  com.spire.presentation.packages.sprxum recoveredValue381 = new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.spralm.spr_u215B__u2031_((java.lang.String)((((com.spire.presentation.packages.sprxvh)(((com.spire.presentation.packages.sprxvh)((java.lang.Object)((((com.spire.presentation.packages.sprekj)(this)).spr_u2031_)))))).spr_u232D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdt.spr_u201D_)));
                  com.spire.presentation.packages.sprxum recoveredValue382 = recoveredValue381;
                  if (recoveredValue217 == 0) {
                     int recoveredValue383 = 64;
                     int recoveredValue384 = 32;
                     com.spire.presentation.packages.sprlem recoveredValue385 = com.spire.presentation.packages.sprdt.spr_uFE3B_;
                     com.spire.presentation.packages.sprlem recoveredValue386 = recoveredValue385;
                     byte[] recoveredValue387 = new byte[recoveredValue383];
                     byte[] recoveredValue388 = recoveredValue387;
                     int recoveredValue389 = (recoveredValue383 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue388), (int)(recoveredValue389), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue390 = (recoveredValue383 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue387), (int)(recoveredValue390), (int)(recoveredValue384), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue401;
                     tryExitrecoveredValue391: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue397 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue386), (com.spire.presentation.packages.sprco)(recoveredValue382)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue388)))));
                        com.spire.presentation.packages.sprvhm recoveredValue398 = recoveredValue397;
                        recoveredValue401 = (com.spire.presentation.packages.sprvhm)(recoveredValue398);
                        break tryExitrecoveredValue391;
                     } catch (java.io.IOException recoveredValue400) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue402 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue401));
                     return (byte[])(recoveredValue402);
                  } else {
                     int recoveredValue403 = 128;
                     int recoveredValue404 = 64;
                     com.spire.presentation.packages.sprlem recoveredValue405 = com.spire.presentation.packages.sprdt.spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue406 = recoveredValue405;
                     byte[] recoveredValue407 = new byte[recoveredValue403];
                     byte[] recoveredValue408 = recoveredValue407;
                     int recoveredValue409 = (recoveredValue403 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue408), (int)(recoveredValue409), (int)(0), (java.math.BigInteger)(recoveredValue4));
                     int recoveredValue410 = (recoveredValue403 / 2);
                     this.spr_u203B__u2440_((byte[])(recoveredValue407), (int)(recoveredValue410), (int)(recoveredValue404), (java.math.BigInteger)(recoveredValue9));
                     com.spire.presentation.packages.sprvhm recoveredValue421;
                     tryExitrecoveredValue411: {
               try {
                        com.spire.presentation.packages.sprvhm recoveredValue417 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)(recoveredValue406), (com.spire.presentation.packages.sprco)(recoveredValue382)))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue408)))));
                        com.spire.presentation.packages.sprvhm recoveredValue418 = recoveredValue417;
                        recoveredValue421 = (com.spire.presentation.packages.sprvhm)(recoveredValue418);
                        break tryExitrecoveredValue411;
                     } catch (java.io.IOException recoveredValue420) {
                        return (byte[])(null);
                     }
                     }
                     byte[] recoveredValue422 = com.spire.presentation.packages.sprjij.spr_u2504__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue421));
                     return (byte[])(recoveredValue422);
                  }
               }
            }
         }
      }
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2031_;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_);
   }

   @Override
   public String getFormat() {
      return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("M  >,");
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprekj(sprnsh sprnsh, sprqw sprqw) {
      if (sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2020_ = new sprnzk(sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprqpj.spr_u215B__u233C_/* $VF was: spr⅛⌼ */(sprqw, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */()));
         this.spr_u2031_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         sprrxh sprrxh = sprqw.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2020_ = new sprnzk(
            sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               ),
            sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw, (ECParameterSpec)null)
         );
         this.spr_u2031_ = null;
      }
   }

   public sprxum spr_u258F__u2022_/* $VF was: spr▏• */() {
      if (this.spr_u2018_ == null && this.spr_u2031_ instanceof sprxvh) {
         boolean flag = this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().bitLength() > 256;
         if (flag) {
            this.spr_u2018_ = new sprxum(spralm.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprxvh)this.spr_u2031_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprdt.spr_u201D_);
            return this.spr_u2018_;
         }

         this.spr_u2018_ = new sprxum(spralm.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprxvh)this.spr_u2031_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprdt.spr_u2031_);
      }

      return this.spr_u2018_;
   }

   public sprekj(ECPublicKey ecpublickey) {
      this.spr_u2026_ = ecpublickey.getAlgorithm();
      this.spr_u2031_ = ecpublickey.getParams();
      this.spr_u2020_ = new sprnzk(sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u2031_, ecpublickey.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(null, ecpublickey.getParams()));
   }

   public sprekj(String s, sprnzk sprnzk, ECParameterSpec ecparameterspec) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2026_ = s;
      this.spr_u2020_ = sprnzk;
      if (sprqxk instanceof sprbuk) {
         sprbuk sprbuk = (sprbuk)sprqxk;
         this.spr_u2018_ = new sprxum(sprbuk.spr_u25D1__u222B_/* $VF was: spr◑∫ */(), sprbuk.spr_u2444__u222B_/* $VF was: spr⑄∫ */(), sprbuk.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */());
      }

      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         this.spr_u2031_ = ecparameterspec;
      }
   }

   public sprekj(sprekj sprekj) {
      this.spr_u2020_ = sprekj.spr_u2020_;
      this.spr_u2031_ = sprekj.spr_u2031_;
      this.spr_u203C_ = sprekj.spr_u203C_;
      this.spr_u2018_ = sprekj.spr_u2018_;
   }

   public sprekj(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   public sprnzk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2020_;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u203C_ = !sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("[[MZCE\\P]FKQ").equalsIgnoreCase(s);
   }

   @Override
   public ECPoint getW() {
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
   }

   private /* synthetic */ ECParameterSpec spr_u2018__u233E_(EllipticCurve arg0, sprqxk arg1) {
        return new ECParameterSpec(arg0, sprnlj.spr_u252E__u233E_((spreuh)arg1.spr_u2584__u2020_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private /* synthetic */ void spr_u203B__u2440_(byte[] arg0, int arg1, int arg2, BigInteger arg3) {
        int n;
        byte[] byArray = arg3.toByteArray();
        if (byArray.length < arg1) {
            byte[] byArray2 = new byte[arg1];
            System.arraycopy(byArray, 0, byArray2, byArray2.length - byArray.length, byArray.length);
            byArray = byArray2;
        }
        int n2 = n = 0;
        while (n2 != arg1) {
            int n3 = arg2 + n;
            byte by = byArray[byArray.length - 1 - n];
            arg0[n3] = by;
            n2 = ++n;
        }
    }

   private void spr_u2546__u233C_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgbf recoveredValue3 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      com.spire.presentation.packages.sprgbf recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = "ECGOST3410-2012";
      ((com.spire.presentation.packages.sprekj)(this)).spr_u2026_ = recoveredValue5;
      com.spire.presentation.packages.sproug recoveredValue17;
      tryExitrecoveredValue6: {
try {
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprgbf)(recoveredValue4)).spr_u00A7__u00AC_();
         com.spire.presentation.packages.sprxgf recoveredValue8 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue7));
         com.spire.presentation.packages.sproug recoveredValue9 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sproug recoveredValue10 = recoveredValue9;
         recoveredValue17 = (com.spire.presentation.packages.sproug)(recoveredValue10);
         break tryExitrecoveredValue6;
      } catch (java.io.IOException recoveredValue12) {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spretc.spr_u2156__u201C_((java.lang.String)(("\u0006k\u0011v\u00119\u0011|\u0000v\u0015|\u0011p\r~Ci\u0016{\u000fp\u00009\b|\u001a"))))));
         throw recoveredValue16;
      }
      }
      byte[] recoveredValue18 = ((com.spire.presentation.packages.sproug)(recoveredValue17)).spr_u222D__u21C6_();
      byte[] recoveredValue19 = recoveredValue18;
      int recoveredValue20 = 32;
      com.spire.presentation.packages.sprlem recoveredValue21 = com.spire.presentation.packages.sprdt.spr_u2018_;
      boolean recoveredValue22 = ((com.spire.presentation.packages.sprlem)(recoveredValue2)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue21));
      if ((recoveredValue22 ? 1 : 0) == 0) {
         int recoveredValue23 = (2 * recoveredValue20);
         int recoveredValue24 = recoveredValue23;
         int recoveredValue25 = (1 + recoveredValue24);
         byte[] recoveredValue26 = new byte[recoveredValue25];
         byte[] recoveredValue27 = recoveredValue26;
         recoveredValue27[0] = (byte)(4);
         int recoveredValue28 = 1;
         int recoveredValue29 = (int)(recoveredValue28);
         int recoveredValue30 = (int)(1);
         looprecoveredValue31: while (true) {
            if (recoveredValue30 > recoveredValue20) {
               com.spire.presentation.packages.sprddm recoveredValue32 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprco recoveredValue33 = ((com.spire.presentation.packages.sprddm)(recoveredValue32)).spr_u25D1_();
               com.spire.presentation.packages.sprxum recoveredValue34 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue33));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2018_ = recoveredValue34;
               com.spire.presentation.packages.sprxum recoveredValue35 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue36 = ((com.spire.presentation.packages.sprxum)(recoveredValue35)).spr_u25D1__u222B_();
               java.lang.String recoveredValue37 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue36));
               com.spire.presentation.packages.spreph recoveredValue38 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue37));
               com.spire.presentation.packages.spreph recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprgxh recoveredValue40 = ((com.spire.presentation.packages.spreph)(recoveredValue38)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue41 = recoveredValue40;
               byte[] recoveredValue42 = ((com.spire.presentation.packages.spreph)(recoveredValue39)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue43 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue40), (byte[])(recoveredValue42));
               java.security.spec.EllipticCurve recoveredValue44 = recoveredValue43;
               com.spire.presentation.packages.sprnzk recoveredValue48 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprgxh)(recoveredValue41)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue27)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u215B__u233C_((com.spire.presentation.packages.sprqw)(null), (com.spire.presentation.packages.sprrxh)(recoveredValue39)))));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2020_ = recoveredValue48;
               com.spire.presentation.packages.sprxvh recoveredValue57 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)((((com.spire.presentation.packages.sprekj)(this)).spr_u2018_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue44), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue39)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue39)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue39)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_ = recoveredValue57;
               return;
            } else {
               int recoveredValue58 = (recoveredValue20 - recoveredValue29);
               byte recoveredValue59 = recoveredValue19[recoveredValue58];
               recoveredValue27[recoveredValue29] = recoveredValue59;
               int recoveredValue60 = (recoveredValue29 + recoveredValue20);
               int recoveredValue61 = (recoveredValue24 - recoveredValue29);
               byte recoveredValue62 = recoveredValue19[recoveredValue61];
               int recoveredValue63 = recoveredValue29 + (1);
               recoveredValue27[recoveredValue60] = recoveredValue62;
               int recoveredValue64 = (int)(recoveredValue63);
               int recoveredValue65 = (int)(recoveredValue63);
               recoveredValue29 = recoveredValue64;
               recoveredValue30 = recoveredValue65;
               continue looprecoveredValue31;
            }
         }
      } else {
         int recoveredValue66 = 64;
         int recoveredValue67 = (2 * recoveredValue66);
         int recoveredValue68 = recoveredValue67;
         int recoveredValue69 = (1 + recoveredValue68);
         byte[] recoveredValue70 = new byte[recoveredValue69];
         byte[] recoveredValue71 = recoveredValue70;
         recoveredValue71[0] = (byte)(4);
         int recoveredValue72 = 1;
         int recoveredValue73 = (int)(recoveredValue72);
         int recoveredValue74 = (int)(1);
         looprecoveredValue75: while (true) {
            if (recoveredValue74 > recoveredValue66) {
               com.spire.presentation.packages.sprddm recoveredValue76 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprco recoveredValue77 = ((com.spire.presentation.packages.sprddm)(recoveredValue76)).spr_u25D1_();
               com.spire.presentation.packages.sprxum recoveredValue78 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue77));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2018_ = recoveredValue78;
               com.spire.presentation.packages.sprxum recoveredValue79 = ((com.spire.presentation.packages.sprekj)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue80 = ((com.spire.presentation.packages.sprxum)(recoveredValue79)).spr_u25D1__u222B_();
               java.lang.String recoveredValue81 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue80));
               com.spire.presentation.packages.spreph recoveredValue82 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue81));
               com.spire.presentation.packages.spreph recoveredValue83 = recoveredValue82;
               com.spire.presentation.packages.sprgxh recoveredValue84 = ((com.spire.presentation.packages.spreph)(recoveredValue82)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue85 = recoveredValue84;
               byte[] recoveredValue86 = ((com.spire.presentation.packages.spreph)(recoveredValue83)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue87 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue84), (byte[])(recoveredValue86));
               java.security.spec.EllipticCurve recoveredValue88 = recoveredValue87;
               com.spire.presentation.packages.sprnzk recoveredValue92 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprgxh)(recoveredValue85)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue71)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u215B__u233C_((com.spire.presentation.packages.sprqw)(null), (com.spire.presentation.packages.sprrxh)(recoveredValue83)))));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2020_ = recoveredValue92;
               com.spire.presentation.packages.sprxvh recoveredValue101 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)((((com.spire.presentation.packages.sprekj)(this)).spr_u2018_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue88), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue83)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue83)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue83)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprekj)(this)).spr_u2031_ = recoveredValue101;
               return;
            } else {
               int recoveredValue102 = (recoveredValue66 - recoveredValue73);
               byte recoveredValue103 = recoveredValue19[recoveredValue102];
               recoveredValue71[recoveredValue73] = recoveredValue103;
               int recoveredValue104 = (recoveredValue73 + recoveredValue66);
               int recoveredValue105 = (recoveredValue68 - recoveredValue73);
               byte recoveredValue106 = recoveredValue19[recoveredValue105];
               int recoveredValue107 = recoveredValue73 + (1);
               recoveredValue71[recoveredValue104] = recoveredValue106;
               int recoveredValue108 = (int)(recoveredValue107);
               int recoveredValue109 = (int)(recoveredValue107);
               recoveredValue73 = recoveredValue108;
               recoveredValue74 = recoveredValue109;
               continue looprecoveredValue75;
            }
         }
      }
   }
}
