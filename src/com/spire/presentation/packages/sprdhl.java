package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.SecretKey;

public class sprdhl extends sprkhi implements sprmz {
   @Override
   public sprnng spr_u322B__u20E1__u2013_/* $VF was: spr㈫⃡– */(sprddm sprddm, PrivateKey privatekey) {
      return new sprujl(sprddm, privatekey).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_);
   }

   public sprdhl(Provider provider) {
      super(provider);
   }

   @Override
   public sprajg spr_u2551__u2013_/* $VF was: spr║– */(sprddm sprddm, PrivateKey privatekey) {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return new sprajg(sprddm, privatekey).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_);
   }

   @Override
   public sprjlg spr_u2592__u2013_/* $VF was: spr▒– */(sprddm sprddm, SecretKey secretkey) {
      return new sprkpg(sprddm, secretkey).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_);
   }

   @Override
   public sprtlg spr_u233B__u00AC_/* $VF was: spr⌻¬ */(sprddm sprddm, PrivateKey privatekey, byte[] abyte, byte[] abyte1) {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      return new sprtlg(sprddm, privatekey, abyte, abyte1).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_);
   }
}
