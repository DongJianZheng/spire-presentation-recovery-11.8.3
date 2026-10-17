package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprkpg extends sprjlg {
   private SecretKey spr_u201D_;
   private sprvng spr_u2031_ = new sprvng(new sprrul());

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      try {
         Cipher cipher;
         (cipher = this.spr_u2031_.spr_u322E__u20DE__u2327_/* $VF was: spr㈮⃞⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())).init(4, this.spr_u201D_);
         return new spreqg(sprddm, cipher.unwrap(abyte, this.spr_u2031_.spr_u2581__u2327_/* $VF was: spr▁⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */()), 3));
      } catch (InvalidKeyException invalidkeyexception) {
         throw new spryhg(sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bs\u001a6\nx\u0015w\u000f\u007f\u00076\nxC{\u0006e\u0010w\u0004sM"), invalidkeyexception);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new spryhg(sprfpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("!b,$6#$j,gbb.d-q+w*nl"), nosuchalgorithmexception);
      }
   }

   public sprkpg(sprddm sprddm, SecretKey secretkey) {
      super(sprddm);
      this.spr_u201D_ = secretkey;
   }

   public sprkpg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public sprkpg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprvng(new sprxil(s));
      return this;
   }
}
