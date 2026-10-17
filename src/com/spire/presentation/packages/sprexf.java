package com.spire.presentation.packages;

public class sprexf {
   private final sprjcg[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final sprweg[] spr_u2031_;

   public byte[] spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u201D_;
   }

   public sprexf(int i, int j, int k, int l, int i1, int j1, byte[] abyte) {
      byte[] abyte9 = new byte[i];
      boolean flag3 = true;
      this.spr_u201D_ = abyte9;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, i);
      sprweg[] asprweg1 = new sprweg[j];
      boolean flag2 = true;
      this.spr_u2031_ = asprweg1;
      int k1 = i;

      int l1;
      for (int l3 = l1 = 0; l3 != j; l3 = l1) {
         byte[] abyte5 = new byte[i];
         boolean flag1 = true;
         byte[] abyte1 = abyte5;
         System.arraycopy(abyte, k1, abyte1, 0, i);
         k1 += i;
         byte[][] abyte6 = new byte[k][];
         flag1 = true;
         byte[][] abyte2 = abyte6;

         int i2;
         for (int k2 = i2 = 0; k2 != k; k2 = i2) {
            abyte9 = new byte[i];
            flag3 = true;
            abyte2[i2] = abyte9;
            System.arraycopy(abyte, k1, abyte2[i2], 0, i);
            i2++;
            k1 += i;
         }

         sprweg[] asprweg = this.spr_u2031_;
         int j3 = l1;
         sprweg sprweg = new sprweg(abyte1, abyte2);
         l1++;
         asprweg[j3] = sprweg;
      }

      sprjcg[] asprjcg1 = new sprjcg[l];
      flag2 = true;
      this.spr_u203C_ = asprjcg1;

      for (int l2 = l1 = 0; l2 != l; l2 = l1) {
         byte[] abyte7 = new byte[j1 * i];
         boolean flag = true;
         byte[] abyte3 = abyte7;
         System.arraycopy(abyte, k1, abyte3, 0, abyte3.length);
         k1 += abyte3.length;
         byte[][] abyte8 = new byte[i1][];
         flag = true;
         byte[][] abyte4 = abyte8;

         int j2;
         for (int i3 = j2 = 0; i3 != i1; i3 = j2) {
            abyte9 = new byte[i];
            flag3 = true;
            abyte4[j2] = abyte9;
            System.arraycopy(abyte, k1, abyte4[j2], 0, i);
            j2++;
            k1 += i;
         }

         sprjcg[] asprjcg = this.spr_u203C_;
         int k3 = l1;
         sprjcg sprjcg = new sprjcg(abyte3, abyte4);
         l1++;
         asprjcg[k3] = sprjcg;
      }

      if (k1 != abyte.length) {
         throw new IllegalArgumentException(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0001K\u0006M\u001cY\u001aIH[\u001aC\u0006KH@\rB\u000fX\u0000"));
      }
   }

   public sprjcg[] spr_u2449__u2242_/* $VF was: spr⑉≂ */() {
      return this.spr_u203C_;
   }

   public sprweg[] spr_u233C__u2243_/* $VF was: spr⌼≃ */() {
      return this.spr_u2031_;
   }
}
