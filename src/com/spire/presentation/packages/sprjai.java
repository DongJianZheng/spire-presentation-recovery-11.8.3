package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

public class sprjai extends sprqqe {
   public sprddm spr_u2018_;
   public String spr_u2020_;
   public sprddm spr_u2026_;
   public PublicKey spr_u203C_;
   public sprdye spr_u201D_;
   public byte[] spr_u2031_;

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) {
      this.spr_u203C_ = publickey;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmxx = new sprrvm();
      sprrvm sprrvmx = new sprrvm();

      sprrvm sprrvmxx__local33_14;
      label14: {
         try {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
         } catch (Exception exception) {
            sprrvmxx__local33_14 = sprrvmx;
            break label14;
         }

         sprrvmxx__local33_14 = sprrvmx;
      }

      sprrvmxx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprnrm(this.spr_u2020_));
      sprrvmxx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx));
      sprrvmxx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      sprrvmxx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprdye(this.spr_u2031_));
      return new sprcen(sprrvmxx__local33_14);
   }

   public void spr_u2578__u2030_/* $VF was: spr╸‰ */(String s) {
      this.spr_u2020_ = s;
   }

   public void spr_u2586__u2030_/* $VF was: spr▆‰ */(PrivateKey privatekey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
      this.spr_u2512__u2030_/* $VF was: spr┒‰ */(privatekey, null);
   }

   public void spr_u244A__u233E_/* $VF was: spr⑊⌾ */(sprddm sprddm) {
      this.spr_u2018_ = sprddm;
   }

   public sprjai(String s, sprddm sprddm, PublicKey publickey) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
      this.spr_u2020_ = s;
      this.spr_u2026_ = sprddm;
      this.spr_u203C_ = publickey;
      sprrvm sprrvm;
      (sprrvm = new sprrvm()).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprnrm(s));

      try {
         this.spr_u201D_ = new sprdye(new sprcen(sprrvm));
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f%y8j)s2t}\u007f3y2~4t::6\u007f$ }"))
               .append(ioexception.toString())
               .toString()
         );
      }
   }

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u203C_;
   }

   public sprddm spr_uFE3B__u2030_/* $VF was: spr︻‰ */() {
      return this.spr_u2026_;
   }

   public sprddm spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return this.spr_u2018_;
   }

   public void spr_u2512__u2030_/* $VF was: spr┒‰ */(PrivateKey privatekey, SecureRandom securerandom) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
      Signature signature = Signature.getInstance(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC");
      if (securerandom != null) {
         signature.initSign(privatekey, securerandom);
      } else {
         signature.initSign(privatekey);
      }

      sprrvm sprrvm;
      (sprrvm = new sprrvm()).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprnrm(this.spr_u2020_));

      try {
         signature.update(new sprcen(sprrvm).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      } catch (IOException ioexception) {
         throw new SignatureException(ioexception.getMessage());
      }

      this.spr_u2031_ = signature.sign();
   }

   public String spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u201C__u203B_/* $VF was: spr“※ */(String s) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
      if (!s.equals(this.spr_u2020_)) {
         return false;
      }

      Signature signature = Signature.getInstance(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC");
      signature.initVerify(this.spr_u203C_);
      signature.update(this.spr_u201D_.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      return signature.verify(this.spr_u2031_);
   }

   public sprjai(byte[] abyte) throws IOException {
      this(spr_u232E__u2031_/* $VF was: spr⌮‱ */(abyte));
   }

   public sprjai(sprszm sprszm) {
      try {
         if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 3) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("RPM_WW_\u001ehnp\u007fx\u001e\u0013MRD^\u0017\u0001"))
                  .append(sprszm.spr_u2339_/* $VF was: spr⌹ */())
                  .toString()
            );
         }

         this.spr_u2026_ = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
         this.spr_u2031_ = ((sprdye)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(2)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         sprszm sprszmx;
         if ((sprszmx = (sprszm)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2339_/* $VF was: spr⌹ */() != 2) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("s3l<v4~}J\u0016[\u001e:uv8tt }"))
                  .append(sprszmx.spr_u2339_/* $VF was: spr⌹ */())
                  .toString()
            );
         }

         this.spr_u2020_ = ((sprupm)sprszmx.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2327_/* $VF was: spr⌧ */();
         this.spr_u201D_ = new sprdye(sprszmx);
         sprvhm sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszmx.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(new sprdye(sprvhm).spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         this.spr_u2018_ = sprvhm.spr_u250F_/* $VF was: spr┏ */();
         this.spr_u203C_ = KeyFactory.getInstance(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC").generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new IllegalArgumentException(exception.toString());
      }
   }

   public void spr_u2542__u233C_/* $VF was: spr╂⌼ */(sprddm sprddm) {
      this.spr_u2026_ = sprddm;
   }

   private sprxgf spr_u215E__u2030_() throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      Object var2 = null;

      try {
         var1.write(this.spr_u203C_.getEncoded());
         var1.close();
         sprxgf var5 = (new sprrzm(new ByteArrayInputStream(var1.toByteArray()))).spr_u2500__uFEFF__u2014_();
         return var5;
      } catch (IOException var4) {
         throw new InvalidKeySpecException(var4.getMessage());
      }
   }

   private static com.spire.presentation.packages.sprszm spr_u232E__u2031_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprrzm recoveredValue3 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])(arg0)))));
      com.spire.presentation.packages.sprxgf recoveredValue4 = ((com.spire.presentation.packages.sprrzm)(recoveredValue3)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue5 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      return (com.spire.presentation.packages.sprszm)(recoveredValue5);
   }
}
