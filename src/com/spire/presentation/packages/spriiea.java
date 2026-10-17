package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;
import javax.imageio.stream.ImageOutputStream;

public class spriiea {
   private static final ThreadLocal<CRC32> spr_u2026_ = new sprknea();
   public static boolean spr_u203C_ = false;
   public static sprszca spr_u201D_ = sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */("ISO-8859-1");
   public static sprszca spr_u2031_ = sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */("UTF-8");

   public static void spr_u250C__u2013__uFEFF__u2014_/* $VF was: spr┌–﻿— */(ImageOutputStream imageoutputstream, int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */(i, abyte, 0);
      spr_u25D0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◐﻿—﻿— */(imageoutputstream, abyte);
   }

   public static void spr_u322B__u20E1__u2013__uFEFF__u2014_/* $VF was: spr㈫⃡–﻿— */(InputStream inputstream, byte[] abyte, int i, int j) {
      if (j != 0) {
         try {
            int k = 0;

            while (k < j) {
               int l;
               if ((l = inputstream.read(abyte, i + k, j - k)) < 1) {
                  throw new sprocea(
                     new StringBuilder()
                        .insert(0, sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001c3\u00013N3\u000b \n(\u0000&N#\u00175\u000b2Ba"))
                        .append(l)
                        .append(sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("-s0"))
                        .append(j)
                        .toString()
                  );
               }

               k += l;
            }
         } catch (IOException ioexception) {
            throw new sprocea(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001c3\u00013N3\u000b \n(\u0000&"), ioexception);
         }
      }
   }

   public static int spr_u2046__u2013__uFEFF__u2014_/* $VF was: spr⁆–﻿— */(int i, int j) {
      return i - j & 0xFF;
   }

   public static int spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(byte[] abyte, int i) {
      return abyte[i] & 0xFF;
   }

   public static final long spr_u2103__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr℃﻿—﻿— */(sprmmea sprmmea) {
      return sprmmea.spr_u2158__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅘﻿—﻿— */();
   }

   public static int spr_u251E__u2013__uFEFF__u2014_/* $VF was: spr┞–﻿— */(int i, int j, int k, int l) {
      return i - spr_u2512__u2013__uFEFF__u2014_/* $VF was: spr┒–﻿— */(j, k, l) & 0xFF;
   }

   public static CRC32 spr_u2536__u2539_/* $VF was: spr┶┹ */() {
      return spr_u2026_.get();
   }

   public static double spr_u2585__u2013__uFEFF__u2014_/* $VF was: spr▅–﻿— */(int i) {
      return i / 100000.0;
   }

   public static int spr_u2109__u2013__uFEFF__u2014_/* $VF was: spr℉–﻿— */(InputStream inputstream) {
      try {
         int i = inputstream.read();
         int j = inputstream.read();
         return i != -1 && j != -1 ? (i << 8) + j : -1;
      } catch (IOException ioexception) {
         throw new sprocea(sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u007f b - h3i;c5- h3i\u001bc&?"), ioexception);
      }
   }

   public static void spr_u2503__u2013__uFEFF__u2014_/* $VF was: spr┃–﻿— */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 8 & 0xFF);
      abyte[j + 1] = (byte)(i & 0xFF);
   }

   public static void spr_u2535__u2013__uFEFF__u2014_/* $VF was: spr┵–﻿— */(ImageOutputStream imageoutputstream, byte[] abyte, int i, int j) {
      try {
         imageoutputstream.write(abyte, i, j);
      } catch (IOException ioexception) {
         throw new sprvhea(ioexception);
      }
   }

   public static int spr_u00A9__u2013__uFEFF__u2014_/* $VF was: spr©–﻿— */(int i, int j) {
      return i + j & 0xFF;
   }

   public static int spr_u254B__u2013__uFEFF__u2014_/* $VF was: spr╋–﻿— */(double d0) {
      return (int)(d0 * 100000.0 + 0.5);
   }

   public static void spr_u00A9__u00AC__uFEFF__u2014_/* $VF was: spr©¬﻿— */(ImageOutputStream imageoutputstream, byte i) {
      try {
         imageoutputstream.write(i);
      } catch (IOException ioexception) {
         throw new sprvhea(ioexception);
      }
   }

   public static int spr_u233E__u2013__uFEFF__u2014_/* $VF was: spr⌾–﻿— */(int i, int j, int k, int l) {
      return i + spr_u2512__u2013__uFEFF__u2014_/* $VF was: spr┒–﻿— */(j, k, l) & 0xFF;
   }

   public static int spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(byte[] abyte, int i) {
      return (abyte[i] & 0xFF) << 8 | abyte[i + 1] & 0xFF;
   }

   public static void spr_u2156__u2013__uFEFF__u2014_/* $VF was: spr⅖–﻿— */(ImageOutputStream imageoutputstream, int i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      abyte1[0] = (byte)(i >> 8 & 0xFF);
      abyte1[1] = (byte)(i & 0xFF);
      byte[] abyte = abyte1;
      spr_u25D0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◐﻿—﻿— */(imageoutputstream, abyte);
   }

   public static final int spr_u2512__u2013__uFEFF__u2014_/* $VF was: spr┒–﻿— */(int i, int j, int k) {
      int l;
      int i1 = (l = i + j - k) >= i ? l - i : i - l;
      int j1 = l >= j ? l - j : j - l;
      int k1 = l >= k ? l - k : k - l;
      if (i1 <= j1 && i1 <= k1) {
         return i;
      } else {
         return j1 <= k1 ? j : k;
      }
   }

   public static void spr_u25D0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◐﻿—﻿— */(ImageOutputStream imageoutputstream, byte[] abyte) {
      try {
         imageoutputstream.write(abyte);
      } catch (IOException ioexception) {
         throw new sprvhea(ioexception);
      }
   }

   public static int spr_u2446__u2013__uFEFF__u2014_/* $VF was: spr⑆–﻿— */(InputStream inputstream) {
      try {
         return inputstream.read();
      } catch (IOException ioexception) {
         throw new sprocea(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b3\u001c.\u001ca\u001c$\u000f%\u0007/\ta\f8\u001a$"), ioexception);
      }
   }

   public static byte[] spr_u322D__u20DF__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈭⃟﻿—﻿— */() {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = -119;
      abyte[1] = 80;
      abyte[2] = 78;
      abyte[3] = 71;
      abyte[4] = 13;
      abyte[5] = 10;
      abyte[6] = 26;
      abyte[7] = 10;
      return abyte;
   }

   public static int spr_u2547__u2013__uFEFF__u2014_/* $VF was: spr╇–﻿— */(int i, int j) {
      return i - j & 0xFF;
   }

   public static void spr_u2546__u2013__uFEFF__u2014_/* $VF was: spr╆–﻿— */(String s) {
      if (spr_u203C_) {
         System.out.print(s);
      }
   }

   public static int spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(byte[] abyte, int i) {
      return (abyte[i] & 0xFF) << 24 | (abyte[i + 1] & 0xFF) << 16 | (abyte[i + 2] & 0xFF) << 8 | abyte[i + 3] & 0xFF;
   }

   public static int spr_u322C__u20DD__u2013__uFEFF__u2014_/* $VF was: spr㈬⃝–﻿— */(InputStream inputstream) {
      try {
         int i = inputstream.read();
         int j = inputstream.read();
         int k = inputstream.read();
         int l = inputstream.read();
         return i != -1 && j != -1 && k != -1 && l != -1 ? (i << 24) + (j << 16) + (k << 8) + l : -1;
      } catch (IOException ioexception) {
         throw new sprocea(sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u007f b - h3i;c5- h3i\u001bc&9"), ioexception);
      }
   }

   public static int spr_u00B6__u00AC__uFEFF__u2014_/* $VF was: spr¶¬﻿— */(int i, int j) {
      return i + j & 0xFF;
   }

   public static final void spr_u2504__u2013__uFEFF__u2014_/* $VF was: spr┄–﻿— */(sprmmea sprmmea) {
      sprmmea.spr_u2018__u2013__uFEFF__u2014_/* $VF was: spr‘–﻿— */();
   }

   public static int spr_u2532__u2013__uFEFF__u2014_/* $VF was: spr┲–﻿— */(int i, int j, int k) {
      return i + (j + k) / 2 & 0xFF;
   }

   public static void spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >> 24 & 0xFF);
      abyte[j + 1] = (byte)(i >> 16 & 0xFF);
      abyte[j + 2] = (byte)(i >> 8 & 0xFF);
      abyte[j + 3] = (byte)(i & 0xFF);
   }

   public static void spr_u224C__u2013__uFEFF__u2014_/* $VF was: spr≌–﻿— */(InputStream inputstream, int i) {
      byte[] abyte1 = new byte[32768];
      boolean flag = true;
      byte[] abyte = abyte1;
      int k = i;

      try {
         while (k > 0) {
            int j;
            if ((j = inputstream.read(abyte, 0, k > abyte.length ? abyte.length : k)) < 0) {
               throw new sprocea(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b3\u001c.\u001ca\u001c$\u000f%\u0007/\taF2\u0005(\u001e1\u0007/\thN{N\u0004!\u0007"));
            }

            k -= j;
         }
      } catch (IOException ioexception) {
         throw new sprocea(sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u007f b - h3i;c5-z~9d\"};c5$"), ioexception);
      }
   }

   public static int spr_u322E__u20DE__u2013__uFEFF__u2014_/* $VF was: spr㈮⃞–﻿— */(int i, int j, int k) {
      return i - (j + k) / 2 & 0xFF;
   }

   public static int spr_u257D__u2013__uFEFF__u2014_/* $VF was: spr╽–﻿— */(int i) {
      return i & 0xFF;
   }

   public static int spr_u2507__u2013__uFEFF__u2014_/* $VF was: spr┇–﻿— */(int i) {
      return i & 0xFF;
   }
}
