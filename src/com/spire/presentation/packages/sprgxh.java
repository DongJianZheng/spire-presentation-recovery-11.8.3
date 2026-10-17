package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

public abstract class sprgxh {
   public static final int spr_u00A7_ = 7;
   public sprlsh spr_u2046_;
   public BigInteger spr_u2122_;
   public static final int spr_u2021_ = 6;
   public static final int spr_u2022_ = 5;
   public sprlsh spr_u00AE_;
   public static final int spr_u00A9_ = 4;
   public int spr_u2019_ = 0;
   public static final int spr_u00B6_ = 3;
   public sprjd spr_u201C_;
   public sprpg spr_u2018_ = null;
   public sprfe spr_u2020_ = null;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public BigInteger spr_u2031_;

   public int spr_u257C__u203C_/* $VF was: spr╼‼ */() {
      return this.spr_u2019_;
   }

   public void spr_u250E__u233C_/* $VF was: spr┎⌼ */(spreuh[] aspreuh, int i, int j, sprlsh sprlsh) {
      this.spr_u2013__u233C_/* $VF was: spr–⌼ */(aspreuh, i, j);
      switch (this.spr_u257C__u203C_/* $VF was: spr╼‼ */()) {
         case 0:
         case 5:

            if (sprlsh != null) {
               throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0-d+0dy+cda%{-sdq+edv\"q-y!7'x+e ~*v0r7"));
            }

            return;
         default:
            sprlsh[] asprlsh1 = new sprlsh[j];
            int j2 = 1;
            sprlsh[] asprlsh = asprlsh1;
            int[] aint1 = new int[j];
            j2 = 1;
            int[] aint = aint1;
            int k = 0;
            int l;
            int j1 = l = 0;

            for (; j1 < j; j1 = ++l) {
               spreuh spreuhx = aspreuh[i + l];
               if (null != spreuhx && (sprlsh != null || !spreuhx.spr_u2019__u203C_/* $VF was: spr’‼ */())) {
                  asprlsh[k] = spreuhx.spr_u2533__u203C_/* $VF was: spr┳‼ */(0);
                  int i2 = k;
                  j2 = i + l;
                  k++;
                  aint[i2] = j2;
               }
            }

            if (k != 0) {
               sprmvh.spr_u2444__u233B_/* $VF was: spr⑄⌻ */(asprlsh, 0, k, sprlsh);

               for (int k1 = l = 0; k1 < k; k1 = l) {
                  int i1;
                  int l1 = i1 = aint[l];
                  spreuh spreuh = aspreuh[i1].spr_u253D__u233C_/* $VF was: spr┽⌼ */(asprlsh[l]);
                  l++;
                  aspreuh[l1] = spreuh;
               }
            }
      }
   }

   public sprpg spr_u257D__u203B_/* $VF was: spr╽※ */() {
      return this.spr_u2018_;
   }

   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u2031_;
   }

   public abstract spreuh spr_u2509__u233B_/* $VF was: spr┉⌻ */(sprlsh sprlsh, sprlsh sprlsh2, sprlsh[] asprlsh);

   public spreuh spr_u2103__u203B_/* $VF was: spr℃※ */(BigInteger biginteger, BigInteger biginteger1) {
      spreuh spreuh;
      if (!(spreuh = this.spr_u2595__u203B_/* $VF was: spr▕※ */(biginteger, biginteger1)).spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new IllegalArgumentException(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("(?\u00170\r8\u0005q\u0011>\b?\u0015q\u0002>\u000e#\u00058\u000f0\u00154\u0012"));
      } else {
         return spreuh;
      }
   }

   public sprgxh(sprjd sprjd) {
      this.spr_u201C_ = sprjd;
   }

   public void spr_u2013__u233C_/* $VF was: spr–⌼ */(spreuh[] aspreuh, int i, int j) {
      if (aspreuh == null) {
         throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cg+~*c70dt%y*x07&rdy1{("));
      }

      if (i >= 0 && j >= 0 && i <= aspreuh.length - j) {
         int k;
         for (int l = k = 0; l < j; l = ++k) {
            spreuh spreuh = aspreuh[i + k];
            if (null != spreuh && this != spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
               throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("04x-y0dc7!y0e-r77)b7cdu!7*b({dx67+ydc,~77'b6a!"));
            }
         }
      } else {
         throw new IllegalArgumentException(
            sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000f'\u0000=\b5A#\u0000?\u00064A\"\u00114\u00028\u00078\u00045A7\u000e#Av\u0011>\b?\u0015\"F")
         );
      }
   }

   public sprfe spr_u251D__u203C_/* $VF was: spr┝‼ */() {
      return this.spr_u2018_ instanceof sprzh ? new spreoh(this, (sprzh)this.spr_u2018_) : new sprexh();
   }

   public sprzi spr_u25CF__u233B_/* $VF was: spr●⌻ */(spreuh spreuh, String s) {
      this.spr_u2533__u233B_/* $VF was: spr┳⌻ */(spreuh);
      Hashtable hashtable;
      synchronized (spreuh) {
         hashtable = spreuh.spr_u203C_;
      }

      if (null == hashtable) {
         return null;
      }

      synchronized (hashtable) {
         return (sprzi)hashtable.get(s);
      }
   }

   public void spr_u2120__u233B_/* $VF was: spr℠⌻ */(spreuh[] aspreuh) {
      this.spr_u250E__u233C_/* $VF was: spr┎⌼ */(aspreuh, 0, aspreuh.length, null);
   }

   @Override
   public boolean equals(Object object) {
      return this == object || object instanceof sprgxh && this.spr_u232C__u233C_/* $VF was: spr⌬⌼ */((sprgxh)object);
   }

   public sprlsh spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2046_;
   }

   public spreuh spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(byte[] abyte) {
      spreuh spreuh = null;
      int i = (this.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
      byte b0;
      byte b1;
      switch (b0 = abyte[0]) {
         case 0:

            if (abyte.length != 1) {
               throw new IllegalArgumentException(
                  sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0018\u000f2\u000e#\u00134\u0002%A=\u0004?\u0006%\tq\u0007>\u0013q\b?\u00078\u000f8\u0015(A4\u000f2\u000e5\b?\u0006"
                  )
               );
            }

            spreuh = this.spr_u252D__u203C_/* $VF was: spr┭‼ */();
            b1 = b0;
            break;
         case 1:
         case 5:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("(?\u00170\r8\u0005q\u0011>\b?\u0015q\u0004?\u0002>\u00058\u000f6Aa\u0019"))
                  .append(Integer.toString(b0, 16))
                  .toString()
            );
         case 2:
         case 3:
            if (abyte.length != i + 1) {
               throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^*t+e6r'cd{!y#c,7\"x67'x)g6r7d!sdr*t+s-y#"));
            }

            int j = b0 & 1;
            BigInteger biginteger4 = sprhdf.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            if (!(spreuh = this.spr_u250D__u203C_/* $VF was: spr┍‼ */(j, biginteger4)).spr_u2538__u233B_/* $VF was: spr┸⌻ */(true, true)) {
               throw new IllegalArgumentException(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("(?\u00170\r8\u0005q\u0011>\b?\u0015"));
            }

            b1 = b0;
            break;
         case 4:
            if (abyte.length != 2 * i + 1) {
               throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^*t+e6r'cd{!y#c,7\"x671y'x)g6r7d!sdr*t+s-y#"));
            }

            BigInteger biginteger2 = sprhdf.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            BigInteger biginteger3 = sprhdf.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1 + i, i);
            spreuh = this.spr_u2103__u203B_/* $VF was: spr℃※ */(biginteger2, biginteger3);
            b1 = b0;
            break;
         case 6:
         case 7:
            if (abyte.length != 2 * i + 1) {
               throw new IllegalArgumentException(
                  sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000f2\u000e#\u00134\u0002%A=\u0004?\u0006%\tq\u0007>\u0013q\t(\u0003#\b5A4\u000f2\u000e5\b?\u0006")
               );
            }

            BigInteger biginteger = sprhdf.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            BigInteger biginteger1;
            if ((biginteger1 = sprhdf.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1 + i, i)).testBit(0) != (b0 == 7)) {
               throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^*t+y7~7c!y07\u001d7'x+e ~*v0rd~*7,n&e-sdr*t+s-y#"));
            }

            spreuh = this.spr_u2103__u203B_/* $VF was: spr℃※ */(biginteger, biginteger1);
            b1 = b0;
      }

      if (b1 != 0 && spreuh.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         throw new IllegalArgumentException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ry2v(~ 7-y\"~*~0ndr*t+s-y#"));
      } else {
         return spreuh;
      }
   }

   public abstract sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom);

   public sprjd spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201C_;
   }

   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      return i == 0;
   }

   public spreuh spr_u2595__u203B_/* $VF was: spr▕※ */(BigInteger biginteger, BigInteger biginteger1) {
      return this.spr_u253B__u233B_/* $VF was: spr┻⌻ */(this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger), this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger1));
   }

   @Override
   public int hashCode() {
      return this.spr_u2580__u2020_/* $VF was: spr▀† */().hashCode()
         ^ spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().hashCode(), 8)
         ^ spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().hashCode(), 16);
   }

   public abstract sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */();

   public abstract boolean spr_u2506__u233C_/* $VF was: spr┆⌼ */(BigInteger biginteger);

   public abstract int spr_u2588_/* $VF was: spr█ */();

   public abstract sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger);

   public abstract sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom);

   public synchronized sprqwh spr_u2042__u203C_/* $VF was: spr⁂‼ */() {
      return new sprqwh(this, this.spr_u2019_, this.spr_u2018_, this.spr_u2020_);
   }

   public abstract spreuh spr_u250D__u203C_/* $VF was: spr┍‼ */(int i, BigInteger biginteger);

   public BigInteger spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */() {
      return this.spr_u2122_;
   }

   public boolean spr_u232C__u233C_/* $VF was: spr⌬⌼ */(sprgxh sprgxh) {
      return this == sprgxh
         || null != sprgxh
            && this.spr_u2580__u2020_/* $VF was: spr▀† */().equals(sprgxh.spr_u2580__u2020_/* $VF was: spr▀† */())
            && this.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().equals(sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */())
            && this.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().equals(sprgxh.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public void spr_u257B__u233B_/* $VF was: spr╻⌻ */(spreuh[] aspreuh) {
      this.spr_u2013__u233C_/* $VF was: spr–⌼ */(aspreuh, 0, aspreuh.length);
   }

   public void spr_u2533__u233B_/* $VF was: spr┳⌻ */(spreuh spreuh) {
      if (null == spreuh || this != spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
         throw new IllegalArgumentException(
            sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "v\u0011>\b?\u0015vA<\u0014\"\u0015q\u00034A?\u000e?L?\u0014=\rq\u0000?\u0005q\u000e?A%\t8\u0012q\u0002$\u0013'\u0004"
            )
         );
      }
   }

   public static int[] spr_u2580__u203B_/* $VF was: spr▀※ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      return aint;
   }

   public sprfe spr_u25CF__u203C_/* $VF was: spr●‼ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = this.spr_u251D__u203C_/* $VF was: spr┝‼ */();
      }

      return this.spr_u2020_;
   }

   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int k = this.spr_u2588_/* $VF was: spr█ */() + 7 >>> 3;
      byte[] abyte3 = new byte[j * k * 2];
      boolean flag = true;
      byte[] abyte = abyte3;
      int l = 0;

      int i1;
      for (int j2 = i1 = 0; j2 < j; j2 = i1) {
         byte[] abyte1 = aspreuh[i + i1].spr_u258B__u203B_/* $VF was: spr▋※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toByteArray();
         byte[] abyte2 = aspreuh[i + i1].spr_u2524__u203C_/* $VF was: spr┤‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toByteArray();
         int j1 = abyte1.length > k ? 1 : 0;
         int k1 = abyte1.length - j1;
         int l1 = abyte2.length > k ? 1 : 0;
         int i2 = abyte2.length - l1;
         System.arraycopy(abyte1, j1, abyte, l + k - k1, k1);
         l += k;
         System.arraycopy(abyte2, l1, abyte, l + k - i2, i2);
         i1++;
         l += k;
      }

      return new sprtnh(this, j, k, abyte);
   }

   public com.spire.presentation.packages.sprzi spr_u250B__u233C_(com.spire.presentation.packages.spreuh arg0, java.lang.String arg1, com.spire.presentation.packages.sprpk arg2) {
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2533__u233B_((com.spire.presentation.packages.spreuh)(arg0));
      com.spire.presentation.packages.spreuh recoveredValue0 = arg0;
      java.util.Hashtable recoveredValue12;
      monitorExitrecoveredValue1: {
synchronized ((java.lang.Object)(arg0)) {
      java.util.Hashtable recoveredValue2 = ((com.spire.presentation.packages.spreuh)(arg0)).spr_u203C_;
      java.util.Hashtable recoveredValue3 = recoveredValue2;
      java.util.Hashtable recoveredValue10;
      joinrecoveredValue4: {
if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue3))) {
         recoveredValue10 = (java.util.Hashtable)(recoveredValue3);
         break joinrecoveredValue4;
      } else {
         java.util.Hashtable recoveredValue7 = new java.util.Hashtable((int)(4));
         java.util.Hashtable recoveredValue8 = recoveredValue7;
         ((com.spire.presentation.packages.spreuh)(arg0)).spr_u203C_ = recoveredValue7;
         recoveredValue10 = (java.util.Hashtable)(recoveredValue8);
         break joinrecoveredValue4;
      }
      }
      recoveredValue12 = (java.util.Hashtable)(recoveredValue10);
      break monitorExitrecoveredValue1;

      }
      }
      java.util.Hashtable recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprzi recoveredValue25;
      com.spire.presentation.packages.sprzi recoveredValue26;
      com.spire.presentation.packages.sprzi recoveredValue27;
      monitorExitrecoveredValue14: {
synchronized ((java.lang.Object)(recoveredValue12)) {
      java.lang.Object recoveredValue15 = ((java.util.Hashtable)(recoveredValue12)).get((java.lang.Object)(arg1));
      com.spire.presentation.packages.sprzi recoveredValue16 = (com.spire.presentation.packages.sprzi)((java.lang.Object)(recoveredValue15));
      com.spire.presentation.packages.sprzi recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprzi recoveredValue18 = ((com.spire.presentation.packages.sprpk)(arg2)).spr_u2521__u2013_((com.spire.presentation.packages.sprzi)(recoveredValue17));
      com.spire.presentation.packages.sprzi recoveredValue19 = recoveredValue18;
      joinrecoveredValue20: {
if (((java.lang.Object)(recoveredValue18)) == ((java.lang.Object)(recoveredValue17))) {
         
         break joinrecoveredValue20;
      } else {
         java.lang.Object recoveredValue22 = ((java.util.Hashtable)(recoveredValue12)).put((java.lang.Object)(arg1), (java.lang.Object)(recoveredValue19));
         
         break joinrecoveredValue20;
      }
      }
      recoveredValue25 = (com.spire.presentation.packages.sprzi)(recoveredValue17);
recoveredValue26 = (com.spire.presentation.packages.sprzi)(recoveredValue19);
recoveredValue27 = (com.spire.presentation.packages.sprzi)(recoveredValue19);
      break monitorExitrecoveredValue14;

      }
      }
      return (com.spire.presentation.packages.sprzi)(recoveredValue27);
   }

   public abstract spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */();

   public spreuh spr_u2529__u233C_/* $VF was: spr┩⌼ */(spreuh spreuh) {
      if (this == spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
         return spreuh;
      }

      if (spreuh.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return this.spr_u252D__u203C_/* $VF was: spr┭‼ */();
      }

      spreuh = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return this.spr_u2595__u203B_/* $VF was: spr▕※ */(
         spreuh.spr_u2018__u2030_/* $VF was: spr‘‰ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), spreuh.spr_u253C__u203C_/* $VF was: spr┼‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
      );
   }

   public sprlsh spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u00AE_;
   }

   public abstract spreuh spr_u253B__u233B_/* $VF was: spr┻⌻ */(sprlsh sprlsh, sprlsh sprlsh2);

   public static int spr_u2526__u233B_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprgxh.spr_u2013__u2327_((int)(arg0), (int)(arg1));
      return recoveredValue0;
   }

   private static int spr_u2013__u2327_(int arg0, int arg1) {
      if (arg0 < 1536) {
         if (arg0 < 1024) {
            if (arg0 < 512) {
               if (arg1 > 80) {
                  int recoveredValue0 = (arg1 - 80);
                  int recoveredValue1 = (recoveredValue0 + 1);
                  int recoveredValue2 = (recoveredValue1 / 2);
                  int recoveredValue3 = (40 + recoveredValue2);
                  return (int)(recoveredValue3);
               } else {
                  return (int)(40);
               }
            } else {
               if (arg1 > 80) {
                  if (arg1 > 100) {
                     int recoveredValue4 = (arg1 - 100);
                     int recoveredValue5 = (recoveredValue4 + 1);
                     int recoveredValue6 = (recoveredValue5 / 2);
                     int recoveredValue7 = (7 + recoveredValue6);
                     return (int)(recoveredValue7);
                  } else {
                     return (int)(7);
                  }
               } else {
                  return (int)(5);
               }
            }
         } else {
            if (arg1 > 100) {
               if (arg1 > 112) {
                  int recoveredValue8 = (arg1 - 112);
                  int recoveredValue9 = (recoveredValue8 + 1);
                  int recoveredValue10 = (recoveredValue9 / 2);
                  int recoveredValue11 = (5 + recoveredValue10);
                  return (int)(recoveredValue11);
               } else {
                  return (int)(5);
               }
            } else {
               return (int)(4);
            }
         }
      } else {
         if (arg1 > 100) {
            if (arg1 > 128) {
               int recoveredValue12 = (arg1 - 128);
               int recoveredValue13 = (recoveredValue12 + 1);
               int recoveredValue14 = (recoveredValue13 / 2);
               int recoveredValue15 = (4 + recoveredValue14);
               return (int)(recoveredValue15);
            } else {
               return (int)(4);
            }
         } else {
            return (int)(3);
         }
      }
   }
}
