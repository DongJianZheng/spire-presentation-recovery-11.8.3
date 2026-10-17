package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

public class spreqb extends sprynb implements RSAPrivateCrtKey {
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   public static final long spr_u201D_const = 7834723820638524718L;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private BigInteger spr_u201D_;

   @Override
   public String getFormat() {
      return sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f,\f4l_");
   }

   public spreqb(RSAPrivateCrtKeySpec rsaprivatecrtkeyspec) {
      this.spr_u2031_ = rsaprivatecrtkeyspec.getModulus();
      this.spr_u201D_ = rsaprivatecrtkeyspec.getPublicExponent();
      this.spr_u203C_ = rsaprivatecrtkeyspec.getPrivateExponent();
      this.spr_u2026_ = rsaprivatecrtkeyspec.getPrimeP();
      this.spr_u201C_ = rsaprivatecrtkeyspec.getPrimeQ();
      this.spr_u2018_ = rsaprivatecrtkeyspec.getPrimeExponentP();
      this.spr_u2020_ = rsaprivatecrtkeyspec.getPrimeExponentQ();
      this.spr_u00B6_ = rsaprivatecrtkeyspec.getCrtCoefficient();
   }

   public spreqb(RSAPrivateCrtKey rsaprivatecrtkey) {
      this.spr_u2031_ = rsaprivatecrtkey.getModulus();
      this.spr_u201D_ = rsaprivatecrtkey.getPublicExponent();
      this.spr_u203C_ = rsaprivatecrtkey.getPrivateExponent();
      this.spr_u2026_ = rsaprivatecrtkey.getPrimeP();
      this.spr_u201C_ = rsaprivatecrtkey.getPrimeQ();
      this.spr_u2018_ = rsaprivatecrtkey.getPrimeExponentP();
      this.spr_u2020_ = rsaprivatecrtkey.getPrimeExponentQ();
      this.spr_u00B6_ = rsaprivatecrtkey.getCrtCoefficient();
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   public spreqb(sprlbe sprlbe) {
      this.spr_u2031_ = sprlbe.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u201D_ = sprlbe.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u203C_ = sprlbe.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
      this.spr_u2026_ = sprlbe.spr_u253D__u21C7_/* $VF was: spr┽⇇ */();
      this.spr_u201C_ = sprlbe.spr_u3004__u21C7_/* $VF was: spr〄⇇ */();
      this.spr_u2018_ = sprlbe.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */();
      this.spr_u2020_ = sprlbe.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */();
      this.spr_u00B6_ = sprlbe.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */();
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
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("n/l#,5g6c4c2m4"));
      stringbuffer.append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u001c&o7=\u000e9\u0006;\u0002o$\u001d3o,*\u001e")).append(s);
      stringbuffer.append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\"f\"f\"f\"f\"f\"+m\"w*w58f")).append(this.getModulus().toString(16)).append(s);
      stringbuffer.append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("GoGo\u0017:\u0005#\u000e,G*\u001f?\b!\u0002!\u0013uG"))
         .append(this.getPublicExponent().toString(16))
         .append(s);
      stringbuffer.append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\"fr4k0c2gfg>r)l#l28f")).append(this.getPrivateExponent().toString(16)).append(s);
      stringbuffer.append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("GoGoGoGoGoGoG?\u0015&\n*7uG")).append(this.getPrimeP().toString(16)).append(s);
      stringbuffer.append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\"f\"f\"f\"f\"f\"fr4k+g\u00178f")).append(this.getPrimeQ().toString(16)).append(s);
      stringbuffer.append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("GoGoG?\u0015&\n*\"7\u0017 \t*\t;7uG")).append(this.getPrimeExponentP().toString(16)).append(s);
      stringbuffer.append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\"f\"fr4k+g\u0003z6m(g(v\u00178f")).append(this.getPrimeExponentQ().toString(16)).append(s);
      stringbuffer.append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("GoGoG,\u0015;$ \u0002)\u0001&\u0004&\u0002!\u0013uG"))
         .append(this.getCrtCoefficient().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   public spreqb(sprisc sprisc) {
      super(sprisc);
      this.spr_u201D_ = sprisc.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u2026_ = sprisc.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      this.spr_u201C_ = sprisc.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u2018_ = sprisc.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
      this.spr_u2020_ = sprisc.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
      this.spr_u00B6_ = sprisc.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   @Override
   public BigInteger getPrimeP() {
      return this.spr_u2026_;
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
   public BigInteger getPrimeExponentQ() {
      return this.spr_u2020_;
   }

   public spreqb(sprmke sprmke) throws IOException {
      this(sprlbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()));
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u201D_;
   }

   @Override
   public BigInteger getPrimeQ() {
      return this.spr_u201C_;
   }

   @Override
   public BigInteger getCrtCoefficient() {
      return this.spr_u00B6_;
   }

   @Override
   public BigInteger getPrimeExponentP() {
      return this.spr_u2018_;
   }
}
