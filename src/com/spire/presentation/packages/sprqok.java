package com.spire.presentation.packages;

import java.io.IOException;

public class sprqok {
   private final byte[] spr_u2020_;
   private final int spr_u2026_;
   private final byte[] spr_u203C_;
   private final long spr_u201D_;
   private final byte[] spr_u2031_;

   public static sprqok spr_u322C__u20DD__u2440_/* $VF was: spr㈬⃝⑀ */(Object object, int i, int j) throws IOException {
      if (object instanceof sprqok) {
         return (sprqok)object;
      }

      sprqik sprqikx;
      sprqik sprqikx__local18_14 = sprqikx = sprqik.spr_u2339__u2444_/* $VF was: spr⌹⑄ */(object);
      int k = sprqikx__local18_14.spr_u2021__u2440_/* $VF was: spr‡⑀ */();
      byte[] abyte = sprqikx__local18_14.spr_u257D__u2440_/* $VF was: spr╽⑀ */(20);
      long l = sprqikx__local18_14.spr_u2339__u2440_/* $VF was: spr⌹⑀ */();
      byte[] abyte1 = null;
      if (l > 0L) {
         abyte1 = sprqikx__local18_14.spr_u2449__u2444_/* $VF was: spr⑉⑄ */((int)(j + l), (int)(j + l + 8L));
      }

      int i1 = sprqikx__local18_14.spr_u251F__u2440_/* $VF was: spr┟⑀ */();
      sprqikx__local18_14.spr_u251F__u2440_/* $VF was: spr┟⑀ */();
      byte[] abyte2 = sprqikx__local18_14.spr_u257D__u2440_/* $VF was: spr╽⑀ */(i - (sprqikx__local18_14.spr_u2021__u2440_/* $VF was: spr‡⑀ */() - k));
      return new sprqok(abyte, l, i1, abyte2, abyte1);
   }

   public byte[] spr_u2326__u222C_/* $VF was: spr⌦∬ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   public byte[] spr_u251E__u2440_/* $VF was: spr┞⑀ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprqok(byte[] abyte, long i, int j, byte[] abyte1, byte[] abyte2) {
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
   }

   public byte[] spr_u2595__u2013_/* $VF was: spr▕– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = (2 ^ 5) << 4;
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

   public int spr_u232B__u232C_/* $VF was: spr⌫⌬ */() {
      return this.spr_u2026_;
   }
}
