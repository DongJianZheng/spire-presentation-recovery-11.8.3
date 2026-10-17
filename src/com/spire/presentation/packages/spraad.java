package com.spire.presentation.packages;

public class spraad {
   private int[] spr_u201D_;
   private byte[] spr_u2031_;

   public spraad(int[] aint, byte[] abyte) {
      if (aint != null && aint.length >= 1 && aint.length < 32768) {
         spraad spraad;
         if (abyte == null) {
            abyte = sprzsc.spr_u2026_;
            spraad = this;
         } else {
            if (abyte.length > 255) {
               throw new IllegalArgumentException(
                  sprphaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u00038\u0007tN0\u000f=\u0000<\u001as\f6N?\u0001=\t6\u001cs\u001a;\u000f=Na[fN1\u0017'\u000b ")
               );
            }

            spraad = this;
         }

         spraad.spr_u201D_ = aint;
         this.spr_u2031_ = abyte;
      } else {
         throw new IllegalArgumentException(
            sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Py\u0005f\u0003l\u0014}\u001ef\u0019Y\u0005f\u0011`\u001bl\u0004.Wd\u0002z\u0003)\u001fh\u0001lWe\u0012g\u0010}\u001f)\u0011{\u0018dW8W}\u0018)_;)8B)Z)F "
            )
         );
      }
   }

   public byte[] spr_u201C__uFE34_/* $VF was: spr“︴ */() {
      return this.spr_u2031_;
   }

   public int[] spr_u2518__u2023_/* $VF was: spr┘‣ */() {
      return this.spr_u201D_;
   }
}
