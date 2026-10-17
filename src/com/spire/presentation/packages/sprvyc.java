package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprvyc {
   public short spr_u201D_;
   public Object spr_u2031_;

   public spryje spr_u2522__uFE34_/* $VF was: spr┢︴ */() {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)1, this.spr_u2031_)) {
         throw new IllegalStateException(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a`XaM}SaX5\u001d{N2S}I2\\|\u001d]~Am@XaM}SaX"));
      } else {
         return (spryje)this.spr_u2031_;
      }
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u201D_, outputstream);
      switch (this.spr_u201D_) {
         case 1:

            sprzsc.spr_u2500__u2023_/* $VF was: spr─‣ */(((spryje)this.spr_u2031_).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"), outputstream);
            return;
         default:
            throw new spryad((short)80);
      }
   }

   public short spr_u233B__uFE3B_/* $VF was: spr⌻︻ */() {
      return this.spr_u201D_;
   }

   public static sprvyc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1;
      switch (short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream)) {
         case 1:

            spryje spryje = com.spire.presentation.packages.spryje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzsc.spr_u224B__uFE34_/* $VF was: spr≋︴ */(sprzsc.spr_u2154__u2023_/* $VF was: spr⅔‣ */(inputstream)));
            return new sprvyc(short1, spryje);
         default:
            throw new spryad((short)50);
      }
   }

   public sprvyc(short i, Object object) {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)i, object)) {
         throw new IllegalArgumentException(
            sprawba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "F\u0003\u0004\u0002\u0011\u001e\u000f\u0002\u0004VA\u0018\u0012Q\u000f\u001e\u0015Q\u0000\u001fA\u0018\u000f\u0002\u0015\u0010\u000f\u0012\u0004Q\u000e\u0017A\u0005\t\u0014A\u0012\u000e\u0003\u0013\u0014\u0002\u0005A\u0005\u0018\u0001\u0004"
            )
         );
      }

      this.spr_u201D_ = (short)i;
      this.spr_u2031_ = object;
   }

   public static boolean spr_u2509__uFE3B_/* $VF was: spr┉︻ */(short i, Object object) {
      switch (i) {
         case 1:

            return object instanceof spryje;
         default:
            throw new IllegalArgumentException(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("5Nf\\fHaikMw\u001a2Ta\u001dsS2H|NgMbR`IwY2KsQgX"));
      }
   }

   public Object spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      return this.spr_u2031_;
   }
}
