package com.spire.presentation.packages;

public class sprrnl {
   private final sprsom spr_u2031_;

   public sprrnl(sprsom sprsom) {
      this.spr_u2031_ = sprsom;
   }

   public sprxpm spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() throws sprlyl {
      if (this.spr_u252A__u2476_/* $VF was: spr┪⑶ */()) {
         throw new IllegalStateException(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("v:g?h\"c.rve3t\"o0o5g\"cvg%m3bv`9tz&8i8cv`9s8b"));
      } else {
         return this.spr_u2031_.spr_u2513__u222B_/* $VF was: spr┓∫ */().spr_u2529__u222B_/* $VF was: spr┩∫ */().spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
      }
   }

   public boolean spr_u252A__u2476_/* $VF was: spr┪⑶ */() {
      return this.spr_u2031_.spr_u2513__u222B_/* $VF was: spr┓∫ */().spr_u2529__u222B_/* $VF was: spr┩∫ */().spr_u252A__u2476_/* $VF was: spr┪⑶ */();
   }

   public sprxpm spr_u2513__u2476_/* $VF was: spr┓⑶ */(sprlz sprlz) throws sprlyl {
      return sprxpm.spr_u2531__u201C_/* $VF was: spr┱“ */(
         this.spr_u2555__u2476_/* $VF was: spr╕⑶ */().spr_u06E9__u21A0_/* $VF was: spr۩↠ */().spr_u222D__u21A0_/* $VF was: spr∭↠ */().iterator().next().spr_u06E9__u246B_/* $VF was: spr۩⑫ */(sprlz)
      );
   }

   public sprkxl spr_u2555__u2476_/* $VF was: spr╕⑶ */() throws sprlyl {
      if (!this.spr_u252A__u2476_/* $VF was: spr┪⑶ */()) {
         throw new IllegalStateException(
            sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019\u0014\u001f\b\u0005\n\b\u001f\u0018Z\u001f\u001f\u000e\u000e\u0015\u001c\u0015\u0019\u001d\u000e\u0019Z\u001d\t\u0017\u001f\u0018Z\u001a\u0015\u000eV\\\u0014\u0013\u0014\u0019Z\u001a\u0015\t\u0014\u0018"
            )
         );
      } else {
         sprfum sprfum = this.spr_u2031_.spr_u2513__u222B_/* $VF was: spr┓∫ */();
         sprkxl sprkxl;
         if ((sprkxl = new sprkxl(new sprlvm(sprdl.spr_u2527_, sprfum.spr_u2529__u222B_/* $VF was: spr┩∫ */().spr_u2023__u222B_/* $VF was: spr‣∫ */().spr_u2540_/* $VF was: spr╀ */())))
               .spr_u06E9__u21A0_/* $VF was: spr۩↠ */()
               .spr_u2339_/* $VF was: spr⌹ */()
            != 1) {
            throw new IllegalStateException(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("2g\"gvc8e$\u007f&r3bv`9tvk9t3&\"n7hvi8cvt3e?v?c8r"));
         } else {
            return sprkxl;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 5;
      int l1 = 5 << 3 ^ 3;
      int i2 = 5 << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprsom spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }
}
