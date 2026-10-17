package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import java.io.IOException;

public class sprcoj implements RSAPrivateKey, sprof {
   public transient sprtlj spr_u00B6_;
   private static BigInteger spr_u201C_ = BigInteger.valueOf(0L);
   public transient sprddm spr_u2018_;
   public BigInteger spr_u2020_;
   public transient sprkik spr_u2026_;
   public static final long spr_u203C_ = 5110188922551353628L;
   private byte[] spr_u201D_ = spr_u25A4__u233C_/* $VF was: spr▤⌼ */(sprbjj.spr_u203C_);
   public BigInteger spr_u2031_;

   public sprcoj(RSAPrivateKeySpec rsaprivatekeyspec) {
      this.spr_u2018_ = sprbjj.spr_u203C_;
      this.spr_u00B6_ = new sprtlj();
      this.spr_u2031_ = rsaprivatekeyspec.getModulus();
      this.spr_u2020_ = rsaprivatekeyspec.getPrivateExponent();
      this.spr_u2026_ = new sprkik(true, this.spr_u2031_, this.spr_u2020_);
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u00B6_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u322E__u20DE__u222E_/* $VF was: spr㈮⃞∮ */(this.spr_u2018_, new sprctm(this.getModulus(), spr_u201C_, this.getPrivateExponent(), spr_u201C_, spr_u201C_, spr_u201C_, spr_u201C_, spr_u201C_));
   }

   @Override
   public BigInteger getPrivateExponent() {
      return this.spr_u2020_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof RSAPrivateKey)) {
         return false;
      }

      if (object == this) {
         return true;
      }

      RSAPrivateKey rsaprivatekey = (RSAPrivateKey)object;
      return this.getModulus().equals(rsaprivatekey.getModulus()) && this.getPrivateExponent().equals(rsaprivatekey.getPrivateExponent());
   }

   public sprcoj(sprddm sprddm, sprctm sprctm) {
      this.spr_u2018_ = sprbjj.spr_u203C_;
      this.spr_u00B6_ = new sprtlj();
      this.spr_u2018_ = sprddm;
      this.spr_u201D_ = spr_u25A4__u233C_/* $VF was: spr▤⌼ */(sprddm);
      this.spr_u2031_ = sprctm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2020_ = sprctm.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
      this.spr_u2026_ = new sprkik(true, this.spr_u2031_, this.spr_u2020_);
   }

   @Override
   public String getFormat() {
      return sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0002h\u001a\bq");
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)
         ? sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001cG\u001cU\u000e+\u001fU\u001c")
         : "RSA";
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bx\b\u000b\u0019Y ](_,\u000b\u0002N0\u000b\u0012"))
         .append(sprgij.spr_u254B__u233E_/* $VF was: spr╋⌾ */(this.getModulus()))
         .append(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[c]\u0012"))
         .append(s);
      stringbuffer.append(sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u000bi\u000bi\u000bi\u000bi\u000bi\u000b$D-^%^:\u0011i"))
         .append(this.getModulus().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   public sprcoj(sprddm sprddm, sprkik sprkik) {
      this.spr_u2018_ = sprbjj.spr_u203C_;
      this.spr_u00B6_ = new sprtlj();
      this.spr_u2018_ = sprddm;
      this.spr_u201D_ = spr_u25A4__u233C_/* $VF was: spr▤⌼ */(sprddm);
      this.spr_u2031_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2020_ = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      this.spr_u2026_ = sprkik;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u00B6_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprcoj(RSAPrivateKey rsaprivatekey) {
      this.spr_u2018_ = sprbjj.spr_u203C_;
      this.spr_u00B6_ = new sprtlj();
      this.spr_u2031_ = rsaprivatekey.getModulus();
      this.spr_u2020_ = rsaprivatekey.getPrivateExponent();
      this.spr_u2026_ = new sprkik(true, this.spr_u2031_, this.spr_u2020_);
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u00B6_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   public sprcoj(sprkik sprkik) {
      this.spr_u2018_ = sprbjj.spr_u203C_;
      this.spr_u00B6_ = new sprtlj();
      this.spr_u2031_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2020_ = sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      this.spr_u2026_ = sprkik;
   }

   public sprkik spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2026_;
   }

   @Override
   public BigInteger getModulus() {
      return this.spr_u2031_;
   }

   private static byte[] spr_u25A4__u233C_(sprddm arg0) {
      try {
         return arg0.spr_u2018_();
      } catch (IOException var2) {
         return null;
      }
   }
}
