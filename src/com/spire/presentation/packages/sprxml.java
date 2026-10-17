package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;

public class sprxml implements sprnp {
   public final javax.crypto.Cipher spr_u203C_;
   public final sprddm spr_u201D_;
   public final spryfl spr_u2031_;

   public sprxml(spryfl spryfl, sprddm sprddm, Cipher cipher) {
      this.spr_u2031_ = spryfl;
      this.spr_u201D_ = sprddm;
      this.spr_u203C_ = cipher;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_uFE34__u2013_/* $VF was: spr︴– */() {
      byte[] abyte = new byte[0];
      boolean flag = true;
      return abyte;
   }

   @Override
   public OutputStream spr_u21C7__u2013_/* $VF was: spr⇇– */() {
      return new sprigl(this.spr_u203C_);
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new sprsvj(inputstream, this.spr_u203C_);
   }
}
