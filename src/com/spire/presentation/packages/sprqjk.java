package com.spire.presentation.packages;

import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class sprqjk implements sprux {
   private final MessageDigest spr_u201D_;
   private final MessageDigest spr_u2031_;

   public sprqjk(sprrr sprrr) throws NoSuchProviderException, NoSuchAlgorithmException {
      this.spr_u2031_ = sprrr.spr_u25A8__u2013_/* $VF was: spr▨– */("SHA-1");

      MessageDigest messagedigest;
      sprqjk sprqjk;
      label14: {
         try {
            messagedigest = sprrr.spr_u25A8__u2013_/* $VF was: spr▨– */("MD5");
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            messagedigest = null;
            sprqjk = this;
            break label14;
         }

         sprqjk = this;
      }

      this.spr_u201D_ = messagedigest;
   }

   @Override
   public boolean spr_u3004__uFEFF__u2014_/* $VF was: spr〄﻿— */(byte[] abyte, byte[] abyte1) {
      this.spr_u2031_.update(abyte, 0, abyte.length);
      byte[] abyte2;
      if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2 = this.spr_u2031_.digest(), abyte1)) {
         if (abyte1[0] == 0 && abyte1[1] == 0 && abyte1[2] == 0 && abyte1[3] == 0) {
            this.spr_u201D_.update(abyte, 0, abyte.length);
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);

            try {
               this.spr_u201D_.digest(abyte2, 4, this.spr_u201D_.getDigestLength());
            } catch (DigestException digestexception) {
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, sprmpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015,\b'\u000e,\u001d.\\ \t$\u001a'\u000eb\b-\\1\u0011#\u0010.Fb"))
                     .append(digestexception.getMessage())
                     .toString(),
                  digestexception
               );
            }

            return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte1);
         } else {
            return false;
         }
      } else {
         return true;
      }
   }
}
