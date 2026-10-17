package com.spire.presentation.packages;

public class spropca {
   private static final long spr_u00B6_ = -27273042329609L;
   private static final long spr_u201C_ = -27273042329603L;
   private long spr_u2018_ = 0L;
   private static final long spr_u2020_ = -27273042329608L;
   private static final long spr_u2026_ = -27273042329602L;
   private long spr_u203C_ = 0L;
   private static final long spr_u201D_ = -27273042329611L;
   private static final long spr_u2031_ = -27273042329610L;

   public long spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn sprwvn, long i, byte[] abyte) {
      long j = i;
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = j;
      long[] a = along1;
      this.spr_u244A__u2156_/* $VF was: spr⑊⅖ */(sprwvn, a, abyte);
      j = a[0];
      return sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(
         sprwvn, sprfsca.spr_u00B6_, -27273042329608L, sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(sprwvn, sprfsca.spr_u2046_, j, -27273042329602L, this.spr_u2018_), 0L
      );
   }

   public long spr_u2590__u2155_/* $VF was: spr▐⅕ */(sprwvn sprwvn, long i, byte[] abyte) {
      return sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(sprwvn, sprfsca.spr_u2046_, i, -27273042329603L, this.spr_u203C_);
   }

   public long spr_uFE3B__u2156_/* $VF was: spr︻⅖ */(sprwvn sprwvn, long i, byte[] abyte) {
      return sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(sprwvn, sprfsca.spr_u2046_, i, -27273042329602L, this.spr_u2018_);
   }

   public long spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn sprwvn, long i, byte[] abyte) {
      long j = i;
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = j;
      long[] a = along1;
      this.spr_u244A__u2156_/* $VF was: spr⑊⅖ */(sprwvn, a, abyte);
      j = a[0];
      return sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(
         sprwvn, sprfsca.spr_u00B6_, -27273042329609L, sprepr.spr_u322B__u20E1__u253D_/* $VF was: spr㈫⃡┽ */(sprwvn, sprfsca.spr_u2046_, j, -27273042329603L, this.spr_u203C_), 0L
      );
   }

   private void spr_u244A__u2156_(sprwvn geometry, long[] coordinate, byte[] flags) {
      byte lowModeMask = 3;
      byte highModeMask = 12;
      byte allModeBits = (byte)(lowModeMask | highModeMask);
      long current = coordinate[0];
      if (current >= -27273042329600L) return;
      int flagIndex = (int)(-27273042329600L - current - 1L);
      byte flag = (byte)(flags[flagIndex] & allModeBits);
      if (flag == 0) return;

      byte lowMode = (byte)(flag & lowModeMask);
      byte highMode = (byte)(flag & highModeMask);
      if (lowMode != 0) {
         long lowFactor = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u203C_,
            sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, -27273042329602L, 0L, -27273042329603L),
            sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, -27273042329603L, 1L, -27273042329602L), 1L);
         if (lowMode == 1) {
            coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, coordinate[0], lowFactor, 1L);
         } else if (lowMode == 2) {
            long intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, this.spr_u2018_, 0L, coordinate[0]);
            long transformed = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, intermediate, lowFactor, 1L);
            coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, this.spr_u2018_, 0L, transformed);
         } else {
            long intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, this.spr_u2018_, 1L, 2L);
            intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, coordinate[0], 0L, intermediate);
            intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, intermediate, intermediate, 1L);
            coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, intermediate, intermediate, 0L);
         }
      }
      if (highMode == 0) return;
      long highFactor = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u203C_,
         sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, -27273042329603L, 0L, -27273042329602L),
         sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, -27273042329602L, 1L, -27273042329603L), 1L);
      if (highMode == 4) {
         coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, coordinate[0], highFactor, 1L);
         return;
      }
      if (highMode == 8) {
         long intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, this.spr_u203C_, 0L, coordinate[0]);
         intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, intermediate, highFactor, 1L);
         coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, this.spr_u203C_, 0L, intermediate);
         return;
      }
      long intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, this.spr_u203C_, 1L, 2L);
      intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, coordinate[0], 0L, intermediate);
      intermediate = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u2046_, intermediate, intermediate, 1L);
      coordinate[0] = sprepr.spr_u322B__u20E1__u253D_(geometry, sprfsca.spr_u00B6_, intermediate, intermediate, 0L);
   }

   public spropca(long i, long j) {
      this.spr_u2018_ = i;
      this.spr_u203C_ = j;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
