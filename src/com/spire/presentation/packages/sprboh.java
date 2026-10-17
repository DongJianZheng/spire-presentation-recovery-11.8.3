package com.spire.presentation.packages;


import com.spire.presentation.packages.spralm;
import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreph;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprjij;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprnsh;
import com.spire.presentation.packages.sprnvc;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqgo;
import com.spire.presentation.packages.sprqjm;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprqpj;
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

public class sprboh implements ECPublicKey, sprxz, sprjq {
   private spreuh spr_u2020_;
   private boolean spr_u2026_;
   private sprxum spr_u203C_;
   private ECParameterSpec spr_u201D_;
   private String spr_u2031_ = "EC";

   @Override
   public int hashCode() {
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u201D_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u201D_) : sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprboh)) {
         return false;
      }

      sprboh sprboh = (sprboh)object;
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sprboh.spr_u2020__u2030_/* $VF was: spr†‰ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprboh.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprboh(String s, sprnzk sprnzk) {
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprnzk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u201D_ = null;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u201D_);
   }

   @Override
   public String getFormat() {
      return sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(":6W([");
   }

   public sprboh(String s, sprnzk sprnzk, ECParameterSpec ecparameterspec) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprnzk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u201D_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         this.spr_u201D_ = ecparameterspec;
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ba~r+@2K=\u0002\u0015G'")).append(s);
      stringbuffer.append(sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("B8B8B8B8B8B8:\"B"))
         .append(this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      stringbuffer.append(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0002~\u0002~\u0002~\u0002~\u0002~\u0002\u0007\u0018~"))
         .append(this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   public sprboh(String s, sprnsh sprnsh) {
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u201D_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         if (this.spr_u2020_.spr_u00AC__u203C_/* $VF was: spr¬‼ */() == null) {
            this.spr_u2020_ = sprsci.spr_u203B_
               .spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()
               .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               );
         }

         this.spr_u201D_ = null;
      }
   }

   public sprboh(String s, sprboh sprboh) {
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprboh.spr_u2020_;
      this.spr_u201D_ = sprboh.spr_u201D_;
      this.spr_u2026_ = sprboh.spr_u2026_;
      this.spr_u203C_ = sprboh.spr_u203C_;
   }

   public sprboh(String s, sprnzk sprnzk, sprrxh sprrxh) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprnzk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprrxh == null) {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u201D_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve1, sprqxk);
      } else {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u201D_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprrxh);
      }
   }

   public sprboh(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   @Override
   public byte[] getEncoded() {
      sprvhm sprvhm;
      if (this.spr_u2031_.equals("ECGOST3410")) {
         sprqqe sprqqe;
         sprboh sprbohx;
         if (this.spr_u203C_ != null) {
            sprbohx = this;
            sprqqe = this.spr_u203C_;
         } else if (this.spr_u201D_ instanceof sprxvh) {
            sprqqe = new sprxum(spralm.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprxvh)this.spr_u201D_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprqo.spr_u232C_);
            sprbohx = this;
         } else {
            sprbohx = this;
            sprgxh sprgxhx = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u201D_.getCurve());
            sprhfm sprhfmx = new sprhfm(
               sprgxhx,
               new sprfim(sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxhx, this.spr_u201D_.getGenerator()), this.spr_u2026_),
               this.spr_u201D_.getOrder(),
               BigInteger.valueOf(this.spr_u201D_.getCofactor()),
               this.spr_u201D_.getCurve().getSeed()
            );
            sprqqe = new sprcgm(sprhfmx);
         }

         BigInteger biginteger = sprbohx.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
         BigInteger biginteger1 = this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
         byte[] abyte2 = new byte[64];
         boolean flag = true;
         byte[] abyte = abyte2;
         this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte2, 0, biginteger);
         this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte, 32, biginteger1);

         try {
            sprvhm = new sprvhm(new sprddm(sprqo.spr_u00AE_, sprqqe), new sprfvg(abyte));
         } catch (IOException ioexception) {
            return null;
         }
      } else {
         sprcgm sprcgm;
         sprboh sprboh;
         if (this.spr_u201D_ instanceof sprxvh) {
            sprlem sprlem;
            if ((sprlem = sprqpj.spr_u2522__u2022_/* $VF was: spr┢• */(((sprxvh)this.spr_u201D_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) == null) {
               sprlem = new sprlem(((sprxvh)this.spr_u201D_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            }

            sprcgm = new sprcgm(sprlem);
            sprboh = this;
         } else if (this.spr_u201D_ == null) {
            sprcgm = new sprcgm(sprpen.spr_u2031_);
            sprboh = this;
         } else {
            sprboh = this;
            sprgxh sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u201D_.getCurve());
            sprhfm sprhfm = new sprhfm(
               sprgxh,
               new sprfim(sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, this.spr_u201D_.getGenerator()), this.spr_u2026_),
               this.spr_u201D_.getOrder(),
               BigInteger.valueOf(this.spr_u201D_.getCofactor()),
               this.spr_u201D_.getCurve().getSeed()
            );
            sprcgm = new sprcgm(sprhfm);
         }

         byte[] abyte1 = sprboh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2593__u203B_/* $VF was: spr▓※ */(this.spr_u2026_);
         sprvhm = new sprvhm(new sprddm(sprbr.spr_u21C6_, sprcgm), abyte1);
      }

      return sprjij.spr_u2504__u222F_/* $VF was: spr┄∯ */(sprvhm);
   }

   public sprboh(ECPublicKey ecpublickey) {
      this.spr_u2031_ = ecpublickey.getAlgorithm();
      this.spr_u201D_ = ecpublickey.getParams();
      this.spr_u2020_ = sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u201D_, ecpublickey.getW());
   }

   public spreuh spr_u2020__u2030_/* $VF was: spr†‰ */() {
      return this.spr_u2020_;
   }

   @Override
   public ECPoint getW() {
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(this.spr_u2020_);
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2026_ = !sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("M,[-U2J'K1]&").equalsIgnoreCase(s);
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u201D_;
   }

   public sprboh(String s, ECPublicKeySpec ecpublickeyspec) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = ecpublickeyspec.getParams();
      this.spr_u2020_ = sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u201D_, ecpublickeyspec.getW());
   }

   @Override
   public spreuh spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201D_ == null ? this.spr_u2020_.spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2020_;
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
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprddm recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprlem recoveredValue2 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue3 = com.spire.presentation.packages.sprqo.spr_u00AE_;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprlem)(recoveredValue2)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue3));
      if ((recoveredValue4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprddm)(recoveredValue1)).spr_u25D1_();
         com.spire.presentation.packages.sprcgm recoveredValue6 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprcgm recoveredValue7 = recoveredValue6;
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprcgm)(recoveredValue6)).spr_u258C__u21AE_();
         com.spire.presentation.packages.sprgxh recoveredValue50;
         joinrecoveredValue9: {
   if ((recoveredValue8 ? 1 : 0) == 0) {
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u2544__u21AE_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxgf recoveredValue11 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u25D1_();
               com.spire.presentation.packages.sprhfm recoveredValue12 = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprhfm recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprgxh recoveredValue14 = ((com.spire.presentation.packages.sprhfm)(recoveredValue12)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue15 = recoveredValue14;
               byte[] recoveredValue16 = ((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue17 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue14), (byte[])(recoveredValue16));
               java.security.spec.EllipticCurve recoveredValue18 = recoveredValue17;
               java.security.spec.ECParameterSpec recoveredValue25 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue18), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue13)).spr_u2507__u2046_()))).intValue())));
               ((com.spire.presentation.packages.sprboh)(this)).spr_u201D_ = recoveredValue25;
               recoveredValue50 = (com.spire.presentation.packages.sprgxh)(recoveredValue15);
               break joinrecoveredValue9;
            } else {
               ((com.spire.presentation.packages.sprboh)(this)).spr_u201D_ = null;
               com.spire.presentation.packages.sprqw recoveredValue27 = com.spire.presentation.packages.sprsci.spr_u203B_;
               com.spire.presentation.packages.sprrxh recoveredValue28 = ((com.spire.presentation.packages.sprqw)(recoveredValue27)).spr_u2515__uFEFF__u2014_();
               com.spire.presentation.packages.sprgxh recoveredValue29 = ((com.spire.presentation.packages.sprrxh)(recoveredValue28)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue30 = recoveredValue29;
               recoveredValue50 = (com.spire.presentation.packages.sprgxh)(recoveredValue30);
               break joinrecoveredValue9;
            }
         } else {
            com.spire.presentation.packages.sprxgf recoveredValue32 = ((com.spire.presentation.packages.sprcgm)(recoveredValue7)).spr_u25D1_();
            com.spire.presentation.packages.sprlem recoveredValue33 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue32));
            com.spire.presentation.packages.sprlem recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sprhfm recoveredValue35 = com.spire.presentation.packages.sprqpj.spr_u2542__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue33));
            com.spire.presentation.packages.sprhfm recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.sprgxh recoveredValue37 = ((com.spire.presentation.packages.sprhfm)(recoveredValue35)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue38 = recoveredValue37;
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprhfm)(recoveredValue36)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue40 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue37), (byte[])(recoveredValue39));
            java.security.spec.EllipticCurve recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprxvh recoveredValue48 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.sprqpj.spr_u250E__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue34)))), (java.security.spec.EllipticCurve)(recoveredValue41), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue36)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue36)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue36)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprboh)(this)).spr_u201D_ = recoveredValue48;
            recoveredValue50 = (com.spire.presentation.packages.sprgxh)(recoveredValue38);
            break joinrecoveredValue9;
         }
         }
         com.spire.presentation.packages.sprgbf recoveredValue51 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
         com.spire.presentation.packages.sprgbf recoveredValue52 = recoveredValue51;
         byte[] recoveredValue53 = ((com.spire.presentation.packages.sprgbf)(recoveredValue51)).spr_u00A7__u00AC_();
         byte[] recoveredValue54 = recoveredValue53;
         com.spire.presentation.packages.sprfvg recoveredValue56 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue54));
         com.spire.presentation.packages.sprfvg recoveredValue57 = recoveredValue56;
         byte recoveredValue58 = recoveredValue54[0];
         com.spire.presentation.packages.sproug recoveredValue106;
         joinrecoveredValue59: {
   if (recoveredValue58 != 4) {
            recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue57);
            break joinrecoveredValue59;
         } else {
            byte recoveredValue61 = recoveredValue54[1];
            int recoveredValue62 = recoveredValue54.length;
            int recoveredValue63 = (recoveredValue62 - 2);
            if (recoveredValue61 != recoveredValue63) {
               recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue57);
               break joinrecoveredValue59;
            } else {
               byte recoveredValue65 = recoveredValue54[2];
               if (recoveredValue65 == 2) {
                  com.spire.presentation.packages.sprqjm recoveredValue67 = new com.spire.presentation.packages.sprqjm();
                  int recoveredValue68 = ((com.spire.presentation.packages.sprqjm)(recoveredValue67)).spr_u254B__u2500_((com.spire.presentation.packages.sprgxh)(recoveredValue50));
                  int recoveredValue69 = recoveredValue68;
                  int recoveredValue70 = recoveredValue54.length;
                  int recoveredValue71 = (recoveredValue70 - 3);
                  if (recoveredValue68 < recoveredValue71) {
                     recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue57);
                     break joinrecoveredValue59;
                  } else {
                     com.spire.presentation.packages.sproug recoveredValue83;
                     tryExitrecoveredValue73: {
               try {
                        com.spire.presentation.packages.sprxgf recoveredValue74 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue54));
                        com.spire.presentation.packages.sproug recoveredValue75 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue74));
                        com.spire.presentation.packages.sproug recoveredValue76 = recoveredValue75;
                        recoveredValue83 = (com.spire.presentation.packages.sproug)(recoveredValue76);
                        break tryExitrecoveredValue73;
                     } catch (java.io.IOException recoveredValue78) {
                        java.lang.IllegalArgumentException recoveredValue82 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)((";P,M,\u0002,G=M(G,K0E~R+@2K=\u00025G'"))))));
                        throw recoveredValue82;
                     }
                     }
                     recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue83);
                     break joinrecoveredValue59;
                  }
               } else {
                  byte recoveredValue85 = recoveredValue54[2];
                  if (recoveredValue85 != 3) {
                     recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue57);
                     break joinrecoveredValue59;
                  } else {
                     com.spire.presentation.packages.sprqjm recoveredValue88 = new com.spire.presentation.packages.sprqjm();
                     int recoveredValue89 = ((com.spire.presentation.packages.sprqjm)(recoveredValue88)).spr_u254B__u2500_((com.spire.presentation.packages.sprgxh)(recoveredValue50));
                     int recoveredValue90 = recoveredValue89;
                     int recoveredValue91 = recoveredValue54.length;
                     int recoveredValue92 = (recoveredValue91 - 3);
                     if (recoveredValue89 < recoveredValue92) {
                        recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue57);
                        break joinrecoveredValue59;
                     } else {
                        com.spire.presentation.packages.sproug recoveredValue104;
                        tryExitrecoveredValue94: {
                  try {
                           com.spire.presentation.packages.sprxgf recoveredValue95 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue54));
                           com.spire.presentation.packages.sproug recoveredValue96 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue95));
                           com.spire.presentation.packages.sproug recoveredValue97 = recoveredValue96;
                           recoveredValue104 = (com.spire.presentation.packages.sproug)(recoveredValue97);
                           break tryExitrecoveredValue94;
                        } catch (java.io.IOException recoveredValue99) {
                           java.lang.IllegalArgumentException recoveredValue103 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)((";P,M,\u0002,G=M(G,K0E~R+@2K=\u00025G'"))))));
                           throw recoveredValue103;
                        }
                        }
                        recoveredValue106 = (com.spire.presentation.packages.sproug)(recoveredValue104);
                        break joinrecoveredValue59;
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprfim recoveredValue108 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue50), (com.spire.presentation.packages.sproug)(recoveredValue106));
         com.spire.presentation.packages.sprfim recoveredValue109 = recoveredValue108;
         com.spire.presentation.packages.spreuh recoveredValue110 = ((com.spire.presentation.packages.sprfim)(recoveredValue109)).spr_u25A8__u21A0_();
         ((com.spire.presentation.packages.sprboh)(this)).spr_u2020_ = recoveredValue110;
         return;
      } else {
         com.spire.presentation.packages.sprgbf recoveredValue111 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
         com.spire.presentation.packages.sprgbf recoveredValue112 = recoveredValue111;
         java.lang.String recoveredValue113 = "ECGOST3410";
         ((com.spire.presentation.packages.sprboh)(this)).spr_u2031_ = recoveredValue113;
         com.spire.presentation.packages.sproug recoveredValue125;
         tryExitrecoveredValue114: {
   try {
            byte[] recoveredValue115 = ((com.spire.presentation.packages.sprgbf)(recoveredValue112)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprxgf recoveredValue116 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue115));
            com.spire.presentation.packages.sproug recoveredValue117 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue116));
            com.spire.presentation.packages.sproug recoveredValue118 = recoveredValue117;
            recoveredValue125 = (com.spire.presentation.packages.sproug)(recoveredValue118);
            break tryExitrecoveredValue114;
         } catch (java.io.IOException recoveredValue120) {
            java.lang.IllegalArgumentException recoveredValue124 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("\u0007j\u0010w\u00108\u0010}\u0001w\u0014}\u0010q\f\u007fBh\u0017z\u000eq\u00018\t}\u001b"))))));
            throw recoveredValue124;
         }
         }
         byte[] recoveredValue126 = ((com.spire.presentation.packages.sproug)(recoveredValue125)).spr_u222D__u21C6_();
         byte[] recoveredValue127 = recoveredValue126;
         byte[] recoveredValue128 = new byte[65];
         byte[] recoveredValue129 = recoveredValue128;
         recoveredValue129[0] = (byte)(4);
         int recoveredValue130 = 1;
         int recoveredValue131 = (int)(recoveredValue130);
         int recoveredValue132 = (int)(1);
         looprecoveredValue133: while (true) {
            if (recoveredValue132 > 32) {
               com.spire.presentation.packages.sprco recoveredValue134 = ((com.spire.presentation.packages.sprddm)(recoveredValue1)).spr_u25D1_();
               com.spire.presentation.packages.sprxum recoveredValue135 = com.spire.presentation.packages.sprxum.spr_u2531__u201C_((java.lang.Object)(recoveredValue134));
               ((com.spire.presentation.packages.sprboh)(this)).spr_u203C_ = recoveredValue135;
               com.spire.presentation.packages.sprxum recoveredValue136 = ((com.spire.presentation.packages.sprboh)(this)).spr_u203C_;
               com.spire.presentation.packages.sprlem recoveredValue137 = ((com.spire.presentation.packages.sprxum)(recoveredValue136)).spr_u25D1__u222B_();
               java.lang.String recoveredValue138 = com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue137));
               com.spire.presentation.packages.spreph recoveredValue139 = com.spire.presentation.packages.sprzfi.spr_u2550__u2031_((java.lang.String)(recoveredValue138));
               com.spire.presentation.packages.spreph recoveredValue140 = recoveredValue139;
               com.spire.presentation.packages.sprgxh recoveredValue141 = ((com.spire.presentation.packages.spreph)(recoveredValue139)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue142 = recoveredValue141;
               byte[] recoveredValue143 = ((com.spire.presentation.packages.spreph)(recoveredValue140)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue144 = com.spire.presentation.packages.sprnlj.spr_u2588__u233B_((com.spire.presentation.packages.sprgxh)(recoveredValue141), (byte[])(recoveredValue143));
               java.security.spec.EllipticCurve recoveredValue145 = recoveredValue144;
               com.spire.presentation.packages.spreuh recoveredValue146 = ((com.spire.presentation.packages.sprgxh)(recoveredValue141)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue129));
               ((com.spire.presentation.packages.sprboh)(this)).spr_u2020_ = recoveredValue146;
               com.spire.presentation.packages.sprxvh recoveredValue155 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprxum)((((com.spire.presentation.packages.sprboh)(this)).spr_u203C_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue145), (java.security.spec.ECPoint)((com.spire.presentation.packages.sprnlj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.spreph)(recoveredValue140)).spr_u2584__u2020_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue140)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.spreph)(recoveredValue140)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprboh)(this)).spr_u201D_ = recoveredValue155;
               return;
            } else {
               int recoveredValue156 = (32 - recoveredValue131);
               byte recoveredValue157 = recoveredValue127[recoveredValue156];
               recoveredValue129[recoveredValue131] = recoveredValue157;
               int recoveredValue158 = (recoveredValue131 + 32);
               int recoveredValue159 = (64 - recoveredValue131);
               byte recoveredValue160 = recoveredValue127[recoveredValue159];
               int recoveredValue161 = recoveredValue131 + (1);
               recoveredValue129[recoveredValue158] = recoveredValue160;
               int recoveredValue162 = (int)(recoveredValue161);
               int recoveredValue163 = (int)(recoveredValue161);
               recoveredValue131 = recoveredValue162;
               recoveredValue132 = recoveredValue163;
               continue looprecoveredValue133;
            }
         }
      }
   }
}
