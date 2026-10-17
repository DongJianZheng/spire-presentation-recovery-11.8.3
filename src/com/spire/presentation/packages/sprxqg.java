package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;

public class sprxqg implements spreg {
   public final sprkxg spr_u2020_;
   public final java.security.Signature spr_u2026_;
   public final sprsm spr_u203C_;
   public final sprvbh spr_u201D_;
   public final java.security.PublicKey spr_u2031_;

   @Override
   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u201D_.spr_u2595__u2013_/* $VF was: spr▕– */();
   }

   public sprxqg(sprkxg sprkxg, sprvbh sprvbh, PublicKey publickey, Signature signature, sprsm sprsm) {
      this.spr_u2020_ = sprkxg;
      this.spr_u201D_ = sprvbh;
      this.spr_u2031_ = publickey;
      this.spr_u2026_ = signature;
      this.spr_u203C_ = sprsm;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         if (this.spr_u2031_ instanceof RSAPublicKey) {
            int i = (((RSAPublicKey)this.spr_u2031_).getModulus().bitLength() + 7) / 8;
            if (abyte.length < i) {
               byte[] abyte2 = new byte[i];
               boolean flag = true;
               byte[] abyte1 = abyte2;
               System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
               return this.spr_u2026_.verify(abyte1);
            }
         }

         if (sprkxg.spr_u2512__u2326_/* $VF was: spr┒⌦ */(this.spr_u2020_) == 22) {
            this.spr_u2026_.update(this.spr_u203C_.spr_u2525_/* $VF was: spr┥ */());
            return this.spr_u2026_.verify(abyte);
         } else {
            return this.spr_u2026_.verify(abyte);
         }
      } catch (SignatureException signatureexception) {
         throw new spreah(
            new StringBuilder()
               .insert(0, sprrgda.spr_u2156__u201C_/* $VF was: spr⅖“ */("~+j'g +1de} y,m<+6b\"e$\u007f0y 1e"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public int spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return sprkxg.spr_u2512__u2326_/* $VF was: spr┒⌦ */(this.spr_u2020_);
   }

   @Override
   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return sprkxg.spr_u258E__u2326_/* $VF was: spr▎⌦ */(this.spr_u2020_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return sprkxg.spr_u2512__u2326_/* $VF was: spr┒⌦ */(this.spr_u2020_) == 22 ? this.spr_u203C_.spr_u233C_/* $VF was: spr⌼ */() : sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(this.spr_u2026_);
   }
}
