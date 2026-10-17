package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprald;
import com.spire.presentation.packages.spremc;
import com.spire.presentation.packages.sprflb;
import com.spire.presentation.packages.sprfpc;
import com.spire.presentation.packages.sprh;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprqzc;
import com.spire.presentation.packages.sprsdz;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprvmd;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

public class spryic extends SignatureSpi {
   private boolean spr_u00A9_;
   private sprlc spr_u2019_;
   private sprh spr_u00B6_;
   private sprqzc spr_u201C_;
   private byte spr_u2018_;
   private PSSParameterSpec spr_u2020_;
   private PSSParameterSpec spr_u2026_;
   private AlgorithmParameters spr_u203C_;
   private sprlc spr_u201D_;
   private int spr_u2031_;

   @Override
   public AlgorithmParameters engineGetParameters() {
      spryic spryic;
      if (this.spr_u203C_ == null && this.spr_u2020_ != null) {
         try {
            this.spr_u203C_ = AlgorithmParameters.getInstance(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017|\u0014"), "BC");
            this.spr_u203C_.init(this.spr_u2020_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         spryic = this;
      } else {
         spryic = this;
      }

      return spryic.spr_u203C_;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public spryic(sprh sprh, PSSParameterSpec pssparameterspec, boolean i) {
      this.spr_u00B6_ = sprh;
      this.spr_u2026_ = pssparameterspec;
      spryic spryic;
      if (pssparameterspec == null) {
         spryic = this;
         this.spr_u2020_ = PSSParameterSpec.DEFAULT;
      } else {
         spryic = this;
         this.spr_u2020_ = pssparameterspec;
      }

      spryic.spr_u201D_ = sprflb.spr_u257B__u2022_/* $VF was: spr╻• */(this.spr_u2020_.getDigestAlgorithm());
      this.spr_u2031_ = this.spr_u2020_.getSaltLength();
      this.spr_u2018_ = this.spr_u222B__u2022_/* $VF was: spr∫• */(this.spr_u2020_.getTrailerField());
      this.spr_u00A9_ = (boolean)i;
      this.spr_u2328__u2022_/* $VF was: spr⌨• */();
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (!(privatekey instanceof RSAPrivateKey)) {
         throw new InvalidKeyException(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2r\u0011w\rn\u0004cAl\u0004~An\u0012'\u000fh\u0015'\u0000'3T W\u0013n\u0017f\u0015b*b\u0018'\bi\u0012s\u0000i\u0002b"
            )
         );
      }

      this.spr_u201C_ = new sprqzc(this.spr_u00B6_, this.spr_u2019_, this.spr_u201D_, this.spr_u2031_, this.spr_u2018_);
      this.spr_u201C_.spr_u2510_/* $VF was: spr┐ */(true, spremc.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey));
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         return this.spr_u201C_.spr_u2511_/* $VF was: spr┑ */();
      } catch (sprvmd sprvmd) {
         throw new SignatureException(sprvmd.getMessage());
      }
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterException {
      if (algorithmparameterspec instanceof PSSParameterSpec) {
         PSSParameterSpec pssparameterspec = (PSSParameterSpec)algorithmparameterspec;
         if (this.spr_u2026_ != null && !sprflb.spr_u2532__u2022_/* $VF was: spr┲• */(this.spr_u2026_.getDigestAlgorithm(), pssparameterspec.getDigestAlgorithm())) {
            throw new InvalidParameterException(
               new StringBuilder()
                  .insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("_&]&B\"[\"]gB2\\3\u000f%JgZ4F)Hg"))
                  .append(this.spr_u2026_.getDigestAlgorithm())
                  .toString()
            );
         }

         if (!pssparameterspec.getMGFAlgorithm().equalsIgnoreCase(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",@'6"))
            && !pssparameterspec.getMGFAlgorithm().equals(sprm.spr_u2521_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
            throw new InvalidParameterException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)D)@0AgB&\\,\u000f J)J5N3F(AgI2A$[.@)\u000f4_\"L.I.J#"));
         }

         if (!(pssparameterspec.getMGFParameters() instanceof MGF1ParameterSpec)) {
            throw new InvalidParameterException(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u000fl\u000ep\u000f',@''\u0011f\u0013f\fb\u0015b\u0013t"));
         }

         MGF1ParameterSpec mgf1parameterspec;
         if (!sprflb.spr_u2532__u2022_/* $VF was: spr┲• */(
            (mgf1parameterspec = (MGF1ParameterSpec)pssparameterspec.getMGFParameters()).getDigestAlgorithm(), pssparameterspec.getDigestAlgorithm()
         )) {
            throw new InvalidParameterException(
               sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "K.H\"\\3\u000f&C @5F3G*\u000f!@5\u000f\nh\u0001\u000f4G(Z+KgM\"\u000f3G\"\u000f4N*JgN4\u000f!@5\u000f\u0017|\u0014\u000f7N5N*J3J5\\i"
               )
            );
         }

         sprlc sprlc;
         if ((sprlc = sprflb.spr_u257B__u2022_/* $VF was: spr╻• */(mgf1parameterspec.getDigestAlgorithm())) == null) {
            throw new InvalidParameterException(
               new StringBuilder()
                  .insert(0, sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fhAj\u0000s\u0002oAh\u000f',@''\u0005n\u0006b\u0012sAf\r`\u000eu\bs\tj['"))
                  .append(mgf1parameterspec.getDigestAlgorithm())
                  .toString()
            );
         }

         this.spr_u203C_ = null;
         this.spr_u2020_ = pssparameterspec;
         this.spr_u201D_ = sprlc;
         this.spr_u2031_ = this.spr_u2020_.getSaltLength();
         this.spr_u2018_ = this.spr_u222B__u2022_/* $VF was: spr∫• */(this.spr_u2020_.getTrailerField());
         this.spr_u2328__u2022_/* $VF was: spr⌨• */();
      } else {
         throw new InvalidParameterException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bA+Vg\u007f\u0014|\u0017N5N*J3J5|7J$\u000f4Z7_(]3J#"));
      }
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u201C_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      if (!(privatekey instanceof RSAPrivateKey)) {
         throw new InvalidKeyException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("|2_7C.J#\u000f,J>\u000f.\\gA([gNg}\u0014n\u0017].Y&[\"d\"VgF)\\3N)L\""));
      }

      this.spr_u201C_ = new sprqzc(this.spr_u00B6_, this.spr_u2019_, this.spr_u201D_, this.spr_u2031_, this.spr_u2018_);
      boolean flag = true;
      this.spr_u201C_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(spremc.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey), securerandom));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (!(publickey instanceof RSAPublicKey)) {
         throw new InvalidKeyException(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0014w\u0011k\bb\u0005'\nb\u0018'\btAi\u000esAfAU2F1r\u0003k\bd*b\u0018'\bi\u0012s\u0000i\u0002b")
         );
      }

      this.spr_u201C_ = new sprqzc(this.spr_u00B6_, this.spr_u2019_, this.spr_u201D_, this.spr_u2031_, this.spr_u2018_);
      this.spr_u201C_.spr_u2510_/* $VF was: spr┐ */(false, spremc.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey));
   }

   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("J)H.A\"h\"[\u0017N5N*J3J5\u000f2A4Z7_(]3J#"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004i\u0006n\u000fb2b\u0015W\u0000u\u0000j\u0004s\u0004uAr\u000ft\u0014w\u0011h\u0013s\u0004c")
      );
   }

   public spryic(sprh sprh, PSSParameterSpec pssparameterspec) {
      this(sprh, pssparameterspec, false);
   }

   private /* synthetic */ byte spr_u222B__u2022_(int arg0) {
        if (arg0 == 1) {
            return -68;
        }
        throw new IllegalArgumentException(sprsdz.spr_u2156__u201C_((String)"r\u000fl\u000fh\u0016iAs\u0013f\bk\u0004uAa\bb\rc"));
    }

   private /* synthetic */ void spr_u2328__u2022_() {
        if (this.spr_u00A9_) {
            spryic spryic2 = this;
            this.spr_u2019_ = new sprfpc(this, this.spr_u201D_);
            return;
        }
        this.spr_u2019_ = this.spr_u201D_;
    }
}
