package com.spire.presentation.packages;

public final class sprfaaa extends sprntz {
   private int spr_u201D_ = -1;
   private static final int[] spr_u2031_ = spr_u00A7__u25A1_/* $VF was: spr§□ */();

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      super.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      int k = this.spr_u201D_;

      int a;
      for (int i1 = a = 0; i1 < j; i1 = a) {
         i1 = spr_u2031_[(k ^ abyte[i + a]) & 0xFF];
         a++;
         k = i1 ^ k >>> 8;
      }

      this.spr_u201D_ = k;
   }

   @Override
   public int spr_u00AC__u25A1_/* $VF was: spr¬□ */() {
      return ~this.spr_u201D_;
   }


    private static  int[] spr_u00A7__u25A1_() {
        int a;
        int[] a2 = new int[256];
        int n = a = 0;
        while (n < 256) {
            int a3;
            int a4 = a;
            int n2 = a3 = 0;
            while (n2 < 8) {
                a4 = (a4 & 1) == 1 ? 0xEDB88320 ^ a4 >>> 1 : (a4 >>>= 1);
                n2 = ++a3;
            }
            a2[a++] = a4;
            n = a;
        }
        return a2;
    }
}
