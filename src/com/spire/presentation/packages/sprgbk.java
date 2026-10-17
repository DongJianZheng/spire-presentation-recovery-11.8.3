package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;

public class sprgbk implements DSAPublicKey {
   private transient sprytk spr_u2020_;
   private static final long spr_u2026_ = 1752452449903495175L;
   private static BigInteger spr_u203C_ = BigInteger.valueOf(0L);
   private BigInteger spr_u201D_;
   private transient DSAParams spr_u2031_;

   public sprgbk(DSAPublicKeySpec dsapublickeyspec) {
      this.spr_u201D_ = dsapublickeyspec.getY();
      this.spr_u2031_ = new DSAParameterSpec(dsapublickeyspec.getP(), dsapublickeyspec.getQ(), dsapublickeyspec.getG());
      this.spr_u2020_ = new sprytk(this.spr_u201D_, sprkck.spr_u322E__u20DE__u2440_/* $VF was: spr㈮⃞⑀ */(this.spr_u2031_));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ != null
         ? this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode()
         : this.getY().hashCode();
   }

   public sprytk spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DSAPublicKey)) {
         return false;
      }

      DSAPublicKey dsapublickey = (DSAPublicKey)object;
      return this.spr_u2031_ != null
         ? this.getY().equals(dsapublickey.getY())
            && dsapublickey.getParams() != null
            && this.getParams().getG().equals(dsapublickey.getParams().getG())
            && this.getParams().getP().equals(dsapublickey.getParams().getP())
            && this.getParams().getQ().equals(dsapublickey.getParams().getQ())
         : this.getY().equals(dsapublickey.getY()) && dsapublickey.getParams() == null;
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u2031_ == null
         ? sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(new sprddm(sprbr.spr_u2339_), new sprktm(this.spr_u201D_))
         : sprjij.spr_u2046__u2242_/* $VF was: spr⁆≂ */(
            new sprddm(sprbr.spr_u2339_, new sprxem(this.spr_u2031_.getP(), this.spr_u2031_.getQ(), this.spr_u2031_.getG()).spr_u201C_/* $VF was: spr“ */()), new sprktm(this.spr_u201D_)
         );
   }

   public sprgbk(sprvhm sprvhm) {
      sprktm sprktm;
      try {
         sprktm = (sprktm)sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("o!p.j&boo!` &<r=s,r:t*&&hoB\u001cGov:d#o,&$c6"));
      }

      this.spr_u201D_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
      sprgbk sprgbk;
      if (this.spr_u2578__u233C_/* $VF was: spr╸⌼ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
         sprxem sprxem = com.spire.presentation.packages.sprxem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
         sprgbk = this;
         this.spr_u2031_ = new DSAParameterSpec(sprxem.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprxem.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprxem.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         sprgbk = this;
         this.spr_u2031_ = null;
      }

      sprgbk.spr_u2020_ = new sprytk(this.spr_u201D_, sprkck.spr_u322E__u20DE__u2440_/* $VF was: spr㈮⃞⑀ */(this.spr_u2031_));
   }

   public sprgbk(sprytk sprytk) {
      this.spr_u201D_ = sprytk.spr_u3181_();
      sprgbk sprgbk;
      if (sprytk.spr_u25D1_/* $VF was: spr◑ */() != null) {
         sprgbk = this;
         this.spr_u2031_ = new DSAParameterSpec(
            sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
            sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
            sprytk.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
         );
      } else {
         sprgbk = this;
         this.spr_u2031_ = null;
      }

      sprgbk.spr_u2020_ = sprytk;
   }

   @Override
   public DSAParams getParams() {
      return this.spr_u2031_;
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("t.q]`\bR\u0011Y\u001e\u00106U\u0004\u0010&"))
         .append(sprkck.spr_u2326__u2444_/* $VF was: spr⌦⑄ */(this.spr_u201D_, this.getParams()))
         .append("]")
         .append(s);
      stringbuffer.append(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("o&o&o&o&o&o&\u0016<o")).append(this.getY().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public String getFormat() {
      return sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u001eH\u0000D");
   }

   public sprgbk(DSAPublicKey dsapublickey) {
      this.spr_u201D_ = dsapublickey.getY();
      this.spr_u2031_ = dsapublickey.getParams();
      this.spr_u2020_ = new sprytk(this.spr_u201D_, sprkck.spr_u322E__u20DE__u2440_/* $VF was: spr㈮⃞⑀ */(this.spr_u2031_));
   }

   @Override
   public BigInteger getY() {
      return this.spr_u201D_;
   }

   private boolean spr_u2578__u233C_(com.spire.presentation.packages.sprco arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprpen recoveredValue0 = com.spire.presentation.packages.sprpen.spr_u2031_;
         com.spire.presentation.packages.sprxgf recoveredValue1 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprpen)(recoveredValue0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
