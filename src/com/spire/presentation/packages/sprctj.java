package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcr;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgny;
import com.spire.presentation.packages.sprgoh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprjij;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprnsh;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprrxj;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.spruhm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwim;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxvh;
import com.spire.presentation.packages.sprxz;
import com.spire.presentation.packages.sprxzl;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;

public class sprctj implements ECPublicKey, sprxz, sprjq {
   private transient sprxzl spr_u2018_;
   private String spr_u2020_ = "DSTU4145";
   private boolean spr_u2026_;
   private transient ECParameterSpec spr_u203C_;
   public static final long spr_u201D_ = 7026240464295649314L;
   private transient sprnzk spr_u2031_;

   @Override
   public String toString() {
      return sprqpj.spr_u2510__u233E_/* $VF was: spr┐⌾ */(this.spr_u2020_, this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprctj)) {
         return false;
      }

      sprctj sprctj = (sprctj)object;
      return this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sprctj.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprctj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprnzk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u203C_);
   }

   @Override
   public String getFormat() {
      return sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001f \u0001,");
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2026_ = !sprgny.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y!O A?^*_<I+").equalsIgnoreCase(s);
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   @Override
   public ECPoint getW() {
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
   }

   public sprctj(String s, sprnzk sprnzk, ECParameterSpec ecparameterspec) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      this.spr_u2031_ = sprnzk;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u203C_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         this.spr_u203C_ = ecparameterspec;
      }
   }

   public sprctj(sprctj sprctj) {
      this.spr_u2031_ = sprctj.spr_u2031_;
      this.spr_u203C_ = sprctj.spr_u203C_;
      this.spr_u2026_ = sprctj.spr_u2026_;
      this.spr_u2018_ = sprctj.spr_u2018_;
   }

   public sprctj(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   public sprctj(ECPublicKeySpec ecpublickeyspec) {
      this.spr_u203C_ = ecpublickeyspec.getParams();
      this.spr_u2031_ = new sprnzk(sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u203C_, ecpublickeyspec.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(null, this.spr_u203C_));
   }

   public sprctj(String s, sprnzk sprnzk, sprrxh sprrxh) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      sprctj sprctj;
      if (sprrxh == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprctj = this;
         this.spr_u203C_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprctj = this;
         this.spr_u203C_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve1, sprrxh);
      }

      sprctj.spr_u2031_ = sprnzk;
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u203C_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public spreuh spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      spreuh spreuh = this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      return this.spr_u203C_ == null ? spreuh.spr_u2511__u203C_/* $VF was: spr┑‼ */() : spreuh;
   }

   @Override
   public byte[] getEncoded() {
      sprqqe sprqqe;
      sprctj sprctj;
      if (this.spr_u2018_ != null) {
         sprctj = this;
         sprqqe = this.spr_u2018_;
      } else if (this.spr_u203C_ instanceof sprxvh) {
         sprqqe = new sprxzl(new sprlem(((sprxvh)this.spr_u203C_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
         sprctj = this;
      } else {
         sprctj = this;
         sprgxh sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u203C_.getCurve());
         sprhfm sprhfm = new sprhfm(
            sprgxh,
            new sprfim(sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, this.spr_u203C_.getGenerator()), this.spr_u2026_),
            this.spr_u203C_.getOrder(),
            BigInteger.valueOf(this.spr_u203C_.getCofactor()),
            this.spr_u203C_.getCurve().getSeed()
         );
         sprqqe = new sprcgm(sprhfm);
      }

      byte[] abyte = spruhm.spr_u2542__u2501_/* $VF was: spr╂━ */(sprctj.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());

      sprvhm sprvhm;
      try {
         sprvhm = new sprvhm(new sprddm(sprcr.spr_u232B_, sprqqe), new sprfvg(abyte));
      } catch (IOException ioexception) {
         return null;
      }

      return sprjij.spr_u2504__u222F_/* $VF was: spr┄∯ */(sprvhm);
   }

   public byte[] spr_u2528__u2030_/* $VF was: spr┨‰ */() {
      return null != this.spr_u2018_ ? this.spr_u2018_.spr_u250D__u21C6_/* $VF was: spr┍⇆ */() : sprxzl.spr_u2516__u21C7_/* $VF was: spr┖⇇ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprctj(sprnsh sprnsh, sprqw sprqw) {
      if (sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2031_ = new sprnzk(sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprqpj.spr_u215B__u233C_/* $VF was: spr⅛⌼ */(sprqw, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */()));
         this.spr_u203C_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         sprrxh sprrxh = sprqw.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2031_ = new sprnzk(
            sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               ),
            sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw, (ECParameterSpec)null)
         );
         this.spr_u203C_ = null;
      }
   }

   public sprctj(String s, sprnzk sprnzk) {
      this.spr_u2020_ = s;
      this.spr_u2031_ = sprnzk;
      this.spr_u203C_ = null;
   }

   private /* synthetic */ ECParameterSpec spr_u2018__u233E_(EllipticCurve arg0, sprqxk arg1) {
        return new ECParameterSpec(arg0, sprnlj.spr_u252E__u233E_((spreuh)arg1.spr_u2584__u2020_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private void spr_u2546__u233C_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprgbf recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      com.spire.presentation.packages.sprgbf recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "DSTU4145";
      ((com.spire.presentation.packages.sprctj)(this)).spr_u2020_ = recoveredValue2;
      com.spire.presentation.packages.sproug recoveredValue14;
      tryExitrecoveredValue3: {
try {
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprgbf)(recoveredValue1)).spr_u00A7__u00AC_();
         com.spire.presentation.packages.sprxgf recoveredValue5 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue4));
         com.spire.presentation.packages.sproug recoveredValue6 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sproug recoveredValue7 = recoveredValue6;
         recoveredValue14 = (com.spire.presentation.packages.sproug)(recoveredValue7);
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue9) {
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrxj.spr_u2156__u201C_((java.lang.String)(("pCg^g\u0011gTv^cTgX{V5A`SyXv\u0011~Tl"))))));
         throw recoveredValue13;
      }
      }
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sproug)(recoveredValue14)).spr_u222D__u21C6_();
      byte[] recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprddm recoveredValue17 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue18 = ((com.spire.presentation.packages.sprddm)(recoveredValue17)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue19 = com.spire.presentation.packages.sprcr.spr_u2030_;
      boolean recoveredValue20 = ((com.spire.presentation.packages.sprlem)(recoveredValue18)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue19));
      if ((recoveredValue20 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprddm recoveredValue21 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprddm)(recoveredValue21)).spr_u25D1_();
         com.spire.presentation.packages.sprszm recoveredValue23 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.sprszm recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = null;
         java.lang.Object recoveredValue26 = null;
         com.spire.presentation.packages.sprco recoveredValue27 = ((com.spire.presentation.packages.sprszm)(recoveredValue24)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue28 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprktm);
         if ((recoveredValue28 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprxzl recoveredValue29 = com.spire.presentation.packages.sprxzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue24));
            ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_ = recoveredValue29;
            com.spire.presentation.packages.sprxzl recoveredValue30 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
            boolean recoveredValue31 = ((com.spire.presentation.packages.sprxzl)(recoveredValue30)).spr_u258C__u21AE_();
            if ((recoveredValue31 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxzl recoveredValue32 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               com.spire.presentation.packages.spryfm recoveredValue33 = ((com.spire.presentation.packages.sprxzl)(recoveredValue32)).spr_u2447__u21C6_();
               com.spire.presentation.packages.spryfm recoveredValue34 = recoveredValue33;
               byte[] recoveredValue35 = ((com.spire.presentation.packages.spryfm)(recoveredValue33)).spr_u2512__u00AC_();
               byte[] recoveredValue36 = recoveredValue35;
               com.spire.presentation.packages.sprddm recoveredValue37 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue38 = ((com.spire.presentation.packages.sprddm)(recoveredValue37)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue39 = com.spire.presentation.packages.sprcr.spr_u2030_;
               boolean recoveredValue40 = ((com.spire.presentation.packages.sprlem)(recoveredValue38)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue39));
               if ((recoveredValue40 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzgm recoveredValue41 = ((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2580__u2020_();
                  com.spire.presentation.packages.sprzgm recoveredValue42 = recoveredValue41;
                  com.spire.presentation.packages.sprgoh recoveredValue51 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue42)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue42)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue42)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue42)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue36)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                  com.spire.presentation.packages.sprgoh recoveredValue52 = recoveredValue51;
                  byte[] recoveredValue53 = ((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2584__u2020_();
                  byte[] recoveredValue54 = recoveredValue53;
                  com.spire.presentation.packages.sprddm recoveredValue55 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue56 = ((com.spire.presentation.packages.sprddm)(recoveredValue55)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue57 = com.spire.presentation.packages.sprcr.spr_u2030_;
                  boolean recoveredValue58 = ((com.spire.presentation.packages.sprlem)(recoveredValue56)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue57));
                  if ((recoveredValue58 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprrxh recoveredValue62 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue52), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue52), (byte[])(recoveredValue54)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue63 = recoveredValue62;
                     com.spire.presentation.packages.sprgxh recoveredValue64 = ((com.spire.presentation.packages.sprrxh)(recoveredValue62)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue65 = recoveredValue64;
                     byte[] recoveredValue66 = ((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue67 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue64), (byte[])(recoveredValue66));
                     java.security.spec.EllipticCurve recoveredValue68 = recoveredValue67;
                     com.spire.presentation.packages.sprxzl recoveredValue69 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue69 == null) {
                        java.security.spec.ECParameterSpec recoveredValue70 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue26)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue70;
                        com.spire.presentation.packages.sprnzk recoveredValue75 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue65), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue75;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue76 = ((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue77 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue76));
                        java.security.spec.ECPoint recoveredValue78 = recoveredValue77;
                        com.spire.presentation.packages.sprxzl recoveredValue79 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue80 = ((com.spire.presentation.packages.sprxzl)(recoveredValue79)).spr_u258C__u21AE_();
                        if ((recoveredValue80 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue85 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue68), (java.security.spec.ECPoint)(recoveredValue78), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue85;
                           com.spire.presentation.packages.sprnzk recoveredValue90 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue65), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue90;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue91 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue92 = ((com.spire.presentation.packages.sprxzl)(recoveredValue91)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue93 = ((com.spire.presentation.packages.sprlem)(recoveredValue92)).spr_u2539__u2018_();
                           java.lang.String recoveredValue94 = recoveredValue93;
                           com.spire.presentation.packages.sprxvh recoveredValue98 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue94), (java.security.spec.EllipticCurve)(recoveredValue68), (java.security.spec.ECPoint)(recoveredValue78), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue63)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue98;
                           com.spire.presentation.packages.sprnzk recoveredValue103 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue65), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue103;
                           return;
                        }
                     }
                  } else {
                     this.spr_u25A4__u2031_((byte[])(recoveredValue54));
                     com.spire.presentation.packages.sprrxh recoveredValue107 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue52), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue52), (byte[])(recoveredValue54)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue108 = recoveredValue107;
                     com.spire.presentation.packages.sprgxh recoveredValue109 = ((com.spire.presentation.packages.sprrxh)(recoveredValue107)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue110 = recoveredValue109;
                     byte[] recoveredValue111 = ((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue112 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue109), (byte[])(recoveredValue111));
                     java.security.spec.EllipticCurve recoveredValue113 = recoveredValue112;
                     com.spire.presentation.packages.sprxzl recoveredValue114 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue114 == null) {
                        java.security.spec.ECParameterSpec recoveredValue115 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue26)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue115;
                        com.spire.presentation.packages.sprnzk recoveredValue120 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue110), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue120;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue121 = ((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue122 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue121));
                        java.security.spec.ECPoint recoveredValue123 = recoveredValue122;
                        com.spire.presentation.packages.sprxzl recoveredValue124 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue125 = ((com.spire.presentation.packages.sprxzl)(recoveredValue124)).spr_u258C__u21AE_();
                        if ((recoveredValue125 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue130 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue113), (java.security.spec.ECPoint)(recoveredValue123), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue130;
                           com.spire.presentation.packages.sprnzk recoveredValue135 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue110), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue135;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue136 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue137 = ((com.spire.presentation.packages.sprxzl)(recoveredValue136)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue138 = ((com.spire.presentation.packages.sprlem)(recoveredValue137)).spr_u2539__u2018_();
                           java.lang.String recoveredValue139 = recoveredValue138;
                           com.spire.presentation.packages.sprxvh recoveredValue143 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue139), (java.security.spec.EllipticCurve)(recoveredValue113), (java.security.spec.ECPoint)(recoveredValue123), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue108)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue143;
                           com.spire.presentation.packages.sprnzk recoveredValue148 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue110), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue148;
                           return;
                        }
                     }
                  }
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue36));
                  com.spire.presentation.packages.sprzgm recoveredValue149 = ((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2580__u2020_();
                  com.spire.presentation.packages.sprzgm recoveredValue150 = recoveredValue149;
                  com.spire.presentation.packages.sprgoh recoveredValue159 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue150)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue150)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue150)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue150)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue36)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                  com.spire.presentation.packages.sprgoh recoveredValue160 = recoveredValue159;
                  byte[] recoveredValue161 = ((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2584__u2020_();
                  byte[] recoveredValue162 = recoveredValue161;
                  com.spire.presentation.packages.sprddm recoveredValue163 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue164 = ((com.spire.presentation.packages.sprddm)(recoveredValue163)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue165 = com.spire.presentation.packages.sprcr.spr_u2030_;
                  boolean recoveredValue166 = ((com.spire.presentation.packages.sprlem)(recoveredValue164)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue165));
                  if ((recoveredValue166 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprrxh recoveredValue170 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue160), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue160), (byte[])(recoveredValue162)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue171 = recoveredValue170;
                     com.spire.presentation.packages.sprgxh recoveredValue172 = ((com.spire.presentation.packages.sprrxh)(recoveredValue170)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue173 = recoveredValue172;
                     byte[] recoveredValue174 = ((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue175 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue172), (byte[])(recoveredValue174));
                     java.security.spec.EllipticCurve recoveredValue176 = recoveredValue175;
                     com.spire.presentation.packages.sprxzl recoveredValue177 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue177 == null) {
                        java.security.spec.ECParameterSpec recoveredValue178 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue26)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue178;
                        com.spire.presentation.packages.sprnzk recoveredValue183 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue173), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue183;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue184 = ((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue185 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue184));
                        java.security.spec.ECPoint recoveredValue186 = recoveredValue185;
                        com.spire.presentation.packages.sprxzl recoveredValue187 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue188 = ((com.spire.presentation.packages.sprxzl)(recoveredValue187)).spr_u258C__u21AE_();
                        if ((recoveredValue188 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue193 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue176), (java.security.spec.ECPoint)(recoveredValue186), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue193;
                           com.spire.presentation.packages.sprnzk recoveredValue198 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue173), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue198;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue199 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue200 = ((com.spire.presentation.packages.sprxzl)(recoveredValue199)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue201 = ((com.spire.presentation.packages.sprlem)(recoveredValue200)).spr_u2539__u2018_();
                           java.lang.String recoveredValue202 = recoveredValue201;
                           com.spire.presentation.packages.sprxvh recoveredValue206 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue202), (java.security.spec.EllipticCurve)(recoveredValue176), (java.security.spec.ECPoint)(recoveredValue186), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue171)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue206;
                           com.spire.presentation.packages.sprnzk recoveredValue211 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue173), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue211;
                           return;
                        }
                     }
                  } else {
                     this.spr_u25A4__u2031_((byte[])(recoveredValue162));
                     com.spire.presentation.packages.sprrxh recoveredValue215 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue160), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue160), (byte[])(recoveredValue162)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue34)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue216 = recoveredValue215;
                     com.spire.presentation.packages.sprgxh recoveredValue217 = ((com.spire.presentation.packages.sprrxh)(recoveredValue215)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue218 = recoveredValue217;
                     byte[] recoveredValue219 = ((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue220 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue217), (byte[])(recoveredValue219));
                     java.security.spec.EllipticCurve recoveredValue221 = recoveredValue220;
                     com.spire.presentation.packages.sprxzl recoveredValue222 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue222 == null) {
                        java.security.spec.ECParameterSpec recoveredValue223 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue26)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue223;
                        com.spire.presentation.packages.sprnzk recoveredValue228 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue218), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue228;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue229 = ((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue230 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue229));
                        java.security.spec.ECPoint recoveredValue231 = recoveredValue230;
                        com.spire.presentation.packages.sprxzl recoveredValue232 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue233 = ((com.spire.presentation.packages.sprxzl)(recoveredValue232)).spr_u258C__u21AE_();
                        if ((recoveredValue233 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue238 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue221), (java.security.spec.ECPoint)(recoveredValue231), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue238;
                           com.spire.presentation.packages.sprnzk recoveredValue243 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue218), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue243;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue244 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue245 = ((com.spire.presentation.packages.sprxzl)(recoveredValue244)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue246 = ((com.spire.presentation.packages.sprlem)(recoveredValue245)).spr_u2539__u2018_();
                           java.lang.String recoveredValue247 = recoveredValue246;
                           com.spire.presentation.packages.sprxvh recoveredValue251 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue247), (java.security.spec.EllipticCurve)(recoveredValue221), (java.security.spec.ECPoint)(recoveredValue231), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue216)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue251;
                           com.spire.presentation.packages.sprnzk recoveredValue256 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue218), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue256;
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprxzl recoveredValue257 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue258 = ((com.spire.presentation.packages.sprxzl)(recoveredValue257)).spr_u2544__u21C6_();
               com.spire.presentation.packages.sprlem recoveredValue259 = recoveredValue258;
               com.spire.presentation.packages.sprqxk recoveredValue260 = com.spire.presentation.packages.sprwim.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue258));
               com.spire.presentation.packages.sprqxk recoveredValue261 = recoveredValue260;
               com.spire.presentation.packages.spreph recoveredValue269 = new com.spire.presentation.packages.spreph((java.lang.String)((((com.spire.presentation.packages.sprlem)(recoveredValue259)).spr_u2539__u2018_())), (com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprqxk)(recoveredValue261)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue261)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue261)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue261)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprqxk)(recoveredValue261)).spr_u222E__u2031_())));
               com.spire.presentation.packages.spreph recoveredValue270 = recoveredValue269;
               com.spire.presentation.packages.sprgxh recoveredValue271 = ((com.spire.presentation.packages.sprrxh)(recoveredValue269)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue272 = recoveredValue271;
               byte[] recoveredValue273 = ((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue274 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue271), (byte[])(recoveredValue273));
               java.security.spec.EllipticCurve recoveredValue275 = recoveredValue274;
               com.spire.presentation.packages.sprxzl recoveredValue276 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               if (recoveredValue276 == null) {
                  java.security.spec.ECParameterSpec recoveredValue277 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue26)));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue277;
                  com.spire.presentation.packages.sprnzk recoveredValue282 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue272), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue282;
                  return;
               } else {
                  com.spire.presentation.packages.spreuh recoveredValue283 = ((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u2584__u2020_();
                  java.security.spec.ECPoint recoveredValue284 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue283));
                  java.security.spec.ECPoint recoveredValue285 = recoveredValue284;
                  com.spire.presentation.packages.sprxzl recoveredValue286 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                  boolean recoveredValue287 = ((com.spire.presentation.packages.sprxzl)(recoveredValue286)).spr_u258C__u21AE_();
                  if ((recoveredValue287 ? 1 : 0) == 0) {
                     java.security.spec.ECParameterSpec recoveredValue292 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue275), (java.security.spec.ECPoint)(recoveredValue285), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u2507__u2046_()))).intValue())));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue292;
                     com.spire.presentation.packages.sprnzk recoveredValue297 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue272), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue297;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxzl recoveredValue298 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue299 = ((com.spire.presentation.packages.sprxzl)(recoveredValue298)).spr_u2544__u21C6_();
                     java.lang.String recoveredValue300 = ((com.spire.presentation.packages.sprlem)(recoveredValue299)).spr_u2539__u2018_();
                     java.lang.String recoveredValue301 = recoveredValue300;
                     com.spire.presentation.packages.sprxvh recoveredValue305 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue301), (java.security.spec.EllipticCurve)(recoveredValue275), (java.security.spec.ECPoint)(recoveredValue285), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue270)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue305;
                     com.spire.presentation.packages.sprnzk recoveredValue310 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue272), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue310;
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprhfm recoveredValue311 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue24));
            com.spire.presentation.packages.sprhfm recoveredValue312 = recoveredValue311;
            com.spire.presentation.packages.sprrxh recoveredValue319 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprhfm)(recoveredValue312)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue312)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue312)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue312)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprhfm)(recoveredValue312)).spr_u222E__u2031_())));
            com.spire.presentation.packages.sprrxh recoveredValue320 = recoveredValue319;
            com.spire.presentation.packages.sprgxh recoveredValue321 = ((com.spire.presentation.packages.sprrxh)(recoveredValue319)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue322 = recoveredValue321;
            byte[] recoveredValue323 = ((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue324 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue321), (byte[])(recoveredValue323));
            java.security.spec.EllipticCurve recoveredValue325 = recoveredValue324;
            com.spire.presentation.packages.sprxzl recoveredValue326 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
            if (recoveredValue326 == null) {
               java.security.spec.ECParameterSpec recoveredValue327 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue312));
               ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue327;
               com.spire.presentation.packages.sprnzk recoveredValue332 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue322), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
               ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue332;
               return;
            } else {
               com.spire.presentation.packages.spreuh recoveredValue333 = ((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u2584__u2020_();
               java.security.spec.ECPoint recoveredValue334 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue333));
               java.security.spec.ECPoint recoveredValue335 = recoveredValue334;
               com.spire.presentation.packages.sprxzl recoveredValue336 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               boolean recoveredValue337 = ((com.spire.presentation.packages.sprxzl)(recoveredValue336)).spr_u258C__u21AE_();
               if ((recoveredValue337 ? 1 : 0) == 0) {
                  java.security.spec.ECParameterSpec recoveredValue342 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue325), (java.security.spec.ECPoint)(recoveredValue335), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue342;
                  com.spire.presentation.packages.sprnzk recoveredValue347 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue322), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue347;
                  return;
               } else {
                  com.spire.presentation.packages.sprxzl recoveredValue348 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlem recoveredValue349 = ((com.spire.presentation.packages.sprxzl)(recoveredValue348)).spr_u2544__u21C6_();
                  java.lang.String recoveredValue350 = ((com.spire.presentation.packages.sprlem)(recoveredValue349)).spr_u2539__u2018_();
                  java.lang.String recoveredValue351 = recoveredValue350;
                  com.spire.presentation.packages.sprxvh recoveredValue355 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue351), (java.security.spec.EllipticCurve)(recoveredValue325), (java.security.spec.ECPoint)(recoveredValue335), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue320)).spr_u2507__u2046_())));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue355;
                  com.spire.presentation.packages.sprnzk recoveredValue360 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue322), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue360;
                  return;
               }
            }
         }
      } else {
         this.spr_u25A4__u2031_((byte[])(recoveredValue16));
         com.spire.presentation.packages.sprddm recoveredValue361 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
         com.spire.presentation.packages.sprco recoveredValue362 = ((com.spire.presentation.packages.sprddm)(recoveredValue361)).spr_u25D1_();
         com.spire.presentation.packages.sprszm recoveredValue363 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue362));
         com.spire.presentation.packages.sprszm recoveredValue364 = recoveredValue363;
         java.lang.Object recoveredValue365 = null;
         java.lang.Object recoveredValue366 = null;
         com.spire.presentation.packages.sprco recoveredValue367 = ((com.spire.presentation.packages.sprszm)(recoveredValue364)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue368 = ((java.lang.Object)(recoveredValue367) instanceof com.spire.presentation.packages.sprktm);
         if ((recoveredValue368 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprxzl recoveredValue369 = com.spire.presentation.packages.sprxzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue364));
            ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_ = recoveredValue369;
            com.spire.presentation.packages.sprxzl recoveredValue370 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
            boolean recoveredValue371 = ((com.spire.presentation.packages.sprxzl)(recoveredValue370)).spr_u258C__u21AE_();
            if ((recoveredValue371 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxzl recoveredValue372 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               com.spire.presentation.packages.spryfm recoveredValue373 = ((com.spire.presentation.packages.sprxzl)(recoveredValue372)).spr_u2447__u21C6_();
               com.spire.presentation.packages.spryfm recoveredValue374 = recoveredValue373;
               byte[] recoveredValue375 = ((com.spire.presentation.packages.spryfm)(recoveredValue373)).spr_u2512__u00AC_();
               byte[] recoveredValue376 = recoveredValue375;
               com.spire.presentation.packages.sprddm recoveredValue377 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue378 = ((com.spire.presentation.packages.sprddm)(recoveredValue377)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue379 = com.spire.presentation.packages.sprcr.spr_u2030_;
               boolean recoveredValue380 = ((com.spire.presentation.packages.sprlem)(recoveredValue378)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue379));
               if ((recoveredValue380 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzgm recoveredValue381 = ((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2580__u2020_();
                  com.spire.presentation.packages.sprzgm recoveredValue382 = recoveredValue381;
                  com.spire.presentation.packages.sprgoh recoveredValue391 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue382)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue382)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue382)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue382)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue376)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                  com.spire.presentation.packages.sprgoh recoveredValue392 = recoveredValue391;
                  byte[] recoveredValue393 = ((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2584__u2020_();
                  byte[] recoveredValue394 = recoveredValue393;
                  com.spire.presentation.packages.sprddm recoveredValue395 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue396 = ((com.spire.presentation.packages.sprddm)(recoveredValue395)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue397 = com.spire.presentation.packages.sprcr.spr_u2030_;
                  boolean recoveredValue398 = ((com.spire.presentation.packages.sprlem)(recoveredValue396)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue397));
                  if ((recoveredValue398 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprrxh recoveredValue402 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue392), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue392), (byte[])(recoveredValue394)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue403 = recoveredValue402;
                     com.spire.presentation.packages.sprgxh recoveredValue404 = ((com.spire.presentation.packages.sprrxh)(recoveredValue402)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue405 = recoveredValue404;
                     byte[] recoveredValue406 = ((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue407 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue404), (byte[])(recoveredValue406));
                     java.security.spec.EllipticCurve recoveredValue408 = recoveredValue407;
                     com.spire.presentation.packages.sprxzl recoveredValue409 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue409 == null) {
                        java.security.spec.ECParameterSpec recoveredValue410 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue366)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue410;
                        com.spire.presentation.packages.sprnzk recoveredValue415 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue405), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue415;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue416 = ((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue417 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue416));
                        java.security.spec.ECPoint recoveredValue418 = recoveredValue417;
                        com.spire.presentation.packages.sprxzl recoveredValue419 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue420 = ((com.spire.presentation.packages.sprxzl)(recoveredValue419)).spr_u258C__u21AE_();
                        if ((recoveredValue420 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue425 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue408), (java.security.spec.ECPoint)(recoveredValue418), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue425;
                           com.spire.presentation.packages.sprnzk recoveredValue430 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue405), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue430;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue431 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue432 = ((com.spire.presentation.packages.sprxzl)(recoveredValue431)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue433 = ((com.spire.presentation.packages.sprlem)(recoveredValue432)).spr_u2539__u2018_();
                           java.lang.String recoveredValue434 = recoveredValue433;
                           com.spire.presentation.packages.sprxvh recoveredValue438 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue434), (java.security.spec.EllipticCurve)(recoveredValue408), (java.security.spec.ECPoint)(recoveredValue418), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue403)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue438;
                           com.spire.presentation.packages.sprnzk recoveredValue443 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue405), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue443;
                           return;
                        }
                     }
                  } else {
                     this.spr_u25A4__u2031_((byte[])(recoveredValue394));
                     com.spire.presentation.packages.sprrxh recoveredValue447 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue392), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue392), (byte[])(recoveredValue394)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue448 = recoveredValue447;
                     com.spire.presentation.packages.sprgxh recoveredValue449 = ((com.spire.presentation.packages.sprrxh)(recoveredValue447)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue450 = recoveredValue449;
                     byte[] recoveredValue451 = ((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue452 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue449), (byte[])(recoveredValue451));
                     java.security.spec.EllipticCurve recoveredValue453 = recoveredValue452;
                     com.spire.presentation.packages.sprxzl recoveredValue454 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue454 == null) {
                        java.security.spec.ECParameterSpec recoveredValue455 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue366)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue455;
                        com.spire.presentation.packages.sprnzk recoveredValue460 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue450), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue460;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue461 = ((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue462 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue461));
                        java.security.spec.ECPoint recoveredValue463 = recoveredValue462;
                        com.spire.presentation.packages.sprxzl recoveredValue464 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue465 = ((com.spire.presentation.packages.sprxzl)(recoveredValue464)).spr_u258C__u21AE_();
                        if ((recoveredValue465 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue470 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue453), (java.security.spec.ECPoint)(recoveredValue463), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue470;
                           com.spire.presentation.packages.sprnzk recoveredValue475 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue450), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue475;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue476 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue477 = ((com.spire.presentation.packages.sprxzl)(recoveredValue476)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue478 = ((com.spire.presentation.packages.sprlem)(recoveredValue477)).spr_u2539__u2018_();
                           java.lang.String recoveredValue479 = recoveredValue478;
                           com.spire.presentation.packages.sprxvh recoveredValue483 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue479), (java.security.spec.EllipticCurve)(recoveredValue453), (java.security.spec.ECPoint)(recoveredValue463), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue448)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue483;
                           com.spire.presentation.packages.sprnzk recoveredValue488 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue450), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue488;
                           return;
                        }
                     }
                  }
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue376));
                  com.spire.presentation.packages.sprzgm recoveredValue489 = ((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2580__u2020_();
                  com.spire.presentation.packages.sprzgm recoveredValue490 = recoveredValue489;
                  com.spire.presentation.packages.sprgoh recoveredValue499 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprzgm)(recoveredValue490)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue490)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue490)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprzgm)(recoveredValue490)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue376)))), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
                  com.spire.presentation.packages.sprgoh recoveredValue500 = recoveredValue499;
                  byte[] recoveredValue501 = ((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2584__u2020_();
                  byte[] recoveredValue502 = recoveredValue501;
                  com.spire.presentation.packages.sprddm recoveredValue503 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue504 = ((com.spire.presentation.packages.sprddm)(recoveredValue503)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue505 = com.spire.presentation.packages.sprcr.spr_u2030_;
                  boolean recoveredValue506 = ((com.spire.presentation.packages.sprlem)(recoveredValue504)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue505));
                  if ((recoveredValue506 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprrxh recoveredValue510 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue500), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue500), (byte[])(recoveredValue502)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue511 = recoveredValue510;
                     com.spire.presentation.packages.sprgxh recoveredValue512 = ((com.spire.presentation.packages.sprrxh)(recoveredValue510)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue513 = recoveredValue512;
                     byte[] recoveredValue514 = ((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue515 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue512), (byte[])(recoveredValue514));
                     java.security.spec.EllipticCurve recoveredValue516 = recoveredValue515;
                     com.spire.presentation.packages.sprxzl recoveredValue517 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue517 == null) {
                        java.security.spec.ECParameterSpec recoveredValue518 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue366)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue518;
                        com.spire.presentation.packages.sprnzk recoveredValue523 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue513), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue523;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue524 = ((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue525 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue524));
                        java.security.spec.ECPoint recoveredValue526 = recoveredValue525;
                        com.spire.presentation.packages.sprxzl recoveredValue527 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue528 = ((com.spire.presentation.packages.sprxzl)(recoveredValue527)).spr_u258C__u21AE_();
                        if ((recoveredValue528 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue533 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue516), (java.security.spec.ECPoint)(recoveredValue526), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue533;
                           com.spire.presentation.packages.sprnzk recoveredValue538 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue513), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue538;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue539 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue540 = ((com.spire.presentation.packages.sprxzl)(recoveredValue539)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue541 = ((com.spire.presentation.packages.sprlem)(recoveredValue540)).spr_u2539__u2018_();
                           java.lang.String recoveredValue542 = recoveredValue541;
                           com.spire.presentation.packages.sprxvh recoveredValue546 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue542), (java.security.spec.EllipticCurve)(recoveredValue516), (java.security.spec.ECPoint)(recoveredValue526), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue511)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue546;
                           com.spire.presentation.packages.sprnzk recoveredValue551 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue513), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue551;
                           return;
                        }
                     }
                  } else {
                     this.spr_u25A4__u2031_((byte[])(recoveredValue502));
                     com.spire.presentation.packages.sprrxh recoveredValue555 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)(recoveredValue500), (com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue500), (byte[])(recoveredValue502)))), (java.math.BigInteger)((((com.spire.presentation.packages.spryfm)(recoveredValue374)).spr_u2444__u00AC_())));
                     com.spire.presentation.packages.sprrxh recoveredValue556 = recoveredValue555;
                     com.spire.presentation.packages.sprgxh recoveredValue557 = ((com.spire.presentation.packages.sprrxh)(recoveredValue555)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprgxh recoveredValue558 = recoveredValue557;
                     byte[] recoveredValue559 = ((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue560 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue557), (byte[])(recoveredValue559));
                     java.security.spec.EllipticCurve recoveredValue561 = recoveredValue560;
                     com.spire.presentation.packages.sprxzl recoveredValue562 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     if (recoveredValue562 == null) {
                        java.security.spec.ECParameterSpec recoveredValue563 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue366)));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue563;
                        com.spire.presentation.packages.sprnzk recoveredValue568 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue558), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                        ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue568;
                        return;
                     } else {
                        com.spire.presentation.packages.spreuh recoveredValue569 = ((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u2584__u2020_();
                        java.security.spec.ECPoint recoveredValue570 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue569));
                        java.security.spec.ECPoint recoveredValue571 = recoveredValue570;
                        com.spire.presentation.packages.sprxzl recoveredValue572 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                        boolean recoveredValue573 = ((com.spire.presentation.packages.sprxzl)(recoveredValue572)).spr_u258C__u21AE_();
                        if ((recoveredValue573 ? 1 : 0) == 0) {
                           java.security.spec.ECParameterSpec recoveredValue578 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue561), (java.security.spec.ECPoint)(recoveredValue571), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u2507__u2046_()))).intValue())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue578;
                           com.spire.presentation.packages.sprnzk recoveredValue583 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue558), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue583;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxzl recoveredValue584 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprlem recoveredValue585 = ((com.spire.presentation.packages.sprxzl)(recoveredValue584)).spr_u2544__u21C6_();
                           java.lang.String recoveredValue586 = ((com.spire.presentation.packages.sprlem)(recoveredValue585)).spr_u2539__u2018_();
                           java.lang.String recoveredValue587 = recoveredValue586;
                           com.spire.presentation.packages.sprxvh recoveredValue591 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue587), (java.security.spec.EllipticCurve)(recoveredValue561), (java.security.spec.ECPoint)(recoveredValue571), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue556)).spr_u2507__u2046_())));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue591;
                           com.spire.presentation.packages.sprnzk recoveredValue596 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue558), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                           ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue596;
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprxzl recoveredValue597 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlem recoveredValue598 = ((com.spire.presentation.packages.sprxzl)(recoveredValue597)).spr_u2544__u21C6_();
               com.spire.presentation.packages.sprlem recoveredValue599 = recoveredValue598;
               com.spire.presentation.packages.sprqxk recoveredValue600 = com.spire.presentation.packages.sprwim.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue598));
               com.spire.presentation.packages.sprqxk recoveredValue601 = recoveredValue600;
               com.spire.presentation.packages.spreph recoveredValue609 = new com.spire.presentation.packages.spreph((java.lang.String)((((com.spire.presentation.packages.sprlem)(recoveredValue599)).spr_u2539__u2018_())), (com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprqxk)(recoveredValue601)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprqxk)(recoveredValue601)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue601)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqxk)(recoveredValue601)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprqxk)(recoveredValue601)).spr_u222E__u2031_())));
               com.spire.presentation.packages.spreph recoveredValue610 = recoveredValue609;
               com.spire.presentation.packages.sprgxh recoveredValue611 = ((com.spire.presentation.packages.sprrxh)(recoveredValue609)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue612 = recoveredValue611;
               byte[] recoveredValue613 = ((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue614 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue611), (byte[])(recoveredValue613));
               java.security.spec.EllipticCurve recoveredValue615 = recoveredValue614;
               com.spire.presentation.packages.sprxzl recoveredValue616 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               if (recoveredValue616 == null) {
                  java.security.spec.ECParameterSpec recoveredValue617 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)((com.spire.presentation.packages.sprhfm)(recoveredValue366)));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue617;
                  com.spire.presentation.packages.sprnzk recoveredValue622 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue612), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue622;
                  return;
               } else {
                  com.spire.presentation.packages.spreuh recoveredValue623 = ((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u2584__u2020_();
                  java.security.spec.ECPoint recoveredValue624 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue623));
                  java.security.spec.ECPoint recoveredValue625 = recoveredValue624;
                  com.spire.presentation.packages.sprxzl recoveredValue626 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                  boolean recoveredValue627 = ((com.spire.presentation.packages.sprxzl)(recoveredValue626)).spr_u258C__u21AE_();
                  if ((recoveredValue627 ? 1 : 0) == 0) {
                     java.security.spec.ECParameterSpec recoveredValue632 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue615), (java.security.spec.ECPoint)(recoveredValue625), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u2507__u2046_()))).intValue())));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue632;
                     com.spire.presentation.packages.sprnzk recoveredValue637 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue612), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue637;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxzl recoveredValue638 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprlem recoveredValue639 = ((com.spire.presentation.packages.sprxzl)(recoveredValue638)).spr_u2544__u21C6_();
                     java.lang.String recoveredValue640 = ((com.spire.presentation.packages.sprlem)(recoveredValue639)).spr_u2539__u2018_();
                     java.lang.String recoveredValue641 = recoveredValue640;
                     com.spire.presentation.packages.sprxvh recoveredValue645 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue641), (java.security.spec.EllipticCurve)(recoveredValue615), (java.security.spec.ECPoint)(recoveredValue625), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue610)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue645;
                     com.spire.presentation.packages.sprnzk recoveredValue650 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue612), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                     ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue650;
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprhfm recoveredValue651 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue364));
            com.spire.presentation.packages.sprhfm recoveredValue652 = recoveredValue651;
            com.spire.presentation.packages.sprrxh recoveredValue659 = new com.spire.presentation.packages.sprrxh((com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprhfm)(recoveredValue652)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue652)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue652)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue652)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprhfm)(recoveredValue652)).spr_u222E__u2031_())));
            com.spire.presentation.packages.sprrxh recoveredValue660 = recoveredValue659;
            com.spire.presentation.packages.sprgxh recoveredValue661 = ((com.spire.presentation.packages.sprrxh)(recoveredValue659)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue662 = recoveredValue661;
            byte[] recoveredValue663 = ((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue664 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue661), (byte[])(recoveredValue663));
            java.security.spec.EllipticCurve recoveredValue665 = recoveredValue664;
            com.spire.presentation.packages.sprxzl recoveredValue666 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
            if (recoveredValue666 == null) {
               java.security.spec.ECParameterSpec recoveredValue667 = com.spire.presentation.packages.sprnlj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue652));
               ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue667;
               com.spire.presentation.packages.sprnzk recoveredValue672 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue662), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
               ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue672;
               return;
            } else {
               com.spire.presentation.packages.spreuh recoveredValue673 = ((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u2584__u2020_();
               java.security.spec.ECPoint recoveredValue674 = com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue673));
               java.security.spec.ECPoint recoveredValue675 = recoveredValue674;
               com.spire.presentation.packages.sprxzl recoveredValue676 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
               boolean recoveredValue677 = ((com.spire.presentation.packages.sprxzl)(recoveredValue676)).spr_u258C__u21AE_();
               if ((recoveredValue677 ? 1 : 0) == 0) {
                  java.security.spec.ECParameterSpec recoveredValue682 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue665), (java.security.spec.ECPoint)(recoveredValue675), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue682;
                  com.spire.presentation.packages.sprnzk recoveredValue687 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue662), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue687;
                  return;
               } else {
                  com.spire.presentation.packages.sprxzl recoveredValue688 = ((com.spire.presentation.packages.sprctj)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlem recoveredValue689 = ((com.spire.presentation.packages.sprxzl)(recoveredValue688)).spr_u2544__u21C6_();
                  java.lang.String recoveredValue690 = ((com.spire.presentation.packages.sprlem)(recoveredValue689)).spr_u2539__u2018_();
                  java.lang.String recoveredValue691 = recoveredValue690;
                  com.spire.presentation.packages.sprxvh recoveredValue695 = new com.spire.presentation.packages.sprxvh((java.lang.String)(recoveredValue691), (java.security.spec.EllipticCurve)(recoveredValue665), (java.security.spec.ECPoint)(recoveredValue675), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprrxh)(recoveredValue660)).spr_u2507__u2046_())));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u203C_ = recoveredValue695;
                  com.spire.presentation.packages.sprnzk recoveredValue700 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((com.spire.presentation.packages.spruhm.spr_u2586__u2501_((com.spire.presentation.packages.sprgxh)(recoveredValue662), (byte[])(recoveredValue16)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprnlj.spr_u25A5__u233C_((com.spire.presentation.packages.sprqw)(null), (java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprctj)(this)).spr_u203C_))))));
                  ((com.spire.presentation.packages.sprctj)(this)).spr_u2031_ = recoveredValue700;
                  return;
               }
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
}
