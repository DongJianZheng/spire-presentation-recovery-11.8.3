package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprktm extends sprxgf {
   private final int spr_u2020_;
   public static final sprqbn spr_u2026_ = new sprpym(sprktm.class, 2);
   public static final int spr_u203C_ = -1;
   public static final int spr_u201D_ = 255;
   private final byte[] spr_u2031_;

   public int spr_u253B__u2500_/* $VF was: spr┻─ */() {
      int i;
      if ((i = this.spr_u2031_.length - this.spr_u2020_) <= 4 && (i != 4 || 0 == (this.spr_u2031_[this.spr_u2020_] & 128))) {
         return spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u2031_, this.spr_u2020_, 255);
      } else {
         throw new ArithmeticException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7#8^GP?\u001e\u0002\u0015\u0011\u0015\u0004P\u0019\u0005\u0002P\u0019\u0016V\u0000\u0019\u0003\u001f\u0004\u001f\u0006\u0013P\u001f\u001e\u0002P\u0004\u0011\u0018\u0017\u0013"
            )
         );
      }
   }

   public static sprktm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprktm) {
         return (sprktm)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprktm)spr_u2026_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007(\u0001)\u0006/\f!B#\u00104\r4B/\ff\u0005#\u0016\u000f\f5\u0016'\f%\u0007|B"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001f\u001c\u001a\u0015\u0011\u0011\u001aP\u0019\u0012\u001c\u0015\u0015\u0004V\u0019\u0018P\u0011\u0015\u00029\u0018\u0003\u0002\u0011\u0018\u0013\u0013JV"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public boolean spr_u2021__u232E_/* $VF was: spr‡⌮ */(BigInteger biginteger) {
      return null != biginteger
         && spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u2031_, this.spr_u2020_, -1) == biginteger.intValue()
         && this.spr_u2540_/* $VF was: spr╀ */().equals(biginteger);
   }

   public static int spr_u222B__u2501_/* $VF was: spr∫━ */(byte[] abyte, int i, int j) {
      int k = abyte.length;
      int l = Math.max(i, k - 4);
      int i1 = abyte[l] & j;

      while (++l < k) {
         i1 = i1 << 8 | abyte[l] & 255;
      }

      return i1;
   }

   public sprktm(byte[] abyte, boolean i) {
      if (spr_u252D__u2501_/* $VF was: spr┭━ */(abyte)) {
         throw new IllegalArgumentException(sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f'\u000e \r4\u000f#\u0006f\u000b(\u0016#\u0005#\u0010"));
      }

      this.spr_u2031_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
      this.spr_u2020_ = spr_uFE3C__u2501_/* $VF was: spr︼━ */(abyte);
   }

   public static boolean spr_u252D__u2501_/* $VF was: spr┭━ */(byte[] abyte) {
      switch (abyte.length) {
         case 0:

            return true;
         case 1:
            return false;
         default:
            return abyte[0] == abyte[1] >> 7
               && !sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(
                  spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0013\u0019\u001dX\u0003\u0006\u0019\u0004\u0015X\u0000\u0005\u001d\u0019\u0014\u0013\u001cX\u0003\u0013\u0013\u0003\u0002\u001f\u0004\u000f^\u0017\u0003\u0018AX\u0011\u001a\u001c\u0019\u0007)\u0005\u0018\u0003\u0017\u0016\u0013/\u001f\u001e\u0002\u0015\u0011\u0015\u0004"
                  )
               );
      }
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public long spr_u251B__u2501_/* $VF was: spr┛━ */() {
      if (this.spr_u2031_.length - this.spr_u2020_ > 8) {
         throw new ArithmeticException(sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0015,hSf+(\u0016#\u0005#\u0010f\r3\u0016f\r B*\r(\u0005f\u0010'\f!\u0007"));
      } else {
         return spr_u2339__u2501_/* $VF was: spr⌹━ */(this.spr_u2031_, this.spr_u2020_, -1);
      }
   }

   public sprktm(byte[] abyte) {
      this(abyte, true);
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprktm)) {
         return false;
      }

      sprktm sprktm = (sprktm)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprktm.spr_u2031_);
   }

   public static long spr_u2339__u2501_/* $VF was: spr⌹━ */(byte[] abyte, int i, int j) {
      int k = abyte.length;
      int l = Math.max(i, k - 8);
      long i1 = abyte[l] & j;

      while (++l < k) {
         i1 = i1 << 8 | abyte[l] & 0xFF;
      }

      return i1;
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return new BigInteger(this.spr_u2031_);
   }

   public static sprktm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprktm(abyte, false);
   }

   public static int spr_uFE3C__u2501_/* $VF was: spr︼━ */(byte[] abyte) {
      int i = 0;
      int j = abyte.length - 1;
      int k = i;

      while (k < j && abyte[i] == abyte[i + 1] >> 7) {
         k = ++i;
      }

      return i;
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public int spr_u2122__u232E_/* $VF was: spr™⌮ */() {
      if (this.spr_u2031_.length - this.spr_u2020_ > 4) {
         throw new ArithmeticException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1%>XAV9\u0018\u0004\u0013\u0017\u0013\u0002V\u001f\u0003\u0004V\u001f\u0010P\u001f\u001e\u0002P\u0004\u0011\u0018\u0017\u0013"
            )
         );
      } else {
         return spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u2031_, this.spr_u2020_, -1);
      }
   }

   public boolean spr_u2508__u232E_/* $VF was: spr┈⌮ */(int i) {
      return this.spr_u2031_.length - this.spr_u2020_ <= 4 && spr_u222B__u2501_/* $VF was: spr∫━ */(this.spr_u2031_, this.spr_u2020_, -1) == i;
   }

   public static sprktm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprktm)spr_u2026_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public sprktm(BigInteger biginteger) {
      this.spr_u2031_ = biginteger.toByteArray();
      this.spr_u2020_ = 0;
   }

   @Override
   public String toString() {
      return this.spr_u2540_/* $VF was: spr╀ */().toString();
   }

   public boolean spr_u2476__u2501_/* $VF was: spr⑶━ */(long i) {
      return this.spr_u2031_.length - this.spr_u2020_ <= 8 && spr_u2339__u2501_/* $VF was: spr⌹━ */(this.spr_u2031_, this.spr_u2020_, -1) == i;
   }

   public sprktm(long i) {
      this.spr_u2031_ = BigInteger.valueOf(i).toByteArray();
      this.spr_u2020_ = 0;
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 2, this.spr_u2031_);
   }

   public BigInteger spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */() {
      return new BigInteger(1, this.spr_u2031_);
   }
}
