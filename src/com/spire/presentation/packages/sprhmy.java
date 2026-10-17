package com.spire.presentation.packages;

public final class sprhmy {
   public static final long spr_u2020_ = 131072L;
   public static final int spr_u2026_ = 4;
   public static final long spr_u203C_ = 2L;
   public static final long spr_u201D_ = 1L;
   public static final long spr_u2031_ = 65536L;

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D)Y\u001au*`\u0010U'g+i8").equals(s)) {
         return 131072L;
      } else if (sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("NtRG~wkaesi}zMBp~qx`hv").equals(s)) {
         return 65536L;
      } else if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n`\u0010U'g+i8").equals(s)) {
         return 2L;
      } else if (sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tkaesi}zMBp~qx`hv").equals(s)) {
         return 1L;
      } else {
         throw new IllegalArgumentException(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("S!m!i8hoC<U'g+i8U;\u007f#c\tj.a<&!g\"ca"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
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

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (131072L == i) {
         return sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("OtRG~wkM^zlvbe");
      } else if (65536L == i) {
         return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("E)Y\u001au*`<n.b q\u0010I-u,s=c+");
      } else if (2L == i) {
         return sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("WkM^zlvbe");
      } else {
         return 1L == i ? sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t`<n.b q\u0010I-u,s=c+") : sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gcyc}z|-W~Aesi}zAykawK~lu~2{sagh<");
      }
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (131072L == i) {
         return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D)S<c)U'g+i8");
      } else if (65536L == i) {
         return sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("NtXaht~zlvbeBp~qx`hv");
      } else if (2L == i) {
         return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)U'g+i8");
      } else {
         return 1L == i
            ? sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kt~zlvbeBp~qx`hv")
            : sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ah$h q!&\nu\u001cn.b q\u001cr6j*@#g(uop.j:ca");
      }
   }

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[4];
      boolean flag = true;
      along[0] = 131072L;
      along[1] = 65536L;
      along[2] = 2L;
      along[3] = 1L;
      return along;
   }
}
