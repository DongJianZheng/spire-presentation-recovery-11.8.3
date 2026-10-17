package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

public class sprlnj extends sprcoj implements RSAPrivateCrtKey {
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   public static final long spr_u203C_const = 7834723820638524718L;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;

   @Override
   public int hashCode() {
      return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode() ^ this.getPrivateExponent().hashCode();
   }

   @Override
   public BigInteger getPrimeP() {
      return this.spr_u201D_;
   }

   @Override
   public String getFormat() {
      return sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013t\u0000l`\u0007");
   }

   @Override
   public BigInteger getPublicExponent() {
      return this.spr_u2018_;
   }

   public sprlnj(RSAPrivateCrtKey rsaprivatecrtkey) {
      super(
         new sprkhk(
            rsaprivatecrtkey.getModulus(),
            rsaprivatecrtkey.getPublicExponent(),
            rsaprivatecrtkey.getPrivateExponent(),
            rsaprivatecrtkey.getPrimeP(),
            rsaprivatecrtkey.getPrimeQ(),
            rsaprivatecrtkey.getPrimeExponentP(),
            rsaprivatecrtkey.getPrimeExponentQ(),
            rsaprivatecrtkey.getCrtCoefficient()
         )
      );
      this.spr_u2031_ = rsaprivatecrtkey.getModulus();
      this.spr_u2018_ = rsaprivatecrtkey.getPublicExponent();
      this.spr_u2020_ = rsaprivatecrtkey.getPrivateExponent();
      this.spr_u201D_ = rsaprivatecrtkey.getPrimeP();
      this.spr_u201C_ = rsaprivatecrtkey.getPrimeQ();
      this.spr_u203C_ = rsaprivatecrtkey.getPrimeExponentP();
      this.spr_u2026_ = rsaprivatecrtkey.getPrimeExponentQ();
      this.spr_u00B6_ = rsaprivatecrtkey.getCrtCoefficient();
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

   public sprlnj(sprctm sprctm) {
      this(sprbjj.spr_u203C_, sprctm);
   }

   @Override
   public BigInteger getPrimeExponentQ() {
      return this.spr_u2026_;
   }

   public sprlnj(RSAPrivateCrtKeySpec rsaprivatecrtkeyspec) {
      super(
         new sprkhk(
            rsaprivatecrtkeyspec.getModulus(),
            rsaprivatecrtkeyspec.getPublicExponent(),
            rsaprivatecrtkeyspec.getPrivateExponent(),
            rsaprivatecrtkeyspec.getPrimeP(),
            rsaprivatecrtkeyspec.getPrimeQ(),
            rsaprivatecrtkeyspec.getPrimeExponentP(),
            rsaprivatecrtkeyspec.getPrimeExponentQ(),
            rsaprivatecrtkeyspec.getCrtCoefficient()
         )
      );
      this.spr_u2031_ = rsaprivatecrtkeyspec.getModulus();
      this.spr_u2018_ = rsaprivatecrtkeyspec.getPublicExponent();
      this.spr_u2020_ = rsaprivatecrtkeyspec.getPrivateExponent();
      this.spr_u201D_ = rsaprivatecrtkeyspec.getPrimeP();
      this.spr_u201C_ = rsaprivatecrtkeyspec.getPrimeQ();
      this.spr_u203C_ = rsaprivatecrtkeyspec.getPrimeExponentP();
      this.spr_u2026_ = rsaprivatecrtkeyspec.getPrimeExponentQ();
      this.spr_u00B6_ = rsaprivatecrtkeyspec.getCrtCoefficient();
   }

   @Override
   public BigInteger getPrimeExponentP() {
      return this.spr_u203C_;
   }

   public sprlnj(sprddm sprddm, sprctm sprctm) {
      super(
         sprddm,
         new sprkhk(
            sprctm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */(),
            sprctm.spr_u2157__uFE34_/* $VF was: spr⅗︴ */(),
            sprctm.spr_u257C__u21C7_/* $VF was: spr╼⇇ */(),
            sprctm.spr_u253D__u21C7_/* $VF was: spr┽⇇ */(),
            sprctm.spr_u3004__u21C7_/* $VF was: spr〄⇇ */(),
            sprctm.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */(),
            sprctm.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */(),
            sprctm.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */()
         )
      );
      this.spr_u2031_ = sprctm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2018_ = sprctm.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u2020_ = sprctm.spr_u257C__u21C7_/* $VF was: spr╼⇇ */();
      this.spr_u201D_ = sprctm.spr_u253D__u21C7_/* $VF was: spr┽⇇ */();
      this.spr_u201C_ = sprctm.spr_u3004__u21C7_/* $VF was: spr〄⇇ */();
      this.spr_u203C_ = sprctm.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */();
      this.spr_u2026_ = sprctm.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */();
      this.spr_u00B6_ = sprctm.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */();
   }

   public sprlnj(sprcom sprcom) throws IOException {
      this(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */(), sprctm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */()));
   }

   public sprlnj(sprkhk sprkhk) {
      super(sprkhk);
      this.spr_u2018_ = sprkhk.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u201D_ = sprkhk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      this.spr_u201C_ = sprkhk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u203C_ = sprkhk.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
      this.spr_u2026_ = sprkhk.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
      this.spr_u00B6_ = sprkhk.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   public sprlnj(sprddm sprddm, sprkhk sprkhk) {
      super(sprddm, sprkhk);
      this.spr_u2018_ = sprkhk.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      this.spr_u201D_ = sprkhk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      this.spr_u201C_ = sprkhk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u203C_ = sprkhk.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
      this.spr_u2026_ = sprkhk.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
      this.spr_u00B6_ = sprkhk.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("fEu6dd]`UbQ6wD`6\u007fsM6o"))
         .append(sprgij.spr_u254B__u233E_/* $VF was: spr╋⌾ */(this.getModulus()))
         .append("]")
         .append(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("od"))
         .append(sprgij.spr_u2546__u233E_/* $VF was: spr╆⌾ */(this.getPublicExponent()))
         .append("]")
         .append(s);
      stringbuffer.append(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00146\u00146\u00146\u00146\u00146\u00146YyPcXcG,\u0014"))
         .append(this.getModulus().toString(16))
         .append(s);
      stringbuffer.append(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001fc\u001fcO6]/V \u001f&G3P-Z-Ky\u001f"))
         .append(this.getPublicExponent().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public byte[] getEncoded() {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprcoj)(this)).spr_u2018_;
      com.spire.presentation.packages.sprctm recoveredValue10 = new com.spire.presentation.packages.sprctm((java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getModulus())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPublicExponent())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPrivateExponent())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPrimeP())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPrimeQ())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPrimeExponentP())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getPrimeExponentQ())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlnj)(this)).getCrtCoefficient())));
      byte[] recoveredValue11 = com.spire.presentation.packages.sprjij.spr_u322E__u20DE__u222E_((com.spire.presentation.packages.sprddm)(recoveredValue0), (com.spire.presentation.packages.sprco)(recoveredValue10));
      return (byte[])(recoveredValue11);
   }

   @Override
   public BigInteger getCrtCoefficient() {
      return this.spr_u00B6_;
   }

   @Override
   public BigInteger getPrimeQ() {
      return this.spr_u201C_;
   }
}
