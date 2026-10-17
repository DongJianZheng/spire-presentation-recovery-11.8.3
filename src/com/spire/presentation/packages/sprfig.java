package com.spire.presentation.packages;

import java.security.Signature;
import java.security.SignatureException;

public class sprfig extends sprijg implements sprbi {
   private Signature spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean spr_u2517_/* $VF was: spr┗ */(byte[] abyte, byte[] abyte1) {
      boolean flag;
      try {
         try {
            this.spr_u2031_.update(abyte);
            flag = this.spr_u2031_.verify(abyte1);
         } catch (SignatureException signatureexception) {
            throw new sprtig(
               new StringBuilder()
                  .insert(0, sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("oPiMz\\cGd\beJ~IcFcFm\bxI}\byAmFk\\\u007fZo\u0012*"))
                  .append(signatureexception.getMessage())
                  .toString(),
               signatureexception
            );
         }
      } catch (Throwable throwable) {
         try {
            this.spr_u2031_.verify(abyte1);
         } catch (Exception exception1) {
            throw throwable;
         }

         throw throwable;
      }

      try {
         this.spr_u2031_.verify(abyte1);
         return flag;
      } catch (Exception exception) {
         return flag;
      }
   }

   public sprfig(sprddm sprddm, Signature signature, Signature signature1) {
      super(sprddm, signature);
      this.spr_u2031_ = signature1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      boolean flag;
      try {
         flag = super.spr_u2519_/* $VF was: spr┙ */(abyte);
      } catch (Throwable throwable) {
         try {
            this.spr_u2031_.verify(abyte);
         } catch (Exception exception1) {
            throw throwable;
         }

         throw throwable;
      }

      try {
         this.spr_u2031_.verify(abyte);
         return flag;
      } catch (Exception exception) {
         return flag;
      }
   }
}
