package com.spire.presentation.packages;

@sprtea
public class sprnso extends sprjto {
   private static String[] spr_u2021_;
   private static final String spr_u2022_ = "cent";
   private static final String spr_u00AE_ = "centième";
   private static final String spr_u00A9_ = "premier";
   private static String[] spr_u2019_;
   private static final String spr_u00B6_ = "cents";
   private static String[] spr_u201C_;
   private static String[] spr_u2018_;
   private static String[] spr_u2020_;
   private static final String spr_u2026_ = "quatre-vingtième";
   private static final String spr_u203C_ = "ième";
   private static final String spr_u201D_ = "quatre-vingts";
   private static final String spr_u2031_ = "quatre-vingt";

   @Override
   public String[] spr_u2543__u2516_/* $VF was: spr╃┖ */() {
      throw new UnsupportedOperationException(
         sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "$w\u0015??m\u0014v\u001e~\u001cK\u0015q\u0003?\u0000m\u001fo\u0015m\u0004fPq\u001fkP~\u0013k\u0005~\u001c?\u0016p\u0002?6m\u0015q\u0013w$z\bk\u0005~\u001cQ\u0005r\u0012z\u0002"
         )
      );
   }

   @Override
   public String spr_u250E__u2516_/* $VF was: spr┎┖ */() {
      return "ième";
   }

   @sprtea
   @Override
   public void spr_u25CF__u2516_/* $VF was: spr●┖ */(StringBuilder stringbuilder) {
      if (stringbuilder.charAt(stringbuilder.length() - 1) == 'e') {
         stringbuilder.setLength(stringbuilder.length() - 1);
      }

      super.spr_u25CF__u2516_/* $VF was: spr●┖ */(stringbuilder);
   }

   @sprtea
   @Override
   public String spr_u2502__u2516_/* $VF was: spr│┖ */(boolean i) {
      return sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0099m\u001f");
   }

   @sprtea
   @Override
   public String spr_u233A__u2516_/* $VF was: spr⌺┖ */(int i, boolean j, int k, sprtvp sprtvp) {
      return spr_u2019_[i - 1];
   }

   static {
      String[] astring = new String[16];
      boolean flag = true;
      astring[0] = "un";
      astring[1] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\f[\u0011");
      astring[2] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004m\u001fv\u0003");
      astring[3] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cO\u001d\\\f");
      astring[4] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0019q\u0001");
      astring[5] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\u0011");
      astring[6] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0015o\u0004");
      astring[7] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001cG\u001d");
      astring[8] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0015j\u0016");
      astring[9] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rG\u0011");
      astring[10] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u001ee\u0015");
      astring[11] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rA\u001cT\f");
      astring[12] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0002z\u0019e\u0015");
      astring[13] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cO\u001dA\u001bT\f");
      astring[14] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0005v\u001ee\u0015");
      astring[15] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aK\u0000T\f");
      spr_u2021_ = astring;
      astring = new String[16];
      flag = true;
      astring[0] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001ev\u0098r\u0015");
      astring[1] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\f[\u0011G\u0081C\f");
      astring[2] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004m\u001fv\u0003v\u0098r\u0015");
      astring[3] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018[\bZ\u001bG\u0081C\f");
      astring[4] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013v\u001en\u0005v\u0098r\u0015");
      astring[5] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\u0011G\u0081C\f");
      astring[6] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0015o\u0004v\u0098r\u0015");
      astring[7] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001cG\u001dG\u0081C\f");
      astring[8] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0015j\u0006v\u0098r\u0015");
      astring[9] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rG\u0011G\u0081C\f");
      astring[10] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fq\nv\u0098r\u0015");
      astring[11] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0006[\u0013G\u0081C\f");
      astring[12] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004m\u0015v\nv\u0098r\u0015");
      astring[13] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018[\bZ\u0006\\\u0013G\u0081C\f");
      astring[14] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001j\u0019q\nv\u0098r\u0015");
      astring[15] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\fG\u0013G\u0081C\f");
      spr_u2020_ = astring;
      astring = new String[6];
      flag = true;
      astring[0] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014v\b");
      astring[1] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fG\u0007I\u001d");
      astring[2] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0002z\u001ek\u0015");
      astring[3] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cO\u001bO\u0007Z\f");
      astring[4] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013v\u001en\u0005~\u001ek\u0015");
      astring[5] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0006G\u0011O\u0007Z\f");
      spr_u201C_ = astring;
      astring = new String[6];
      flag = true;
      astring[0] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014v\bv\u0098r\u0015");
      astring[1] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fG\u0007I\u001dG\u0081C\f");
      astring[2] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004m\u0015q\u0004v\u0098r\u0015");
      astring[3] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018[\b\\\b@\u001dG\u0081C\f");
      astring[4] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0019q\u0001j\u0011q\u0004v\u0098r\u0015");
      astring[5] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aA\u0000V\b@\u001dG\u0081C\f");
      spr_u2018_ = astring;
      astring = new String[3];
      flag = true;
      astring[0] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dv\u001cs\u0015");
      astring[1] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004G\u0005B\u0000A\u0007");
      astring[2] = sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0019s\u001cv\u0011m\u0014");
      spr_u2019_ = astring;
   }

   @Override
   public String[] spr_u2529__u251A_/* $VF was: spr┩┚ */() {
      throw new UnsupportedOperationException(
         sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "=F\f\u000e*O\u001bJ\u0000@\bB/G\u001b]\u001d\u001fP\u000e\u0019\\\u0006^\f\\\u001dWI@\u0006ZIO\nZ\u001cO\u0005\u000e\u000fA\u001b\u000e/\\\f@\nF=K\u0011Z\u001cO\u0005`\u001cC\u000bK\u001b"
         )
      );
   }

   @sprtea
   @Override
   public void spr_u2122__u2516_/* $VF was: spr™┖ */(StringBuilder stringbuilder, int i, boolean j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      boolean flag = j || k;
      if (i != 1) {
         this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u06E9__u2516_/* $VF was: spr۩┖ */(i, true), true);
      }

      this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u2328__u251A_/* $VF was: spr⌨┚ */(i, flag, (boolean)k), true);
   }

   @Override
   public String[] spr_u2327__u2516_/* $VF was: spr⌧┖ */() {
      throw new UnsupportedOperationException(
         sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "K\u0018zP\\\u0011m\u0014v\u001e~\u001cK\u0015q\u0003?\u0000m\u001fo\u0015m\u0004fPq\u001fkP~\u0013k\u0005~\u001c?\u0016p\u0002?6m\u0015q\u0013w$z\bk\u0005~\u001cQ\u0005r\u0012z\u0002"
         )
      );
   }

   @Override
   public String[] spr_u224C__u251A_/* $VF was: spr≌┚ */() {
      throw new UnsupportedOperationException(
         sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "z\u0001KIa\u001bJ\u0000@\bB/G\u001b]\u001d\u001fP\u000e\u0019\\\u0006^\f\\\u001dWI@\u0006ZIO\nZ\u001cO\u0005\u000e\u000fA\u001b\u000e/\\\f@\nF=K\u0011Z\u001cO\u0005`\u001cC\u000bK\u001b"
         )
      );
   }

   @sprtea
   @Override
   public boolean spr_u2517__u251A_/* $VF was: spr┗┚ */() {
      return false;
   }

   @sprtea
   @Override
   public String spr_u2526__u251A_/* $VF was: spr┦┚ */() {
      return sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0004");
   }

   @sprtea
   @Override
   public void spr_u251C__u251A_/* $VF was: spr├┚ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      if (i != 0) {
         int l1 = i / 10;
         int i2 = i - 10 * l1;
         if (i < 70) {
            if (i == 1 && !k && !l && !i1) {
               this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, "premier", true);
            } else {
               this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_uFE3C__u2516_/* $VF was: spr︼┖ */(i, (boolean)k), true);
            }
         } else if (i < 80) {
            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(
               stringbuilder,
               this.spr_u25A7__u2516_/* $VF was: spr▧┖ */(6, true) + this.spr_u251B__u251A_/* $VF was: spr┛┚ */(7, i2) + this.spr_uFE3C__u2516_/* $VF was: spr︼┖ */(i - 60, (boolean)k),
               true
            );
         } else if (i == 80) {
            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, j1 ? "quatre-vingts" : (i1 ? "quatre-vingt" : "quatre-vingtième"), true);
         } else {
            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(
               stringbuilder,
               new StringBuilder()
                  .insert(0, "quatre-vingt")
                  .append(this.spr_u251B__u251A_/* $VF was: spr┛┚ */(l1, i2))
                  .append(this.spr_uFE3C__u2516_/* $VF was: spr︼┖ */(i - 80, (boolean)k))
                  .toString(),
               true
            );
         }
      }
   }

   private String spr_uFE3C__u2516_(int arg0, boolean arg1) {
      if (arg0 <= 0) {
         return "";
      } else if (arg0 < 17) {
         return this.spr_u06E9__u2516_(arg0, (boolean)arg1);
      } else if (arg0 < 70) {
         int var3 = arg0 / 10;
         int var4;
         return (var4 = arg0 - 10 * var3) == 0 ? this.spr_u25A7__u2516_(var3, (boolean)arg1) : (new StringBuilder()).insert(0, this.spr_u25A7__u2516_(var3, true)).append(this.spr_u251B__u251A_(var3, var4)).append(this.spr_u06E9__u2516_(var4, (boolean)arg1)).toString();
      } else {
         return "";
      }
   }

   private String spr_u06E9__u2516_(int arg0, boolean arg1) {
      int var3 = arg0 - 1;
      return arg1 ? spr_u2021_[var3] : spr_u2020_[var3];
   }

   private String spr_u25A7__u2516_(int arg0, boolean arg1) {
      int var3 = arg0 - 1;
      return arg1 ? spr_u201C_[var3] : spr_u2018_[var3];
   }

   private String spr_u251B__u251A_(int arg0, int arg1) {
      return arg0 <= 7 && arg1 == 1 ? sprceaa.spr_u2156__u201C_("\u000e\fZI") : "-";
   }

   private java.lang.String spr_u2328__u251A_(int arg0, boolean arg1, boolean arg2) {
      if (!((arg1 ? 1 : 0) == 0)) {
         if (arg0 == 1) {
            java.lang.String recoveredValue0 = "cent";
            return (java.lang.String)(recoveredValue0);
         } else {
            if (!((arg2 ? 1 : 0) != 0)) {
               java.lang.String recoveredValue1 = "cents";
               return (java.lang.String)(recoveredValue1);
            }
            java.lang.String recoveredValue2 = "cent";
            return (java.lang.String)(recoveredValue2);
         }
      }
      java.lang.String recoveredValue3 = "centi\u00e8me";
      return (java.lang.String)(recoveredValue3);
   }
}
