package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

public class sprksh extends sprvph implements RSAPrivateCrtKey {
   private BigInteger spr_u00B6_;
   public static final long spr_u2020_const = 7834723820638524718L;
   private BigInteger spr_u201C_;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;

   public sprksh(RSAPrivateCrtKey rsaprivatecrtkey) {
      this.spr_u2026_ = rsaprivatecrtkey.getModulus();
      this.spr_u2020_ = rsaprivatecrtkey.getPublicExponent();
      this.spr_u2031_ = rsaprivatecrtkey.getPrivateExponent();
      this.spr_u2018_ = rsaprivatecrtkey.getPrimeP();
      this.spr_u00B6_ = rsaprivatecrtkey.getPrimeQ();
      this.spr_u201D_ = rsaprivatecrtkey.getPrimeExponentP();
      this.spr_u203C_ = rsaprivatecrtkey.getPrimeExponentQ();
      this.spr_u201C_ = rsaprivatecrtkey.getCrtCoefficient();
   }

   @Override
   public BigInteger getPrimeQ() {
      return this.spr_u00B6_;
   }

   public sprksh(sprctm sprctm) {
      this.spr_u2026_ = sprctm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2020_ = sprctm.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u2031_ = sprctm.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
      this.spr_u2018_ = sprctm.spr_u253D__u21C7_/* $VF was: spr┽⇇ */();
      this.spr_u00B6_ = sprctm.spr_u3004__u21C7_/* $VF was: spr〄⇇ */();
      this.spr_u201D_ = sprctm.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */();
      this.spr_u203C_ = sprctm.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */();
      this.spr_u201C_ = sprctm.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */();
   }

   @Override
   public BigInteger getPrimeExponentQ() {
      return this.spr_u203C_;
   }

   public sprksh(RSAPrivateCrtKeySpec rsaprivatecrtkeyspec) {
      this.spr_u2026_ = rsaprivatecrtkeyspec.getModulus();
      this.spr_u2020_ = rsaprivatecrtkeyspec.getPublicExponent();
      this.spr_u2031_ = rsaprivatecrtkeyspec.getPrivateExponent();
      this.spr_u2018_ = rsaprivatecrtkeyspec.getPrimeP();
      this.spr_u00B6_ = rsaprivatecrtkeyspec.getPrimeQ();
      this.spr_u201D_ = rsaprivatecrtkeyspec.getPrimeExponentP();
      this.spr_u203C_ = rsaprivatecrtkeyspec.getPrimeExponentQ();
      this.spr_u201C_ = rsaprivatecrtkeyspec.getCrtCoefficient();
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

   public sprksh(sprkhk sprkhk) {
      super(sprkhk);
      this.spr_u2020_ = sprkhk.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u2018_ = sprkhk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      this.spr_u00B6_ = sprkhk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u201D_ = sprkhk.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
      this.spr_u203C_ = sprkhk.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
      this.spr_u201C_ = sprkhk.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   @Override
   public BigInteger getPrimeExponentP() {
      return this.spr_u201D_;
   }

   @Override
   public BigInteger getCrtCoefficient() {
      return this.spr_u201C_;
   }

   @Override
   public BigInteger getPrimeP() {
      return this.spr_u2018_;
   }

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   public sprksh(sprcom sprcom) throws IOException {
      this(sprctm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()));
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] getEncoded() {
      return sprjij.spr_u322E__u20DE__u222E_/* $VF was: spr㈮⃞∮ */(
         new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_),
         new sprctm(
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
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019k\n\u0018\u001bJ\"N*L.\u0018\bj\u001f\u0018\u0000]2")).append(s);
      stringbuffer.append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u00052\u00052\u00052\u00052\u00052\u0005\u007fJvP~Pa\u001f2"))
         .append(this.getModulus().toString(16))
         .append(s);
      stringbuffer.append(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018k\u0018;M)T\"[k]3H$V.V?\u0002k")).append(this.getPublicExponent().toString(16)).append(s);
      stringbuffer.append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u00052U`LdDf@2@jU}KwKf\u001f2")).append(this.getPrivateExponent().toString(16)).append(s);
      stringbuffer.append(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018k\u0018k\u0018k\u0018k\u0018k\u0018kH9Q&]\u001b\u0002k"))
         .append(this.getPrimeP().toString(16))
         .append(s);
      stringbuffer.append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u00052\u00052\u00052\u00052\u00052\u00052U`L\u007f@C\u001f2"))
         .append(this.getPrimeQ().toString(16))
         .append(s);
      stringbuffer.append(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018k\u0018kH9Q&]\u000e@;W%]%L\u001b\u0002k"))
         .append(this.getPrimeExponentP().toString(16))
         .append(s);
      stringbuffer.append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u00052\u00052U`L\u007f@W]bJ|@|QC\u001f2"))
         .append(this.getPrimeExponentQ().toString(16))
         .append(s);
      stringbuffer.append(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018k\u0018k[9L\bW.^-Q(Q.V?\u0002k")).append(this.getCrtCoefficient().toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public String getFormat() {
      return sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("uYfA\u0006*");
   }
}
