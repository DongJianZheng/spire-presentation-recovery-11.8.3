package com.spire.presentation.packages;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.PublicKey;

public class sprbtj implements PublicKey {
   private final byte[] spr_u203C_;
   private final sprddm spr_u201D_;
   private final sprigm spr_u2031_;

   @Override
   public String getAlgorithm() {
      return sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/^\u001eC\u0018H\u000bJ!C\u0013");
   }

   public sprbtj(PublicKey publickey, sprigm sprigm, MessageDigest messagedigest) {
      this(sprigm, sprmdi.spr_u254B__u233C_/* $VF was: spr╋⌼ */(messagedigest.getAlgorithm()), messagedigest.digest(publickey.getEncoded()));
   }

   @Override
   public byte[] getEncoded() {
      try {
         return new sprvhm(new sprddm(sprjv.spr_u222C_), new sprydn(this.spr_u2031_, this.spr_u201D_, this.spr_u203C_)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@@TLYK\u0015ZZ\u000eP@VAQK\u0015MZCEAFGAK\u0015EPW\u000f\u000e"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public String getFormat() {
      return sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\b_\u0016S");
   }

   public sprbtj(sprigm sprigm, sprddm sprddm, byte[] abyte) {
      this.spr_u2031_ = sprigm;
      this.spr_u201D_ = sprddm;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public sprbtj(sprydn sprydn) {
      this(sprydn.spr_u2528__u2502_/* $VF was: spr┨│ */(), sprydn.spr_u2520__u222B_/* $VF was: spr┠∫ */(), sprydn.spr_u2595__u21C6_/* $VF was: spr▕⇆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }
}
