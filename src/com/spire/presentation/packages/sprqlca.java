package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprqlca {
   public static final int spr_u2031_ = 65536;

   public static void spr_u251C__u2158_/* $VF was: spr├⅘ */(spreen spreen, OutputStream outputstream) {
      if (outputstream == null) {
         throw new NullPointerException(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dd\u0006a\u0007e!e\u0000t\u0013|"));
      }

      try {
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         byte[] abyte1 = new byte[65536];
         boolean flag = true;
         byte[] abyte = abyte1;

         int i;
         while ((i = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0) {
            outputstream.write(abyte, 0, i);
         }
      } catch (IOException ioexception) {
      }
   }

   public static void spr_u2524__u2158_/* $VF was: spr┤⅘ */(spreen spreen, OutputStream outputstream, long i) {
      if (spreen == null) {
         throw new NullPointerException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d)t\bc)r:z"));
      }

      if (outputstream == null) {
         throw new NullPointerException(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0001e!e\u0000t\u0013|"));
      }

      long j = spreen.spr_u25A6_/* $VF was: spr▦ */();
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      byte[] abyte1 = new byte[65536];
      boolean flag = true;
      byte[] abyte = abyte1;

      int k;
      while ((k = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) != 0) {
         try {
            outputstream.write(abyte, 0, k);
         } catch (IOException ioexception) {
            throw new sprwdda(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("r#t>g/~4y"), ioexception);
         }
      }

      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
   }

   public static void spr_u2159__u2157_/* $VF was: spr⅙⅗ */(spreen spreen, OutputStream outputstream) {
      spr_u2524__u2158_/* $VF was: spr┤⅘ */(spreen, outputstream, 0L);
   }

   public static <T> T spr_u2476__u2158_/* $VF was: spr⑶⅘ */(sprrica<T> sprrica) {
      return (T)sprrica.spr_u250C__u2157_/* $VF was: spr┌⅗ */();
   }

   public static void spr_u21A0__u2157_/* $VF was: spr↠⅗ */(sprnnca sprnnca) {
      sprnnca.spr_u250C__u2157_/* $VF was: spr┌⅗ */();
   }

   public static sprpdja spr_u2500__u2502_/* $VF was: spr─│ */(spreen spreen) {
      if (spreen == null) {
         throw new NullPointerException(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0000r!e\u0000t\u0013|"));
      }

      sprpdja sprpdja = new sprpdja();
      byte[] abyte1 = new byte[65536];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (spreen spreenx = spreen; (i = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0; spreenx = spreen) {
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i);
      }

      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdja;
   }

      public static void spr_u25A5__u2516_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprywa.spr_u2156__u201C_((java.lang.String)(("d)t\bc)r:z"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprzofa.spr_u2156__u201C_((java.lang.String)(("u\u0001e!e\u0000t\u0013|"))))));
         throw recoveredValue7;
      }
      long recoveredValue8 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(0L));
      byte[] recoveredValue10 = new byte[65536];
      byte[] recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.spreen recoveredValue12 = (com.spire.presentation.packages.spreen)(arg0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = recoveredValue11.length;
         int recoveredValue15 = ((com.spire.presentation.packages.spreen)(recoveredValue12)).spr_u2586__u00AC_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue14));
         int recoveredValue16 = recoveredValue15;
         if (recoveredValue15 != 0) {
            ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue16));
            com.spire.presentation.packages.spreen recoveredValue17 = (com.spire.presentation.packages.spreen)(arg0);
            recoveredValue12 = recoveredValue17;
            continue looprecoveredValue13;
         } else {
            ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue9));
            return;
         }
      }
   }


   public static sprpdja spr_u2153__u2157_/* $VF was: spr⅓⅗ */(InputStream inputstream) {
      if (inputstream == null) {
         throw new NullPointerException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d)t\bc)r:z"));
      }

      sprpdja sprpdja = new sprpdja();
      byte[] abyte1 = new byte[65536];
      boolean flag = true;
      byte[] abyte = abyte1;

      while (true) {
         int i = 0;

         try {
            i = inputstream.read(abyte, 0, abyte.length);
         } catch (IOException ioexception) {
            throw new sprwdda(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\nr\u0017a\u0006x\u001d\u007f"), ioexception);
         }

         if (i <= 0) {
            sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
            return sprpdja;
         }

         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i);
      }
   }
}
