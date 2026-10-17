package com.spire.presentation.packages;

public final class sprmxp {
   private static final String[] spr_u203C_;
   private static final String[] spr_u201D_;
   private static final String[] spr_u2031_;

   public static String spr_u252A__u2535_/* $VF was: spr┪┵ */(byte i, byte j) {
      if (j == 0) {
         return "";
      }

      switch (i) {
         case 2:
         case 3:
         case 7:
         case 8:

            return spr_u201D_[j];
         case 4:
         case 6:
            if (j == 1) {
               return sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0002w");
            }

            return spr_u201D_[j];
         case 5:
         default:
            String s = j < spr_u2031_.length ? spr_u2031_[j] : spr_u201D_[j];
            if (i == 5 && (j & 4) != 0) {
               return s.replace(sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("L5E4A\"W"), sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011i\u0012t\u001el\u0013s\fu\u0012y"));
            } else {
               return i == 0 && (j & 32) != 0
                  ? s.replace(sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" V9K\"M$]"), sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002s\fl\u0013y\u0012o\u0004x"))
                  : s;
            }
      }
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("4E$E");
      astring[1] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0004}\u0005y\u0013o");
      astring[2] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" V9K\"M$]");
      astring[3] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013o\u0015c\u0012h\u0013y\u0000q");
      astring[4] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("#A$P9J7W");
      astring[5] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011i\u0012t\u001el\u0013s\fu\u0012y");
      astring[6] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" M>C");
      astring[7] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006s\u0000k\u0000e");
      astring[8] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S9J4K'[%T4E$A");
      astring[9] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002s\u000fh\br\u0014}\u0015u\u000er");
      spr_u203C_ = astring;
      astring = new String[64];
      flag = true;
      spr_u2031_ = astring;
      astring = new String[256];
      flag = true;
      spr_u201D_ = astring;

      int i;
      for (int j2 = i = 0; j2 < spr_u201D_.length; j2 = i) {
         astring = spr_u201D_;
         int i4 = i;
         String s = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("!Hw");
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = Integer.toBinaryString(i);
         String s1 = String.format(s, aobject).replace(' ', '0');
         i++;
         astring[i4] = s1;
      }

      spr_u2031_[0] = "";
      spr_u2031_[1] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004r\u0005c\u0012h\u0013y\u0000q");
      int[] aint2 = new int[]{1};
      spr_u2031_[8] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" E4@5@");
      int[] aint = aint2;
      int j = aint2.length;

      int k;
      for (int k2 = k = 0; k2 < j; k2 = k) {
         int l = aint[k];
         astring = spr_u2031_;
         int k3 = l | 8;
         String s2 = new StringBuilder().insert(0, spr_u2031_[l]).append(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0011}\u0005x\u0004x")).toString();
         k++;
         astring[k3] = s2;
      }

      spr_u2031_[4] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("A>@/L5E4A\"W");
      spr_u2031_[32] = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011n\bs\u0013u\u0015e");
      spr_u2031_[36] = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("5J4[8A1@5V#x V9K\"M$]");
      int[] aint4 = new int[3];
      flag = true;
      aint4[0] = 4;
      aint4[1] = 32;
      aint4[2] = 36;
      int[] aint3 = aint4;
      k = aint3.length;

      int i2;
      for (int l2 = i2 = 0; l2 < k; l2 = ++i2) {
         int i1 = aint3[i2];
         int[] aint1 = aint2;
         int j1 = aint2.length;

         int k1;
         for (int i3 = k1 = 0; i3 < j1; i3 = k1) {
            int l1 = aint1[k1];
            spr_u2031_[l1 | i1] = new StringBuilder().insert(0, spr_u2031_[l1]).append('|').append(spr_u2031_[i1]).toString();
            astring = spr_u2031_;
            int l3 = l1 | i1 | 8;
            String s3 = new StringBuilder()
               .insert(0, spr_u2031_[l1])
               .append('|')
               .append(spr_u2031_[i1])
               .append(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0011}\u0005x\u0004x"))
               .toString();
            k1++;
            astring[l3] = s3;
         }
      }

      for (int j3 = j = 0; j3 < spr_u2031_.length; j3 = ++j) {
         if (spr_u2031_[j] == null) {
            spr_u2031_[j] = spr_u201D_[j];
         }
      }
   }

   public static String spr_u222C__u2535_/* $VF was: spr∬┵ */(boolean i, int j, int k, byte l, byte i1) {
      String s2;
      if (l < spr_u203C_.length) {
         s2 = spr_u203C_[l];
      } else {
         s2 = sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@|U4B|");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = Byte.valueOf((byte)l);
         s2 = String.format(s2, aobject1);
      }

      String s = s2;
      String s1 = spr_u252A__u2535_/* $VF was: spr┪┵ */((byte)l, (byte)i1);
      s2 = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("dOa\f9\u0019q\u00049\u001cd\t%\u001cd\u0011p\u000f2\u001cdO");
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = i ? sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("L8") : sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0002");
      aobject[1] = j;
      aobject[2] = k;
      aobject[3] = s;
      aobject[4] = s1;
      return String.format(s2, aobject);
   }
}
