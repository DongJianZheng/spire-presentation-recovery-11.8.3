package com.spire.presentation.packages;

@sprtea
public class sprdmo {
   private int spr_u201C_;
   private float spr_u2018_;
   private float spr_u2020_;
   private int spr_u2026_ = 0;
   private long spr_u203C_;
   private float spr_u201D_;
   private int spr_u2031_;

   public int spr_u2156__u2513_/* $VF was: spr⅖┓ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2508__u2514_/* $VF was: spr┈└ */() {
      return (this.spr_u203C_ & 16384L) != 0L;
   }

   public int spr_u257A__u2514_/* $VF was: spr╺└ */() {
      return this.spr_u2031_;
   }

   public void spr_u233A__u2514_/* $VF was: spr⌺└ */(long i) {
      this.spr_u203C_ = i;
   }

   public float spr_u222C__u2514_/* $VF was: spr∬└ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u21C6__u2514_/* $VF was: spr⇆└ */() {
      return (this.spr_u203C_ & 4096L) != 0L;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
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

   public void spr_u2504__u2518_/* $VF was: spr┄┘ */(float f) {
      this.spr_u2018_ = f;
   }

   public sprdmo() {
      this.spr_u201C_ = 0;
      this.spr_u2018_ = 0.16666667F;
      this.spr_u2020_ = 0.16666667F;
      this.spr_u201D_ = 1.03F;
      this.spr_u2031_ = 1;
   }

   public void spr_u2515__u2514_/* $VF was: spr┕└ */(float f) {
      this.spr_u201D_ = f;
   }

   public static sprdmo spr_u2535__u2514_/* $VF was: spr┵└ */(sprhio sprhio) {
      sprdmo sprdmo = new sprdmo();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprdmo.spr_u203C_ = sprhio.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprdmo.spr_u2026_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprdmo.spr_u201C_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u2591__u2514_/* $VF was: spr░└ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprdmo.spr_u2018_ = sprhio.spr_u2591__u2514_/* $VF was: spr░└ */();
      sprdmo.spr_u2020_ = sprhio.spr_u2591__u2514_/* $VF was: spr░└ */();
      sprdmo.spr_u201D_ = sprhio.spr_u2591__u2514_/* $VF was: spr░└ */();
      sprdmo.spr_u2031_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      return sprdmo;
   }

   public boolean spr_u2507__u2514_/* $VF was: spr┇└ */() {
      return (this.spr_u203C_ & 2048L) != 0L;
   }

   public long spr_u25D0__u2514_/* $VF was: spr◐└ */() {
      return this.spr_u203C_;
   }

   public void spr_u2512__u2514_/* $VF was: spr┒└ */(float f) {
      this.spr_u2020_ = f;
   }

   public void spr_u215A__u2513_/* $VF was: spr⅚┓ */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u00AE__u2518_/* $VF was: spr®┘ */() {
      return this.spr_u201C_;
   }

   public float spr_u25A1__u2514_/* $VF was: spr□└ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2153__u2514_/* $VF was: spr⅓└ */() {
      return (this.spr_u203C_ & 1L) != 0L;
   }

   public void spr_uFE3B__u2518_/* $VF was: spr︻┘ */(int i) {
      this.spr_u2026_ = i;
   }

   public sprdmo spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprdmo sprdmo = new sprdmo();
      sprdmo.spr_u203C_ = this.spr_u25D0__u2514_/* $VF was: spr◐└ */();
      sprdmo.spr_u2026_ = this.spr_u2156__u2513_/* $VF was: spr⅖┓ */();
      sprdmo.spr_u201C_ = this.spr_u00AE__u2518_/* $VF was: spr®┘ */();
      sprdmo.spr_u2018_ = this.spr_u222C__u2514_/* $VF was: spr∬└ */();
      sprdmo.spr_u2020_ = this.spr_u25A1__u2514_/* $VF was: spr□└ */();
      sprdmo.spr_u201D_ = this.spr_u252F__u2514_/* $VF was: spr┯└ */();
      sprdmo.spr_u2031_ = this.spr_u257A__u2514_/* $VF was: spr╺└ */();
      return sprdmo;
   }

   public float spr_u252F__u2514_/* $VF was: spr┯└ */() {
      return this.spr_u201D_;
   }

   public void spr_u2046__u2518_/* $VF was: spr⁆┘ */(int i) {
      this.spr_u201C_ = i;
   }

   public boolean spr_u25A6__u2514_/* $VF was: spr▦└ */() {
      return (this.spr_u203C_ & 8192L) != 0L;
   }

   public boolean spr_u00A7__u2514_/* $VF was: spr§└ */() {
      return (this.spr_u203C_ & 2L) != 0L;
   }
}
