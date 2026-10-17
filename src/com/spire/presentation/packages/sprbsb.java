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

public class sprbsb extends sprkra {
   public sprije spr_u2018_;
   public sprmra spr_u2020_;
   public byte[] spr_u2026_;
   public sprije spr_u203C_;
   public PublicKey spr_u201D_;
   public String spr_u2031_;

   public String spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return this.spr_u2031_;
   }

   public void spr_u2586__u2030_/* $VF was: spr▆‰ */(PrivateKey privatekey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
      this.spr_u2512__u2030_/* $VF was: spr┒‰ */(privatekey, null);
   }

   public void spr_u2578__u2030_/* $VF was: spr╸‰ */(String s) {
      this.spr_u2031_ = s;
   }

   public boolean spr_u201C__u203B_/* $VF was: spr“※ */(String s) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
      if (!s.equals(this.spr_u2031_)) {
         return false;
      }

      Signature signature = Signature.getInstance(this.spr_u2018_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC");
      signature.initVerify(this.spr_u201D_);
      signature.update(this.spr_u2020_.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      return signature.verify(this.spr_u2026_);
   }

   public sprije spr_uFE3B__u2030_/* $VF was: spr︻‰ */() {
      return this.spr_u2018_;
   }

   public sprbsb(sprbne sprbne) {
      try {
         if (sprbne.spr_u2339_/* $VF was: spr⌹ */() != 3) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0017V\u0018L\u0010DYs)k8cY\b\nI\u0003EP\u001a"))
                  .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
                  .toString()
            );
         }

         this.spr_u2018_ = new sprije((sprbne)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
         this.spr_u2026_ = ((sprmra)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2)).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
         sprbne sprbnex;
         if ((sprbnex = (sprbne)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2339_/* $VF was: spr⌹ */() != 2) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001bq\u0014k\u001ccUW>F6']k\u0010i\\=U"))
                  .append(sprbnex.spr_u2339_/* $VF was: spr⌹ */())
                  .toString()
            );
         }

         this.spr_u2031_ = ((sprcae)sprbnex.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2327_/* $VF was: spr⌧ */();
         this.spr_u2020_ = new sprmra(sprbnex);
         sprdce sprdce = new sprdce((sprbne)sprbnex.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(new sprmra(sprdce).spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         this.spr_u203C_ = sprdce.spr_u203B__u21AE_/* $VF was: spr※↮ */();
         this.spr_u201D_ = KeyFactory.getInstance(this.spr_u203C_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC").generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new IllegalArgumentException(exception.toString());
      }
   }

   public void spr_u2122__u2030_/* $VF was: spr™‰ */(sprije sprije) {
      this.spr_u2018_ = sprije;
   }

   public sprije spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return this.spr_u203C_;
   }

   public void spr_u25A9__u2030_/* $VF was: spr▩‰ */(sprije sprije) {
      this.spr_u203C_ = sprije;
   }

   public void spr_u2512__u2030_/* $VF was: spr┒‰ */(PrivateKey privatekey, SecureRandom securerandom) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
      Signature signature = Signature.getInstance(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), "BC");
      if (securerandom != null) {
         signature.initSign(privatekey, securerandom);
      } else {
         signature.initSign(privatekey);
      }

      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprcae(this.spr_u2031_));

      try {
         signature.update(new sprpse(sprlre).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      } catch (IOException ioexception) {
         throw new SignatureException(ioexception.getMessage());
      }

      this.spr_u2026_ = signature.sign();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrexx = new sprlre();
      sprlre sprlrex = new sprlre();

      sprlre sprlrexx__local123_14;
      label14: {
         try {
            sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
         } catch (Exception exception) {
            sprlrexx__local123_14 = sprlrex;
            break label14;
         }

         sprlrexx__local123_14 = sprlrex;
      }

      sprlrexx__local123_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprcae(this.spr_u2031_));
      sprlrexx__local123_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrex));
      sprlrexx__local123_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2018_);
      sprlrexx__local123_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprmra(this.spr_u2026_));
      return new sprpse(sprlrexx__local123_14);
   }

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) {
      this.spr_u201D_ = publickey;
   }

   public sprbsb(byte[] abyte) throws IOException {
      this(spr_u232E__u2031_/* $VF was: spr⌮‱ */(abyte));
   }

   public sprbsb(String s, sprije sprije, PublicKey publickey) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
      this.spr_u2031_ = s;
      this.spr_u2018_ = sprije;
      this.spr_u201D_ = publickey;
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u215E__u2030_/* $VF was: spr⅞‰ */());
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprcae(s));

      try {
         this.spr_u2020_ = new sprmra(new sprpse(sprlre));
      } catch (IOException ioexception) {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cX\u001aE\tT\u0010O\u0017\u0000\u001cN\u001aO\u001dI\u0017GYK\u001cYC\u0000"))
               .append(ioexception.toString())
               .toString()
         );
      }
   }

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u201D_;
   }

   private sprvva spr_u215E__u2030_() throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      Object var2 = null;

      try {
         var1.write(this.spr_u201D_.getEncoded());
         var1.close();
         sprvva var5 = (new sprgle(new ByteArrayInputStream(var1.toByteArray()))).spr_u2500__uFEFF__u2014_();
         return var5;
      } catch (IOException var4) {
         throw new InvalidKeySpecException(var4.getMessage());
      }
   }


    private static  sprbne spr_u232E__u2031_(byte[] arg0) throws IOException {
        return sprbne.spr_u2531__u201C_(new sprgle(new ByteArrayInputStream(arg0)).spr_u2500__uFEFF__u2014_());
    }
}
