package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;

public class sprwpj implements sprvs {
   public transient spryye spr_u201D_;
   public static final long spr_u2031_ = 1L;

   @Override
   public String getAlgorithm() {
      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle")) {
         return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013~\u0003");
      } else {
         return this.spr_u201D_ instanceof sprlnk ? "X448" : "X25519";
      }
   }

   @Override
   public String toString() {
      return sprfnj.spr_u222B__u2440_/* $VF was: spr∫⑀ */(sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0010>\t5\u0006|.9\u001c"), this.getAlgorithm(), this.spr_u201D_);
   }

   public spryye spr_u2158__u233C_/* $VF was: spr⅘⌼ */() {
      return this.spr_u201D_;
   }

   public sprwpj(byte[] abyte, byte[] abyte1) throws InvalidKeySpecException {
      int i = abyte.length;
      if (sprfnj.spr_u2031__u2444_/* $VF was: spr‱⑄ */(abyte, abyte1)) {
         if (abyte1.length - i == 56) {
            this.spr_u201D_ = new sprlnk(abyte1, i);
         } else if (abyte1.length - i == 32) {
            this.spr_u201D_ = new sprwgk(abyte1, i);
         } else {
            throw new InvalidKeySpecException(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("9[<\u001a _2\u001a/[?[kT$NkH.Y$]%S8_/"));
         }
      } else {
         throw new InvalidKeySpecException(sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017=\u0012|\u000e9\u001c|\u0001=\u0011=E2\n(E.\u0000?\n;\u000b5\u00169\u0001"));
      }
   }

   @Override
   public BigInteger spr_u2536__u2013_/* $VF was: spr┶– */() {
      byte[] abyte;
      sproze.spr_u201C__u222C_/* $VF was: spr“∬ */(abyte = this.spr_u215A__u2013_/* $VF was: spr⅚– */());
      return new BigInteger(1, abyte);
   }

   public sprwpj(spryye spryye) {
      this.spr_u201D_ = spryye;
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u201D_ instanceof sprlnk) {
         byte[] abyte2 = new byte[sprnoj.spr_u201C_.length + 56];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(sprnoj.spr_u201C_, 0, abyte1, 0, sprnoj.spr_u201C_.length);
         ((sprlnk)this.spr_u201D_).spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte1, sprnoj.spr_u201C_.length);
         return abyte1;
      } else {
         byte[] abyte3 = new byte[sprnoj.spr_u00AE_.length + 32];
         boolean flag1 = true;
         byte[] abyte = abyte3;
         System.arraycopy(sprnoj.spr_u00AE_, 0, abyte, 0, sprnoj.spr_u00AE_.length);
         ((sprwgk)this.spr_u201D_).spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, sprnoj.spr_u00AE_.length);
         return abyte;
      }
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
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
   public byte[] spr_u215A__u2013_/* $VF was: spr⅚– */() {
      return this.spr_u201D_ instanceof sprlnk ? ((sprlnk)this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */() : ((sprwgk)this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
   }

   public sprwpj(sprvhm sprvhm) {
      this.spr_u2546__u233C_/* $VF was: spr╆⌼ */(sprvhm);
   }

   @Override
   public String getFormat() {
      return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0014~\nr");
   }


   private /* synthetic */ void spr_u2546__u233C_(sprvhm arg0) {
        byte[] byArray = arg0.spr_u2153__u21A0_().spr_u222D__u21C6_();
        if (sprtu.spr_u2031_.spr_u2327__u222E_((sprxgf)arg0.spr_u250F_().spr_u250F_())) {
            sprwpj sprwpj2 = this;
            sprwpj2.spr_u201D_ = new sprlnk(byArray);
            return;
        }
        this.spr_u201D_ = new sprwgk(byArray);
    }
}
