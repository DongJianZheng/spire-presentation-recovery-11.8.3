package com.spire.presentation.packages;

import java.io.IOException;

public class sprbxm extends sprxgf {
   public static final sprbxm spr_u2018_ = new sprbxm((byte)-1);
   public static final sprqbn spr_u2020_ = new sprtbn(sprbxm.class, 1);
   private static final byte spr_u2026_ = 0;
   private static final byte spr_u203C_ = -1;
   private final byte spr_u201D_;
   public static final sprbxm spr_u2031_ = new sprbxm((byte)0);

   public static sprbxm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprbxm)spr_u2020_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public static sprbxm spr_u2154__u21C6_/* $VF was: spr⅔⇆ */(int i) {
      return i != 0 ? spr_u2018_ : spr_u2031_;
   }

   public static sprbxm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      if (abyte.length != 1) {
         throw new IllegalArgumentException(
            sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("!S,P&]-<\u0015}\u000fi\u0006<\u0010t\fi\u000fxCt\u0002j\u0006<R<\u0001e\u0017yCu\r<\nh")
         );
      }

      byte b0;
      switch (b0 = abyte[0]) {
         case -1:

            return spr_u2018_;
         case 0:
            return spr_u2031_;
         default:
            return new sprbxm(b0);
      }
   }

   @Override
   public String toString() {
      return this.spr_u2527__u222B_/* $VF was: spr┧∫ */() ? sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001d>\n") : sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\"P0Y");
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprbxm)) {
         return false;
      }

      sprbxm sprbxm = (sprbxm)sprxgf;
      return this.spr_u2527__u222B_/* $VF was: spr┧∫ */() == sprbxm.spr_u2527__u222B_/* $VF was: spr┧∫ */();
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, 1);
   }

   @Override
   public int hashCode() {
      return this.spr_u2527__u222B_/* $VF was: spr┧∫ */() ? 1 : 0;
   }

   public static sprbxm spr_u25A0__u21C6_/* $VF was: spr■⇆ */(boolean i) {
      return i ? spr_u2018_ : spr_u2031_;
   }

   public boolean spr_u2527__u222B_/* $VF was: spr┧∫ */() {
      return this.spr_u201D_ != 0;
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u00AC__u2502_/* $VF was: spr¬│ */((boolean)i, 1, this.spr_u201D_);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this.spr_u2527__u222B_/* $VF was: spr┧∫ */() ? spr_u2018_ : spr_u2031_;
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static sprbxm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprbxm) {
         return (sprbxm)object;
      }

      if (object instanceof byte[]) {
         byte[] abyte = (byte[])object;

         try {
            return (sprbxm)spr_u2020_.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        ")\n&\u0007*\u000fo\u001f K,\u0004!\u0018;\u0019:\b;K-\u0004 \u0007*\n!K)\u0019 \u0006o\t6\u001f*0\u0012Qo"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u000fp\u0006{\u0002pCs\u0001v\u0006\u007f\u0017<\nrC{\u0006h*r\u0010h\u0002r\u0000yY<"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   private sprbxm(byte value) {
      super();
      this.spr_u201D_ = value;
   }
}
