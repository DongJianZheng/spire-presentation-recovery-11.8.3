package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprtob extends sprcrb implements sprgb {
   private int spr_uFE3B_;
   private int spr_u203B_;
   private boolean spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            return new sprmpb(super.spr_u2031_, super.spr_u201D_, this.spr_u2046_, this.spr_uFE3B_, this.spr_u2122_, this.spr_u203B_, pbekeyspec, null);
         }

         sprt sprt;
         if (this.spr_u00A7_) {
            sprt = sprvqb.spr_u257E__u2031_/* $VF was: spr╾‱ */(pbekeyspec, this.spr_u2046_, this.spr_uFE3B_, this.spr_u2122_, this.spr_u203B_);
         } else {
            sprt = sprvqb.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_u2046_, this.spr_uFE3B_, this.spr_u2122_);
         }

         return new sprmpb(super.spr_u2031_, super.spr_u201D_, this.spr_u2046_, this.spr_uFE3B_, this.spr_u2122_, this.spr_u203B_, pbekeyspec, sprt);
      } else {
         throw new InvalidKeySpecException(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(">F\u0001I\u001bA\u0013\b<M\u000e{\u0007M\u0014"));
      }
   }

   public sprtob(String s, sprtzd sprtzd, boolean i, int j, int k, int l, int i1) {
      super(s, sprtzd);
      this.spr_u00A7_ = (boolean)i;
      this.spr_u2046_ = j;
      this.spr_uFE3B_ = k;
      this.spr_u2122_ = l;
      this.spr_u203B_ = i1;
   }
}
