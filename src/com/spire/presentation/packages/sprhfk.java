package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjmo;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprpik;
import com.spire.presentation.packages.sprrmk;
import com.spire.presentation.packages.spryxg;
import java.io.IOException;
import java.io.InputStream;

public class sprhfk {
   public static void spr_u21AE__u2440_/* $VF was: spr↮⑀ */(InputStream inputstream) throws IOException {
      if (inputstream.read() != 41) {
         throw new IOException(sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("[dEdA}@*MbOxOiZo\\*KdMe[dZo\\oJ"));
      }
   }

   public static String spr_u252F__u2440_/* $VF was: spr┯⑀ */(InputStream inputstream, int i) throws IOException {
      char[] achar1 = new char[spr_u2585__u222B_/* $VF was: spr▅∫ */(inputstream, i)];
      char c0 = '\u0001';
      char[] achar = achar1;

      int j;
      for (int k = j = 0; k != achar.length; k = j) {
         int l = j;
         c0 = (char)inputstream.read();
         j++;
         achar[l] = c0;
      }

      return new String(achar);
   }

   public static sprpik spr_u2529__u2440_/* $VF was: spr┩⑀ */(InputStream inputstream) throws IOException {
      spr_u250C__u2444_/* $VF was: spr┌⑄ */(inputstream);
      String s = spr_u252F__u2440_/* $VF was: spr┯⑀ */(inputstream, inputstream.read());
      byte[] abyte = spr_uFE3C__u2440_/* $VF was: spr︼⑀ */(inputstream, inputstream.read());
      long i = Long.parseLong(spr_u252F__u2440_/* $VF was: spr┯⑀ */(inputstream, inputstream.read()));
      spr_u21AE__u2440_/* $VF was: spr↮⑀ */(inputstream);
      return new sprrmk(2, abyte, (int)i, i);
   }

   public static void spr_u250C__u2444_/* $VF was: spr┌⑄ */(InputStream inputstream) throws IOException {
      int i;
      if ((i = inputstream.read()) != 40) {
         throw new IOException(new StringBuilder().insert(0, spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */(")a7a3x2/?g=}=l(j./9a?`)a(j.j85|")).append((char)i).toString());
      }
   }

   public static byte[] spr_uFE3C__u2440_/* $VF was: spr︼⑀ */(InputStream inputstream, int i) throws IOException {
      byte[] abyte1 = new byte[spr_u2585__u222B_/* $VF was: spr▅∫ */(inputstream, i)];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte1);
      return abyte;
   }

   private static /* synthetic */ int spr_u2585__u222B_(InputStream arg0, int arg1) throws IOException {
        int n = arg1 - 48;
        InputStream inputStream = arg0;
        while ((arg1 = inputStream.read()) >= 0 && arg1 != 58) {
            n = n * 10 + arg1 - 48;
            inputStream = arg0;
        }
        return n;
    }
}
