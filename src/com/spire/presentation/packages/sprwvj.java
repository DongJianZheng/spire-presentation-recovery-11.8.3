package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

public class sprwvj implements LoadStoreParameter {
   private final ProtectionParameter spr_u203C_;
   private final OutputStream spr_u201D_;
   private final InputStream spr_u2031_;

   public sprwvj(InputStream inputstream, char[] achar) {
      this(inputstream, new PasswordProtection(achar));
   }

   public sprwvj(OutputStream outputstream, char[] achar) {
      this(outputstream, new PasswordProtection(achar));
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      if (this.spr_u201D_ != null) {
         throw new UnsupportedOperationException(
            sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("_P]PBT[T]\u0011L^AWFVZCJU\u000fW@C\u000fB[^]PHT\u000f~ZE_D[b[CJPB\u0011_CJBJ_[")
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public ProtectionParameter getProtectionParameter() {
      return this.spr_u203C_;
   }

   public sprwvj(InputStream inputstream, ProtectionParameter protectionparameter) {
      this(inputstream, null, protectionparameter);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 2 << 3 ^ 5;
      int i2 = 4 << 4 ^ (3 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      if (this.spr_u201D_ == null) {
         throw new UnsupportedOperationException(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("esgsxwawg2{}a2v}{t|u``pv5tz`5aa}gsrw5?5|z2Zgab`fFfgwt\u007f"));
      } else {
         return this.spr_u201D_;
      }
   }

   public sprwvj(OutputStream outputstream, ProtectionParameter protectionparameter) {
      this(null, outputstream, protectionparameter);
   }

   public sprwvj(InputStream inputstream, OutputStream outputstream, ProtectionParameter protectionparameter) {
      this.spr_u2031_ = inputstream;
      this.spr_u201D_ = outputstream;
      this.spr_u203C_ = protectionparameter;
   }
}
