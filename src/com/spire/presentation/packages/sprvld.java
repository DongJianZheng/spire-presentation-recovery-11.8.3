package com.spire.presentation.packages;

public class sprvld extends sprwed {
   private static final byte spr_u201D_ = -4;
   private static final byte spr_u2031_ = 15;

   @Override
   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte = super.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
      spr_u2328__uFE3C_/* $VF was: spr⌨︼ */(abyte);
      return abyte;
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      super.spr_u250D_/* $VF was: spr┍ */(new sprccb(sprccb.spr_u257D__u2046_/* $VF was: spr╽⁆ */(), 256));
   }

   public static void spr_u2328__uFE3C_/* $VF was: spr⌨︼ */(byte[] abyte) {
      if (abyte.length != 32) {
         throw new IllegalArgumentException(
            sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0004D\u0012\u0019X\u0018^\b\u0000M\u0012\b\u0006]\u0018\\KJ\u000e\bY\u001d]\b\tA\u001f[E")
         );
      }

      abyte[19] = (byte)(abyte[19] & 15);
      abyte[23] = (byte)(abyte[23] & 15);
      abyte[27] = (byte)(abyte[27] & 15);
      abyte[31] = (byte)(abyte[31] & 15);
      abyte[20] = (byte)(abyte[20] & -4);
      abyte[24] = (byte)(abyte[24] & -4);
      abyte[28] = (byte)(abyte[28] & -4);
   }

   public static void spr_u2521__uFE3C_/* $VF was: spr┡︼ */(byte[] abyte) {
      if (abyte.length != 32) {
         throw new IllegalArgumentException(
            sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0N\fXQ\u0012P\u0014@J\u0005X@L\u0015R\u0014\u0001\u0002D@\u0013U\u0017@C\tU\u0013\u000f")
         );
      }

      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[19], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[23], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[27], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[31], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[20], (byte)-4);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[24], (byte)-4);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[28], (byte)-4);
   }

   private static void spr_u251D__uFE3C_(byte arg0, byte arg1) {
      if ((arg0 & ~arg1) != 0) {
         throw new IllegalArgumentException(sprnro.spr_u2156__u201C_("\"F\u001dI\u0007A\u000f\b\rG\u0019E\n\\KN\u0004ZKZKX\u0004Z\u001fA\u0004FKG\r\b;G\u0007QZ\u001b[\u001dKC\u000eQE"));
      }
   }
}
