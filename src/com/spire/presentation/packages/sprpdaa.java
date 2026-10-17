package com.spire.presentation.packages;

@sprtea
public final class sprpdaa {
   public static final String spr_u201D_ = "en";
   public static final String spr_u2031_ = "application/xhtml+xml";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 5;
      int j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprekaa spr_u257B__u25CF_/* $VF was: spr╻● */(int i) throws sprieaa {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(i, sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013E\u0006p\u0005G\u0001t\u001dP\u0001"));
      sprekaa a;
      (a = new sprekaa()).spr_u322C__u20DD__u25CD_/* $VF was: spr㈬⃝◍ */(i);
      switch (i) {
         case 0:

            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u2031_);
            a.spr_u233C__u251A_/* $VF was: spr⌼┚ */("application/xhtml+xml");
            return a;
         case 1:
            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u2031_);
            a.spr_u2526__u2122_/* $VF was: spr┦™ */(true);
            a.spr_u25A1__u2122_/* $VF was: spr□™ */("-//W3C//DTD XHTML 1.1 plus MathML 2.0//EN");
            a.spr_u224B__u2122_/* $VF was: spr≋™ */("http://www.w3.org/Math/DTD/mathml2/xhtml-math11-f.dtd");
            return a;
         case 2:
            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u2026_);
            a.spr_u233C__u251A_/* $VF was: spr⌼┚ */("text/html");
            a.spr_u2586__u25CD_/* $VF was: spr▆◍ */(true);
            return a;
         case 3:
            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u203C_);
            a.spr_u2526__u2122_/* $VF was: spr┦™ */(true);
            return a;
         case 4:
            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u203C_);
            return a;
         case 5:
            a.spr_u250D__u00A7_/* $VF was: spr┍§ */(sprlnaa.spr_u2026_);
            a.spr_u233C__u251A_/* $VF was: spr⌼┚ */("text/html");
            return a;
         default:
            throw new sprieaa(
               new StringBuilder()
                  .insert(0, sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("'j\u0017|\u0002a\u0011p\u0017`Rw\u0005m\u0006g\u001a$\u0011e\u0001aR"))
                  .append(i)
                  .toString()
            );
      }
   }
}
