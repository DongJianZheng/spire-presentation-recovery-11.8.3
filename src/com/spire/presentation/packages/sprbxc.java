package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprbxc {
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public short spr_u2031_;

   public static sprbxc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1;
      if (!sprlrc.spr_u2536__uFE34_/* $VF was: spr┶︴ */(short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream))) {
         throw new spryad((short)47);
      }

      int i = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream);
      sprmsc sprmsc;
      sprbsa.spr_u2502__u201D_/* $VF was: spr│” */(inputstream, sprmsc = new sprmsc());
      byte[] abyte;
      if ((abyte = sprmsc.spr_u252F__uFE34_/* $VF was: spr┯︴ */(i)) == null) {
         return null;
      }

      int j = sprmsc.size() - abyte.length;
      return new sprbxc(short1, abyte, j);
   }

   public void spr_u201D__uFE3B_/* $VF was: spr”︻ */(sprsc sprsc, OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u2031_, outputstream);
      sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(this.spr_u201D_.length);
      sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(this.spr_u201D_.length, outputstream);
      outputstream.write(this.spr_u201D_);
      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprsc.spr_u2580_/* $VF was: spr▀ */().spr_u2120_/* $VF was: spr℠ */(abyte);
      outputstream.write(abyte);
   }

   public sprbxc(short i, byte[] abyte, int j) {
      if (!sprlrc.spr_u2536__uFE34_/* $VF was: spr┶︴ */((short)i)) {
         throw new IllegalArgumentException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("zX$\\8\u000b}E.\f3C)\f<\f+M1E9\f\u0015I<^)N8M)a8_.M:I\tU-I}Z<@(I"));
      }

      if (abyte == null || abyte.length >= 65536) {
         throw new IllegalArgumentException(sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("pM6D;R6Yp\u001d:H$IwU6K2\u001d;X9Z#Uw\u0001w\u000f\t\fa"));
      }

      if (j < 16) {
         throw new IllegalArgumentException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b-M9H4B:`8B:X5\u000b}A(_)\f?I}M)\f1I<_)\fl\u001a"));
      }

      this.spr_u2031_ = (short)i;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = j;
   }
}
