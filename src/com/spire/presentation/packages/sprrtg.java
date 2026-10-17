package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;
import javax.crypto.Cipher;

public class sprrtg implements sprce {
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final boolean spr_u201D_;
   private final Cipher spr_u2031_;
   public final com.spire.presentation.packages.sprlbh spr_u2020_;

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      try {
         return new sprpsg(
            this.spr_u201D_,
            outputstream,
            this.spr_u2031_,
            sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(this.spr_u2020_), this.spr_u2026_),
            this.spr_u203C_,
            sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(this.spr_u2020_),
            sprlbh.spr_u2540__u232B_/* $VF was: spr╀⌫ */(this.spr_u2020_),
            sprlbh.spr_u2449__u232B_/* $VF was: spr⑉⌫ */(this.spr_u2020_)
         );
      } catch (Exception exception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u00132\u001f?\u0018s\t<]#\u000f<\u001e6\u000e ] \t!\u00182\u0010i]"))
               .append(exception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return null;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.getBlockSize();
   }

   @Override
   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   @Override
   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return sprlbh.spr_u2449__u232B_/* $VF was: spr⑉⌫ */(this.spr_u2020_);
   }

   @Override
   public int spr_u21AE__u00AC_/* $VF was: spr↮¬ */() {
      return sprlbh.spr_u2540__u232B_/* $VF was: spr╀⌫ */(this.spr_u2020_);
   }

   public sprrtg(sprlbh sprlbh, byte[] abyte) throws sprtqg {
      this.spr_u2020_ = sprlbh;
      this.spr_u201D_ = abyte.length == sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh));
      sprrtg sprrtg;
      if (this.spr_u201D_) {
         this.spr_u2026_ = abyte;
         byte[] abyte3 = new byte[sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */((byte)sprlbh.spr_u2540__u232B_/* $VF was: spr╀⌫ */(sprlbh))];
         boolean flag = true;
         this.spr_u203C_ = abyte3;
         SecureRandom securerandom = sprlbh.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         sprrtg = this;
         securerandom.nextBytes(this.spr_u203C_);
      } else {
         byte[][] abyte1;
         byte[][] abyte2 = abyte1 = sprsgm.spr_u224B__u2500_/* $VF was: spr≋─ */(abyte, sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh), sprlbh.spr_u2540__u232B_/* $VF was: spr╀⌫ */(sprlbh));
         sprrtg = this;
         this.spr_u2026_ = abyte1[0];
         this.spr_u203C_ = abyte2[1];
      }

      this.spr_u2031_ = sprlbh.spr_u322F__u20E0__u2326_/* $VF was: spr㈯⃠⌦ */(sprlbh)
         .spr_u2529__u2326_/* $VF was: spr┩⌦ */(sprlbh.spr_u250E__u2326_/* $VF was: spr┎⌦ */(sprlbh), sprlbh.spr_u2540__u232B_/* $VF was: spr╀⌫ */(sprlbh));
   }
}
