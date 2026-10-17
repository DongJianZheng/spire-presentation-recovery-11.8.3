package com.spire.presentation.packages;

@sprtea
public final class sprorn {
   private int[] spr_u201C_;
   private int spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private int[] spr_u2031_;

   @sprtea
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public static sprorn spr_u25A6__u2506_/* $VF was: spr▦┆ */(String s, int i, int j) {
      return spr_u2583__u2506_/* $VF was: spr▃┆ */(s, i, j, null);
   }

   @sprtea
   public int spr_u253F__u2506_/* $VF was: spr┿┆ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public boolean spr_u2013__u2507_/* $VF was: spr–┇ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public static sprorn spr_u2583__u2506_/* $VF was: spr▃┆ */(String s, int i, int j, int[] aint) {
      return spr_u2042__u2507_/* $VF was: spr⁂┇ */(s, i, j, aint, null);
   }

   @sprtea
   public static sprorn spr_u2506__u2507_/* $VF was: spr┆┇ */(String s, int i, int[] aint) {
      return spr_u2583__u2506_/* $VF was: spr▃┆ */(s, 0, i, aint);
   }

   @sprtea
   public int[] spr_u2158__u2505_/* $VF was: spr⅘┅ */() {
      return this.spr_u201C_;
   }

   @sprtea
   public static sprorn spr_u2517__u2506_/* $VF was: spr┗┆ */(String s, int[] aint) {
      return spr_u2583__u2506_/* $VF was: spr▃┆ */(s, 0, 1517976186, aint);
   }

   @sprtea
   public int spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u222E__u2506_/* $VF was: spr∮┆ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @sprtea
   public void spr_u215D__u2505_/* $VF was: spr⅝┅ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @sprtea
   public static com.spire.presentation.packages.sprorn spr_u2042__u2507_(java.lang.String arg0, int arg1, int arg2, int[] arg3, int[] arg4) {
      com.spire.presentation.packages.sprorn recoveredValue1 = new com.spire.presentation.packages.sprorn((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (int[])(arg3), (int[])(arg4));
      return (com.spire.presentation.packages.sprorn)(recoveredValue1);
   }

   @sprtea
   public int[] spr_u25D0__u2506_/* $VF was: spr◐┆ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public boolean spr_u322C__u20DD__u2506_/* $VF was: spr㈬⃝┆ */() {
      return this.spr_u201D_;
   }


   private sprorn(java.lang.String arg0, int arg1, int arg2, int[] arg3, int[] arg4) {
      super();
      boolean recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)(("text")));
         throw recoveredValue3;
      }
      this.spr_u2020_ = arg0;
      this.spr_u2018_ = arg2;
      this.spr_u203C_ = arg1;
      if (arg3 != null) {
         this.spr_u201C_ = arg3;
         if (arg4 != null) {
            this.spr_u2031_ = arg4;
            return;
         } else {
            int[] recoveredValue4 = new int[0];
            this.spr_u2031_ = recoveredValue4;
            return;
         }
      } else {
         int[] recoveredValue5 = new int[0];
         this.spr_u201C_ = recoveredValue5;
         if (arg4 != null) {
            this.spr_u2031_ = arg4;
            return;
         } else {
            int[] recoveredValue6 = new int[0];
            this.spr_u2031_ = recoveredValue6;
            return;
         }
      }
   }
}
