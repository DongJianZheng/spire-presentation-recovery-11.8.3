package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprqvg extends sprxgf {
   private final int spr_u2026_;
   private final byte[] spr_u203C_;
   private static final sprqvg[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprywm(sprqvg.class, 10);

   public boolean spr_u2021__u232E_/* $VF was: spr‡⌮ */(BigInteger biginteger) {
      return null != biginteger
         && sprktm.spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u203C_, this.spr_u2026_, -1) == biginteger.intValue()
         && this.spr_u2540_/* $VF was: spr╀ */().equals(biginteger);
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprqvg)) {
         return false;
      }

      sprqvg sprqvg = (sprqvg)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprqvg.spr_u203C_);
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return new BigInteger(this.spr_u203C_);
   }

   public sprqvg(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u007fO|_c[e_u\u001a|ObN1Xt\u001a\u007fU\u007f\u0017\u007f_v[eSg_"));
      }

      this.spr_u203C_ = BigInteger.valueOf(i).toByteArray();
      this.spr_u2026_ = 0;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
   }

   public sprqvg(byte[] abyte) {
      this(abyte, true);
   }

   public boolean spr_u2508__u232E_/* $VF was: spr┈⌮ */(int i) {
      return this.spr_u203C_.length - this.spr_u2026_ <= 4 && sprktm.spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u203C_, this.spr_u2026_, -1) == i;
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 10, this.spr_u203C_);
   }

   public sprqvg(BigInteger biginteger) {
      if (biginteger.signum() < 0) {
         throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA}Bm]i[mK(B}\\|\u000fjJ(AgA%AmHi[aYm"));
      }

      this.spr_u203C_ = biginteger.toByteArray();
      this.spr_u2026_ = 0;
   }

   public sprqvg(byte[] abyte, boolean i) {
      if (sprktm.spr_u252D__u2501_/* $VF was: spr┭━ */(abyte)) {
         throw new IllegalArgumentException(sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|[}\\~H|_u\u001atTdWtHpNt^"));
      }

      if (0 != (abyte[0] & 128)) {
         throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA}Bm]i[mK(B}\\|\u000fjJ(AgA%AmHi[aYm"));
      }

      this.spr_u203C_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
      this.spr_u2026_ = sprktm.spr_uFE3C__u2501_/* $VF was: spr︼━ */(abyte);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u203C_.length);
   }

   public int spr_u2122__u232E_/* $VF was: spr™⌮ */() {
      if (this.spr_u203C_.length - this.spr_u2026_ > 4) {
         throw new ArithmeticException(sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{Bt?\u000b1\u007f\u007fO|_c[e_u\u001a~Oe\u001a~\\1S\u007fN1HpTv_"));
      } else {
         return sprktm.spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u203C_, this.spr_u2026_, -1);
      }
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static sprqvg spr_u222B__u232D_/* $VF was: spr∫⌭ */(byte[] abyte, boolean i) {
      if (abyte.length > 1) {
         return new sprqvg(abyte, (boolean)i);
      }

      if (abyte.length == 0) {
         throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("jFzEjZn\\jL\u000f`N{\u000frJz@(CmAo[`"));
      }

      int j;
      if ((j = abyte[0] & 255) >= spr_u201D_.length) {
         return new sprqvg(abyte, (boolean)i);
      }

      sprqvg sprqvg;
      if ((sprqvg = spr_u201D_[j]) == null) {
         sprqvg = spr_u201D_[j] = new sprqvg(abyte, (boolean)i);
      }

      return sprqvg;
   }

   public static sprqvg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprqvg) {
         return (sprqvg)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprqvg)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u007fY~^xTv\u001atHcUc\u001axT1]tNXTbNpTr_+\u001a"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("aCdJoNd\u000fgMbJk[(Ff\u000foJ|ff\\|NfLm\u0015("))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   static {
      sprqvg[] asprqvg = new sprqvg[12];
      boolean flag = true;
      spr_u201D_ = asprqvg;
   }

   public static sprqvg spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprqvg)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }
}
