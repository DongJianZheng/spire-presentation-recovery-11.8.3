package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprdbk;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprgyj;
import com.spire.presentation.packages.spridm;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprjrf;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sproyj;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxo;
import com.spire.presentation.packages.sprxrk;
import com.spire.presentation.packages.sprzuk;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;

public class sprtuj implements ECPrivateKey, sprxo, sprof, sprjq {
   private transient sprzuk spr_u00AE_;
   private transient sprcom spr_u00A9_;
   private transient byte[] spr_u2019_;
   private transient ECParameterSpec spr_u00B6_;
   private transient sprgbf spr_u201C_;
   private transient sprqw spr_u2018_;
   private boolean spr_u2020_;
   private String spr_u2026_ = "EC";
   private transient BigInteger spr_u203C_;
   private transient sprtlj spr_u201D_ = new sprtlj();
   public static final long spr_u2031_ = 994553197664784084L;

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2020_ = !sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("@8V9X&G3F%P2").equalsIgnoreCase(s);
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u00B6_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u00B6_) : this.spr_u2018_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public String getFormat() {
      return sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e@\u001dX}3");
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u00B6_;
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u201D_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public sprtuj(String s, sprzuk sprzuk, sprqw sprqw) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u00B6_ = null;
      this.spr_u2018_ = sprqw;
      this.spr_u00AE_ = sprzuk;
   }

   @Override
   public BigInteger getS() {
      return this.spr_u203C_;
   }

   public sprtuj(String s, sprcom sprcom, sprqw sprqw) throws IOException {
      this.spr_u2026_ = s;
      this.spr_u2018_ = sprqw;
      this.spr_u2030__u233E_/* $VF was: spr‰⌾ */(sprcom);
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u203C_;
   }

   public sprtuj(String s, sprzuk sprzuk, sproyj sproyj, ECParameterSpec ecparameterspec, sprqw sprqw) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2018_ = sprqw;
      this.spr_u00AE_ = sprzuk;
      sprtuj sprtuj;
      if (ecparameterspec == null) {
         sprqxk sprqxk;
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            (sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */()).spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprtuj = this;
         this.spr_u00B6_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         sprtuj = this;
         this.spr_u00B6_ = ecparameterspec;
      }

      sprtuj.spr_u201C_ = this.spr_u00B6__u2440_/* $VF was: spr¶⑀ */(sproyj);
   }

   public sprtuj(String s, ECPrivateKeySpec ecprivatekeyspec, sprqw sprqw) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = ecprivatekeyspec.getS();
      this.spr_u00B6_ = ecprivatekeyspec.getParams();
      this.spr_u2018_ = sprqw;
      this.spr_u00AE_ = spr_u2242__u2444_/* $VF was: spr≂⑄ */(this);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2026_;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2522__u233E_/* $VF was: spr┢⌾ */("EC", this.spr_u203C_, this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprtuj(String s, sprguh sprguh, sprqw sprqw) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprguh.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprtuj sprtuj;
      if (sprguh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprguh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprtuj = this;
         this.spr_u00B6_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprguh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         sprtuj = this;
         this.spr_u00B6_ = null;
      }

      sprtuj.spr_u2018_ = sprqw;
      this.spr_u00AE_ = spr_u2242__u2444_/* $VF was: spr≂⑄ */(this);
   }

   public sprzuk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u00AE_;
   }

   @Override
   public byte[] getEncoded() {
      sprtuj sprtuj;
      if (this.spr_u2019_ == null) {
         sprcom sprcom;
         if ((sprcom = this.spr_u2508__u203B_/* $VF was: spr┈※ */()) == null) {
            return null;
         }

         try {
            this.spr_u2019_ = sprcom.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } catch (IOException ioexception) {
            return null;
         }

         sprtuj = this;
      } else {
         sprtuj = this;
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtuj.spr_u2019_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   public sprtuj(ECPrivateKey ecprivatekey, sprqw sprqw) {
      this.spr_u203C_ = ecprivatekey.getS();
      this.spr_u2026_ = ecprivatekey.getAlgorithm();
      this.spr_u00B6_ = ecprivatekey.getParams();
      this.spr_u2018_ = sprqw;
      this.spr_u00AE_ = spr_u2242__u2444_/* $VF was: spr≂⑄ */(this);
   }

   public sprtuj(String s, sprtuj sprtuj) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprtuj.spr_u203C_;
      this.spr_u00B6_ = sprtuj.spr_u00B6_;
      this.spr_u2020_ = sprtuj.spr_u2020_;
      this.spr_u201D_ = sprtuj.spr_u201D_;
      this.spr_u201C_ = sprtuj.spr_u201C_;
      this.spr_u2018_ = sprtuj.spr_u2018_;
      this.spr_u00AE_ = sprtuj.spr_u00AE_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public sprtuj(String s, sprzuk sprzuk, sproyj sproyj, sprrxh sprrxh, sprqw sprqw) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2018_ = sprqw;
      this.spr_u00AE_ = sprzuk;
      sprtuj sprtuj;
      if (sprrxh == null) {
         sprqxk sprqxk;
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            (sprqxk = sprzuk.spr_u25D1_/* $VF was: spr◑ */()).spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprtuj = this;
         this.spr_u00B6_ = new ECParameterSpec(
            ellipticcurve,
            sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */()),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u00B6_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve1, sprrxh);

         try {
            sprtuj = this;
         } catch (Exception exception1) {
            this.spr_u201C_ = null;
            return;
         }
      }

      try {
         sprtuj.spr_u201C_ = this.spr_u00B6__u2440_/* $VF was: spr¶⑀ */(sproyj);
      } catch (Exception exception) {
         this.spr_u201C_ = null;
      }
   }

   public sprtuj() {
   }

   @Override
   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.security.interfaces.ECPrivateKey);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         java.security.interfaces.ECPrivateKey recoveredValue1 = (java.security.interfaces.ECPrivateKey)((java.lang.Object)(arg0));
         java.security.interfaces.ECPrivateKey recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprcom recoveredValue3 = this.spr_u2508__u203B_();
         com.spire.presentation.packages.sprcom recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((java.lang.Object)(recoveredValue2) instanceof com.spire.presentation.packages.sprtuj);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            byte[] recoveredValue6 = ((java.security.interfaces.ECPrivateKey)(recoveredValue2)).getEncoded();
            com.spire.presentation.packages.sprcom recoveredValue7 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprcom recoveredValue8 = recoveredValue7;
            if (recoveredValue4 == null) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue8 != null) {
                  try {
                     com.spire.presentation.packages.sprddm recoveredValue9 = ((com.spire.presentation.packages.sprcom)(recoveredValue4)).spr_u25D1__u21C7_();
                     byte[] recoveredValue10 = ((com.spire.presentation.packages.sprddm)(recoveredValue9)).spr_u2018_();
                     com.spire.presentation.packages.sprddm recoveredValue11 = ((com.spire.presentation.packages.sprcom)(recoveredValue8)).spr_u25D1__u21C7_();
                     byte[] recoveredValue12 = ((com.spire.presentation.packages.sprddm)(recoveredValue11)).spr_u2018_();
                     boolean recoveredValue13 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue10), (byte[])(recoveredValue12));
                     boolean recoveredValue14 = recoveredValue13;
                     java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprtuj)(this)).getS();
                     byte[] recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).toByteArray();
                     java.math.BigInteger recoveredValue17 = ((java.security.interfaces.ECPrivateKey)(recoveredValue2)).getS();
                     byte[] recoveredValue18 = ((java.math.BigInteger)(recoveredValue17)).toByteArray();
                     boolean recoveredValue19 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue16), (byte[])(recoveredValue18));
                     boolean recoveredValue20 = recoveredValue19;
                     int recoveredValue21 = ((recoveredValue14 ? 1 : 0) & (recoveredValue20 ? 1 : 0));
                     return ((recoveredValue21 & 1) != 0);
                  } catch (java.io.IOException recoveredValue22) {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            com.spire.presentation.packages.sprtuj recoveredValue23 = (com.spire.presentation.packages.sprtuj)((java.lang.Object)(recoveredValue2));
            com.spire.presentation.packages.sprcom recoveredValue24 = recoveredValue23.spr_u2508__u203B_();
            com.spire.presentation.packages.sprcom recoveredValue25 = recoveredValue24;
            if (recoveredValue4 == null) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue25 != null) {
                  try {
                     com.spire.presentation.packages.sprddm recoveredValue26 = ((com.spire.presentation.packages.sprcom)(recoveredValue4)).spr_u25D1__u21C7_();
                     byte[] recoveredValue27 = ((com.spire.presentation.packages.sprddm)(recoveredValue26)).spr_u2018_();
                     com.spire.presentation.packages.sprddm recoveredValue28 = ((com.spire.presentation.packages.sprcom)(recoveredValue25)).spr_u25D1__u21C7_();
                     byte[] recoveredValue29 = ((com.spire.presentation.packages.sprddm)(recoveredValue28)).spr_u2018_();
                     boolean recoveredValue30 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue27), (byte[])(recoveredValue29));
                     boolean recoveredValue31 = recoveredValue30;
                     java.math.BigInteger recoveredValue32 = ((com.spire.presentation.packages.sprtuj)(this)).getS();
                     byte[] recoveredValue33 = ((java.math.BigInteger)(recoveredValue32)).toByteArray();
                     java.math.BigInteger recoveredValue34 = ((java.security.interfaces.ECPrivateKey)(recoveredValue2)).getS();
                     byte[] recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).toByteArray();
                     boolean recoveredValue36 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue33), (byte[])(recoveredValue35));
                     boolean recoveredValue37 = recoveredValue36;
                     int recoveredValue38 = ((recoveredValue31 ? 1 : 0) & (recoveredValue37 ? 1 : 0));
                     return ((recoveredValue38 & 1) != 0);
                  } catch (java.io.IOException recoveredValue39) {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u00B6_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u00B6_);
   }

   private static sprzuk spr_u2242__u2444_(sprtuj arg0) {
      sprrxh var2;
      if ((var2 = arg0.spr_u25D1_()) == null) {
         var2 = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_();
      }

      String var3;
      return arg0.spr_u25D1_() instanceof spreph && (var3 = ((spreph)arg0.spr_u25D1_()).spr_u232D__uFEFF__u2014_()) != null ? new sprzuk(arg0.spr_u2026__uFEFF__u2014_(), new sprxrk(sprnhm.spr_u215B__u2031_(var3), var2.spr_u00AC__u203C_(), var2.spr_u2584__u2020_(), var2.spr_u2444__u00AC_(), var2.spr_u2507__u2046_(), var2.spr_u222E__u2031_())) : new sprzuk(arg0.spr_u2026__uFEFF__u2014_(), new sprqxk(var2.spr_u00AC__u203C_(), var2.spr_u2584__u2020_(), var2.spr_u2444__u00AC_(), var2.spr_u2507__u2046_(), var2.spr_u222E__u2031_()));
   }


   private void spr_u2030__u233E_(com.spire.presentation.packages.sprcom arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprcgm recoveredValue2 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprcgm recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprqw recoveredValue4 = this.spr_u2018_;
      com.spire.presentation.packages.sprgxh recoveredValue5 = com.spire.presentation.packages.sprnlj.spr_u2440__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue4), (com.spire.presentation.packages.sprcgm)(recoveredValue3));
      com.spire.presentation.packages.sprgxh recoveredValue6 = recoveredValue5;
      java.security.spec.ECParameterSpec recoveredValue7 = com.spire.presentation.packages.sprnlj.spr_u232D__u233E_((com.spire.presentation.packages.sprcgm)(recoveredValue3), (com.spire.presentation.packages.sprgxh)(recoveredValue6));
      this.spr_u00B6_ = recoveredValue7;
      com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2518__u21C7_();
      com.spire.presentation.packages.sprco recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = (recoveredValue8 instanceof com.spire.presentation.packages.sprktm);
      if ((recoveredValue10 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spridm recoveredValue11 = com.spire.presentation.packages.spridm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.spridm recoveredValue12 = recoveredValue11;
         java.math.BigInteger recoveredValue13 = ((com.spire.presentation.packages.spridm)(recoveredValue12)).spr_u2447_();
         this.spr_u203C_ = recoveredValue13;
         com.spire.presentation.packages.sprgbf recoveredValue14 = ((com.spire.presentation.packages.spridm)(recoveredValue11)).spr_u2157_();
         this.spr_u201C_ = recoveredValue14;
         com.spire.presentation.packages.sprzuk recoveredValue15 = com.spire.presentation.packages.sprtuj.spr_u2242__u2444_((com.spire.presentation.packages.sprtuj)(this));
         this.spr_u00AE_ = recoveredValue15;
         return;
      } else {
         com.spire.presentation.packages.sprktm recoveredValue16 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprktm recoveredValue17 = recoveredValue16;
         java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprktm)(recoveredValue17)).spr_u2540_();
         this.spr_u203C_ = recoveredValue18;
         com.spire.presentation.packages.sprzuk recoveredValue19 = com.spire.presentation.packages.sprtuj.spr_u2242__u2444_((com.spire.presentation.packages.sprtuj)(this));
         this.spr_u00AE_ = recoveredValue19;
         return;
      }
   }

   private com.spire.presentation.packages.sprgbf spr_u00B6__u2440_(com.spire.presentation.packages.sproyj arg0) {
      try {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sproyj)(arg0)).getEncoded();
         com.spire.presentation.packages.sprxgf recoveredValue1 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue0));
         com.spire.presentation.packages.sprvhm recoveredValue2 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprvhm recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprgbf recoveredValue4 = ((com.spire.presentation.packages.sprvhm)(recoveredValue2)).spr_u2153__u21A0_();
         return (com.spire.presentation.packages.sprgbf)(recoveredValue4);
      } catch (java.io.IOException recoveredValue5) {
         return (com.spire.presentation.packages.sprgbf)(null);
      }
   }

   private com.spire.presentation.packages.sprcom spr_u2508__u203B_() {
      com.spire.presentation.packages.sprcom recoveredValue0 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprcom recoveredValue1 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
         return (com.spire.presentation.packages.sprcom)(recoveredValue1);
      } else {
         java.security.spec.ECParameterSpec recoveredValue2 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00B6_;
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u2020_;
         com.spire.presentation.packages.sprcgm recoveredValue4 = com.spire.presentation.packages.sprdbk.spr_u2157__u2440_((java.security.spec.ECParameterSpec)(recoveredValue2), (boolean)(recoveredValue3));
         com.spire.presentation.packages.sprcgm recoveredValue5 = recoveredValue4;
         java.security.spec.ECParameterSpec recoveredValue6 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00B6_;
         if (recoveredValue6 != null) {
            com.spire.presentation.packages.sprqw recoveredValue7 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u2018_;
            java.security.spec.ECParameterSpec recoveredValue8 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00B6_;
            java.math.BigInteger recoveredValue9 = ((java.security.spec.ECParameterSpec)(recoveredValue8)).getOrder();
            java.math.BigInteger recoveredValue10 = ((com.spire.presentation.packages.sprtuj)(this)).getS();
            int recoveredValue11 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue7), (java.math.BigInteger)(recoveredValue9), (java.math.BigInteger)(recoveredValue10));
            int recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprgbf recoveredValue13 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u201C_;
            if (recoveredValue13 == null) {
               com.spire.presentation.packages.spridm recoveredValue16 = new com.spire.presentation.packages.spridm((int)(recoveredValue12), (java.math.BigInteger)((((com.spire.presentation.packages.sprtuj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue5));
               com.spire.presentation.packages.spridm recoveredValue17 = recoveredValue16;
               tryExitrecoveredValue18: {
         try {
                  com.spire.presentation.packages.sprcom recoveredValue23 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue5)))), (com.spire.presentation.packages.sprco)(recoveredValue17));
                  ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_ = recoveredValue23;
                  
                  break tryExitrecoveredValue18;
               } catch (java.io.IOException recoveredValue25) {
                  return (com.spire.presentation.packages.sprcom)(null);
               }
               }
               com.spire.presentation.packages.sprcom recoveredValue26 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
               return (com.spire.presentation.packages.sprcom)(recoveredValue26);
            } else {
               com.spire.presentation.packages.spridm recoveredValue30 = new com.spire.presentation.packages.spridm((int)(recoveredValue12), (java.math.BigInteger)((((com.spire.presentation.packages.sprtuj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprtuj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue5));
               com.spire.presentation.packages.spridm recoveredValue31 = recoveredValue30;
               tryExitrecoveredValue32: {
         try {
                  com.spire.presentation.packages.sprcom recoveredValue37 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue5)))), (com.spire.presentation.packages.sprco)(recoveredValue31));
                  ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_ = recoveredValue37;
                  
                  break tryExitrecoveredValue32;
               } catch (java.io.IOException recoveredValue39) {
                  return (com.spire.presentation.packages.sprcom)(null);
               }
               }
               com.spire.presentation.packages.sprcom recoveredValue40 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
               return (com.spire.presentation.packages.sprcom)(recoveredValue40);
            }
         } else {
            com.spire.presentation.packages.sprqw recoveredValue41 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u2018_;
            java.math.BigInteger recoveredValue42 = ((com.spire.presentation.packages.sprtuj)(this)).getS();
            int recoveredValue43 = com.spire.presentation.packages.sprqpj.spr_u222F__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue41), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue42));
            int recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.sprgbf recoveredValue45 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u201C_;
            if (recoveredValue45 == null) {
               com.spire.presentation.packages.spridm recoveredValue48 = new com.spire.presentation.packages.spridm((int)(recoveredValue44), (java.math.BigInteger)((((com.spire.presentation.packages.sprtuj)(this)).getS())), (com.spire.presentation.packages.sprco)(recoveredValue5));
               com.spire.presentation.packages.spridm recoveredValue49 = recoveredValue48;
               tryExitrecoveredValue50: {
         try {
                  com.spire.presentation.packages.sprcom recoveredValue55 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue5)))), (com.spire.presentation.packages.sprco)(recoveredValue49));
                  ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_ = recoveredValue55;
                  
                  break tryExitrecoveredValue50;
               } catch (java.io.IOException recoveredValue57) {
                  return (com.spire.presentation.packages.sprcom)(null);
               }
               }
               com.spire.presentation.packages.sprcom recoveredValue58 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
               return (com.spire.presentation.packages.sprcom)(recoveredValue58);
            } else {
               com.spire.presentation.packages.spridm recoveredValue62 = new com.spire.presentation.packages.spridm((int)(recoveredValue44), (java.math.BigInteger)((((com.spire.presentation.packages.sprtuj)(this)).getS())), (com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprtuj)(this)).spr_u201C_)), (com.spire.presentation.packages.sprco)(recoveredValue5));
               com.spire.presentation.packages.spridm recoveredValue63 = recoveredValue62;
               tryExitrecoveredValue64: {
         try {
                  com.spire.presentation.packages.sprcom recoveredValue69 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbr.spr_u21C6_)), (com.spire.presentation.packages.sprco)(recoveredValue5)))), (com.spire.presentation.packages.sprco)(recoveredValue63));
                  ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_ = recoveredValue69;
                  
                  break tryExitrecoveredValue64;
               } catch (java.io.IOException recoveredValue71) {
                  return (com.spire.presentation.packages.sprcom)(null);
               }
               }
               com.spire.presentation.packages.sprcom recoveredValue72 = ((com.spire.presentation.packages.sprtuj)(this)).spr_u00A9_;
               return (com.spire.presentation.packages.sprcom)(recoveredValue72);
            }
         }
      }
   }
}
