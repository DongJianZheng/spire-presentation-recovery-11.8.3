package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprpzj extends AlgorithmParametersSpi {
   private String spr_u201D_;
   private ECParameterSpec spr_u2031_;

   @Override
   public String engineToString() {
      return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("$]AN\u0000l\u0000s\u0004j\u0004l\u0012");
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         sprcgm sprcgm;
         if (this.spr_u2031_ == null) {
            sprcgm = new sprcgm(sprpen.spr_u2031_);
         } else if (this.spr_u201D_ != null) {
            sprcgm = new sprcgm(sprqpj.spr_u2522__u2022_/* $VF was: spr┢• */(this.spr_u201D_));
         } else {
            sprrxh sprrxh = sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_);
            sprhfm sprhfm = new sprhfm(
               sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               new sprfim(sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(), false),
               sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
               sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */()
            );
            sprcgm = new sprcgm(sprhfm);
         }

         return sprcgm.spr_u2018_/* $VF was: spr‘ */();
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(
                  0,
                  sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "R\u000fl\u000fh\u0016iAw\u0000u\u0000j\u0004s\u0004u\u0012'\u0007h\u0013j\u0000sAn\u000f' k\u0006h\u0013n\u0015o\fW\u0000u\u0000j\u0004s\u0004u\u0012'\u000ee\u000bb\u0002s['"
                  )
               )
               .append(s)
               .toString()
         );
      }
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.engineInit(abyte, "ASN.1");
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (algorithmparameterspec instanceof ECGenParameterSpec) {
         ECGenParameterSpec ecgenparameterspec = (ECGenParameterSpec)algorithmparameterspec;
         sprqw sprqw = sprsci.spr_u203B_;
         sprhfm sprhfm = sprdbk.spr_u215D__u2440_/* $VF was: spr⅝⑀ */(ecgenparameterspec, sprqw);
         if (null == sprhfm) {
            throw new InvalidParameterSpecException(
               new StringBuilder()
                  .insert(0, sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\">\u0002k\u0013h\u0004>\u000f\u007f\f{Ap\u000ejAl\u0004}\u000ey\u000fw\u001b{\u0005$A"))
                  .append(ecgenparameterspec.getName())
                  .toString()
            );
         }

         this.spr_u201D_ = ecgenparameterspec.getName();
         ECParameterSpec ecparameterspec = sprnlj.spr_u257D__u233E_/* $VF was: spr╽⌾ */(sprhfm);
         this.spr_u2031_ = new sprxvh(
            this.spr_u201D_,
            ecparameterspec.getCurve(),
            ecparameterspec.getGenerator(),
            ecparameterspec.getOrder(),
            BigInteger.valueOf(ecparameterspec.getCofactor())
         );
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         sprpzj sprpzj;
         if (algorithmparameterspec instanceof sprxvh) {
            this.spr_u201D_ = ((sprxvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
            sprpzj = this;
         } else {
            sprpzj = this;
            this.spr_u201D_ = null;
         }

         sprpzj.spr_u2031_ = (ECParameterSpec)algorithmparameterspec;
      } else {
         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(
                  0,
                  sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "F\r`\u000eu\bs\tj1f\u0013f\fb\u0015b\u0013T\u0011b\u0002'\u0002k\u0000t\u0012'\u000fh\u0015'\u0013b\u0002h\u0006i\b}\u0004c['"
                  )
               )
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         sprcgm sprcgm = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         sprgxh sprgxh = sprnlj.spr_u2440__u233E_/* $VF was: spr⑀⌾ */(sprsci.spr_u203B_, sprcgm);
         if (sprcgm.spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
            sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */());
            this.spr_u201D_ = sprnhm.spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem);
            if (this.spr_u201D_ == null) {
               this.spr_u201D_ = sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
            }
         }

         this.spr_u2031_ = sprnlj.spr_u232D__u233E_/* $VF was: spr⌭⌾ */(sprcgm, sprgxh);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(
                  0,
                  sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "4p\np\u000ei\u000f>\u0004p\u0002q\u0005{\u0005>\u0011\u007f\u0013\u007f\f{\u0015{\u0013mAx\u000el\f\u007f\u0015>\bpA_\ry\u000el\bj\ts1\u007f\u0013\u007f\f{\u0015{\u0013mAq\u0003t\u0004}\u0015$A"
                  )
               )
               .append(s)
               .toString()
         );
      }
   }

   @Override
   public <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> oclass) throws InvalidParameterSpecException {
      if (!ECParameterSpec.class.isAssignableFrom(oclass) && oclass != AlgorithmParameterSpec.class) {
         if (ECGenParameterSpec.class.isAssignableFrom(oclass)) {
            if (this.spr_u201D_ != null) {
               sprlem sprlem;
               if ((sprlem = sprqpj.spr_u2522__u2022_/* $VF was: spr┢• */(this.spr_u201D_)) != null) {
                  return (T)(new ECGenParameterSpec(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
               }

               return (T)(new ECGenParameterSpec(this.spr_u201D_));
            }

            sprlem sprlemx;
            if ((sprlemx = sprqpj.spr_u2540__u233E_/* $VF was: spr╀⌾ */(sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(this.spr_u2031_))) != null) {
               return (T)(new ECGenParameterSpec(sprlemx.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
            }
         }

         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(
                  0,
                  sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "B\"' k\u0006h\u0013n\u0015o\fW\u0000u\u0000j\u0004s\u0004u\u0012'\u0002f\u000fi\u000esAd\u000ei\u0017b\u0013sAs\u000e'"
                  )
               )
               .append(oclass.getName())
               .toString()
         );
      } else {
         return (T)this.spr_u2031_;
      }
   }
}
