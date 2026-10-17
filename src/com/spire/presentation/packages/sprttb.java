package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

public class sprttb implements RSAPublicKey {
   private BigInteger spr_u203C_;
   public static final long spr_u201D_ = 2675817738516720772L;
   private BigInteger spr_u2031_;

   @Override
   public String getFormat() {
      return sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018tujy");
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2031_;
   }

   public sprttb(sprdce sprdce) {
      try {
         sprzae sprzaex;
         sprzae sprzaex__local26_17 = sprzaex = new sprzae((sprbne)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
         this.spr_u2031_ = sprzaex__local26_17.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
         this.spr_u203C_ = sprzaex__local26_17.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{9d6~>vw{9t82$f%g4f\"`22>|w@\u0004Swb\"p;{42<w."));
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6)4%t3?0;2;452"));
      stringbuffer.append(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0004SwB\"p;{42\u001cw.")).append(s);
      stringbuffer.append(sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`z`z`z`z`z`z-5$/,/3``")).append(this.getModulus().toString(16)).append(s);
      stringbuffer.append(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("w2w2'g5~>qww/b8|2|#(w")).append(this.getPublicExponent().toString(16)).append(s);
      return stringbuffer.toString();
   }

   public sprttb(RSAPublicKeySpec rsapublickeyspec) {
      this.spr_u2031_ = rsapublickeyspec.getModulus();
      this.spr_u203C_ = rsapublickeyspec.getPublicExponent();
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u252B__u2046_/* $VF was: spr┫⁆ */(new sprije(sprm.spr_u2523_, sprume.spr_u201D_), new sprzae(this.getModulus(), this.getPublicExponent()));
   }

   @Override
   public String getAlgorithm() {
      return "RSA";
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode();
   }

   public sprttb(sprmtc sprmtc) {
      this.spr_u2031_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u203C_ = sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
   }

   public sprttb(RSAPublicKey rsapublickey) {
      this.spr_u2031_ = rsapublickey.getModulus();
      this.spr_u203C_ = rsapublickey.getPublicExponent();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof RSAPublicKey)) {
         return false;
      }

      RSAPublicKey rsapublickey = (RSAPublicKey)object;
      return this.getModulus().equals(rsapublickey.getModulus()) && this.getPublicExponent().equals(rsapublickey.getPublicExponent());
   }
}
