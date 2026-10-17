package com.spire.presentation.packages;

import java.security.PublicKey;

public class sprrfb implements sprt, PublicKey {
   private static final long spr_u2026_ = 1L;
   private sprbhb spr_u203C_;
   private sprbhb spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public String getAlgorithm() {
      return sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0000g\u001e");
   }

   @Override
   public byte[] getEncoded() {
      return sprleb.spr_u252B__u2046_/* $VF was: spr┫⁆ */(
         new sprije(
            sprda.spr_u2022_,
            new spriza(
                  this.spr_u201D_.spr_u2020__u2042_/* $VF was: spr†⁂ */(),
                  this.spr_u201D_.spr_u250F__u2042_/* $VF was: spr┏⁂ */(),
                  this.spr_u201D_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(),
                  this.spr_u201D_.spr_u2522__u2046_/* $VF was: spr┢⁆ */()
               )
               .spr_u201C_/* $VF was: spr“ */()
         ),
         new sprsbb(this.spr_u2031_)
      );
   }

   public sprbhb spr_u222E__u2046_/* $VF was: spr∮⁆ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u250E__u2046_/* $VF was: spr┎⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0013&\rU.\u0000<\u00197\u0016~\u001e;\f~O~"))
         .append(new String(sprmma.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2031_)))
         .append("\n")
         .append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(]*\\9\u0014\"Rm`?Q(Gw\u0014G"))
         .toString();

      int i;
      for (int j = i = 0; j < this.spr_u201D_.spr_u250F__u2042_/* $VF was: spr┏⁂ */().length; j = i) {
         StringBuilder stringbuilder = new StringBuilder()
            .insert(0, s)
            .append(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9?\f;\u0007~"))
            .append(i)
            .append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u000em"))
            .append(this.spr_u201D_.spr_u250F__u2042_/* $VF was: spr┏⁂ */()[i])
            .append(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\t\u001c0\u0001;\u00070\u001c*\u000f\u000e\u0014,\u00143\u0010*\u0010,O~"))
            .append(this.spr_u201D_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()[i])
            .append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0006\u000em"))
            .append(this.spr_u201D_.spr_u2522__u2046_/* $VF was: spr┢⁆ */()[i]);
         i++;
         s = stringbuilder.append("\n").toString();
      }

      return s;
   }

   public sprrfb(sprbbb sprbbb) {
      this(sprbbb.spr_u2157_/* $VF was: spr⅗ */(), sprbbb.spr_u25D1_/* $VF was: spr◑ */());
   }

   public sprrfb(byte[] abyte, sprbhb sprbhb) {
      this.spr_u201D_ = sprbhb;
      this.spr_u2031_ = abyte;
   }

   @Override
   public String getFormat() {
      return spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006[kEg");
   }

   public sprrfb(spryxa spryxa) {
      this(spryxa.spr_u2157_/* $VF was: spr⅗ */(), spryxa.spr_u25D1_/* $VF was: spr◑ */());
   }
}
