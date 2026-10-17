package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class sprwrg implements sprsm {
   private MessageDigest spr_u2031_;

   public sprwrg() {
      try {
         this.spr_u2031_ = MessageDigest.getInstance("SHA1");
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("KhFgG}\boAgL){Ai$\u00193\b"))
               .append(nosuchalgorithmexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_.digest();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.reset();
   }

   @Override
   public int spr_u250F_/* $VF was: spr┏ */() {
      return 2;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return sprrxj.spr_u2546__u2440_/* $VF was: spr╆⑀ */(this.spr_u2031_);
   }
}
