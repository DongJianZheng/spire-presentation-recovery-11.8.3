package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfEncryptionKeySize;

// $VF: synthetic class
public class spredq {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[PdfEncryptionKeySize.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[PdfEncryptionKeySize.Key_40_Bit.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[PdfEncryptionKeySize.Key_128_Bit.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[PdfEncryptionKeySize.Key_256_Bit.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
