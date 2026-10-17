package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprkpba {
   private spriuba spr_u00AE_;
   public boolean spr_u00A9_;
   private String spr_u2019_;
   public boolean spr_u00B6_;
   private int spr_u201C_;
   public boolean spr_u2018_;
   public spryrba spr_u2020_;
   public sprwvn spr_u2026_;
   private String spr_u203C_ = "*";
   public sprtjba spr_u201D_;
   public static final String spr_u2031_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet";

   public boolean spr_u2447__u3004_/* $VF was: spr⑇〄 */() {
      return false;
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public sprkpba(spryrba spryrba, sprvhba sprvhba, sprinba sprinba) {
      this.spr_u2026_ = new sprwvn();
      this.spr_u00A9_ = false;
      this.spr_u00B6_ = false;
      this.spr_u2018_ = false;
      this.spr_u2020_ = spryrba;
      this.spr_u00AE_ = new spriuba(this);
      this.spr_u253E__u3004_/* $VF was: spr┾〄 */(sprvhba, sprinba, -1);
   }

   public void spr_u2512__u222F_/* $VF was: spr┒∯ */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_ = s;
   }

   public spriuba spr_u257E__u2516_/* $VF was: spr╾┖ */() {
      return this.spr_u00AE_;
   }

   public void spr_u251A__u3004_/* $VF was: spr┚〄 */() {
      this.spr_u00AE_.spr_u222D_/* $VF was: spr∭ */();
   }

   public String spr_u2525__u3004_/* $VF was: spr┥〄 */() {
      return this.spr_u2019_;
   }

   public sprwvn spr_u00B6__u3004_/* $VF was: spr¶〄 */() {
      return this.spr_u2026_;
   }

   public void spr_u250F__u3004_/* $VF was: spr┏〄 */(String s) {
      this.spr_u2019_ = s;
   }

   public void spr_u2122__u3020_/* $VF was: spr™〠 */(boolean i) {
   }

   public void spr_u2516__u3004_/* $VF was: spr┖〄 */(sprvhba sprvhba, sprinba sprinba) {
      this.spr_u253E__u3004_/* $VF was: spr┾〄 */(sprvhba, sprinba, -1);
   }

   public sprkpba(spryrba spryrba, sprvhba sprvhba, sprinba sprinba, int i) {
      this.spr_u2026_ = new sprwvn();
      this.spr_u00A9_ = false;
      this.spr_u00B6_ = false;
      this.spr_u2018_ = false;
      this.spr_u2020_ = spryrba;
      this.spr_u00AE_ = new spriuba(this);
      this.spr_u253E__u3004_/* $VF was: spr┾〄 */(sprvhba, sprinba, i);
   }

   public void spr_u253E__u3004_/* $VF was: spr┾〄 */(sprvhba sprvhba, sprinba sprinba, int i) {
      this.spr_u201D_ = (sprtjba)sprvhba.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      this.spr_u201D_.spr_u00AE_.spr_u201D_ = this;
      sprhfr a = sprvhba.spr_u2120__u253A_/* $VF was: spr℠┺ */("sheetData", sprtjba.spr_u201D_);
      sprhfr ax;
      if ((ax = sprvhba.spr_u2120__u253A_/* $VF was: spr℠┺ */("cols", sprtjba.spr_u201D_)) != null) {
         sprhfr[] asprhfr = ax.spr_u2122__u253C_/* $VF was: spr™┼ */("col", sprtjba.spr_u201D_);
         int j = asprhfr.length;

         int axx;
         for (int l = axx = 0; l < j; l = axx) {
            sprhfr sprhfrxx = asprhfr[axx];
            axx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, sprhfrxx);
         }
      }

      sprvhba sprvhbax;
      label26: {
         if (a != null) {
            if (i > -1) {
               sprvhbax = sprvhba;
               this.spr_u00AE_.spr_u2242__u3004_/* $VF was: spr≂〄 */(a, this.spr_u2026_, i);
               break label26;
            }

            this.spr_u00AE_.spr_u2242__u3004_/* $VF was: spr≂〄 */(a, this.spr_u2026_, i);
         }

         sprvhbax = sprvhba;
      }

      sprhfr axx;
      if ((axx = sprvhbax.spr_u2120__u253A_/* $VF was: spr℠┺ */("sheetProtection", sprtjba.spr_u201D_)) != null && "1".equals(axx.spr_u251B__u253B_/* $VF was: spr┛┻ */("sheet"))) {
         this.spr_u00A9_ = true;
      }
   }

   public void spr_u2328__u3004_/* $VF was: spr⌨〄 */(sprdpz sprdpz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr a;
      (a = this.spr_u201D_.spr_u2543__u322C__u20DD_/* $VF was: spr╃㈬⃝ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("sheetData", sprtjba.spr_u201D_)).spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      spragp spragp = new spragp();
      int i = 0;
      int j = 0;
      int k = 0;
      int ax = 0;
      Iterator iterator = this.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u203C_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      Iterator axx;
      while (iterator.hasNext()) {
         for (Iterator iterator2 = axx = ((spragp)iterator.next()).spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator2.hasNext(); iterator2 = axx) {
            sprolba axxx;
            if ((axxx = (sprolba)axx.next()).spr_u21AE__u2541_/* $VF was: spr↮╁ */() < i) {
               i = axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */();
            }

            if (axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() > j) {
               j = axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */();
            }

            if (axxx.spr_u250E__u2540_/* $VF was: spr┎╀ */() < k) {
               k = axxx.spr_u250E__u2540_/* $VF was: spr┎╀ */();
            }

            if (axxx.spr_u250E__u2540_/* $VF was: spr┎╀ */() > ax) {
               ax = axxx.spr_u250E__u2540_/* $VF was: spr┎╀ */();
            }

            if (spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() + 1) == null) {
               spragp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() + 1, new sprwvn());
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(axxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() + 1), sprwvn.class), axxx
            );
         }
      }

      sprpeja sprpeja = new sprpeja(i, k, j - 3, ax);
      new spritba(1, sprmon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016+\u0000&\u0007{"), sprpeja);

      for (Object __boxedElement167 : spragp.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { int i1 = (Integer)__boxedElement167;
         sprvgba axxx = (sprvgba)a.spr_u25A1__u253B_/* $VF was: spr□┻ */(sprvgba.spr_u2031_, sprtjba.spr_u201D_);
         axxx.spr_u2522__u322F__u20E0_/* $VF was: spr┢㈯⃠ */(i1);

         for (Object __recoveredObject171 : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(i1), sprwvn.class)) { sprolba axxxx = (sprolba)__recoveredObject171;
            axxxx.spr_u258C__u3004_/* $VF was: spr▌〄 */(axxx);
            if (!this.spr_u2018_ && axxxx.spr_u2019_ != null && axxxx.spr_u2019_ != "") {
               this.spr_u2018_ = true;
            }
         }
      }

      sprhfr sprhfrx;
      if (this.spr_u00B6_ && !this.spr_u2018_ && (sprhfrx = this.spr_u201D_.spr_u2543__u322C__u20DD_/* $VF was: spr╃㈬⃝ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("tableParts", sprtjba.spr_u201D_)) != null) {
         sprhfrx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      }

      if (this.spr_u00A9_) {
         sprhfr sprhfrxx;
         sprhfr sprhfrxxx;
         if ((sprhfrxx = this.spr_u201D_.spr_u2543__u322C__u20DD_/* $VF was: spr╃㈬⃝ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("sheetProtection", sprtjba.spr_u201D_)) != null) {
            sprhfrxxx = sprhfrxx;
            sprhfrxx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         } else {
            sprhfrxx = new sprhfr("", "sheetProtection", sprtjba.spr_u201D_, this.spr_u201D_);
            sprvhba sprvhba = this.spr_u201D_.spr_u2543__u322C__u20DD_/* $VF was: spr╃㈬⃝ */();
            sprhfrxxx = sprhfrxx;
            sprvhba.spr_u2522__u253B_/* $VF was: spr┢┻ */(sprhfrxx, a);
         }

         sprhfrxxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("sheet", "1");
         sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("objects", "1");
         sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("scenarios", "1");
      } else {
         sprhfr sprhfrxx;
         if ((sprhfrxx = this.spr_u201D_.spr_u2543__u322C__u20DD_/* $VF was: spr╃㈬⃝ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("sheetProtection", sprtjba.spr_u201D_)) != null) {
            sprhfrxx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         }
      }
   }
}
