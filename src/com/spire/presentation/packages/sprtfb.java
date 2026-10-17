package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;

public class sprtfb implements PrivateKey {
   private short[] spr_u201C_;
   private short[][] spr_u2018_;
   private short[][] spr_u2020_;
   private short[] spr_u2026_;
   private int[] spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private sprjya[] spr_u2031_;

   public short[] spr_u2155__u2020_/* $VF was: spr⅕† */() {
      return this.spr_u201C_;
   }

   @Override
   public byte[] getEncoded() {
      sprfab sprfab = new sprfab(this.spr_u2020_, this.spr_u2026_, this.spr_u2018_, this.spr_u201C_, this.spr_u203C_, this.spr_u2031_);

      sprmke sprmkex;
      try {
         sprije sprije = new sprije(sprda.spr_u2122_, sprume.spr_u201D_);
         sprmkex = new sprmke(sprije, sprfab);
      } catch (IOException ioexception1) {
         ioexception1.printStackTrace();
         return null;
      }

      try {
         return sprmkex.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   @Override
   public String getFormat() {
      return sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001e\u0012}r\u0016");
   }

   public sprjya[] spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */() {
      return this.spr_u2031_;
   }

   public sprtfb(short[][] ashort, short[] ashort1, short[][] ashort2, short[] ashort3, int[] aint, sprjya[] asprjya) {
      this.spr_u2020_ = ashort;
      this.spr_u2026_ = ashort1;
      this.spr_u2018_ = ashort2;
      this.spr_u201C_ = ashort3;
      this.spr_u203C_ = aint;
      this.spr_u2031_ = asprjya;
   }

   @Override
   public final String getAlgorithm() {
      return sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(w\u0013x\u0018y\r");
   }

   public int[] spr_u2019__u2042_/* $VF was: spr’⁂ */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      int i;
      i = (
               (
                        (((i = this.spr_u2031_.length) * 37 + sprzra.spr_u2242__u201D_/* $VF was: spr≂” */(this.spr_u2020_)) * 37 + sprzra.spr_u2157__u201D_/* $VF was: spr⅗” */(this.spr_u2026_)) * 37
                           + sprzra.spr_u2242__u201D_/* $VF was: spr≂” */(this.spr_u2018_)
                     )
                     * 37
                  + sprzra.spr_u2157__u201D_/* $VF was: spr⅗” */(this.spr_u201C_)
            )
            * 37
         + sprzra.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u203C_);

      int j;
      for (int k = j = this.spr_u2031_.length - 1; k >= 0; k = j) {
         k = i * 37;
         sprjya sprjya = this.spr_u2031_[j];
         j--;
         i = k + sprjya.hashCode();
      }

      return i;
   }

   public short[][] spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprtfb) {
         sprtfb sprtfb = (sprtfb)object;
         boolean flag = true;
         flag = true && spriya.spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(this.spr_u2020_, sprtfb.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */());
         flag = flag && spriya.spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(this.spr_u2018_, sprtfb.spr_u00AC__u2046_/* $VF was: spr¬⁆ */());
         flag = flag && spriya.spr_u2531__u2046_/* $VF was: spr┱⁆ */(this.spr_u2026_, sprtfb.spr_u2328__u2042_/* $VF was: spr⌨⁂ */());
         flag = flag && spriya.spr_u2531__u2046_/* $VF was: spr┱⁆ */(this.spr_u201C_, sprtfb.spr_u2155__u2020_/* $VF was: spr⅕† */());
         flag = flag && Arrays.equals(this.spr_u203C_, sprtfb.spr_u2019__u2042_/* $VF was: spr’⁂ */());
         if (this.spr_u2031_.length != sprtfb.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */().length) {
            return false;
         }

         int i = this.spr_u2031_.length - 1;
         while (i >= 0) {
            sprjya left = this.spr_u2031_[i];
            sprjya right = sprtfb.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()[i];
            i--;
            flag &= left.equals(right);
         }

         return flag;
      } else {
         return false;
      }
   }

   public short[][] spr_u00AC__u2046_/* $VF was: spr¬⁆ */() {
      return this.spr_u2018_;
   }

   public sprtfb(sprygb sprygb) {
      this(
         sprygb.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */(),
         sprygb.spr_u2328__u2042_/* $VF was: spr⌨⁂ */(),
         sprygb.spr_u00AC__u2046_/* $VF was: spr¬⁆ */(),
         sprygb.spr_u2155__u2020_/* $VF was: spr⅕† */(),
         sprygb.spr_u2019__u2042_/* $VF was: spr’⁂ */(),
         sprygb.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()
      );
   }

   public short[] spr_u2328__u2042_/* $VF was: spr⌨⁂ */() {
      return this.spr_u2026_;
   }

   public sprtfb(sprlva sprlva) {
      this(
         sprlva.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */(),
         sprlva.spr_u2328__u2042_/* $VF was: spr⌨⁂ */(),
         sprlva.spr_u00AC__u2046_/* $VF was: spr¬⁆ */(),
         sprlva.spr_u2155__u2020_/* $VF was: spr⅕† */(),
         sprlva.spr_u2019__u2042_/* $VF was: spr’⁂ */(),
         sprlva.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()
      );
   }
}
