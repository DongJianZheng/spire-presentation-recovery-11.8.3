package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;

public class sprush implements DSAPublicKey {
   private static final long spr_u203C_ = 1752452449903495175L;
   private DSAParams spr_u201D_;
   private BigInteger spr_u2031_;

   public sprush(sprytk sprytk) {
      this.spr_u2031_ = sprytk.spr_u3181_();
      this.spr_u201D_ = new DSAParameterSpec(
         sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
      );
   }

   @Override
   public String getFormat() {
      return sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(":6W([");
   }

   @Override
   public DSAParams getParams() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return this.spr_u201D_ == null
            ? new sprvhm(new sprddm(sprbr.spr_u2339_), new sprktm(this.spr_u2031_)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")
            : new sprvhm(new sprddm(sprbr.spr_u2339_, new sprxem(this.spr_u201D_.getP(), this.spr_u201D_.getQ(), this.spr_u201D_.getG())), new sprktm(this.spr_u2031_))
               .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprush(BigInteger biginteger, DSAParameterSpec dsaparameterspec) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = dsaparameterspec;
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
   }

   public sprush(sprvhm sprvhm) {
      sprktm sprktm;
      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0017d\u0018~\u0010vY{\u0017t\u00162\nf\u000bg\u001af\f`\u001c2\u0010|YV*SYb\fp\u0015{\u001a2\u0012w\u0000")
         );
      }

      this.spr_u2031_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      if (this.spr_u2578__u233C_/* $VF was: spr╸⌼ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
         sprxem sprxem = com.spire.presentation.packages.sprxem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
         this.spr_u201D_ = new DSAParameterSpec(sprxem.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxem.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprxem.spr_u2584__u2020_/* $VF was: spr▄† */());
      }
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   public sprush(DSAPublicKey dsapublickey) {
      this.spr_u2031_ = dsapublickey.getY();
      this.spr_u201D_ = dsapublickey.getParams();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\1YBH\u0017z\u000eq\u00018)}\u001b")).append(s);
      stringbuffer.append(sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y2Y2Y2Y2Y2Y2\u0000(Y")).append(this.getY().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DSAPublicKey)) {
         return false;
      }

      DSAPublicKey dsapublickey = (DSAPublicKey)object;
      return this.getY().equals(dsapublickey.getY())
         && this.getParams().getG().equals(dsapublickey.getParams().getG())
         && this.getParams().getP().equals(dsapublickey.getParams().getP())
         && this.getParams().getQ().equals(dsapublickey.getParams().getQ());
   }

   @Override
   public BigInteger getY() {
      return this.spr_u2031_;
   }

   public sprush(DSAPublicKeySpec dsapublickeyspec) {
      this.spr_u2031_ = dsapublickeyspec.getY();
      this.spr_u201D_ = new DSAParameterSpec(dsapublickeyspec.getP(), dsapublickeyspec.getQ(), dsapublickeyspec.getG());
   }

   private boolean spr_u2578__u233C_(com.spire.presentation.packages.sprco arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprpen recoveredValue0 = com.spire.presentation.packages.sprpen.spr_u2031_;
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprpen)(recoveredValue0)).spr_u2594__u222E_((com.spire.presentation.packages.sprco)(arg0));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
