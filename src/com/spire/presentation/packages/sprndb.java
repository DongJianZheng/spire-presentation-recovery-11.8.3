package com.spire.presentation.packages;

import java.security.PublicKey;

public class sprndb implements PublicKey {
   private short[][] spr_u2018_;
   private short[][] spr_u2020_;
   private short[] spr_u2026_;
   private int spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private sprkgb spr_u2031_;

   public short[] spr_u233E__u2042_/* $VF was: spr⌾⁂ */() {
      return sprzra.spr_u2449__u2021_/* $VF was: spr⑉‡ */(this.spr_u2026_);
   }

   public short[][] spr_u257E__u2046_/* $VF was: spr╾⁆ */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] getEncoded() {
      sprvxa sprvxa = new sprvxa(this.spr_u203C_, this.spr_u2020_, this.spr_u2018_, this.spr_u2026_);
      return sprleb.spr_u252B__u2046_/* $VF was: spr┫⁆ */(new sprije(sprda.spr_u2122_, sprume.spr_u201D_), sprvxa);
   }

   @Override
   public String getFormat() {
      return sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c!\u000e?\u0002");
   }

   public int spr_u258D__u2046_/* $VF was: spr▍⁆ */() {
      return this.spr_u203C_;
   }

   public sprndb(sproma sproma) {
      this(sproma.spr_u258D__u2046_/* $VF was: spr▍⁆ */(), sproma.spr_u257E__u2046_/* $VF was: spr╾⁆ */(), sproma.spr_u258E__u2046_/* $VF was: spr▎⁆ */(), sproma.spr_u233E__u2042_/* $VF was: spr⌾⁂ */());
   }

   public sprndb(int i, short[][] ashort, short[][] ashort1, short[] ashort2) {
      this.spr_u203C_ = i;
      this.spr_u2020_ = ashort;
      this.spr_u2018_ = ashort1;
      this.spr_u2026_ = ashort2;
   }

   public short[][] spr_u258E__u2046_/* $VF was: spr▎⁆ */() {
      short[][] ashort2 = new short[this.spr_u2018_.length][];
      boolean flag = true;
      short[][] ashort = ashort2;

      int i;
      for (int j = i = 0; j != this.spr_u2018_.length; j = i) {
         int k = i;
         short[] ashort1 = sprzra.spr_u2449__u2021_/* $VF was: spr⑉‡ */(this.spr_u2018_[i]);
         i++;
         ashort[k] = ashort1;
      }

      return ashort;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_;
      return ((this.spr_u203C_ * 37 + sprzra.spr_u2242__u201D_/* $VF was: spr≂” */(this.spr_u2020_)) * 37 + sprzra.spr_u2242__u201D_/* $VF was: spr≂” */(this.spr_u2018_)) * 37
         + sprzra.spr_u2157__u201D_/* $VF was: spr⅗” */(this.spr_u2026_);
   }

   public sprndb(sprhfb sprhfb) {
      this(sprhfb.spr_u258D__u2046_/* $VF was: spr▍⁆ */(), sprhfb.spr_u257E__u2046_/* $VF was: spr╾⁆ */(), sprhfb.spr_u258E__u2046_/* $VF was: spr▎⁆ */(), sprhfb.spr_u233E__u2042_/* $VF was: spr⌾⁂ */());
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprndb) {
         sprndb sprndb = (sprndb)object;
         return this.spr_u203C_ == sprndb.spr_u258D__u2046_/* $VF was: spr▍⁆ */()
            && spriya.spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(this.spr_u2020_, sprndb.spr_u257E__u2046_/* $VF was: spr╾⁆ */())
            && spriya.spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(this.spr_u2018_, sprndb.spr_u258E__u2046_/* $VF was: spr▎⁆ */())
            && spriya.spr_u2531__u2046_/* $VF was: spr┱⁆ */(this.spr_u2026_, sprndb.spr_u233E__u2042_/* $VF was: spr⌾⁂ */());
      } else {
         return false;
      }
   }

   @Override
   public final String getAlgorithm() {
      return sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004Z?U4T!");
   }
}
