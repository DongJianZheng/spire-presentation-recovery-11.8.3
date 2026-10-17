package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprool {
   public sprgum spr_u201D_;
   public static final sprddm spr_u2031_ = new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_);

   public sprool(sprvhm sprvhm, sprjj sprjj) throws sprzwl {
      try {
         if (!sprjj.spr_u250C_/* $VF was: spr┌ */().equals(spr_u2031_)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("jrie%OM](-%\u007fdr%~`<po`x%klhm<WyvlLX%1%zjikx?<"))
                  .append(sprjj.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())
                  .toString()
            );
         }

         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         outputstream.close();
         this.spr_u201D_ = new sprgum(new sprfvg(sprjj.spr_u2525_/* $VF was: spr┥ */()));
      } catch (Exception exception) {
         throw new sprzwl(
            new StringBuilder()
               .insert(0, sprwmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004o\u001b\u007f\u0018x\u0019=\u0017o\u0011|\u0000t\u001azTT0'T"))
               .append(exception)
               .toString(),
            exception
         );
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public sprool(sprgum sprgum) {
      this.spr_u201D_ = sprgum;
   }

   public sprool(sprnbm sprnbm) {
      this.spr_u201D_ = new sprgum(sprnbm);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprool)) {
         return false;
      }

      sprool sprool = (sprool)object;
      return this.spr_u201D_.equals(sprool.spr_u201D_);
   }

   public sprgum spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }
}
