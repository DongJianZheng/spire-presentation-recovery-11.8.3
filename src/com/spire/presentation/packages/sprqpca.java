package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.util.Calendar;

public class sprqpca {
   public String[] spr_u00AE_;
   public String spr_u00A9_;
   public String[] spr_u2019_;
   public String[] spr_u00B6_;
   public Calendar spr_u201C_;
   private static String[] spr_u2018_;
   public String[] spr_u2020_;
   public String[] spr_u2026_;
   public String[] spr_u203C_;
   private static sprmy spr_u201D_ = new spralq((sprmy)sprocia.spr_u201C__u2242__uFEFF__u2014_/* $VF was: spr“≂﻿— */());
   public String[] spr_u2031_;

   public sprqpca(String s, String[] astring, String[] astring1, String[] astring2, String[] astring3, String[] astring4, String[] astring5, String[] astring6) throws AppException {
      this.spr_u00A9_ = s;
      this.spr_u201C_ = (Calendar)spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
      if (this.spr_u201C_ == null) {
         throw new AppException(
            new StringBuilder().insert(0, sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("~$C/E$V&\u0017/O)R:C#X$\rjB$\\$X=YjT+[/Y.V8\rj")).append(s).toString()
         );
      }

      this.spr_u2019_ = astring;
      this.spr_u2031_ = astring1 != null ? astring1 : this.spr_u2019_;
      this.spr_u2020_ = astring2;
      this.spr_u00B6_ = astring3 != null ? astring3 : this.spr_u2020_;
      this.spr_u2026_ = astring4 != null ? astring4 : this.spr_u2020_;
      this.spr_u203C_ = astring5 != null ? astring5 : this.spr_u2026_;
      this.spr_u00AE_ = astring6 != null ? astring6 : spr_u2018_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "";
      astring[1] = "";
      spr_u2018_ = astring;
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spremo.spr_u2156__u201C_/* $VF was: spr⅖“ */("!E"), new sprqdja());
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("_#"), new sprqcja());
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */("tb", new sprdgja());
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spremo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".R"), new sprjgja());
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("]+"), new sprjbja());
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spremo.spr_u2156__u201C_/* $VF was: spr⅖“ */("-X"), new spruyia());
   }
}
