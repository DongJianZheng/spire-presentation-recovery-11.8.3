package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public abstract class spryqg extends spryvg {
   public static final String spr_u2020_ = "com.spire.psmodel.security.openpgp.session_key_obfuscation";
   public boolean spr_u2026_;
   public boolean spr_u203C_;
   public static final long spr_u201D_ = 0L;
   private sprvbh spr_u2031_;

   @Override
   public sprzcm spr_u2523__u232B_/* $VF was: spr┣⌫ */(int i, int j, byte[] abyte) throws sprtqg {
      return null;
   }

   public spryqg(sprvbh sprvbh) {
      switch (sprvbh.spr_u250F_/* $VF was: spr┏ */()) {
         case 1:
         case 2:
         case 16:
         case 18:
         case 20:
            this.spr_u2031_ = sprvbh;
            this.spr_u203C_ = spr_u2516__u2326_/* $VF was: spr┖⌦ */();
            return;
         case 3:
            throw new IllegalArgumentException(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fg!!;&:u*&.hoT\u001cG\u0010U\u0006A\u0001&$c6&)i=&*h,t6v;o ha"));
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o=q=u$ts{ c>w6n!s0:2v4u!s'r> s"))
                  .append(sprvbh.spr_u250F_/* $VF was: spr┏ */())
                  .toString()
            );
         case 17:
            throw new IllegalArgumentException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010{==':&i6:\u0017I\u0012:5u!:6t0h*j's<t}"));
         case 19:
            throw new IllegalArgumentException(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fg!!;&:u*&\nE\u000bU\u000e&)i=&*h,t6v;o ha"));
      }
   }

   public byte[][] spr_u246B__u2326_/* $VF was: spr⑫⌦ */(byte[] abyte) throws sprtqg {
      switch (this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */()) {
         case 1:
         case 2:

            byte[][] abyte6 = new byte[1][];
            boolean flag1 = true;
            abyte6[0] = this.spr_u2526__u2326_/* $VF was: spr┦⌦ */(abyte);
            return abyte6;
         case 16:
         case 20:
            byte[] abyte4 = new byte[abyte.length / 2];
            boolean flag = true;
            byte[] abyte2 = abyte4;
            abyte4 = new byte[abyte.length / 2];
            flag = true;
            byte[] abyte3 = abyte4;
            System.arraycopy(abyte, 0, abyte2, 0, abyte2.length);
            System.arraycopy(abyte, abyte2.length, abyte3, 0, abyte3.length);
            byte[][] abyte5 = new byte[2][];
            flag = true;
            byte[][] abyte1 = abyte5;
            abyte1[0] = this.spr_u2526__u2326_/* $VF was: spr┦⌦ */(abyte2);
            abyte1[1] = this.spr_u2526__u2326_/* $VF was: spr┦⌦ */(abyte3);
            return abyte1;
         case 18:
            byte[][] abyte7 = new byte[1][];
            boolean flag2 = true;
            abyte7[0] = abyte;
            return abyte7;
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(0, sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("s!m!i8hog<\u007f\"k*r=o,&.j(i=o;n\"<o"))
                  .append(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */())
                  .toString()
            );
      }
   }

   public abstract byte[] spr_u2121__u2326_/* $VF was: spr℡⌦ */(sprvbh sprvbh, byte[] abyte) throws sprtqg;

   public spryqg spr_u06E9__u232B_/* $VF was: spr۩⌫ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      return this;
   }

   @Override
   public sprzcm spr_u2013__u232B_/* $VF was: spr–⌫ */(int i, byte[] abyte) throws sprtqg {
      long j;
      return sprmim.spr_u21A1__u2476_/* $VF was: spr↡⑶ */(
         this.spr_u2026_ ? (j = 0L) : this.spr_u2031_.spr_u2595__u2013_/* $VF was: spr▕– */(),
         this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */(),
         this.spr_u246B__u2326_/* $VF was: spr⑫⌦ */(this.spr_u2121__u2326_/* $VF was: spr℡⌦ */(this.spr_u2031_, abyte))
      );
   }

   @Override
   public sprzcm spr_u00A7__u232B_/* $VF was: spr§⌫ */(int i, int j, byte[] abyte) throws sprtqg {
      return null;
   }

   public spryqg spr_u2247__u232B_/* $VF was: spr≇⌫ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
      return this;
   }

   private byte[] spr_u2526__u2326_(byte[] arg0) throws sprtqg {
      try {
         return (new sprghm(new BigInteger(1, arg0))).spr_u2018_();
      } catch (IOException var3) {
         throw new sprtqg((new StringBuilder()).insert(0, sprdfj.spr_u2156__u201C_("S=l2v:~sW\u0003Ss\u007f=y<~:t4 s")).append(var3.getMessage()).toString(), var3);
      }
   }

   private static boolean spr_u2516__u2326_() {
      java.lang.String recoveredValue0 = "com.spire.psmodel.security.openpgp.session_key_obfuscation";
      boolean recoveredValue1 = com.spire.presentation.packages.sprjcf.spr_u2102__u222C_((java.lang.String)(recoveredValue0), (boolean)(((0 & 1) != 0)));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }
}
