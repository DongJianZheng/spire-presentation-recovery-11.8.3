package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

public abstract class sprbeq {
   public long spr_u2592__u2536_/* $VF was: spr▒┶ */() throws IOException {
      return -1L;
   }

   public static sprbeq spr_u253E__u2534_/* $VF was: spr┾┴ */(sprmiq sprmiq, File file1) {
      if (file1 == null) {
         throw new NullPointerException(sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0015\u0014\u000e\u001f\u0014\u000eZGGZ\u0014\u000f\u0016\u0016"));
      } else {
         return new sprrcq(sprmiq, file1);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3;
      int k1 = 2 << 3 ^ 3;
      int l1 = 3 << 3 ^ 2 ^ 5;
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

   public static sprbeq spr_u203C__u2536_/* $VF was: spr‼┶ */(sprmiq sprmiq, byte[] abyte) {
      return spr_u233B__u2533_/* $VF was: spr⌻┳ */(sprmiq, abyte, 0, abyte.length);
   }

   public abstract void spr_u2557__u2533_/* $VF was: spr╗┳ */(sprhla sprhla) throws IOException;

   public abstract sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */();

   public static sprbeq spr_u233B__u2533_/* $VF was: spr⌻┳ */(sprmiq sprmiq, byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&e+~ d1*x7ed0f)"));
      }

      sprtpp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      return new spribq(sprmiq, j, abyte, i);
   }

   public static sprbeq spr_u2121__u2536_/* $VF was: spr℡┶ */(sprmiq sprmiq, String s) {
      Charset charset = sprtpp.spr_u2031_;
      if (sprmiq != null && (charset = sprmiq.spr_u2153__u2536_/* $VF was: spr⅓┶ */()) == null) {
         charset = sprtpp.spr_u2031_;
         sprmiq = sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprmiq + sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("AZ\u0019\u0012\u001b\b\t\u001f\u000eG\u000f\u000e\u001cWB"));
      }

      byte[] abyte = s.getBytes(charset);
      return spr_u203C__u2536_/* $VF was: spr‼┶ */(sprmiq, abyte);
   }

   public static sprbeq spr_u252B__u2533_/* $VF was: spr┫┳ */(sprmiq sprmiq, sprvrp sprvrp) {
      return new sprjcq(sprmiq, sprvrp);
   }
}
