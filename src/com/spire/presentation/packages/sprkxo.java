package com.spire.presentation.packages;

@sprtea
public class sprkxo extends sprjto {
   private static String[] spr_u00B6_;
   private static String[] spr_u201C_;
   private static String[] spr_u2018_;
   private static String[] spr_u2020_;
   private static String[] spr_u2026_;
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   @Override
   public String[] spr_u2327__u2516_/* $VF was: spr⌧┖ */() {
      return spr_u201D_;
   }

   @Override
   public String spr_u2535__u251A_/* $VF was: spr┵┚ */() {
      return sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0018t");
   }

   @sprtea
   @Override
   public void spr_u2122__u2516_/* $VF was: spr™┖ */(StringBuilder stringbuilder, int i, boolean j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, j ? spr_u2031_[i - 1] : spr_u00B6_[i - 1], true);
   }

   @sprtea
   @Override
   public void spr_u251C__u251A_/* $VF was: spr├┚ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      if (i < 20) {
         if (i > 0) {
            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u222F__u251A_/* $VF was: spr∯┚ */(i, (boolean)k), true);
            return;
         }
      } else {
         if (i > 20 && i < 30) {
            int i2 = i - 20;
            if (k) {
               this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, spr_u2026_[i2 - 1], true);
               return;
            }

            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(
               stringbuilder, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(2, false) + this.spr_u2528__u2026_/* $VF was: spr┨… */() + this.spr_u222F__u251A_/* $VF was: spr∯┚ */(i2, false), true
            );
            return;
         }

         int l1 = i / 10;
         if ((i = i - 10 * l1) == 0) {
            this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(l1, (boolean)k), true);
            return;
         }

         this.spr_u2243__u2516_/* $VF was: spr≃┖ */(
            stringbuilder,
            new StringBuilder()
               .insert(0, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(l1, (boolean)k))
               .append(k ? this.spr_u2535__u251A_/* $VF was: spr┵┚ */() : this.spr_u2528__u2026_/* $VF was: spr┨… */())
               .append(this.spr_u222F__u251A_/* $VF was: spr∯┚ */(i, (boolean)k))
               .toString(),
            true
         );
      }
   }

   @sprtea
   @Override
   public String spr_u233A__u2516_/* $VF was: spr⌺┖ */(int i, boolean j, int k, sprtvp sprtvp) {
      return spr_u201C_[i - 1];
   }

   @sprtea
   @Override
   public boolean spr_u2517__u251A_/* $VF was: spr┗┚ */() {
      return false;
   }

   static {
      String[] astring = new String[19];
      boolean flag = true;
      astring[0] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u000bd");
      astring[1] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000e'");
      astring[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011y\u0000x");
      astring[3] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u0000 \u0013;");
      astring[4] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\fe\u0006d");
      astring[5] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00121\b'");
      astring[6] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\fn\u0011n");
      astring[7] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7\t;");
      astring[8] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0010n\u0013n");
      astring[9] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005=\u0004.");
      astring[10] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ne\u0006n");
      astring[11] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005;\u00021");
      astring[12] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0017n\u0006n");
      astring[13] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0000 \u000e&\u00021");
      astring[14] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014~\fe\u0006n");
      astring[15] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b1\u0002=\u0012½\b'");
      astring[16] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001b\u0000h\fx\fn\u0011n");
      astring[17] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\b1\u0002=\u000e7\t;");
      astring[18] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001b\u0000h\fe\u0010n\u0013n");
      spr_u2020_ = astring;
      astring = new String[19];
      flag = true;
      astring[0] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0013=\f1\u0013;");
      astring[1] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000l\u0010e\u0001d");
      astring[2] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0004&\u00021\u0013;");
      astring[3] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~\u0004y\u0011d");
      astring[4] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010!\b:\u0015;");
      astring[5] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000s\u0011d");
      astring[6] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0088$\u0015=\f;");
      astring[7] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nh\u0011j\u0013d");
      astring[8] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f;\u00171\u000f;");
      astring[9] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001â\u0006b\bd");
      astring[10] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014:\u0005½\u0002=\f;");
      astring[11] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0010d\u0001â\u0006b\bd");
      astring[12] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u00047\b9\u000e \u0004&\u00021\u0013;");
      astring[13] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001n\u0006b\bd\u0006~\u0004y\u0011d");
      astring[14] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00051\u0002=\f;\u0010!\b:\u0015;");
      astring[15] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0000h\ff\nx\u0000s\u0011d");
      astring[16] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u00047\b9\u000e'\u0088$\u0015=\f;");
      astring[17] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0000h\ff\nh\u0011j\u0013d");
      astring[18] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00051\u0002=\f;\u000f;\u00171\u000f;");
      spr_u2018_ = astring;
      astring = new String[8];
      flag = true;
      astring[0] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013n\fe\u0011n");
      astring[1] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u00131\b:\u00155");
      astring[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~\u0004y\u0000e\u0011j");
      astring[3] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\b:\u0002!\u0004:\u00155");
      astring[4] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000x\u0000e\u0011j");
      astring[5] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0004 \u0004:\u00155");
      astring[6] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0006c\u0000e\u0011j");
      astring[7] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000e\"\u0004:\u00155");
      spr_u201D_ = astring;
      astring = new String[9];
      flag = true;
      astring[0] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0000b\u000b\u007f\f~\u000bd");
      astring[1] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0004=\u000f \b0\u0092'");
      astring[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013n\fe\u0011b\u0011y\u008cx");
      astring[3] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00171\b:\u0015=\u0002!\u0000 \u0013;");
      astring[4] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0000b\u000b\u007f\fh\fe\u0006d");
      astring[5] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00171\b:\u0015=\u0012½\b'");
      astring[6] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0000b\u000b\u007f\fx\fn\u0011n");
      astring[7] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00171\b:\u0015=\u000e7\t;");
      astring[8] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0000b\u000b\u007f\fe\u0010n\u0013n");
      spr_u2026_ = astring;
      astring = new String[8];
      flag = true;
      astring[0] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017=\u0006½\u0012=\f;");
      astring[1] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0017b\u0002â\u0016b\bd");
      astring[2] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u00000\u00135\u0006½\u0012=\f;");
      astring[3] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0010b\u000bh\u0010j\u0002â\u0016b\bd");
      astring[4] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00121\u00195\u0006½\u0012=\f;");
      astring[5] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016n\u0015\u007f\u0010j\u0002â\u0016b\bd");
      astring[6] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7\u0015;\u0006½\u0012=\f;");
      astring[7] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bd\u000bj\u0002â\u0016b\bd");
      spr_u203C_ = astring;
      astring = new String[9];
      flag = true;
      astring[0] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002=\u0004:\u0015;");
      astring[1] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001d\u0016h\fn\u000b\u007f\nx");
      astring[2] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u00131\u00127\b1\u000f \u000e'");
      astring[3] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0010j\u0011y\nh\fn\u000b\u007f\nx");
      astring[4] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010!\b:\b1\u000f \u000e'");
      astring[5] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000b\u0016h\fn\u000b\u007f\nx");
      astring[6] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0004 \u00047\b1\u000f \u000e'");
      astring[7] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0006c\nh\fn\u000b\u007f\nx");
      astring[8] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000e\"\u00047\b1\u000f \u000e'");
      spr_u2031_ = astring;
      astring = new String[9];
      flag = true;
      astring[0] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0000e\u0011â\u0016b\bd");
      astring[1] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u00147\u0004:\u0015½\u0012=\f;");
      astring[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011y\fh\u0000e\u0011â\u0016b\bd");
      astring[3] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u00000\u0013=\u000f3\u0004:\u0015½\u0012=\f;");
      astring[4] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0010b\u000bl\u0000e\u0011â\u0016b\bd");
      astring[5] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00121\u00197\u0004:\u0015½\u0012=\f;");
      astring[6] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000{\u0011b\u000bl\u0000e\u0011â\u0016b\bd");
      astring[7] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0002 \b:\u0006½\u0012=\f;");
      astring[8] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bd\u000bb\u000bl\u0000e\u0011â\u0016b\bd");
      spr_u00B6_ = astring;
      astring = new String[3];
      flag = true;
      astring[0] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\b8");
      astring[1] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bb\tg\u0096e");
      astring[2] = sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f=\rt\f=\r8\u000e:\u0004'");
      spr_u201C_ = astring;
   }

   @Override
   public String[] spr_u2543__u2516_/* $VF was: spr╃┖ */() {
      return spr_u203C_;
   }

   @sprtea
   @Override
   public boolean spr_u250C__u2516_/* $VF was: spr┌┖ */(int i) {
      return true;
   }

   @Override
   public String[] spr_u224C__u251A_/* $VF was: spr≌┚ */() {
      return spr_u2018_;
   }

   @Override
   public String spr_u250E__u2516_/* $VF was: spr┎┖ */() {
      return spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("â\u0016b\bd");
   }

   @Override
   public String[] spr_u2529__u251A_/* $VF was: spr┩┚ */() {
      return spr_u2020_;
   }

   @sprtea
   @Override
   public String spr_u2502__u2516_/* $VF was: spr│┖ */(boolean i) {
      return sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00021\u0013;");
   }

   @sprtea
   @Override
   public String spr_u2526__u251A_/* $VF was: spr┦┚ */() {
      return spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\ne");
   }
}
