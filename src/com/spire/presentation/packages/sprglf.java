package com.spire.presentation.packages;

import java.security.PublicKey;

public class sprglf implements sprbj, PublicKey {
   private sprnye spr_u2026_;
   private byte[] spr_u203C_;
   private sprnye spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public byte[] spr_u250E__u2046_/* $VF was: spr┎⁆ */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O'[9(\u001a}\bd\u0003kJc\u000fqJ2J"))
         .append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u203C_)))
         .append("\n")
         .append(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006?'=&.n5(z\u001a(+?=`nP"))
         .toString();

      int i;
      for (int j = i = 0; j < this.spr_u2026_.spr_u250F__u2042_/* $VF was: spr┏⁂ */().length; j = i) {
         StringBuilder stringbuilder = new StringBuilder()
            .insert(0, s)
            .append(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000bq\u000fzJ"))
            .append(i)
            .append(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("ztz"))
            .append(this.spr_u2026_.spr_u250F__u2042_/* $VF was: spr┏⁂ */()[i])
            .append(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(=a\u0004|\u000fz\u0004a\u001er:i\u0018i\u0007m\u001em\u00182J"))
            .append(this.spr_u2026_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()[i])
            .append(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0011tz"))
            .append(this.spr_u2026_.spr_u2522__u2046_/* $VF was: spr┢⁆ */()[i]);
         i++;
         s = stringbuilder.append("\n").toString();
      }

      return s;
   }

   public sprnye spr_u222E__u2046_/* $VF was: spr∮⁆ */() {
      return this.spr_u2026_;
   }

   @Override
   public String getAlgorithm() {
      return sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O'[9");
   }

   public sprglf(byte[] abyte, sprnye sprnye) {
      this.spr_u2026_ = sprnye;
      this.spr_u203C_ = abyte;
   }

   public sprglf(spryxe spryxe) {
      this(spryxe.spr_u2157_/* $VF was: spr⅗ */(), spryxe.spr_u25D1_/* $VF was: spr◑ */());
   }

   @Override
   public byte[] getEncoded() {
      return sprxbf.spr_u2046__u2242_/* $VF was: spr⁆≂ */(
         new sprddm(
            sprbn.spr_u21C7_,
            new sprspg(
                  this.spr_u2026_.spr_u2020__u2042_/* $VF was: spr†⁂ */(),
                  this.spr_u2026_.spr_u250F__u2042_/* $VF was: spr┏⁂ */(),
                  this.spr_u2026_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(),
                  this.spr_u2026_.spr_u2522__u2046_/* $VF was: spr┢⁆ */()
               )
               .spr_u201C_/* $VF was: spr“ */()
         ),
         new sprafg(this.spr_u203C_)
      );
   }

   @Override
   public String getFormat() {
      return sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002`o~c");
   }
}
