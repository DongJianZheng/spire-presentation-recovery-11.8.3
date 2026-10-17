package com.spire.presentation.packages;


import com.spire.presentation.packages.spralm;
import com.spire.presentation.packages.sprbuk;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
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
import com.spire.presentation.packages.spronq;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpaz;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprqpj;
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

public class sprxlj implements ECPublicKey, sprxz, sprjq {
   public static final long spr_u2018_ = 7026240464295649314L;
   private transient sprnzk spr_u2020_;
   private transient sprco spr_u2026_;
   private String spr_u203C_ = "ECGOST3410";
   private boolean spr_u201D_;
   private transient ECParameterSpec spr_u2031_;

   public sprco spr_u258F__u2022_/* $VF was: spr▏• */() {
      if (this.spr_u2026_ == null && this.spr_u2031_ instanceof sprxvh) {
         this.spr_u2026_ = new sprxum(spralm.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprxvh)this.spr_u2031_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprqo.spr_u232C_);
      }

      return this.spr_u2026_;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_);
   }

   @Override
   public ECPoint getW() {
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
   }

   public sprxlj(String s, sprnzk sprnzk) {
      this.spr_u203C_ = s;
      this.spr_u2020_ = sprnzk;
      this.spr_u2031_ = null;
   }

   public sprxlj(ECPublicKeySpec ecpublickeyspec) {
      this.spr_u2031_ = ecpublickeyspec.getParams();
      this.spr_u2020_ = new sprnzk(
         sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u2031_, ecpublickeyspec.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(null, ecpublickeyspec.getParams())
      );
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprxlj)) {
         return false;
      }

      sprxlj sprxlj = (sprxlj)object;
      return this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sprxlj.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprxlj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprxlj(sprxlj sprxlj) {
      this.spr_u2020_ = sprxlj.spr_u2020_;
      this.spr_u2031_ = sprxlj.spr_u2031_;
      this.spr_u201D_ = sprxlj.spr_u201D_;
      this.spr_u2026_ = sprxlj.spr_u2026_;
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2510__u233E_/* $VF was: spr┐⌾ */(this.spr_u203C_, this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprxlj(String s, sprnzk sprnzk, ECParameterSpec ecparameterspec) {
      sprqxk sprqxk;
      if ((sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */()) instanceof sprbuk) {
         sprbuk sprbuk = (sprbuk)sprqxk;
         this.spr_u2026_ = new sprxum(sprbuk.spr_u25D1__u222B_/* $VF was: spr◑∫ */(), sprbuk.spr_u2444__u222B_/* $VF was: spr⑄∫ */(), sprbuk.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */());
      }

      this.spr_u203C_ = s;
      this.spr_u2020_ = sprnzk;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         this.spr_u2031_ = ecparameterspec;
      }
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u203C_;
   }

   public sprnzk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2020_;
   }

   public sprxlj(ECPublicKey ecpublickey) {
      this.spr_u203C_ = ecpublickey.getAlgorithm();
      this.spr_u2031_ = ecpublickey.getParams();
      this.spr_u2020_ = new sprnzk(sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u2031_, ecpublickey.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(null, ecpublickey.getParams()));
   }

   @Override
   public spreuh spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_ == null ? this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
   }

   @Override
   public byte[] getEncoded() {
      sprco sprco;
      sprxlj sprxlj;
      label26: {
         if ((sprco = this.spr_u258F__u2022_/* $VF was: spr▏• */()) == null) {
            if (this.spr_u2031_ instanceof sprxvh) {
               sprco = new sprxum(spralm.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprxvh)this.spr_u2031_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprqo.spr_u232C_);
               sprxlj = this;
               break label26;
            }

            sprgxh sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u2031_.getCurve());
            sprhfm sprhfm = new sprhfm(
               sprgxh,
               new sprfim(sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, this.spr_u2031_.getGenerator()), this.spr_u201D_),
               this.spr_u2031_.getOrder(),
               BigInteger.valueOf(this.spr_u2031_.getCofactor()),
               this.spr_u2031_.getCurve().getSeed()
            );
            sprco = new sprcgm(sprhfm);
         }

         sprxlj = this;
      }

      BigInteger biginteger = sprxlj.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      BigInteger biginteger1 = this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte1, 0, biginteger);
      this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte, 32, biginteger1);

      sprvhm sprvhm;
      try {
         sprvhm = new sprvhm(new sprddm(sprqo.spr_u00AE_, sprco), new sprfvg(abyte));
      } catch (IOException ioexception) {
         return null;
      }

      return sprjij.spr_u2504__u222F_/* $VF was: spr┄∯ */(sprvhm);
   }

   public sprxlj(sprnsh sprnsh, sprqw sprqw) {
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

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2031_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprxlj(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u201D_ = !spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("N{XzVeIpHf^q").equalsIgnoreCase(s);
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("m5\u0000+\f");
   }

   public sprxlj(String s, sprnzk sprnzk, sprrxh sprrxh) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u203C_ = s;
      this.spr_u2020_ = sprnzk;
      if (sprrxh == null) {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve1, sprqxk);
      } else {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2031_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprrxh);
      }
   }

   private /* synthetic */ ECParameterSpec spr_u2018__u233E_(EllipticCurve arg0, sprqxk arg1) {
        return new ECParameterSpec(arg0, sprnlj.spr_u252E__u233E_((spreuh)arg1.spr_u2584__u2020_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private /* synthetic */ void spr_u253F__u2030_(byte[] arg0, int arg1, BigInteger arg2) {
        int n;
        byte[] byArray = arg2.toByteArray();
        if (byArray.length < 32) {
            byte[] byArray2 = new byte[32];
            System.arraycopy(byArray, 0, byArray2, byArray2.length - byArray.length, byArray.length);
            byArray = byArray2;
        }
        int n2 = n = 0;
        while (n2 != 32) {
            int n3 = arg1 + n;
            byte by = byArray[byArray.length - 1 - n];
            arg0[n3] = by;
            n2 = ++n;
        }
    }

   private void spr_u2546__u233C_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprgbf recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      com.spire.presentation.packages.sprgbf recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "ECGOST3410";
      ((com.spire.presentation.packages.sprxlj)(this)).spr_u203C_ = recoveredValue2;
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
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(("A3V.VaV$G.R$V(J&\u00041Q#H(GaO$]"))))));
         throw recoveredValue13;
      }
      }
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sproug)(recoveredValue14)).spr_u222D__u21C6_();
      byte[] recoveredValue16 = recoveredValue15;
      byte[] recoveredValue17 = new byte[65];
      byte[] recoveredValue18 = recoveredValue17;
      recoveredValue18[0] = (byte)(4);
      int recoveredValue19 = 1;
      int recoveredValue20 = (int)(recoveredValue19);
      int recoveredValue21 = (int)(1);
      looprecoveredValue22: while (true) {
         if (recoveredValue21 > 32) {
            com.spire.presentation.packages.sprddm recoveredValue23 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
            com.spire.presentation.packages.sprco recoveredValue24 = ((com.spire.presentation.packages.sprddm)(recoveredValue23)).spr_u25D1_();
            boolean recoveredValue25 = ((java.lang.Object)(recoveredValue24) instanceof com.spire.presentation.packages.sprlem);
            if ((recoveredValue25 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprddm recoveredValue26 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprco recoveredValue27 = ((com.spire.presentation.packages.sprddm)(recoveredValue26)).spr_u25D1_();
               com.spire.presentation.packages.sprxum recoveredValue28 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprxum recoveredValue29 = recoveredValue28;
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2026_ = recoveredValue29;
               com.spire.presentation.packages.sprlem recoveredValue30 = ((com.spire.presentation.packages.sprxum)(recoveredValue29)).spr_u25D1__u222B_();
               com.spire.presentation.packages.sprlem recoveredValue31 = recoveredValue30;
               java.lang.String recoveredValue32 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue30));
               com.spire.presentation.packages.spreph recoveredValue33 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue32));
               com.spire.presentation.packages.spreph recoveredValue34 = recoveredValue33;
               com.spire.presentation.packages.sprgxh recoveredValue35 = ((com.spire.presentation.packages.spreph)(recoveredValue33)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue36 = recoveredValue35;
               byte[] recoveredValue37 = ((com.spire.presentation.packages.spreph)(recoveredValue34)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue38 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue35), (byte[])(recoveredValue37));
               java.security.spec.EllipticCurve recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprnzk recoveredValue43 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprgxh)(recoveredValue36)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue18)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u215B__u233C_((com.spire.presentation.packages.sprqw)(null), (com.spire.presentation.packages.sprrxh)(recoveredValue34)))));
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2020_ = recoveredValue43;
               com.spire.presentation.packages.sprxvh recoveredValue50 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue31)))), (java.security.spec.EllipticCurve)(recoveredValue39), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue34)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue34)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue34)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2031_ = recoveredValue50;
               return;
            } else {
               com.spire.presentation.packages.sprddm recoveredValue51 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprco recoveredValue52 = ((com.spire.presentation.packages.sprddm)(recoveredValue51)).spr_u25D1_();
               com.spire.presentation.packages.sprlem recoveredValue53 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue52));
               com.spire.presentation.packages.sprlem recoveredValue54 = recoveredValue53;
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2026_ = recoveredValue54;
               java.lang.String recoveredValue55 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue54));
               com.spire.presentation.packages.spreph recoveredValue56 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue55));
               com.spire.presentation.packages.spreph recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.sprgxh recoveredValue58 = ((com.spire.presentation.packages.spreph)(recoveredValue56)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue59 = recoveredValue58;
               byte[] recoveredValue60 = ((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue61 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue58), (byte[])(recoveredValue60));
               java.security.spec.EllipticCurve recoveredValue62 = recoveredValue61;
               com.spire.presentation.packages.sprnzk recoveredValue66 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprgxh)(recoveredValue59)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue18)))), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u215B__u233C_((com.spire.presentation.packages.sprqw)(null), (com.spire.presentation.packages.sprrxh)(recoveredValue57)))));
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2020_ = recoveredValue66;
               com.spire.presentation.packages.sprxvh recoveredValue73 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue54)))), (java.security.spec.EllipticCurve)(recoveredValue62), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue57)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprxlj)(this)).spr_u2031_ = recoveredValue73;
               return;
            }
         } else {
            int recoveredValue74 = (32 - recoveredValue20);
            byte recoveredValue75 = recoveredValue16[recoveredValue74];
            recoveredValue18[recoveredValue20] = recoveredValue75;
            int recoveredValue76 = (recoveredValue20 + 32);
            int recoveredValue77 = (64 - recoveredValue20);
            byte recoveredValue78 = recoveredValue16[recoveredValue77];
            int recoveredValue79 = recoveredValue20 + (1);
            recoveredValue18[recoveredValue76] = recoveredValue78;
            int recoveredValue80 = (int)(recoveredValue79);
            int recoveredValue81 = (int)(recoveredValue79);
            recoveredValue20 = recoveredValue80;
            recoveredValue21 = recoveredValue81;
            continue looprecoveredValue22;
         }
      }
   }
}
