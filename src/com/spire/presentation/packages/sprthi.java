package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprthi extends sprodi implements sprjy {
   private boolean spr_uFE34_;
   private int spr_u2042_;
   private int spr_u2030_;
   private int spr_uFE3C_;
   private int spr_u2023_;

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            return new sprgbi(super.spr_u2031_, super.spr_u201D_, this.spr_uFE3C_, this.spr_u2023_, this.spr_u2042_, this.spr_u2030_, pbekeyspec, null);
         }

         sprbj sprbj;
         if (this.spr_uFE34_) {
            sprbj = sprjdi.spr_u257E__u2031_/* $VF was: spr╾‱ */(pbekeyspec, this.spr_uFE3C_, this.spr_u2023_, this.spr_u2042_, this.spr_u2030_);
         } else {
            sprbj = sprjdi.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_uFE3C_, this.spr_u2023_, this.spr_u2042_);
         }

         return new sprgbi(super.spr_u2031_, super.spr_u201D_, this.spr_uFE3C_, this.spr_u2023_, this.spr_u2042_, this.spr_u2030_, pbekeyspec, sprbj);
      } else {
         throw new InvalidKeySpecException(sprvco.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0005&\n<\u00024K\u001b\u000e)8 \u000e3"));
      }
   }

   public sprthi(String s, sprlem sprlem, boolean i, int j, int k, int l, int i1) {
      super(s, sprlem);
      this.spr_uFE34_ = (boolean)i;
      this.spr_uFE3C_ = j;
      this.spr_u2023_ = k;
      this.spr_u2042_ = l;
      this.spr_u2030_ = i1;
   }
}
