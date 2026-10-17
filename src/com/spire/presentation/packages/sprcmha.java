package com.spire.presentation.packages;

public final class sprcmha implements sprkq, Comparable<sprcmha> {
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public int compareTo(sprcmha value) {
      return this.spr_u258B__u21A0__uFEFF__u2014_(value);
   }

   public String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprraia.spr_u201D_;
         case 1:
            return Integer.toString(this.spr_u2026_);
         case 2:
            return this.spr_u2026_ + "." + this.spr_u201D_;
         default:
            if (this.spr_u2031_ == -1) {
               throw new sprquha();
            } else if (i == 3) {
               Object[] aobject = new Object[5];
               boolean flag = true;
               aobject[0] = this.spr_u2026_;
               aobject[1] = ".";
               aobject[2] = this.spr_u201D_;
               aobject[3] = ".";
               aobject[4] = this.spr_u2031_;
               return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
            } else if (this.spr_u203C_ == -1) {
               throw new sprquha();
            } else if (i != 4) {
               throw new sprquha();
            } else {
               Object[] aobject1 = new Object[7];
               boolean flag1 = true;
               aobject1[0] = this.spr_u2026_;
               aobject1[1] = ".";
               aobject1[2] = this.spr_u201D_;
               aobject1[3] = ".";
               aobject1[4] = this.spr_u2031_;
               aobject1[5] = ".";
               aobject1[6] = this.spr_u203C_;
               return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1);
            }
      }
   }

   public sprcmha(int i, int j) {
      this.spr_u2031_ = -1;
      this.spr_u203C_ = -1;
      if (i < 0) {
         throw new sprawja("major");
      }

      if (j < 0) {
         throw new sprawja("minor");
      }

      this.spr_u2026_ = i;
      this.spr_u201D_ = j;
   }

   public sprcmha(int i, int j, int k, int l) {
      this.spr_u2031_ = -1;
      this.spr_u203C_ = -1;
      if (i < 0) {
         throw new sprawja("major");
      }

      if (j < 0) {
         throw new sprawja("minor");
      }

      if (k < 0) {
         throw new sprawja("build");
      }

      if (l < 0) {
         throw new sprawja("revision");
      }

      this.spr_u2026_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = k;
      this.spr_u203C_ = l;
   }

   public short spr_u2541__u21AE__uFEFF__u2014_/* $VF was: spr╁↮﻿— */() {
      return (short)(this.spr_u203C_ & 65535);
   }

   public int spr_u2542__u2508_/* $VF was: spr╂┈ */() {
      return this.spr_u203C_;
   }

   public int spr_u257E__u2557_/* $VF was: spr╾╗ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = 0;
      return (i = 0 | (this.spr_u2026_ & 15) << 28) | (this.spr_u201D_ & 0xFF) << 20 | (this.spr_u2031_ & 0xFF) << 12 | this.spr_u203C_ & 4095;
   }

   public int spr_u258B__u21A0__uFEFF__u2014_/* $VF was: spr▋↠﻿— */(sprcmha sprcmha) {
      if (sprcmha == null) {
         return 1;
      } else if (this.spr_u2026_ != sprcmha.spr_u2026_) {
         return this.spr_u2026_ > sprcmha.spr_u2026_ ? 1 : -1;
      } else if (this.spr_u201D_ != sprcmha.spr_u201D_) {
         return this.spr_u201D_ > sprcmha.spr_u201D_ ? 1 : -1;
      } else if (this.spr_u2031_ != sprcmha.spr_u2031_) {
         return this.spr_u2031_ > sprcmha.spr_u2031_ ? 1 : -1;
      } else if (this.spr_u203C_ == sprcmha.spr_u203C_) {
         return 0;
      } else {
         return this.spr_u203C_ > sprcmha.spr_u203C_ ? 1 : -1;
      }
   }

   public sprcmha() {
      this.spr_u2031_ = -1;
      this.spr_u203C_ = -1;
      this.spr_u2026_ = 0;
      this.spr_u201D_ = 0;
   }

   public short spr_u2543__u21AE__uFEFF__u2014_/* $VF was: spr╃↮﻿— */() {
      return (short)(this.spr_u203C_ >> 16);
   }

      public static boolean spr_u252E__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprpaba.spr_u2156__u201C_((java.lang.String)(("}\u0016"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprcmha)(arg0)).spr_u258B__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprcmha)(arg1));
      if (!(recoveredValue4 > 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public int spr_uFE3C__u21AE__uFEFF__u2014_/* $VF was: spr︼↮﻿— */() {
      return this.spr_u2026_;
   }

   public sprcmha(int i, int j, int k) {
      this.spr_u2031_ = -1;
      this.spr_u203C_ = -1;
      if (i < 0) {
         throw new sprawja("major");
      }

      if (j < 0) {
         throw new sprawja("minor");
      }

      if (k < 0) {
         throw new sprawja("build");
      }

      this.spr_u2026_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = k;
   }

   public sprcmha(String s) {
      int j = -1;
      int k = -1;
      int l = -1;
      int i1 = -1;
      if (s == null) {
         throw new sprkyja("version");
      }

      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '.';
      int i;
      String[] astring;
      if ((i = (astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s, achar)).length) >= 2 && i <= 4) {
         if (i > 0) {
            j = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[0]);
         }

         if (i > 1) {
            k = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[1]);
         }

         if (j < 0) {
            throw new sprawja("major");
         }

         if (k < 0) {
            throw new sprawja("minor");
         }

         if (i > 2 && (l = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[2])) < 0) {
            throw new sprawja("build");
         }

         if (i > 3 && (i1 = sprmija.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[3])) < 0) {
            throw new sprawja("revision");
         }

         this.spr_u2026_ = j;
         this.spr_u201D_ = k;
         this.spr_u2031_ = l;
         this.spr_u203C_ = i1;
      } else {
         throw new sprquha(sprvly.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016s'i';/n1oby';p7b(bt0;v;!t/k-u'u6hbr,;6s';4~0h+t,;1o0r,|l"));
      }
   }

   @Override
   public String toString() {
      if (this.spr_u2031_ == -1) {
         return this.spr_u2243_/* $VF was: spr≃ */(2);
      } else {
         return this.spr_u203C_ == -1 ? this.spr_u2243_/* $VF was: spr≃ */(3) : this.spr_u2243_/* $VF was: spr≃ */(4);
      }
   }

      public static boolean spr_u25A2__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcmha.spr_u254B__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprcmha)(arg1), (com.spire.presentation.packages.sprcmha)(arg0));
      return recoveredValue0;
   }


      public static boolean spr_u2159__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(null));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
         return recoveredValue1;
      }
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprcmha)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue2;
   }


   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprcmha sprcmha = (sprcmha)object;
         return this.spr_u2026_ == sprcmha.spr_u2026_ && this.spr_u201D_ == sprcmha.spr_u201D_ && this.spr_u2031_ == sprcmha.spr_u2031_ && this.spr_u203C_ == sprcmha.spr_u203C_;
      } else {
         return false;
      }
   }

      public static boolean spr_u3020__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcmha.spr_u2159__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmha)(arg0), (com.spire.presentation.packages.sprcmha)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public static boolean spr_u2593__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcmha.spr_u252E__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmha)(arg1), (com.spire.presentation.packages.sprcmha)(arg0));
      return recoveredValue0;
   }


   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprcmha sprcmha = new sprcmha();
      sprcmha.spr_u2026_ = this.spr_u2026_;
      sprcmha.spr_u201D_ = this.spr_u201D_;
      sprcmha.spr_u2031_ = this.spr_u2031_;
      sprcmha.spr_u203C_ = this.spr_u203C_;
      return sprcmha;
   }

   public int spr_u2509__u21AE__uFEFF__u2014_/* $VF was: spr┉↮﻿— */() {
      return this.spr_u201D_;
   }

      public static boolean spr_u254B__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprcmha arg0, com.spire.presentation.packages.sprcmha arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprpaba.spr_u2156__u201C_((java.lang.String)(("}\u0016"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprcmha)(arg0)).spr_u258B__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprcmha)(arg1));
      if (!(recoveredValue4 >= 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

}
