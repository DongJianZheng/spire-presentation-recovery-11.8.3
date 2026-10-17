package com.spire.presentation.packages;


import com.spire.presentation.packages.sprboo;
import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdbk;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgnz;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprjij;
import com.spire.presentation.packages.sprjq;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprnsh;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqjm;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqw;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxz;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;

public class sproyj implements ECPublicKey, sprxz, sprjq {
   private transient sprnzk spr_u00B6_;
   private transient ECParameterSpec spr_u201C_;
   private String spr_u2018_ = "EC";
   private transient byte[] spr_u2020_;
   public static final long spr_u2026_ = 2422789860422731812L;
   private transient boolean spr_u203C_;
   private boolean spr_u201D_;
   private transient sprqw spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object instanceof sproyj) {
         sproyj sproyj = (sproyj)object;
         return this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sproyj.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
            && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sproyj.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
      } else if (object instanceof ECPublicKey) {
         ECPublicKey ecpublickey = (ECPublicKey)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), ecpublickey.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public ECPoint getW() {
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
   }

   public sproyj(ECPublicKey ecpublickey, sprqw sprqw) {
      this.spr_u2018_ = ecpublickey.getAlgorithm();
      this.spr_u201C_ = ecpublickey.getParams();
      this.spr_u00B6_ = new sprnzk(
         sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u201C_, ecpublickey.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw, ecpublickey.getParams())
      );
      this.spr_u2031_ = sprqw;
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u201D_ = !sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/2937,(9)/?8").equalsIgnoreCase(s);
      this.spr_u2020_ = null;
   }

   public sprrxh spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u201C_ != null ? sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u201C_) : this.spr_u2031_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public spreuh spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      spreuh spreuh = this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      return this.spr_u201C_ == null ? spreuh.spr_u2511__u203C_/* $VF was: spr┑‼ */() : spreuh;
   }

   @Override
   public byte[] getEncoded() {
      boolean flag = sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(
         sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00015@+\u001e1\u001c=@(\u001d5\u0001<\u000b4@+\u000b;\u001b*\u0007,\u0017v\u000b;@=\u00009\f4\u000b\u0007\u001e;")
      );
      if (this.spr_u2020_ == null || this.spr_u203C_ != flag) {
         boolean flag1 = this.spr_u201D_ || flag;
         sprddm sprddm = new sprddm(sprbr.spr_u21C6_, sprdbk.spr_u2157__u2440_/* $VF was: spr⅗⑀ */(this.spr_u201C_, flag1));
         byte[] abyte = this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2593__u203B_/* $VF was: spr▓※ */(flag1);
         this.spr_u2020_ = sprjij.spr_u2505__u222F_/* $VF was: spr┅∯ */(sprddm, abyte);
         this.spr_u203C_ = flag;
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   @Override
   public String getFormat() {
      return sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$TIJE");
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u201C_;
   }

   public sproyj(String s, ECPublicKeySpec ecpublickeyspec, sprqw sprqw) {
      this.spr_u2018_ = s;
      this.spr_u201C_ = ecpublickeyspec.getParams();
      this.spr_u00B6_ = new sprnzk(
         sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(this.spr_u201C_, ecpublickeyspec.getW()), sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw, ecpublickeyspec.getParams())
      );
      this.spr_u2031_ = sprqw;
   }

   @Override
   public sprrxh spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201C_ == null ? null : sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u201C_);
   }

   public sproyj(String s, sprnzk sprnzk, ECParameterSpec ecparameterspec, sprqw sprqw) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2018_ = s;
      this.spr_u00B6_ = sprnzk;
      sproyj sproyj;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sproyj = this;
         this.spr_u201C_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         sproyj = this;
         this.spr_u201C_ = ecparameterspec;
      }

      sproyj.spr_u2031_ = sprqw;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2018_;
   }

   public sprnzk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u00B6_;
   }

   public sproyj(String s, sproyj sproyj) {
      this.spr_u2018_ = s;
      this.spr_u00B6_ = sproyj.spr_u00B6_;
      this.spr_u201C_ = sproyj.spr_u201C_;
      this.spr_u201D_ = sproyj.spr_u201D_;
      this.spr_u2031_ = sproyj.spr_u2031_;
   }

   @Override
   public String toString() {
      return sprqpj.spr_u2510__u233E_/* $VF was: spr┐⌾ */("EC", this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sproyj(String s, sprnsh sprnsh, sprqw sprqw) {
      this.spr_u2018_ = s;
      sproyj sproyj;
      if (sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(
            sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sproyj = this;
         this.spr_u00B6_ = new sprnzk(sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprqpj.spr_u215B__u233C_/* $VF was: spr⅛⌼ */(sprqw, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */()));
         this.spr_u201C_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve, sprnsh.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         sprrxh sprrxh = sprqw.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u00B6_ = new sprnzk(
            sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
                  sprnsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               ),
            sprnlj.spr_u25A5__u233C_/* $VF was: spr▥⌼ */(sprqw, (ECParameterSpec)null)
         );
         sproyj = this;
         this.spr_u201C_ = null;
      }

      sproyj.spr_u2031_ = sprqw;
   }

   @Override
   public int hashCode() {
      return this.spr_u00B6_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sproyj(String s, sprnzk sprnzk, sprrxh sprrxh, sprqw sprqw) {
      sprqxk sprqxk = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2018_ = s;
      sproyj sproyj;
      if (sprrxh == null) {
         EllipticCurve ellipticcurve = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sproyj = this;
         this.spr_u201C_ = this.spr_u2018__u233E_/* $VF was: spr‘⌾ */(ellipticcurve, sprqxk);
      } else {
         EllipticCurve ellipticcurve1 = sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sproyj = this;
         this.spr_u201C_ = sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(ellipticcurve1, sprrxh);
      }

      sproyj.spr_u00B6_ = sprnzk;
      this.spr_u2031_ = sprqw;
   }

   public sproyj(String s, sprvhm sprvhm, sprqw sprqw) {
      this.spr_u2018_ = s;
      this.spr_u2031_ = sprqw;
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   public sproyj(String s, sprnzk sprnzk, sprqw sprqw) {
      this.spr_u2018_ = s;
      this.spr_u00B6_ = sprnzk;
      this.spr_u201C_ = null;
      this.spr_u2031_ = sprqw;
   }

   private /* synthetic */ ECParameterSpec spr_u2018__u233E_(EllipticCurve arg0, sprqxk arg1) {
        return new ECParameterSpec(arg0, sprnlj.spr_u252E__u233E_((spreuh)arg1.spr_u2584__u2020_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private void spr_u2546__u233C_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprcgm recoveredValue2 = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprcgm recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprqw recoveredValue4 = ((com.spire.presentation.packages.sproyj)(this)).spr_u2031_;
      com.spire.presentation.packages.sprgxh recoveredValue5 = com.spire.presentation.packages.sprnlj.spr_u2440__u233E_((com.spire.presentation.packages.sprqw)(recoveredValue4), (com.spire.presentation.packages.sprcgm)(recoveredValue3));
      com.spire.presentation.packages.sprgxh recoveredValue6 = recoveredValue5;
      java.security.spec.ECParameterSpec recoveredValue7 = com.spire.presentation.packages.sprnlj.spr_u232D__u233E_((com.spire.presentation.packages.sprcgm)(recoveredValue3), (com.spire.presentation.packages.sprgxh)(recoveredValue6));
      ((com.spire.presentation.packages.sproyj)(this)).spr_u201C_ = recoveredValue7;
      com.spire.presentation.packages.sprgbf recoveredValue8 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      byte[] recoveredValue9 = ((com.spire.presentation.packages.sprgbf)(recoveredValue8)).spr_u00A7__u00AC_();
      byte[] recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprfvg recoveredValue12 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue10));
      com.spire.presentation.packages.sprfvg recoveredValue13 = recoveredValue12;
      byte recoveredValue14 = recoveredValue10[0];
      if (recoveredValue14 != 4) {
         com.spire.presentation.packages.sprfim recoveredValue16 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue13));
         com.spire.presentation.packages.sprfim recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprnzk recoveredValue22 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue17)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
         ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue22;
         return;
      } else {
         byte recoveredValue23 = recoveredValue10[1];
         int recoveredValue24 = recoveredValue10.length;
         int recoveredValue25 = (recoveredValue24 - 2);
         if (recoveredValue23 != recoveredValue25) {
            com.spire.presentation.packages.sprfim recoveredValue27 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue13));
            com.spire.presentation.packages.sprfim recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.sprnzk recoveredValue33 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue28)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
            ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue33;
            return;
         } else {
            byte recoveredValue34 = recoveredValue10[2];
            if (recoveredValue34 == 2) {
               com.spire.presentation.packages.sprqjm recoveredValue36 = new com.spire.presentation.packages.sprqjm();
               int recoveredValue37 = ((com.spire.presentation.packages.sprqjm)(recoveredValue36)).spr_u254B__u2500_((com.spire.presentation.packages.sprgxh)(recoveredValue6));
               int recoveredValue38 = recoveredValue37;
               int recoveredValue39 = recoveredValue10.length;
               int recoveredValue40 = (recoveredValue39 - 3);
               if (recoveredValue37 < recoveredValue40) {
                  com.spire.presentation.packages.sprfim recoveredValue42 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue13));
                  com.spire.presentation.packages.sprfim recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprnzk recoveredValue48 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue43)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
                  ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue48;
                  return;
               } else {
                  com.spire.presentation.packages.sproug recoveredValue59;
                  tryExitrecoveredValue49: {
            try {
                     com.spire.presentation.packages.sprxgf recoveredValue50 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue10));
                     com.spire.presentation.packages.sproug recoveredValue51 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue50));
                     com.spire.presentation.packages.sproug recoveredValue52 = recoveredValue51;
                     recoveredValue59 = (com.spire.presentation.packages.sproug)(recoveredValue52);
                     break tryExitrecoveredValue49;
                  } catch (java.io.IOException recoveredValue54) {
                     java.lang.IllegalArgumentException recoveredValue58 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprboo.spr_u2156__u201C_((java.lang.String)(("=\u001c*\u0001*N*\u000b;\u0001.\u000b*\u00076\tx\u001e-\f4\u0007;N3\u000b!"))))));
                     throw recoveredValue58;
                  }
                  }
                  com.spire.presentation.packages.sprfim recoveredValue61 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue59));
                  com.spire.presentation.packages.sprfim recoveredValue62 = recoveredValue61;
                  com.spire.presentation.packages.sprnzk recoveredValue67 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue62)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
                  ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue67;
                  return;
               }
            } else {
               byte recoveredValue68 = recoveredValue10[2];
               if (recoveredValue68 != 3) {
                  com.spire.presentation.packages.sprfim recoveredValue70 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue13));
                  com.spire.presentation.packages.sprfim recoveredValue71 = recoveredValue70;
                  com.spire.presentation.packages.sprnzk recoveredValue76 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue71)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
                  ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue76;
                  return;
               } else {
                  com.spire.presentation.packages.sprqjm recoveredValue78 = new com.spire.presentation.packages.sprqjm();
                  int recoveredValue79 = ((com.spire.presentation.packages.sprqjm)(recoveredValue78)).spr_u254B__u2500_((com.spire.presentation.packages.sprgxh)(recoveredValue6));
                  int recoveredValue80 = recoveredValue79;
                  int recoveredValue81 = recoveredValue10.length;
                  int recoveredValue82 = (recoveredValue81 - 3);
                  if (recoveredValue79 < recoveredValue82) {
                     com.spire.presentation.packages.sprfim recoveredValue84 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue13));
                     com.spire.presentation.packages.sprfim recoveredValue85 = recoveredValue84;
                     com.spire.presentation.packages.sprnzk recoveredValue90 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue85)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
                     ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue90;
                     return;
                  } else {
                     com.spire.presentation.packages.sproug recoveredValue101;
                     tryExitrecoveredValue91: {
               try {
                        com.spire.presentation.packages.sprxgf recoveredValue92 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue10));
                        com.spire.presentation.packages.sproug recoveredValue93 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue92));
                        com.spire.presentation.packages.sproug recoveredValue94 = recoveredValue93;
                        recoveredValue101 = (com.spire.presentation.packages.sproug)(recoveredValue94);
                        break tryExitrecoveredValue91;
                     } catch (java.io.IOException recoveredValue96) {
                        java.lang.IllegalArgumentException recoveredValue100 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprboo.spr_u2156__u201C_((java.lang.String)(("=\u001c*\u0001*N*\u000b;\u0001.\u000b*\u00076\tx\u001e-\f4\u0007;N3\u000b!"))))));
                        throw recoveredValue100;
                     }
                     }
                     com.spire.presentation.packages.sprfim recoveredValue103 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)(recoveredValue6), (com.spire.presentation.packages.sproug)(recoveredValue101));
                     com.spire.presentation.packages.sprfim recoveredValue104 = recoveredValue103;
                     com.spire.presentation.packages.sprnzk recoveredValue109 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue104)).spr_u25A8__u21A0_())), (com.spire.presentation.packages.sprqxk)((com.spire.presentation.packages.sprqpj.spr_u2584__u233C_((com.spire.presentation.packages.sprqw)((((com.spire.presentation.packages.sproyj)(this)).spr_u2031_)), (com.spire.presentation.packages.sprcgm)(recoveredValue3)))));
                     ((com.spire.presentation.packages.sproyj)(this)).spr_u00B6_ = recoveredValue109;
                     return;
                  }
               }
            }
         }
      }
   }
}
