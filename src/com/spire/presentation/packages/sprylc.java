package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

public class sprylc extends sprnic implements RSAPrivateCrtKey {
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   public static final long spr_u2031_const = 7834723820638524718L;
   private BigInteger spr_u2031_;

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u00B6_;
   }

   public sprylc(RSAPrivateCrtKeySpec rsaprivatecrtkeyspec) {
      this.spr_u203C_ = rsaprivatecrtkeyspec.getModulus();
      this.spr_u00B6_ = rsaprivatecrtkeyspec.getPublicExponent();
      this.spr_u201D_ = rsaprivatecrtkeyspec.getPrivateExponent();
      this.spr_u2026_ = rsaprivatecrtkeyspec.getPrimeP();
      this.spr_u2020_ = rsaprivatecrtkeyspec.getPrimeQ();
      this.spr_u201C_ = rsaprivatecrtkeyspec.getPrimeExponentP();
      this.spr_u2018_ = rsaprivatecrtkeyspec.getPrimeExponentQ();
      this.spr_u2031_ = rsaprivatecrtkeyspec.getCrtCoefficient();
   }

   @Override
   public BigInteger getCrtCoefficient() {
      return this.spr_u2031_;
   }

   public sprylc(sprlbe sprlbe) {
      this.spr_u203C_ = sprlbe.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u00B6_ = sprlbe.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u201D_ = sprlbe.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
      this.spr_u2026_ = sprlbe.spr_u253D__u21C7_/* $VF was: spr┽⇇ */();
      this.spr_u2020_ = sprlbe.spr_u3004__u21C7_/* $VF was: spr〄⇇ */();
      this.spr_u201C_ = sprlbe.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */();
      this.spr_u2018_ = sprlbe.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */();
      this.spr_u2031_ = sprlbe.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */();
   }

   public sprylc(sprisc sprisc) {
      super(sprisc);
      this.spr_u00B6_ = sprisc.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u2026_ = sprisc.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      this.spr_u2020_ = sprisc.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u201C_ = sprisc.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
      this.spr_u2018_ = sprisc.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
      this.spr_u2031_ = sprisc.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   @Override
   public String getFormat() {
      return sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("G|Td4\u000f");
   }

   @Override
   public BigInteger getPrimeP() {
      return this.spr_u2026_;
   }

   public sprylc(RSAPrivateCrtKey rsaprivatecrtkey) {
      this.spr_u203C_ = rsaprivatecrtkey.getModulus();
      this.spr_u00B6_ = rsaprivatecrtkey.getPublicExponent();
      this.spr_u201D_ = rsaprivatecrtkey.getPrivateExponent();
      this.spr_u2026_ = rsaprivatecrtkey.getPrimeP();
      this.spr_u2020_ = rsaprivatecrtkey.getPrimeQ();
      this.spr_u201C_ = rsaprivatecrtkey.getPrimeExponentP();
      this.spr_u2018_ = rsaprivatecrtkey.getPrimeExponentQ();
      this.spr_u2031_ = rsaprivatecrtkey.getCrtCoefficient();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof RSAPrivateCrtKey)) {
         return false;
      }

      RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)object;
      return this.getModulus().equals(rsaprivatecrtkey.getModulus())
         && this.getPublicExponent().equals(rsaprivatecrtkey.getPublicExponent())
         && this.getPrivateExponent().equals(rsaprivatecrtkey.getPrivateExponent())
         && this.getPrimeP().equals(rsaprivatecrtkey.getPrimeP())
         && this.getPrimeQ().equals(rsaprivatecrtkey.getPrimeQ())
         && this.getPrimeExponentP().equals(rsaprivatecrtkey.getPrimeExponentP())
         && this.getPrimeExponentQ().equals(rsaprivatecrtkey.getPrimeExponentQ())
         && this.getCrtCoefficient().equals(rsaprivatecrtkey.getCrtCoefficient());
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":~8rxd3g7e7c9e"));
      stringbuffer.append(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("eDv7ge^aVcR7tEc7|rN")).append(s);
      stringbuffer.append(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7v7v7v7v7v7vz9s#{#dl7")).append(this.getModulus().toString(16)).append(s);
      stringbuffer.append(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00177\u00177GbU{^t\u0017rOgXyRyC-\u0017"))
         .append(this.getPublicExponent().toString(16))
         .append(s);
      stringbuffer.append(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7v7&e?a7c373o&x8r8cl7")).append(this.getPrivateExponent().toString(16)).append(s);
      stringbuffer.append(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00177\u00177\u00177\u00177\u00177\u00177\u0017gE~Zrg-\u0017"))
         .append(this.getPrimeP().toString(16))
         .append(s);
      stringbuffer.append(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7v7v7v7v7v7v7&e?z3Fl7")).append(this.getPrimeQ().toString(16)).append(s);
      stringbuffer.append(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00177\u00177\u0017gE~ZrroGxYrYcg-\u0017"))
         .append(this.getPrimeExponentP().toString(16))
         .append(s);
      stringbuffer.append(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7v7v7&e?z3R.g9y3y\"Fl7")).append(this.getPrimeExponentQ().toString(16)).append(s);
      stringbuffer.append(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00177\u00177\u0017tEctxRqQ~T~RyC-\u0017"))
         .append(this.getCrtCoefficient().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public BigInteger getPrimeExponentP() {
      return this.spr_u201C_;
   }

   public sprylc(sprmke sprmke) throws IOException {
      this(sprlbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()));
   }

   @Override
   public BigInteger getPrimeQ() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] getEncoded() {
      return sprdqc.spr_u3027__u2046_/* $VF was: spr〧⁆ */(
         new sprije(sprm.spr_u2523_, sprume.spr_u201D_),
         new sprlbe(
            this.getModulus(),
            this.getPublicExponent(),
            this.getPrivateExponent(),
            this.getPrimeP(),
            this.getPrimeQ(),
            this.getPrimeExponentP(),
            this.getPrimeExponentQ(),
            this.getCrtCoefficient()
         )
      );
   }

   @Override
   public BigInteger getPrimeExponentQ() {
      return this.spr_u2018_;
   }
}
