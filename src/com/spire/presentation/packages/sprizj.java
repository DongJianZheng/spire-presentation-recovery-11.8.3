package com.spire.presentation.packages;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class sprizj implements sproz {
   private final SecureRandom spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private final sprrr spr_u2031_;

   @Override
   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2520_/* $VF was: spr┠ */(byte[] abyte) {
      byte[] abyte2 = new byte[16];
      boolean flag1 = true;
      this.spr_u203C_ = abyte2;
      this.spr_u2026_.nextBytes(this.spr_u203C_);
      byte[] abyte1 = new byte[12];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2026_.nextBytes(this.spr_u201D_);

      try {
         SecretKeySpec secretkeyspec = new SecretKeySpec(this.spr_u203C_, spruxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZUH"));
         Cipher cipher = this.spr_u2031_.spr_u2121_/* $VF was: spr℡ */(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002-\f"));
         cipher.init(1, secretkeyspec, sprvwj.spr_u2243__u2444_/* $VF was: spr≃⑄ */(this.spr_u201D_, 128));
         return cipher.doFinal(abyte);
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u203C_;
   }

   private sprizj(java.security.SecureRandom arg0, com.spire.presentation.packages.sprrr arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
   }

   public sprizj(java.security.SecureRandom arg0, com.spire.presentation.packages.sprrr arg1, com.spire.presentation.packages.sprhbk arg2) {
      this((java.security.SecureRandom)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
   }
}
