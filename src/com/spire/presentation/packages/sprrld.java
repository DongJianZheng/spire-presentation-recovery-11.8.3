package com.spire.presentation.packages;

public class sprrld extends sprbfd {
   private int[] spr_u2026_;
   private boolean spr_u203C_;
   public static final int spr_u2026_const = 8;
   private int[] spr_u201D_;
   private int[] spr_u2031_ = null;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u000f$/\u0013/W/\u0019-\u001e$\u0012j\u0019%\u0003j\u001e$\u001e>\u001e+\u001b#\u0004/\u0013")
         );
      }

      if (i + 8 > abyte.length) {
         throw new sprjkd(spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#R:I>\u001c(I,Z/NjH%SjO\"S8H"));
      }

      if (j + 8 > abyte1.length) {
         throw new spreid(sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018?\u0003:\u0002>W(\u0002,\u0011/\u0005j\u0003%\u0018j\u0004\"\u00188\u0003"));
      }

      byte[] abyte3 = new byte[8];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      if (this.spr_u203C_) {
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2031_, abyte, i, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2026_, abyte2, 0, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u201D_, abyte2, 0, abyte1, j);
      } else {
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u201D_, abyte, i, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2026_, abyte2, 0, abyte2, 0);
         this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2031_, abyte2, 0, abyte1, j);
      }

      return 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ey\u0019Y.Y");
   }

   public sprrld() {
      this.spr_u2026_ = null;
      this.spr_u201D_ = null;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "#\u0019<\u0016&\u001e.W:\u00168\u0016'\u0012>\u00128W:\u00169\u0004/\u0013j\u0003%W\u000e2\u0019\u0012.\u0012j\u001e$\u001e>WgW"
                  )
               )
               .append(sprt.getClass().getName())
               .toString()
         );
      }

      byte[] abyte;
      if ((abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */()).length != 24 && abyte.length != 16) {
         throw new IllegalArgumentException(spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("!Y3\u001c9U0YjQ?O>\u001c(Yj\r|\u001c%Nj\u000e~\u001c(E>Y9\u0012"));
      }

      this.spr_u203C_ = (boolean)i;
      byte[] abyte4 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      this.spr_u2031_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, abyte1);
      abyte4 = new byte[8];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 8, abyte2, 0, abyte2.length);
      byte[] abyte5;
      if (!i) {
         flag = true;
         abyte5 = abyte2;
      } else {
         flag = false;
         abyte5 = abyte2;
      }

      this.spr_u2026_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */(flag, abyte5);
      if (abyte.length == 24) {
         abyte4 = new byte[8];
         flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 16, abyte3, 0, abyte3.length);
         this.spr_u201D_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, abyte3);
      } else {
         this.spr_u201D_ = this.spr_u2031_;
      }
   }
}
