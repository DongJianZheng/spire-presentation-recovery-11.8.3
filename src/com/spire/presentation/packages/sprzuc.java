package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprzuc {
   public short spr_u201D_;
   public short spr_u2031_;

   public short spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprzuc sprzuc;
      return !(object instanceof sprzuc)
         ? false
         : (sprzuc = (sprzuc)object).spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() == this.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */()
            && sprzuc.spr_u2046_/* $VF was: spr⁆ */() == this.spr_u2046_/* $VF was: spr⁆ */();
   }

   public short spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_;
   }

   public sprzuc(short i, short j) {
      if (!sprzsc.spr_u2026__u2023_/* $VF was: spr…‣ */((short)i)) {
         throw new IllegalArgumentException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("aS'H.\u001cfH.T3W\"\u001b$^fZfN/U2\u0003"));
      }

      if (!sprzsc.spr_u2026__u2023_/* $VF was: spr…‣ */((short)j)) {
         throw new IllegalArgumentException(sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e.P:W<M(K8\u001e}J5V(U9\u0019?\\}X}L4W)\u0001"));
      }

      if (j == 0) {
         throw new IllegalArgumentException(
            sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c5R!U'O3I#\u001cfv\u0013h\u0012\u001b\bt\u0012\u001b$^f\u0019'U)U?V)N5\u0019")
         );
      }

      this.spr_u2031_ = (short)i;
      this.spr_u201D_ = (short)j;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */(), outputstream);
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u2046_/* $VF was: spr⁆ */(), outputstream);
   }

   @Override
   public int hashCode() {
      return this.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() << 16 | this.spr_u2046_/* $VF was: spr⁆ */();
   }

   public static sprzuc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream);
      short short2 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream);
      return new sprzuc(short1, short2);
   }
}
