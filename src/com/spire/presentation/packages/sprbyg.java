package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprbyg implements sprje {
   public static byte[] spr_u253D__u232B_/* $VF was: spr┽⌫ */(sprth sprth, int i, sprpik sprpik, char[] achar) throws sprtqg {
      return spr_u2556__u2326_/* $VF was: spr╖⌦ */(
         sprpik != null && sprpik.spr_u2583_/* $VF was: spr▃ */() != 4
            ? sprth.spr_u2534_/* $VF was: spr┴ */(sprpik.spr_u2541__u2013_/* $VF was: spr╁– */())
            : sprth.spr_u2534_/* $VF was: spr┴ */(1),
         i,
         sprpik,
         achar
      );
   }

   public static byte[] spr_u2556__u2326_/* $VF was: spr╖⌦ */(sprsm sprsm, int i, sprpik sprpik, char[] achar) throws sprtqg {
      Object object = null;
      short short1 = 0;
      char[] achar1;
      switch (i) {
         case 1:

            short1 = 128;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("l=`8");
            achar1 = achar;
            break;
         case 2:
            short1 = 192;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0013g\tq\u0012q");
            achar1 = achar;
            break;
         case 3:
            short1 = 128;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0017g\u0002\u0001");
            achar1 = achar;
            break;
         case 4:
            short1 = 128;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0015J\u000eC\u0010V\u0011");
            achar1 = achar;
            break;
         case 5:
            short1 = 128;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0017r\u0013f");
            achar1 = achar;
            break;
         case 6:
            short1 = 64;
            object = "DES";
            achar1 = achar;
            break;
         case 7:
            short1 = 128;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8`*");
            achar1 = achar;
            break;
         case 8:
            short1 = 192;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0013g");
            achar1 = achar;
            break;
         case 9:
            short1 = 256;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8`*");
            achar1 = achar;
            break;
         case 10:
            short1 = 256;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("`![0]%\\");
            achar1 = achar;
            break;
         case 11:
            short1 = 128;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0018H\u001cI\u0015L\u0018");
            achar1 = achar;
            break;
         case 12:
            short1 = 192;
            object = sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015U;Q:X?U");
            achar1 = achar;
            break;
         case 13:
            short1 = 256;
            object = sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0018H\u001cI\u0015L\u0018");
            achar1 = achar;
            break;
         default:
            throw new sprtqg(new StringBuilder().insert(0, sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("A8_8[!ZvG/Y;Q\"F?WvU:S9F?@>Yl\u0014")).append(i).toString());
      }

      byte[] abyte = sprkoe.spr_u25A8__u201D_/* $VF was: spr▨” */(achar1);
      byte[] abyte4 = new byte[(short1 + 7) / 8];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      int j = 0;
      int k = 0;
      if (sprpik != null) {
         if (sprpik.spr_u2583_/* $VF was: spr▃ */() == 4) {
            sprovk sprovk = new sprovk(2)
               .spr_u253D__u2447_/* $VF was: spr┽⑇ */(sprpik.spr_u252A_/* $VF was: spr┪ */())
               .spr_u233B__u2447_/* $VF was: spr⌻⑇ */(sprpik.spr_u21C7__u2444_/* $VF was: spr⇇⑄ */())
               .spr_u2592__u2446_/* $VF was: spr▒⑆ */(sprpik.spr_u222F__u2440_/* $VF was: spr∯⑀ */())
               .spr_uFE3B__u2447_/* $VF was: spr︻⑇ */(sprpik.spr_u2018__u2444_/* $VF was: spr‘⑄ */())
               .spr_u2513__u2447_/* $VF was: spr┓⑇ */(19);
            sprtyk sprtykx;
            sprtyk sprtykx__local108_20 = sprtykx = new sprtyk();
            sprtykx__local108_20.spr_u2501__u2447_/* $VF was: spr━⑇ */(sprovk.spr_u2535__u2013_/* $VF was: spr┵– */());
            sprtykx__local108_20.spr_u2476__u2447_/* $VF was: spr⑶⑇ */(achar, abyte1);
            return abyte1;
         }

         if (sprpik.spr_u2541__u2013_/* $VF was: spr╁– */() != sprsm.spr_u250F_/* $VF was: spr┏ */()) {
            throw new sprtqg(sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0017\u0012\n\u001dL\u001e@\nQ:D\u0015F\fI\u0018Q\u0016WYH\u0010V\u0014D\rF\u0011"));
         }
      } else if (sprsm.spr_u250F_/* $VF was: spr┏ */() != 1) {
         throw new sprtqg(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("2]1Q%@\u0015U:W#X7@9FvZ9@vR9Fvy\u0012\u0001"));
      }

      OutputStream outputstream = sprsm.spr_u233C_/* $VF was: spr⌼ */();

      try {
         while (j < abyte1.length) {
            if (sprpik != null) {
               int i1;
               for (int l1 = i1 = 0; l1 != k; l1 = i1) {
                  i1++;
                  outputstream.write(0);
               }

               byte[] abyte2 = sprpik.spr_u252A_/* $VF was: spr┪ */();
               switch (sprpik.spr_u2583_/* $VF was: spr▃ */()) {
                  case 0:

                     outputstream.write(abyte);
                     break;
                  case 1:
                     outputstream.write(abyte2);
                     outputstream.write(abyte);
                     break;
                  case 2:
                  default:
                     throw new sprtqg(
                        new StringBuilder()
                           .insert(0, sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0017N\u0017J\u000eKYvKnYQ\u0000U\u001c\u001fY"))
                           .append(sprpik.spr_u2583_/* $VF was: spr▃ */())
                           .toString()
                     );
                  case 3:
                     long i2 = sprpik.spr_u25A7__u2030_/* $VF was: spr▧‰ */();
                     outputstream.write(abyte2);
                     outputstream.write(abyte);
                     long l;
                     long j2 = l = i2 - (abyte2.length + abyte.length);

                     while (j2 > 0L) {
                        if (l < abyte2.length) {
                           outputstream.write(abyte2, 0, (int)l);
                           break;
                        }

                        outputstream.write(abyte2);
                        if ((l = l - abyte2.length) < abyte.length) {
                           j2 = 0L;
                           outputstream.write(abyte, 0, (int)l);
                           l = 0L;
                        } else {
                           outputstream.write(abyte);
                           j2 = l = l - abyte.length;
                        }
                     }
               }
            } else {
               int j1;
               for (int k2 = j1 = 0; k2 != k; k2 = j1) {
                  j1++;
                  outputstream.write(0);
               }

               outputstream.write(abyte);
            }

            outputstream.close();
            byte[] abyte3;
            int l2;
            if ((abyte3 = sprsm.spr_u2525_/* $VF was: spr┥ */()).length > abyte1.length - j) {
               System.arraycopy(abyte3, 0, abyte1, j, abyte1.length - j);
               l2 = j;
            } else {
               System.arraycopy(abyte3, 0, abyte1, j, abyte3.length);
               l2 = j;
            }

            k++;
            j = l2 + abyte3.length;
         }
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("3L5Q&@?[8\u00145U:W#X7@?Z1\u00142]1Q%@l\u0014"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      int k1;
      for (int i3 = k1 = 0; i3 != abyte.length; i3 = k1) {
         abyte[k1++] = 0;
      }

      return abyte1;
   }
}
