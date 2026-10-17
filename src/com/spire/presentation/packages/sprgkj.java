package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;

public class sprgkj extends KeyPairGenerator {
   public int spr_u201C_;
   public boolean spr_u2018_;
   public SecureRandom spr_u2020_;
   public String spr_u2026_;
   public sprftk spr_u203C_;
   public sprqal spr_u201D_;
   public Object spr_u2031_ = null;

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprkii) {
         sprkii sprkii = (sprkii)algorithmparameterspec;
         this.spr_u257F__u2440_/* $VF was: spr╿⑀ */(sprkii, securerandom);
      } else if (algorithmparameterspec instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)algorithmparameterspec;
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u203C_ = new sprftk(
            new sprqxk(
               sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(), sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         ECParameterSpec ecparameterspec;
         ECParameterSpec ecparameterspec1 = ecparameterspec = (ECParameterSpec)algorithmparameterspec;
         this.spr_u2031_ = algorithmparameterspec;
         sprgxh sprgxh;
         spreuh spreuh = sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(
            sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec1.getCurve()), ecparameterspec.getGenerator()
         );
         this.spr_u203C_ = new sprftk(new sprqxk(sprgxh, spreuh, ecparameterspec.getOrder(), BigInteger.valueOf(ecparameterspec.getCofactor())), securerandom);
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec || algorithmparameterspec instanceof sprwvh) {
         String s;
         sprgkj sprgkj;
         if (algorithmparameterspec instanceof ECGenParameterSpec) {
            s = ((ECGenParameterSpec)algorithmparameterspec).getName();
            sprgkj = this;
         } else {
            s = ((sprwvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
            sprgkj = this;
         }

         sprgkj.spr_u257F__u2440_/* $VF was: spr╿⑀ */(new sprkii(s), securerandom);
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() != null) {
         sprrxh sprrxhx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u203C_ = new sprftk(
            new sprqxk(
               sprrxhx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprrxhx.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprrxhx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprrxhx.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() == null) {
         throw new InvalidAlgorithmParameterException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("oVmO!S`Q`NdWdQ!S`PrFe\u0003cVu\u0003oL!JlSmJbJu`@\u0003rFu"));
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprmpp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\f#\u000e#\u0011'\b'\u000eb\u0013 \u0016'\u001f6\\,\u00136\\#\\\u0007?\u0012\u001d0\u001d/\u00196\u00190/2\u0019!Fb"
                  )
               )
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = 4 << 4 ^ 1;
      int l1 = 2 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`!hdZ!s`Js\u0003FFoFsBuLs\u0003oLu\u0003hMhWhBmJrFe"));
      }

      sprsil sprsil;
      sprnzk sprnzk = (sprnzk)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzuk sprzuk = (sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2031_ instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)this.spr_u2031_;
         sprekj sprekj = new sprekj(this.spr_u2026_, sprnzk, sprrxh);
         return new KeyPair(sprekj, new sprlmj(this.spr_u2026_, sprzuk, sprekj, sprrxh));
      }

      if (this.spr_u2031_ == null) {
         return new KeyPair(new sprekj(this.spr_u2026_, sprnzk), new sprlmj(this.spr_u2026_, sprzuk));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2031_;
      sprekj sprekjx = new sprekj(this.spr_u2026_, sprnzk, ecparameterspec);
      return new KeyPair(sprekjx, new sprlmj(this.spr_u2026_, sprzuk, sprekjx, ecparameterspec));
   }

   public sprgkj() {
      super("ECGOST3410-2012");
      this.spr_u201D_ = new sprqal();
      this.spr_u2026_ = "ECGOST3410-2012";
      this.spr_u201C_ = 239;
      this.spr_u2020_ = null;
      this.spr_u2018_ = false;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u201C_ = i;
      this.spr_u2020_ = securerandom;
      if (this.spr_u2031_ != null) {
         try {
            this.initialize((ECGenParameterSpec)this.spr_u2031_, securerandom);
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new InvalidParameterException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HdZ!PhYd\u0003oLu\u0003bLoEhDtQ`AmF/"));
         }
      } else {
         throw new InvalidParameterException(sprmpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0012)\u0012-\u000b,\\)\u0019;\\1\u00158\u0019l"));
      }
   }

   private void spr_u257F__u2440_(com.spire.presentation.packages.sprkii arg0, java.security.SecureRandom arg1) throws java.security.InvalidAlgorithmParameterException {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_();
      com.spire.presentation.packages.sprhfm recoveredValue1 = com.spire.presentation.packages.spralm.spr_u21A0__u2501_((com.spire.presentation.packages.sprlem)(recoveredValue0));
      com.spire.presentation.packages.sprhfm recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != null)) {
         java.security.InvalidAlgorithmParameterException recoveredValue12 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmpp.spr_u2156__u201C_((java.lang.String)(("7\u0012)\u0012-\u000b,\\!\t0\n'Fb"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_())))))).toString())));
         throw recoveredValue12;
      }
      com.spire.presentation.packages.sprxvh recoveredValue21 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_()))))), (com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprhfm)(recoveredValue2)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue2)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue2)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue2)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprhfm)(recoveredValue2)).spr_u222E__u2031_())));
      ((com.spire.presentation.packages.sprgkj)(this)).spr_u2031_ = recoveredValue21;
      com.spire.presentation.packages.sprftk recoveredValue31 = new com.spire.presentation.packages.sprftk((com.spire.presentation.packages.sprqxk)((new com.spire.presentation.packages.sprbuk((com.spire.presentation.packages.sprqxk)((new com.spire.presentation.packages.sprxrk((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_())), (com.spire.presentation.packages.sprhfm)(recoveredValue2)))), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_())), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u2444__u222B_())), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u2153__u21C6_()))))), (java.security.SecureRandom)(arg1));
      ((com.spire.presentation.packages.sprgkj)(this)).spr_u203C_ = recoveredValue31;
      com.spire.presentation.packages.sprqal recoveredValue32 = ((com.spire.presentation.packages.sprgkj)(this)).spr_u201D_;
      com.spire.presentation.packages.sprftk recoveredValue33 = ((com.spire.presentation.packages.sprgkj)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprqal)(recoveredValue32)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue33));
      ((com.spire.presentation.packages.sprgkj)(this)).spr_u2018_ = ((1 & 1) != 0);
      return;
   }
}
