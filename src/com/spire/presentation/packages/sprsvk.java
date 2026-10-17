package com.spire.presentation.packages;

public class sprsvk extends sprjyk {
   private static final byte spr_u201D_ = 15;
   private static final byte spr_u2031_ = -4;

   public static void spr_u2328__uFE3C_/* $VF was: spr⌨︼ */(byte[] abyte) {
      if (abyte.length != 32) {
         throw new IllegalArgumentException(
            sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0000C\u0016\u001e\\\u001fZ\u000f\u0004J\u0016\u000f\u0002Z\u001c[OM\n\u000f]\u001aY\u000f\rF\u001b\\A")
         );
      }

      abyte[3] = (byte)(abyte[3] & 15);
      abyte[7] = (byte)(abyte[7] & 15);
      abyte[11] = (byte)(abyte[11] & 15);
      abyte[15] = (byte)(abyte[15] & 15);
      abyte[4] = (byte)(abyte[4] & -4);
      abyte[8] = (byte)(abyte[8] & -4);
      abyte[12] = (byte)(abyte[12] & -4);
   }

   public static void spr_u2521__uFE3C_/* $VF was: spr┡︼ */(byte[] abyte) {
      if (abyte.length != 32) {
         throw new IllegalArgumentException(
            sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0000C\u0016\u001e\\\u001fZ\u000f\u0004J\u0016\u000f\u0002Z\u001c[OM\n\u000f]\u001aY\u000f\rF\u001b\\A")
         );
      }

      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[3], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[7], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[11], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[15], (byte)15);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[4], (byte)-4);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[8], (byte)-4);
      spr_u251D__uFE3C_/* $VF was: spr┝︼ */(abyte[12], (byte)-4);
   }

   @Override
   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte = super.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
      spr_u2328__uFE3C_/* $VF was: spr⌨︼ */(abyte);
      return abyte;
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      super.spr_u253A_/* $VF was: spr┺ */(new sprgye(sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */(), 256));
   }

   private static void spr_u251D__uFE3C_(byte arg0, byte arg1) {
      if ((arg0 & ~arg1) != 0) {
         throw new IllegalArgumentException(sprqnl.spr_u2156__u201C_("\u0001W>X$P,\u0019.V:T)Mh_'KhKhI'K<P'WhV.\u0019\u0018V$@y\nx\fhR-@f"));
      }
   }
}
