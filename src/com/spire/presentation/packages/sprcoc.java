package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprcoc extends sprcrb {
   private int spr_u2122_;

   public sprcoc(String s, int i) {
      super(s, sprm.spr_u2510_);
      this.spr_u2122_ = i;
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            throw new InvalidKeySpecException(
               sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001a\u001b\u0000\u0001\u001d\u000fS\u001a\u0016\u0019\u0006\u0001\u0001\r\u0017H\u0000\t\u001f\u001c")
            );
         }

         if (pbekeyspec.getIterationCount() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(s+u,u.yxu,y*},u7rx\u007f7i6hxn=m-u*y<&x"))
                  .append(pbekeyspec.getIterationCount())
                  .toString()
            );
         }

         if (pbekeyspec.getKeyLength() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0,
                     sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0003\u0007\u0000\u0001\u0007\u0001\u0005\rS\u0003\u0016\u0011S\u0004\u0016\u0006\u0014\u001c\u001bH\u0001\r\u0002\u001d\u001a\u001a\u0016\fIH"
                     )
                  )
                  .append(pbekeyspec.getKeyLength())
                  .toString()
            );
         }

         if (pbekeyspec.getPassword().length == 0) {
            throw new IllegalArgumentException(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l9o+k7n<<=q(h!"));
         }

         byte b0 = 1;
         int i = pbekeyspec.getKeyLength();
         byte b1 = -1;
         sprt sprt = sprvqb.spr_u00A9__u2022_/* $VF was: spr©• */(pbekeyspec, this.spr_u2122_, b0, i);
         return new sprmpb(this.spr_u2031_, this.spr_u201D_, this.spr_u2122_, b0, i, b1, pbekeyspec, sprt);
      } else {
         throw new InvalidKeySpecException(sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001d\u001e\u0012\u0004\u001a\fS#\u0016\u0011 \u0018\u0016\u000b"));
      }
   }
}
