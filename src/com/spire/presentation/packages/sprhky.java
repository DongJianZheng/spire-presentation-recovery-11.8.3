package com.spire.presentation.packages;

public class sprhky {
   private long spr_u2026_;
   private long spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public long spr_u215D__u258A_/* $VF was: spr⅝▊ */() {
      return this.spr_u203C_;
   }

   public void spr_u201C__u258A_/* $VF was: spr“▊ */(long i) {
      this.spr_u201D_ = i;
   }

   public void spr_u25A8__u258A_/* $VF was: spr▨▊ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u203B__u258A_/* $VF was: spr※▊ */() {
      return this.spr_u201D_;
   }

   public sprhky(long i, long j, long k, long l) {
      this.spr_u25A8__u258A_/* $VF was: spr▨▊ */(i);
      this.spr_u2582__u258A_/* $VF was: spr▂▊ */(j);
      this.spr_u2529__u258A_/* $VF was: spr┩▊ */(k);
      this.spr_u201C__u258A_/* $VF was: spr“▊ */(l);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public long spr_u2509__u258A_/* $VF was: spr┉▊ */() {
      return this.spr_u2026_;
   }

   public void spr_u2582__u258A_/* $VF was: spr▂▊ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2529__u258A_/* $VF was: spr┩▊ */(long i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u25A8__u258A_/* $VF was: spr▨▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2582__u258A_/* $VF was: spr▂▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2529__u258A_/* $VF was: spr┩▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u201C__u258A_/* $VF was: spr“▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2555__u258A_/* $VF was: spr╕▊ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2509__u258A_/* $VF was: spr┉▊ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u215D__u258A_/* $VF was: spr⅝▊ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203B__u258A_/* $VF was: spr※▊ */());
   }

   public sprhky() {
      this.spr_u201C__u258A_/* $VF was: spr“▊ */(0L);
      this.spr_u2529__u258A_/* $VF was: spr┩▊ */(0L);
      this.spr_u2582__u258A_/* $VF was: spr▂▊ */(0L);
      this.spr_u25A8__u258A_/* $VF was: spr▨▊ */(0L);
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   public long spr_u2555__u258A_/* $VF was: spr╕▊ */() {
      return this.spr_u2031_;
   }
}
