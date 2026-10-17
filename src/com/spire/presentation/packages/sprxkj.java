package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;

public class sprxkj implements sprqx {
   public static final long spr_u201D_ = 1L;
   public transient spryye spr_u2031_;

   @Override
   public String toString() {
      return sprfnj.spr_u222B__u2440_/* $VF was: spr∫⑀ */(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("R/`6k9\"\u0011g#"), this.getAlgorithm(), this.spr_u2031_);
   }

   @Override
   public String getAlgorithm() {
      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle")) {
         return sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("rssDv");
      } else {
         return this.spr_u2031_ instanceof sprpxk ? "Ed448" : "Ed25519";
      }
   }

   public sprxkj(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   public sprxkj(spryye spryye) {
      this.spr_u2031_ = spryye;
   }

   @Override
   public byte[] spr_u3181__u2013_/* $VF was: sprㆁ– */() {
      return this.spr_u2031_ instanceof sprpxk ? ((sprpxk)this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */() : ((sprnuk)this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
   }

   public spryye spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return !(object instanceof PublicKey) ? false : sproze.spr_u2520__u201D_/* $VF was: spr┠” */(((PublicKey)object).getEncoded(), this.getEncoded());
      }
   }

   @Override
   public String getFormat() {
      return sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,o2c");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ instanceof sprpxk) {
         byte[] abyte2 = new byte[sprnoj.spr_u2018_.length + 57];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(sprnoj.spr_u2018_, 0, abyte1, 0, sprnoj.spr_u2018_.length);
         ((sprpxk)this.spr_u2031_).spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte1, sprnoj.spr_u2018_.length);
         return abyte1;
      } else {
         byte[] abyte3 = new byte[sprnoj.spr_u00B6_.length + 32];
         boolean flag1 = true;
         byte[] abyte = abyte3;
         System.arraycopy(sprnoj.spr_u00B6_, 0, abyte, 0, sprnoj.spr_u00B6_.length);
         ((sprnuk)this.spr_u2031_).spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, sprnoj.spr_u00B6_.length);
         return abyte;
      }
   }

   public sprxkj(byte[] abyte, byte[] abyte1) throws InvalidKeySpecException {
      int i = abyte.length;
      if (sprfnj.spr_u2031__u2444_/* $VF was: spr‱⑄ */(abyte, abyte1)) {
         if (abyte1.length - i == 57) {
            this.spr_u2031_ = new sprpxk(abyte1, i);
         } else if (abyte1.length - i == 32) {
            this.spr_u2031_ = new sprnuk(abyte1, i);
         } else {
            throw new InvalidKeySpecException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ev@7\\rN7SvCv\u0017yXc\u0017eRtXpY~DrS"));
         }
      } else {
         throw new InvalidKeySpecException(sprsod.spr_u2156__u201C_/* $VF was: spr⅖“ */("(c-\"1g#\">c.czl5vzp?a5e4k)g>"));
      }
   }


   private /* synthetic */ void spr_u2546__u233C_(sprvhm arg0) {
        byte[] byArray = arg0.spr_u2153__u21A0_().spr_u222D__u21C6_();
        if (sprtu.spr_u203C_.spr_u2327__u222E_((sprxgf)arg0.spr_u250F_().spr_u250F_())) {
            sprxkj sprxkj2 = this;
            sprxkj2.spr_u2031_ = new sprpxk(byArray);
            return;
        }
        this.spr_u2031_ = new sprnuk(byArray);
    }
}
