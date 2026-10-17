package com.spire.presentation.packages;

@sprtea
public class sprajp {
   private long spr_u2020_;
   private String spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   public long spr_u2031_;

   public sprajp(long i, int j, long k, long l) {
      this.spr_u2031_ = i;
      this.spr_u224C__u2525_/* $VF was: spr≌┥ */(j);
      this.spr_u2507__u2525_/* $VF was: spr┇┥ */(k);
      this.spr_u215C__u2501_/* $VF was: spr⅜━ */(l);
      this.spr_u251F__u2525_/* $VF was: spr┟┥ */(sprrzo.spr_u215E__u251D_/* $VF was: spr⅞┝ */(this.spr_u2031_));
   }

   public void spr_u2507__u2525_/* $VF was: spr┇┥ */(long i) {
      this.spr_u2020_ = i;
   }

   public int spr_u257E__u2525_/* $VF was: spr╾┥ */() {
      return this.spr_u201D_;
   }

   public sprajp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (this.spr_u2031_ & 4294967295L) != 0L
         ? new sprajp(this.spr_u2031_, this.spr_u257E__u2525_/* $VF was: spr╾┥ */(), this.spr_u257B__u00A7_/* $VF was: spr╻§ */(), this.spr_u2031__u2013_/* $VF was: spr‱– */())
         : new sprajp(this.spr_u232E__u00AC_/* $VF was: spr⌮¬ */(), this.spr_u257E__u2525_/* $VF was: spr╾┥ */(), this.spr_u257B__u00A7_/* $VF was: spr╻§ */(), this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public long spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2020_;
   }

   public sprajp(sprkto sprkto) {
      this(sprkto.spr_u2020_, sprkto.spr_u2031_, sprkto.spr_u201D_, sprkto.spr_u203C_);
   }

   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u203C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4 ^ 2 ^ 5;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprajp(String s, int i, long j, long k) {
      this.spr_u2031_ = 0L;
      this.spr_u224C__u2525_/* $VF was: spr≌┥ */(i);
      this.spr_u2507__u2525_/* $VF was: spr┇┥ */(j);
      this.spr_u215C__u2501_/* $VF was: spr⅜━ */(k);
      this.spr_u251F__u2525_/* $VF was: spr┟┥ */(s);
   }

   public String spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2026_;
   }

   public void spr_u251F__u2525_/* $VF was: spr┟┥ */(String s) {
      this.spr_u2026_ = s;
   }

   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_;
   }

   public void spr_u224C__u2525_/* $VF was: spr≌┥ */(int i) {
      this.spr_u201D_ = i;
   }
}
