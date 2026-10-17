package com.spire.presentation.packages;

public final class sprusca {
   public static final boolean spr_u2026_ = !sprusca.class.desiredAssertionStatus();

   private final sprlkca[] spr_u2018_;
   private final String[] spr_u2020_;
   private static final int spr_u203C_ = 1073741824;
   private final int spr_u201D_;
   private static final int spr_u2031_ = 536870912;

   public sprusca(String... astring) {
      this.spr_u2020_ = astring;
      int i = spr_u21A1__u2157_/* $VF was: spr↡⅗ */(this.spr_u2020_.length);
      sprlkca[] asprlkca = new sprlkca[i];
      boolean flag = true;
      this.spr_u2018_ = asprlkca;
      int i1 = 0;
      this.spr_u201D_ = i - 1;

      for (int j = 0; i1 < this.spr_u2020_.length; i1 = ++j) {
         String s = this.spr_u2020_[j];
         if (!spr_u2026_ && s == null) {
            throw new AssertionError(sprwkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("z0KxC9^xJ7K+@\u007fZxO;M=^,\u000e6[4BxE=W+\u0000"));
         }

         int k;
         i1 = k = spr_u2529__u2158_/* $VF was: spr┩⅘ */(s.hashCode());

         while (true) {
            int l = i1 & this.spr_u201D_;
            sprlkca sprlkca;
            if ((sprlkca = this.spr_u2018_[l]) == null) {
               this.spr_u2018_[l] = new sprlkca(s, j);
               break;
            }

            if (sprlkca.spr_u203C_.equals(s)) {
               throw new IllegalArgumentException(new StringBuilder().insert(0, sprupq.spr_u2156__u201C_/* $VF was: spr⅖“ */("mpyi`fhql%b`p?)")).append(s).toString());
            }

            i1 = ++k;
         }
      }
   }

   public int spr_u2327__u2157_/* $VF was: spr⌧⅗ */(String s) {
      if (s == null) {
         return -1;
      }

      int i;
      int k = i = spr_u2529__u2158_/* $VF was: spr┩⅘ */(s.hashCode());

      while (true) {
         int j = k & this.spr_u201D_;
         sprlkca sprlkca;
         if ((sprlkca = this.spr_u2018_[j]) == null) {
            return -1;
         }

         if (sprlkca.spr_u203C_.equals(s)) {
            return sprlkca.spr_u201D_;
         }

         k = ++i;
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder(this.spr_u2020_.length * 16).append('{');
      String[] astring = this.spr_u2020_;
      int i = this.spr_u2020_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         String s = astring[j];
         StringBuilder stringbuilder1 = stringbuilder.append(s).append(sprwkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb\u000e"));
         int l = this.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s);
         j++;
         stringbuilder1.append(l).append("\r\n");
      }

      return stringbuilder.append('}').toString();
   }

   private static int spr_u2529__u2158_(int arg0) {
      int var1;
      int var10000 = var1 = arg0 ^ arg0 >>> 20 ^ arg0 >>> 12;
      return var10000 ^ var10000 >>> 7 ^ var1 >>> 4;
   }

   private static int spr_u21A1__u2157_(int arg0) {
      if (!(arg0 >= 536870912)) {
         int recoveredValue0 = java.lang.Integer.highestOneBit((int)(arg0));
         int recoveredValue1 = (recoveredValue0 << 2);
         return (int)(recoveredValue1);
      }
      boolean recoveredValue2 = com.spire.presentation.packages.sprusca.spr_u2026_;
      if ((recoveredValue2 ? 1 : 0) != 0) {
         return (int)(1073741824);
      } else {
         if (!(arg0 < 1073741824)) {
            java.lang.AssertionError recoveredValue6 = new java.lang.AssertionError((java.lang.Object)((com.spire.presentation.packages.sprupq.spr_u2156__u201C_((java.lang.String)(("ffie`jq`jg%}jf%ed{bl"))))));
            throw recoveredValue6;
         }
         return (int)(1073741824);
      }
   }
}
