package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprvab extends sprqhb {
   private SecretKey spr_u201D_;
   private sprlxa spr_u2031_ = new sprlxa(new sprkvd());

   public sprvab spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprlxa(new spritd(provider));
      return this;
   }

   public sprvab spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public sprvab(sprije sprije, SecretKey secretkey) {
      super(sprije);
      this.spr_u201D_ = secretkey;
   }

   @Override
   public spreya spr_u251C_/* $VF was: spr├ */(sprije sprije, byte[] abyte) throws sprmfb {
      try {
         Cipher cipher;
         (cipher = this.spr_u2031_.spr_u2524__u203B_/* $VF was: spr┤※ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())).init(4, this.spr_u201D_);
         return new sprgib(sprije, cipher.unwrap(abyte, this.spr_u2031_.spr_u2534__u203B_/* $VF was: spr┴※ */(sprije.spr_u250F_/* $VF was: spr┏ */()), 3));
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprmfb(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011:\u0003\u007f\u00131\f>\u00166\u001e\u007f\u00131Z2\u001f,\t>\u001d:T"), invalidkeyexception);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprmfb(sprtjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\nDL^KL\u0002D\u000f\n\nF\fE\u0019C\u001fB\u0006\u0004"), nosuchalgorithmexception);
      }
   }
}
