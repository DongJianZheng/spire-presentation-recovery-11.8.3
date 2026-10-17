package com.spire.presentation.packages;

import java.security.SecureRandom;

/** @deprecated */
public class spreal implements sprkv {
   private SecureRandom spr_u203C_;
   private sprjs spr_u201D_;
   private sprkik spr_u2031_;

   public spreal(sprjs sprjs, SecureRandom securerandom) {
      this.spr_u201D_ = sprjs;
      this.spr_u203C_ = securerandom;
   }

   public sprbj spr_u25CF__uFE3B_/* $VF was: spr●︻ */(byte[] abyte, int i) {
      return this.spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(abyte, 0, i);
   }

   @Override
   public sprbj spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(byte[] abyte, int i, int j, int k) throws IllegalArgumentException {
      if (!this.spr_u2031_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0007b\u0003j\u0001nU`\u0010rUy\u0010z\u0000b\u0007n\u0011+\u0013d\u0007+\u0011n\u0016y\f{\u0001b\u001ae")
         );
      }

      byte[] abyte1 = new sprcrk(this.spr_u2031_, k, this.spr_u201D_).spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j));
      return new sprtpk(abyte1);
   }

   public sprbj spr_u2103__uFE3B_/* $VF was: spr℃︻ */(byte[] abyte, int i) {
      return this.spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(abyte, 0, abyte.length, i);
   }

   @Override
   public sprbj spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(byte[] abyte, int i, int j) throws IllegalArgumentException {
      if (this.spr_u2031_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprcqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wbe{nt'|bn'ebfr~urc7axu7byde~gs~hy"));
      }

      sprki sprki;
      byte[] abyte1;
      System.arraycopy(
         abyte1 = (sprki = new spratk(j, this.spr_u201D_, this.spr_u203C_).spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2031_)).spr_u2525__u2013_/* $VF was: spr┥– */(), 0, abyte, i, abyte1.length
      );
      return new sprtpk(sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprkik)) {
         throw new IllegalArgumentException(sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("'X4+\u001en\f+\u0007n\u0004~\u001cy\u0010o"));
      }

      this.spr_u2031_ = (sprkik)sprbj;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprcqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("UDF\\bz"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()),
            sprbj,
            this.spr_u2031_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() ? spriil.spr_u2019_ : spriil.spr_u201D_
         )
      );
   }
}
