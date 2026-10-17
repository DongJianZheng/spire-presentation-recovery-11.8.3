package com.spire.presentation.packages;

public class sprsgm implements sprcu {
   public static int spr_u258E__u2500_/* $VF was: spr▎─ */(int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:

            return 16;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0004q\u000bk\u0003cJF/F.'\u000bk\rh\u0018n\u001eo\u0007'\u001ef\r=J"))
                  .append(i)
                  .toString()
            );
      }
   }

   public static byte[][] spr_u224B__u2500_/* $VF was: spr≋─ */(byte[] abyte, int i, int j) {
      int k = sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(i);
      int l = spr_u2591__u2476_/* $VF was: spr░⑶ */(j);
      byte[] abyte4 = new byte[k];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[l];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      System.arraycopy(abyte, abyte1.length, abyte2, 0, l - 8);
      byte[][] abyte3 = new byte[2][];
      flag = true;
      abyte3[0] = abyte1;
      abyte3[1] = abyte2;
      return abyte3;
   }

   public static int spr_u2591__u2476_/* $VF was: spr░⑶ */(int i) {
      switch (i) {
         case 1:

            return 16;
         case 2:
            return 15;
         case 3:
            return 12;
         default:
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\|csy{q2TWTV5syuz`|f}\u007f5ftu/2")).append(i).toString()
            );
      }
   }
}
