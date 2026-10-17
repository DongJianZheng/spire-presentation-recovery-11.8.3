package com.spire.presentation.packages;

import java.security.PrivateKey;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprzck implements sprgq {
   private final PrivateKey spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprrr spr_u201D_;
   private SecretKey spr_u2031_ = null;

   public static sprdtj spr_u232B__u2440_/* $VF was: spr⌫⑀ */(PrivateKey privatekey, byte[] abyte) {
      return new sprdtj(privatekey, abyte);
   }

   public sprzck(PrivateKey privatekey, byte[] abyte, sprrr sprrr) {
      this.spr_u2026_ = privatekey;
      this.spr_u201D_ = sprrr;
      this.spr_u203C_ = abyte;
   }

   @Override
   public byte[] spr_u3028__u2013_/* $VF was: spr〨– */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      try {
         Cipher cipher = this.spr_u201D_.spr_u2121_/* $VF was: spr℡ */(sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u001bn\u0006v\np8T;U\u001cu\u000e\u000fz\u000b"));
         cipher.init(4, this.spr_u2026_, new sprzgi(this.spr_u203C_));
         this.spr_u2031_ = (SecretKey)cipher.unwrap(abyte, sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("iY{"), 3);
         Cipher cipher1 = this.spr_u201D_.spr_u2121_/* $VF was: spr℡ */(sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\fp"));
         cipher1.init(2, this.spr_u2031_, sprvwj.spr_u2243__u2444_/* $VF was: spr≃⑄ */(abyte2, 128));
         return cipher1.doFinal(abyte1);
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fs\boM\u007fZy\\<CyQ<ZyKs^yZyL"));
      } else {
         return this.spr_u2031_.getEncoded();
      }
   }
}
