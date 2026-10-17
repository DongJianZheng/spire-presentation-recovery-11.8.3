package com.spire.presentation.packages;

@sprtea
public class sprbun extends sprjun {
   private static final int spr_u201D_ = 129;
   private static final int spr_u2031_ = 128;

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[128];
      byte b1 = 1;
      byte[] abyte1 = abyte2;
      int k = 0;
      int l = 0;
      int i1 = 0;
      byte b0 = 0;

      int j1;
      for (int l1 = j1 = 0; l1 < j; l1 = ++j1) {
         int k1 = i + j1;
         if (b0 != 0) {
            l = abyte[k1] & 255;
            i1 = abyte[k1 - 1] & 255;
         }

         switch (b0) {
            case 0:

               b0 = 1;
               k = 0;
               break;
            case 1:
               if (l == i1) {
                  b0 = 3;
                  k = 2;
               } else {
                  b0 = 2;
                  abyte1[0] = (byte)i1;
                  k = 1;
               }
               break;
            case 2:
               if (l == i1) {
                  this.spr_u06E9__u250D_/* $VF was: spr۩┍ */(abyte1, k);
                  b0 = 3;
                  k = 2;
               } else {
                  int j2 = k;
                  b1 = (byte)i1;
                  k++;
                  abyte1[j2] = b1;
                  if (k == 128) {
                     this.spr_u06E9__u250D_/* $VF was: spr۩┍ */(abyte1, k);
                     b0 = 1;
                     k = 0;
                  }
               }
               break;
            case 3:
               if (l != i1) {
                  this.spr_u201C__u250D_/* $VF was: spr“┍ */(i1, k);
                  b0 = 1;
                  k = 0;
               } else if (++k == 128) {
                  this.spr_u201C__u250D_/* $VF was: spr“┍ */(l, k);
                  b0 = 0;
               }
               break;
            default:
               throw new IllegalStateException(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001fm\u001fi\u0006hQT=CQu\u0005g\u0005c_"));
         }
      }

      sprbun sprbun;
      switch (b0) {
         case 1:
         case 2:

            int i2 = k;
            b1 = (byte)l;
            k++;
            abyte1[i2] = b1;
            sprbun = this;
            this.spr_u06E9__u250D_/* $VF was: spr۩┍ */(abyte1, k);
            break;
         case 3:
            sprbun = this;
            this.spr_u201C__u250D_/* $VF was: spr“┍ */(l, k);
            break;
         default:
            throw new IllegalStateException(sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0005Y\u0005]\u001c\\K`'wKA\u001fS\u001fWE"));
      }

      sprbun.spr_u233C_/* $VF was: spr⌼ */().spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-127);
   }

   @sprtea
   public sprbun(spreen spreen) {
      super(spreen);
   }

   private void spr_u06E9__u250D_(byte[] arg0, int arg1) {
      super.spr_u233C_().spr_u00AE__u2503_((byte)(arg1 - 1));
      super.spr_u233C_().spr_u215F__u00A9_(arg0, 0, arg1);
   }

   private void spr_u201C__u250D_(int arg0, int arg1) {
      super.spr_u233C_().spr_u00AE__u2503_((byte)(257 - arg1));
      super.spr_u233C_().spr_u00AE__u2503_((byte)arg0);
   }
}
