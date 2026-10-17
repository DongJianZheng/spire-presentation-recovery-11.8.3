package com.spire.presentation.packages;

@sprtea
public class sprhln {
   private sprnjn spr_u203C_;
   private boolean spr_u201D_ = false;
   private sprukn spr_u2031_;

   @sprtea
   public static sprhln spr_u322E__u20DE__u2507_/* $VF was: spr㈮⃞┇ */(String s, int i) {
      sprijn sprijn;
      (sprijn = com.spire.presentation.packages.sprijn.spr_u222E__u2507_/* $VF was: spr∮┇ */(s)).spr_u2511__u2506_/* $VF was: spr┑┆ */();

      try {
         sprvin sprvin = new sprvin(sprijn, (long)i);

         try {
            sprukn sprukn;
            (sprukn = new sprukn(sprvin)).spr_u2509__u2506_/* $VF was: spr┉┆ */();
            return new sprhln(sprukn);
         } finally {
            if (sprvin != null) {
               sprvin.dispose();
            }
         }
      } finally {
         if (sprijn != null) {
            sprijn.dispose();
         }
      }
   }

   public sprukn spr_u250C__u2508_/* $VF was: spr┌┈ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public static sprhln spr_u2018__u2508_/* $VF was: spr‘┈ */(String s, int i) {
      return spr_u322E__u20DE__u2507_/* $VF was: spr㈮⃞┇ */(s, i);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @sprtea
   public static sprhln spr_u2527__u2507_/* $VF was: spr┧┇ */(byte[] abyte, int i) {
      sprijn sprijn = spr_u322F__u20E0__u2507_/* $VF was: spr㈯⃠┇ */(abyte);

      try {
         sprvin sprvin = new sprvin(sprijn, (long)i);

         try {
            sprukn sprukn;
            (sprukn = new sprukn(sprvin)).spr_u2509__u2506_/* $VF was: spr┉┆ */();
            return new sprhln(sprukn);
         } finally {
            if (sprvin != null) {
               sprvin.dispose();
            }
         }
      } finally {
         if (sprijn != null) {
            sprijn.dispose();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 1;
      int k1 = 2 ^ 5;
      int l1 = 1 << 3 ^ 1;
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

   @sprtea
   public void spr_u2538__u2508_/* $VF was: spr┸┈ */(int i, int j, int[] aint, int[] aint1) {
      int k = 0;
      int l = 0;
      int[] aint4 = new int[1];
      boolean flag = true;
      aint4[0] = k;
      int[] aint2 = aint4;
      aint4 = new int[1];
      flag = true;
      aint4[0] = l;
      int[] aint3 = aint4;
      this.spr_u00B6__u2506_/* $VF was: spr¶┆ */(i, j, aint2, aint3);
      k = aint2[0];
      l = aint3[0];
      aint[0] += k;
      aint1[0] += l;
   }

   public sprhln(sprukn sprukn) {
      this.spr_u2031_ = sprukn;
      this.spr_u203C_ = new sprnjn();
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201D_) {
         if (i) {
            if (this.spr_u2031_ != null) {
               this.spr_u2031_.dispose();
            }

            if (this.spr_u203C_ != null) {
               this.spr_u203C_.dispose();
            }
         }

         this.spr_u201D_ = true;
      }
   }

   @sprtea
   public boolean spr_u3180__u2506_/* $VF was: sprㆀ┆ */(int i, int[] aint, int[] aint1) {
      return this.spr_u2031_.spr_u3180__u2506_/* $VF was: sprㆀ┆ */(i, aint, aint1);
   }

   @sprtea
   public void spr_u21C7__u2507_/* $VF was: spr⇇┇ */(sprnjn sprnjn, sprskn[] asprskn) {
      this.spr_u2031_.spr_u21C7__u2507_/* $VF was: spr⇇┇ */(sprnjn, asprskn);
   }

   @sprtea
   public boolean spr_u00A9__u2507_/* $VF was: spr©┇ */(int i, int[] aint, int[] aint1) {
      return this.spr_u2031_.spr_u00A9__u2507_/* $VF was: spr©┇ */(i, aint, aint1);
   }

   @sprtea
   public boolean spr_u2557__u2506_/* $VF was: spr╗┆ */(int i, int j, int[] aint, int[] aint1) {
      return this.spr_u2031_.spr_u233A__u2507_/* $VF was: spr⌺┇ */(i, 0, j, aint, aint1);
   }

   @sprtea
   public void spr_u2109__u2506_/* $VF was: spr℉┆ */(int i, int j, int[] aint, int[] aint1) {
      this.spr_u2031_.spr_u2109__u2506_/* $VF was: spr℉┆ */(i, j, aint, aint1);
   }

   private static com.spire.presentation.packages.sprijn spr_u322F__u20E0__u2507_(byte[] arg0) {
      return null;
   }

   private void spr_u00B6__u2506_(int arg0, int arg1, int[] arg2, int[] arg3) {
      if (arg1 != 4) {
         if (arg1 != 6) {
            arg2[0] = 0;
            arg3[0] = 0;
            return;
         } else {
            int recoveredValue0 = 0;
            int recoveredValue1 = 0;
            int[] recoveredValue2 = new int[1];
            recoveredValue2[0] = recoveredValue0;
            int[] recoveredValue3 = recoveredValue2;
            int[] recoveredValue4 = new int[1];
            recoveredValue4[0] = recoveredValue1;
            int[] recoveredValue5 = recoveredValue4;
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprhln)(this)).spr_u3180__u2506_((int)(arg0), (int[])(recoveredValue3), (int[])(recoveredValue5));
            boolean recoveredValue7 = recoveredValue6;
            int recoveredValue8 = recoveredValue3[0];
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = recoveredValue4[0];
            int recoveredValue11 = recoveredValue10;
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return;
            } else {
               int recoveredValue12 = 0;
               int recoveredValue13 = 0;
               int[] recoveredValue14 = new int[1];
               recoveredValue14[0] = recoveredValue12;
               int[] recoveredValue15 = recoveredValue14;
               int[] recoveredValue16 = new int[1];
               recoveredValue16[0] = recoveredValue13;
               int[] recoveredValue17 = recoveredValue16;
               this.spr_u25A2__u2507_((int)(arg0), (int[])(recoveredValue15), (int[])(recoveredValue17));
               int recoveredValue18 = recoveredValue15[0];
               int recoveredValue19 = recoveredValue18;
               int recoveredValue20 = recoveredValue17[0];
               int recoveredValue21 = recoveredValue20;
               int recoveredValue22 = arg2[0];
               int recoveredValue23 = (recoveredValue22 + recoveredValue19);
               arg2[0] = recoveredValue23;
               int recoveredValue24 = arg3[0];
               int recoveredValue25 = (recoveredValue24 + recoveredValue21);
               arg3[0] = recoveredValue25;
               return;
            }
         }
      } else {
         int recoveredValue26 = 0;
         int recoveredValue27 = 0;
         int[] recoveredValue28 = new int[1];
         recoveredValue28[0] = recoveredValue26;
         int[] recoveredValue29 = recoveredValue28;
         int[] recoveredValue30 = new int[1];
         recoveredValue30[0] = recoveredValue27;
         int[] recoveredValue31 = recoveredValue30;
         boolean recoveredValue32 = ((com.spire.presentation.packages.sprhln)(this)).spr_u00A9__u2507_((int)(arg0), (int[])(recoveredValue29), (int[])(recoveredValue31));
         boolean recoveredValue33 = recoveredValue32;
         int recoveredValue34 = recoveredValue29[0];
         int recoveredValue35 = recoveredValue34;
         int recoveredValue36 = recoveredValue30[0];
         int recoveredValue37 = recoveredValue36;
         if ((recoveredValue33 ? 1 : 0) == 0) {
            return;
         } else {
            int recoveredValue38 = 0;
            int recoveredValue39 = 0;
            int[] recoveredValue40 = new int[1];
            recoveredValue40[0] = recoveredValue38;
            int[] recoveredValue41 = recoveredValue40;
            int[] recoveredValue42 = new int[1];
            recoveredValue42[0] = recoveredValue39;
            int[] recoveredValue43 = recoveredValue42;
            this.spr_u25A2__u2507_((int)(arg0), (int[])(recoveredValue41), (int[])(recoveredValue43));
            int recoveredValue44 = recoveredValue41[0];
            int recoveredValue45 = recoveredValue44;
            int recoveredValue46 = recoveredValue43[0];
            int recoveredValue47 = recoveredValue46;
            int recoveredValue48 = arg2[0];
            int recoveredValue49 = (recoveredValue48 - recoveredValue45);
            arg2[0] = recoveredValue49;
            int recoveredValue50 = arg3[0];
            int recoveredValue51 = (recoveredValue50 - recoveredValue47);
            arg3[0] = recoveredValue51;
            return;
         }
      }
   }

   private void spr_u25A2__u2507_(int arg0, int[] arg1, int[] arg2) {
      com.spire.presentation.packages.sprukn recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprukn)(recoveredValue0)).spr_u224B__u2506_((int)(arg0));
      int recoveredValue2 = (recoveredValue1 / 2);
      arg1[0] = recoveredValue2;
      com.spire.presentation.packages.spryon recoveredValue4 = new com.spire.presentation.packages.spryon();
      com.spire.presentation.packages.spryon recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprukn recoveredValue6 = this.spr_u2031_;
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprukn)(recoveredValue6)).spr_u203B__u2506_((com.spire.presentation.packages.spryon)(recoveredValue5));
      int recoveredValue8 = ((com.spire.presentation.packages.spryon)(recoveredValue5)).getAscender();
      arg2[0] = recoveredValue8;
      return;
   }
}
