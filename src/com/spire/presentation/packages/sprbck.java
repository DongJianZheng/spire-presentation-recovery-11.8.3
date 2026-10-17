package com.spire.presentation.packages;

import java.security.Provider;
import java.security.interfaces.ECPublicKey;

public class sprbck extends sprlvj {
   private sprrr spr_u2031_;

   public spryhk spr_u233E__u2444_/* $VF was: spr⌾⑄ */(sprwgh sprwgh, ECPublicKey ecpublickey, ECPublicKey ecpublickey1) {
      sprrvj sprrvj = null;
      if (ecpublickey1 != null) {
         sprrvj = new sprrvj(ecpublickey1, this.spr_u2031_);
      }

      return super.spr_u215F__u2440_/* $VF was: spr⅟⑀ */(sprwgh, new sprfzj(ecpublickey, this.spr_u2031_), sprrvj);
   }

   public sprbck spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprxil(s);
      return this;
   }

   

   public spryhk spr_u251B__u2440_/* $VF was: spr┛⑀ */(sprwgh sprwgh, ECPublicKey ecpublickey) {
      return this.spr_u233E__u2444_/* $VF was: spr⌾⑄ */(sprwgh, ecpublickey, null);
   }

   public sprbck spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprkhi(provider);
      return this;
   }


   private sprbck(com.spire.presentation.packages.sprmq arg0, com.spire.presentation.packages.sprnjh arg1, com.spire.presentation.packages.sprrr arg2) {
      super((com.spire.presentation.packages.sprmq)(arg0), (com.spire.presentation.packages.sprnjh)(arg1));
      this.spr_u2031_ = arg2;
      return;
   }

   public sprbck(com.spire.presentation.packages.sprmq arg0, com.spire.presentation.packages.sprnjh arg1) {
      com.spire.presentation.packages.sprrul recoveredValue1 = new com.spire.presentation.packages.sprrul();
      this((com.spire.presentation.packages.sprmq)(arg0), (com.spire.presentation.packages.sprnjh)(arg1), (com.spire.presentation.packages.sprrr)(recoveredValue1));
      return;
   }
}
