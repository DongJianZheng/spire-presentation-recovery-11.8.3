package com.spire.presentation.packages;

public class sprfnj {
   public static String spr_u222B__u2440_/* $VF was: spr∫⑀ */(String s, String s1, spryye spryye) {
      StringBuffer stringbuffer = new StringBuffer();
      String s2 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      byte[] abyte;
      StringBuffer stringbuffer1;
      if (spryye instanceof sprlnk) {
         abyte = ((sprlnk)spryye).spr_u2018_/* $VF was: spr‘ */();
         stringbuffer1 = stringbuffer;
      } else if (spryye instanceof sprpxk) {
         abyte = ((sprpxk)spryye).spr_u2018_/* $VF was: spr‘ */();
         stringbuffer1 = stringbuffer;
      } else if (spryye instanceof sprwgk) {
         abyte = ((sprwgk)spryye).spr_u2018_/* $VF was: spr‘ */();
         stringbuffer1 = stringbuffer;
      } else {
         abyte = ((sprnuk)spryye).spr_u2018_/* $VF was: spr‘ */();
         stringbuffer1 = stringbuffer;
      }

      stringbuffer1.append(s1)
         .append(" ")
         .append(s)
         .append(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0003"))
         .append(spr_u233C__u2440_/* $VF was: spr⌼⑀ */(abyte))
         .append("]")
         .append(s2)
         .append(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|r|r,'>>51|6=&=h|"))
         .append(sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(abyte))
         .append(s2);
      return stringbuffer.toString();
   }

   public static boolean spr_u2031__u2444_/* $VF was: spr‱⑄ */(byte[] abyte, byte[] abyte1) {
      if (abyte1.length < abyte.length) {
         return !spr_u2031__u2444_/* $VF was: spr‱⑄ */(abyte, abyte);
      }

      int i = 0;

      int j;
      for (int k = j = 0; k != abyte.length; k = j) {
         byte b0 = abyte[j];
         byte b1 = abyte1[j];
         j++;
         i |= b0 ^ b1;
      }

      return i == 0;
   }


    private static  String spr_u233C__u2440_(byte[] arg0) {
        return new sprscf(arg0).toString();
    }
}
