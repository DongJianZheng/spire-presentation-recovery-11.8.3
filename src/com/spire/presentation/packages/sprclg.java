package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprclg {
   private sprcom spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 3 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 5;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprclg(byte[] abyte) {
      this(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
   }

   public sprakg spr_u2542__u2327_/* $VF was: spr╂⌧ */(sprmh sprmh) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStream outputstream = sprmh.spr_u2440_/* $VF was: spr⑀ */(bytearrayoutputstream);
         outputstream.write(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
         outputstream.close();
         return new sprakg(new sprllm(sprmh.spr_u250C_/* $VF was: spr┌ */(), bytearrayoutputstream.toByteArray()));
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001ch\u0013i\t&\u0018h\u001ei\u0019c]v\u000fo\u000bg\tc6c\u0004O\u0013`\u0012"));
      }
   }

   public sprclg(sprcom sprcom) {
      this.spr_u2031_ = sprcom;
   }
}
